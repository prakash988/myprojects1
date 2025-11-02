/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @carBonusApplicationExportLogId bigint;    
  DECLARE @carModelSetId bigint; 
  DECLARE @dataExportType varchar(10);     
  DECLARE @salesContractDate datetime2(3);     
  DECLARE @profleetsApplicationExportSince datetime2(3);     
  DECLARE @minimalFirstRegistrationDifferenceInDays int;     
  DECLARE @registrationDate datetime2(3);     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     
  DECLARE @deleted Bit;     
           
  select @carBonusApplicationExportLogId = cba.car_bonus_application_export_log_id,
         @carModelSetId = cc.car_model_set_id,
         @dataExportType = esl.data_export_type,   
         @salesContractDate = ec.sales_contract_date,
         @profleetsApplicationExportSince = sc.profleets_application_export_since,   
         @minimalFirstRegistrationDifferenceInDays = sc.min_diff_between_external_car_first_registration_date_and_application_export_in_days,
         @registrationDate = ec.registration_date, 
         @deleted = cba.deleted 
  from dca_car_bonus_application cba
       join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
	   join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id) 
       join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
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
            if (@salesContractDate >= @profleetsApplicationExportSince and @carModelSetId is not null) 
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