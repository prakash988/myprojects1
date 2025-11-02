

CREATE PROCEDURE dbo.generateNextId(@TableName varchar(100), @Value bigint output)
AS
BEGIN

  select @Value = sequence_value
  from dsy_table_sequence
  where sequence_name = 's_' + @TableName;
  
  update dsy_table_sequence
  set sequence_value = @Value + 1
  where sequence_name = 's_' + @TableName;

END
go

CREATE FUNCTION dbo.findCarModelId(@MandantId bigint, @CarModelName nvarchar(100))
RETURNS bigint
AS
BEGIN
  declare @carModelId bigint;
  
  select @carModelId = cm.car_model_id
  from lca_car_model cm
  where cm.mandant_id = @MandantId and cm.car_model_name = @CarModelName     
     
  return @carModelId;
END
go

CREATE FUNCTION dbo.findContractTypeId(@MandantId bigint, @ContractTypeName nvarchar(50))
RETURNS bigint
AS
BEGIN
  declare @contractTypeId bigint;
  
  select @contractTypeId = ct.contract_type_id
  from lcu_contract_type ct
        join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
  where ctg.mandant_id = @MandantId and ct.contract_type_name = @ContractTypeName     
     
  return @contractTypeId;
END
go

CREATE FUNCTION dbo.findCustomerContractConditionCarModelBonus(@CustomerContractConditionCarModelId bigint, @Discount numeric(4,2)) 
RETURNS numeric(4,2)
AS
BEGIN
  declare @bonus numeric(4,2);
  
  select @bonus = bonus
  from lcu_contract_condition_car_model_bonus
  where contract_condition_car_model_id = @CustomerContractConditionCarModelId and dependent_value_from <= @Discount and dependent_value_to >= @Discount; 
  
  return @bonus;
END
go

