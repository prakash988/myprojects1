/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_dealer DROP
  COLUMN is_car_bonus_application_supported
go


EXEC sp_rename 'dsy_system_configuration.profleets_export_since', 'profleets_application_export_since', 'COLUMN';
go

ALTER TABLE dsy_system_configuration ADD profleets_contract_export_since Datetime2(3)
go

begin transaction
go

update dsy_system_configuration
set profleets_contract_export_since = profleets_application_export_since;

commit
go

ALTER TABLE dsy_system_configuration ALTER COLUMN profleets_contract_export_since Datetime2(3) NOt NULL
go

ALTER TABLE dsy_system_configuration ADD CONSTRAINT check_dsy_system_configuration_1 CHECK (profleets_contract_export_since <= profleets_application_export_since)
go




ALTER TABLE lcu_contract_type ADD is_default_discount_recommended_per_default Bit
go

begin transaction
go

update lcu_contract_type
set is_default_discount_recommended_per_default = 0;

commit
go

ALTER TABLE lcu_contract_type ALTER COLUMN is_default_discount_recommended_per_default Bit NOT NULL
go



ALTER TABLE lcu_contract_condition ADD is_default_discount_recommended Bit
go

begin transaction
go

update lcu_contract_condition
set is_default_discount_recommended = 0;

commit
go

ALTER TABLE lcu_contract_condition ALTER COLUMN is_default_discount_recommended Bit NOT NULL
go



ALTER FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @carBonusApplicationExportLogId bigint;     
  DECLARE @dataExportType varchar(10);     
  DECLARE @validSince datetime2(3);     
  DECLARE @profleetsExportSince datetime2(3);     
  DECLARE @minimalFirstRegistrationDifferenceInDays int;     
  DECLARE @registrationDate datetime2(3);     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     
  DECLARE @deleted Bit;     
           
  select @carBonusApplicationExportLogId = cba.car_bonus_application_export_log_id,
         @dataExportType = esl.data_export_type,
         @validSince = co.valid_since, 
         @profleetsExportSince = sc.profleets_application_export_since,   
         @minimalFirstRegistrationDifferenceInDays = sc.min_diff_between_external_car_first_registration_date_and_application_export_in_days,
         @registrationDate = ec.registration_date, 
         @deleted = cba.deleted 
  from dca_car_bonus_application cba
       join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
	   join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
	   join dcu_contract co on (co.contract_id = cp.contract_id) 
	   join dcu_customer c on (c.customer_id = co.customer_id)
	   join dsy_dealer d on (d.dealer_id = c.dealer_id)
	   join dsy_system_configuration sc on (sc.mandant_id = d.mandant_id)
       left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
	   left outer join dsy_external_system_log esl on (esl.external_system_log_id = cba.car_bonus_application_export_log_id)
  where cba.car_bonus_application_id = @aCarBonusApplicationId;    
  
  if (@deleted = 1) begin
    SET @state = 'D' /* deleted */
  end else
  begin
  
    select @amount = sum(cbap.amount)
    from dca_car_bonus_application_payment cbap
    where cbap.car_bonus_application_id = @aCarBonusApplicationId;

    if ((@amount is null) or (@amount = 0)) begin

      if (@carBonusApplicationExportLogId is null) begin
        if (@registrationDate is null)  
          SET @state = 'A'; /* applied */
        else begin                     
          if (datediff(dd, @registrationDate, current_timestamp) >= @minimalFirstRegistrationDifferenceInDays) begin
            if (@validSince >= @profleetsExportSince) 
              SET @state = 'F'; /* prepared for Profleets */
            else
              SET @state = 'R'; /* prepared for ESSOR */
          end else
            SET @state = 'A'; /* applied */
        end  
      end else begin
        if (@dataExportType = 'PF')
          SET @state = 'L'; /* transmitted to Profleets */
        else    
          SET @state = 'T'; /* transmitted to ESSOR */
      end    
        
    end else  
      SET @state = 'P'; /* paid */
  end;    

  return @state;
END

go