CREATE PROCEDURE dbo.createCustomerContract(@CustomerContractId bigint) AS
BEGIN
  declare @mandantId bigint;
  declare @customerId bigint;
  declare @dealerId bigint;
  declare @certificateSubsidiaries bit;
  declare @certificateEmployee bit;
  declare @appendixA bit;
  declare @comment nvarchar(max);
  declare @internalComment nvarchar(max);
  declare @isAdvertisingSubsidy bit;
  declare @dealerNumberForCustomer varchar(10);
  declare @advertisingSubsidyType char(1);
  declare @globalAdvertisingSubsidy numeric(10,2);
  declare @maxEmployeeCertificates int;
  declare @contractTypeName varchar(100);

  declare @newContractId bigint;

  select 
    @mandantId = d.mandant_id,
    @customerId = co.customer_id,
    @dealerId = co.dealer_id,
	@certificateSubsidiaries = co.certificate_subsidiaries,
	@certificateEmployee = co.certificate_employee,
	@appendixA = co.appendix_a,
	@comment = co.comment,
	@internalComment = co.internal_comment,
	@isAdvertisingSubsidy = co.advertising_subsidy,
	@dealerNumberForCustomer = co.dealer_number_for_customer,
	@advertisingSubsidyType = co.advertising_subsidy_type,
	@globalAdvertisingSubsidy = co.global_advertising_subsidy,
	@maxEmployeeCertificates = co.max_employee_certificates,
	@contractTypeName = ct.contract_type_name
  from dcu_contract co
       join dsy_dealer d on (d.dealer_id = co.dealer_id)
       join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
	   join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
  where co.contract_id = @CustomerContractId;

  set @internalComment = 'Automatisch angelegt nach Vorgabe PSA vom 04.01.2018';

  execute dbo.generateNextId 'dcu_contract', @newContractId output;	

  insert into dcu_contract (
    contract_id,
	last_contract_history_id,
	customer_id,
	dealer_id,
	valid_since,
	valid_until,
	certificate_subsidiaries,
	certificate_employee,
	appendix_a,
	comment,
	internal_comment,
	advertising_subsidy,
	dealer_number_for_customer,
	advertising_subsidy_type,
	global_advertising_subsidy,
	max_employee_certificates
  )
  values (
    @newContractId,
	null,
	@customerId,
	@dealerId,
	'2018-01-01 00:00:00.000',
	'2018-12-31 23:59:59.999',
	@certificateSubsidiaries,
	@certificateEmployee,
	@appendixA,
	@comment,
	@internalComment,
	@isAdvertisingSubsidy,
	@dealerNumberForCustomer,
	@advertisingSubsidyType,
	@globalAdvertisingSubsidy,
	@maxEmployeeCertificates
  );

  if ((@mandantId = 1) and (@contractTypeName in ('BK RA "G"', 'BK RA "G+1"', 'BK RA "G+2"', 'BK RA "G+3"', 'BK RA "G+4"'))) begin
    SET @contractTypeName = 'Rahmenabkommen "C"';
  end;  


  declare @contractTypeId bigint;
  set @contractTypeId = dbo.findContractTypeId(@mandantId, @contractTypeName);

  declare @contractUsageType varchar(1);
  select
    @contractUsageType = contract_usage_type
  from lcu_contract_type
  where contract_type_id = @contractTypeId;

  declare @newContractHistoryId bigint;
  execute dbo.generateNextId 'dcu_contract_history', @newContractHistoryId output;	

  insert into dcu_contract_history (
    contract_history_id,
	contract_id,
	contract_type_id,
	contract_state,
	new_contract_not_required,
	contract_state_changed_by,
	contract_state_changed_at,
	responsible_user_role_def_id,
	contract_usage_type
  )
  values (
    @newContractHistoryId,
	@newContractId,
	@contractTypeId,
	'L',
	0,
	(select user_id from dsy_user where login_name = 'kdsadmin'),
	'2018-01-07 23:00:00.000',
	null,
	@contractUsageType
  );

  update dcu_contract
  set last_contract_history_id = @newContractHistoryId
  where contract_id = @newContractId;

  declare @applicationFrom int;
  declare @applicationTo int;
  declare @advertisingSubsidy numeric(10,2);

  declare cas_cursor cursor for 
  select cas.application_from, cas.application_to, cas.advertising_subsidy
  from dcu_contract_advertising_subsidy cas
  where cas.contract_id = @CustomerContractId;
      
  open cas_cursor;

  fetch next from cas_cursor 
  into @applicationFrom, @applicationTo, @advertisingSubsidy;
    
  while @@FETCH_STATUS = 0
  begin
    declare @newContractAdvertisingSubsidyId bigint;
    execute dbo.generateNextId 'dcu_contract_advertising_subsidy', @newContractAdvertisingSubsidyId output;	

	insert into dcu_contract_advertising_subsidy (
	  contract_advertising_subsidy_id,
	  contract_id,
	  application_from,
	  application_to,
	  advertising_subsidy
	)
	values (
	  @newContractAdvertisingSubsidyId,
	  @newContractId,
	  @applicationFrom,
	  @applicationTo,
	  @advertisingSubsidy
	);

    fetch next from cas_cursor 
    into @applicationFrom, @applicationTo, @advertisingSubsidy;
  end;

  close cas_cursor;
  deallocate cas_cursor;

  declare @newContractConditionId bigint;

  select @newContractConditionId = contract_condition_id
  from lcu_contract_condition 
  where contract_type_id = @contractTypeId and valid_since = '2018-01-01 00:00:00.000';


  declare @newContractPeriodId bigint;
  execute dbo.generateNextId 'dcu_contract_period', @newContractPeriodId output;	

  insert into dcu_contract_period (
    contract_period_id,
    contract_id,
    contract_condition_id,
    valid_since,
    valid_until
  )
  values (
    @newContractPeriodId,
    @newContractId,
    @newContractConditionId,
    '2018-01-01 00:00:00.000',
	'2018-12-31 23:59:59.999'
  );

  /* Copy contract car models */
  declare @contractConditionCarModelId bigint;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  
  declare ccmb_cursor cursor for 
    select cccm.contract_condition_car_model_id, cccmbd.dependent_value_from, cccmbd.bonus
    from lcu_contract_condition_car_model cccm  
         left outer join lcu_contract_condition_car_model_bonus cccmbd on (cccmbd.contract_condition_car_model_id = cccm.contract_condition_car_model_id and cccmbd.is_default = 1) 
		          
    where cccm.contract_condition_id = @newContractConditionId and cccm.active = 1 and cccm.contract_period_id is null;
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @contractConditionCarModelId, @discount, @bonus;

  while @@FETCH_STATUS = 0
  begin
  
     if (@contractConditionCarModelId is not null) begin
  
		declare @newContractCarModelBonusId bigint;
	  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus', @newContractCarModelBonusId output;	
	    
		insert into dcu_contract_car_model_bonus (
		  contract_car_model_bonus_id,
		  contract_period_id,
		  contract_condition_car_model_id,
		  car_count,
		  discount,
		  bonus,
		  advertising_subsidy,
		  car_model_comment,
		  bonus_comment
		)
		values (
		  @newContractCarModelBonusId,
		  @newContractPeriodId,
		  @contractConditionCarModelId,
		  null,
		  @discount,
		  @bonus,
		  @globalAdvertisingSubsidy,
		  null,
		  null
		);


			
		declare @contractAdvertisingSubsidyId bigint;
  
		declare ccmbas_cursor cursor for 
			select cas.contract_advertising_subsidy_id, cas.advertising_subsidy
			from dcu_contract_advertising_subsidy cas
			where cas.contract_id = @newContractId;

		open ccmbas_cursor;

		fetch next from ccmbas_cursor 
		into @contractAdvertisingSubsidyId, @advertisingSubsidy;

  		while @@FETCH_STATUS = 0
		begin  
  
			declare @newContractCarModelBonusAdvertisingSubsidyId bigint;
  
			execute dbo.generateNextId 'dcu_contract_car_model_bonus_advertising_subsidy', @newContractCarModelBonusAdvertisingSubsidyId output;	
		
			insert into dcu_contract_car_model_bonus_advertising_subsidy (
			  contract_car_model_bonus_advertising_subsidy_id,
			  contract_car_model_bonus_id,
			  contract_advertising_subsidy_id,
			  advertising_subsidy
			)
			values (
			  @newContractCarModelBonusAdvertisingSubsidyId,
			  @newContractCarModelBonusId,
			  @contractAdvertisingSubsidyId,
			  @advertisingSubsidy
			);

			fetch next from ccmbas_cursor 
			into @contractAdvertisingSubsidyId, @advertisingSubsidy;
		end;	

		close ccmbas_cursor;
		deallocate ccmbas_cursor;	

    end;
  
    fetch next from ccmb_cursor 
    into @contractConditionCarModelId, @discount, @bonus;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;
  
END
go


CREATE PROCEDURE dbo.updateCustomerContract(@CustomerContractId bigint) AS
BEGIN
  declare @contractTypeId bigint;
  declare @contractState char(1);
  declare @contractStateChangedBy bigint;
  declare @contractStateChangedAt datetime;
  declare @responsibleUserRoleDefId bigint;
  declare @contractUsageType char(1);

  select
  	@contractTypeId = ch.contract_type_id,
	@contractState = ch.contract_state,
	@contractStateChangedBy = ch.contract_state_changed_by,
	@contractStateChangedAt = ch.contract_state_changed_at,
	@responsibleUserRoleDefId = ch.responsible_user_role_def_id,
	@contractUsageType = ch.contract_usage_type
   
  from dcu_contract co
       join dsy_dealer d on (d.dealer_id = co.dealer_id)
       join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
  where co.contract_id = @CustomerContractId;
  
  
  declare @newContractHistoryId bigint;
  execute dbo.generateNextId 'dcu_contract_history', @newContractHistoryId output;	

  insert into dcu_contract_history (
    contract_history_id,
	contract_id,
	contract_type_id,
	contract_state,
	new_contract_not_required,
	contract_state_changed_by,
	contract_state_changed_at,
	responsible_user_role_def_id,
	contract_usage_type
  )
  values (
    @newContractHistoryId,
	@CustomerContractId,
	@contractTypeId,
	@contractState,
	1,
	@contractStateChangedBy,
	@contractStateChangedAt,
	@responsibleUserRoleDefId,
	@contractUsageType
  );

  update dcu_contract
  set last_contract_history_id = @newContractHistoryId
  where contract_id = @CustomerContractId;

END
go



begin transaction

/*
select *
from v_contract_for_grid cg
where ((cg.mandant_id = 1 and 
        cg.contract_type_name in ('BK RA "G"', 'BK RA "G+1"', 'BK RA "G+2"', 'BK RA "G+3"', 'BK RA "G+4"', 'Verband "A"', 'Verband "A+1"', 'Verband "A+2"', 'Verband "A+3"', 'Verband "A+4"') and
		not cg.business_customer_number in (
		  '048002', 
		  '003197',
		  '043646',
          '102737',
          '102413',
			'102110',
			'043114',
			'003148',
			'048158',
			'036965',
			'047175',
			'102237',
			'102051',
			'043625',
			'003835',
			'111001',
			'048195',
			'102016',
			'102070',
			'046254',
			'038675',
			'102729',
			'048205',
			'016469',
			'048032',
			'102091',
			'047831',
			'031292',
			'047367',
			'004783',
			'016692',
			'047201',
			'129700',
			'48224',
			'48225')
			) or
	   (cg.mandant_id = 2 and
	    cg.contract_type_name in ('Kundengruppe "G"', 'Kundengruppe "G+1"', 'Kundengruppe "G+2"', 'Kundengruppe "G+3"', 'Kundengruppe "G+4"', 'Kundengruppe "A"', 'Kundengruppe "A+1"', 'Kundengruppe "A+2"', 'Kundengruppe "A+3"', 'Kundengruppe "A+4"') and
		not cg.business_customer_number in (
			'5100',
			'7426',
			'5091',
			'5267',
			'5270',
			'5185',
			'5269',
			'7489',
			'3067',
			'5085',
			'3178',
			'5074',
			'5095',
			'3039',
			'3059',
			'3052',
			'5231',
			'3097',
			'5037',
			'3030',
			'3049',
			'3053',
			'3017',
			'5070',
			'3072',
			'5039',
			'5024',
			'3131',
			'3115',
			'5165',
			'3172',
			'5010',
			'5284',
			'5120',
			'7434',
			'7413',
			'4016',
			'5278',
			'5220',
			'7448',
			'7750',
			'5252',
			'7368'))) and
	  cg.contract_state = 'E' and 
	  cg.valid_until = '2017-12-31 23:59:59.999';

*/

declare @customerContractId bigint;
declare @mandantId bigint;
declare @businessCustomerNumber varchar(10);

declare cc_cursor cursor for 
  select cg.contract_id, cg.mandant_id, cg.business_customer_number
  from v_contract_for_grid cg
  where ((cg.mandant_id = 1 and 
          cg.contract_type_name in ('BK RA "G"', 'BK RA "G+1"', 'BK RA "G+2"', 'BK RA "G+3"', 'BK RA "G+4"', 'Verband "A"', 'Verband "A+1"', 'Verband "A+2"', 'Verband "A+3"', 'Verband "A+4"') 
	     ) or
	   (cg.mandant_id = 2 and
	    cg.contract_type_name in ('Kundengruppe "G"', 'Kundengruppe "G+1"', 'Kundengruppe "G+2"', 'Kundengruppe "G+3"', 'Kundengruppe "G+4"', 'Kundengruppe "A"', 'Kundengruppe "A+1"', 'Kundengruppe "A+2"', 'Kundengruppe "A+3"', 'Kundengruppe "A+4"'))) and
	  cg.contract_state = 'E' and 
	  cg.valid_until = '2017-12-31 23:59:59.999';
    
open cc_cursor;

fetch next from cc_cursor 
into @customerContractId, @mandantId, @businessCustomerNumber;
    
while @@FETCH_STATUS = 0
begin
  if (@mandantId = 1) begin
    if (@businessCustomerNumber in (
		  '048002', 
		  '003197',
		  '043646',
          '102737',
          '102413',
			'102110',
			'043114',
			'003148',
			'048158',
			'036965',
			'047175',
			'102237',
			'102051',
			'043625',
			'003835',
			'111001',
			'048195',
			'102016',
			'102070',
			'046254',
			'038675',
			'102729',
			'048205',
			'016469',
			'048032',
			'102091',
			'047831',
			'031292',
			'047367',
			'004783',
			'016692',
			'047201',
			'129700',
			'48224',
			'48225')) begin
    
	  print 'PEU - customer ' + @businessCustomerNumber + ' excluded!';

	  execute dbo.updateCustomerContract @customerContractId
    end
	else begin
      execute dbo.createCustomerContract @customerContractId
	end;
  end;	

  if (@mandantId = 2) begin
    if (@businessCustomerNumber in (
			'5100',
			'7426',
			'5091',
			'5267',
			'5270',
			'5185',
			'5269',
			'7489',
			'3067',
			'5085',
			'3178',
			'5074',
			'5095',
			'3039',
			'3059',
			'3052',
			'5231',
			'3097',
			'5037',
			'3030',
			'3049',
			'3053',
			'3017',
			'5070',
			'3072',
			'5039',
			'5024',
			'3131',
			'3115',
			'5165',
			'3172',
			'5010',
			'5284',
			'5120',
			'7434',
			'7413',
			'4016',
			'5278',
			'5220',
			'7448',
			'7750',
			'5252',
			'7368')) begin
    
	  print 'CIT - customer ' + @businessCustomerNumber + ' excluded!';

	  execute dbo.updateCustomerContract @customerContractId
    end
	else begin
      execute dbo.createCustomerContract @customerContractId
	end;
  end;	
 
  fetch next from cc_cursor 
  into @customerContractId, @mandantId, @businessCustomerNumber;
end;

close cc_cursor;
deallocate cc_cursor;




rollback;
--commit;
go


DROP PROCEDURE dbo.updateCustomerContract
DROP PROCEDURE dbo.createCustomerContract
DROP FUNCTION dbo.findCustomerContractConditionCarModelBonus
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP PROCEDURE dbo.generateNextId
go
