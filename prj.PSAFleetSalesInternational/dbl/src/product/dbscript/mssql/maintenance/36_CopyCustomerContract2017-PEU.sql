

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

  declare @newContractId bigint;

  select 
    @customerId = customer_id,
    @dealerId = dealer_id,
	@certificateSubsidiaries = certificate_subsidiaries,
	@certificateEmployee = certificate_employee,
	@appendixA = appendix_a,
	@comment = comment,
	@internalComment = internal_comment,
	@isAdvertisingSubsidy = advertising_subsidy,
	@dealerNumberForCustomer = dealer_number_for_customer,
	@advertisingSubsidyType = advertising_subsidy_type,
	@globalAdvertisingSubsidy = global_advertising_subsidy,
	@maxEmployeeCertificates = max_employee_certificates
  from dcu_contract
  where contract_id = @CustomerContractId;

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
	'2017-01-01 00:00:00.000',
	'2017-12-31 23:59:59.999',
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

  declare @contractTypeId bigint;
  set @contractTypeId = dbo.findContractTypeId(1, 'BK mit Sonderzusage');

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
	'P',
	0,
	(select user_id from dsy_user where first_name = 'Wilko' and last_name = 'Agsten'),
	'2017-01-10 23:00:00.000',
	4,
	'G'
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
  where contract_type_id = @contractTypeId and valid_since = '2017-01-01 00:00:00.000';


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
    '2017-01-01 00:00:00.000',
	'2017-12-31 23:59:59.999'
  );


  /* Copy contract car models */
  declare @newContractConditionCarModelId bigint;
  declare @oldContractCarModelBonusId bigint;
  declare @carModelId bigint;
  declare @carModelName nvarchar(200);
  declare @carModelActive bit;
  declare @carModelActionCode varchar(30);
  declare @carModelSortOrder int;
  declare @carModelContractPeriodId bigint;
  declare @carCount int;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @carModelComment nvarchar(max);
  declare @bonusComment nvarchar(max);
  declare @defaultDiscount numeric(4,2);
  declare @defaultBonus numeric(4,2);
  declare @preselectedOldBonus numeric(4,2);
  declare @defaultOldDiscount numeric(4,2);
  declare @defaultOldBonus numeric(4,2);
  declare @conditionChanged bit;
  declare @newBonus numeric(4,2);
  
  declare ccmb_cursor cursor for 
    select newcccm.contract_condition_car_model_id, ccmb.contract_car_model_bonus_id, cm.car_model_id, cm.car_model_name, cccm.active, cccm.action_code, cccm.sort_order, cccm.contract_period_id, ccmb.car_count, ccmb.discount, ccmb.bonus, ccmb.advertising_subsidy,
     ccmb.car_model_comment, ccmb.bonus_comment, newcccmbd.dependent_value_from, newcccmbd.bonus,
           case 
           when (cccmb.dependent_value_from = newcccmb.dependent_value_from) and (cccmb.bonus = newcccmb.bonus) 
           then 0 
           else 1 
           end as condition_changed, oldcmb.bonus, oldcccmbd.dependent_value_from, oldcccmbd.bonus, newcccmb.bonus
    from dcu_contract_car_model_bonus ccmb
	     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
		 join dcu_contract co on (co.contract_id = cp.contract_id)
    
         join lcu_contract_condition_car_model cccm 
         on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
         
         join lca_car_model cm 
         on (cm.car_model_id = cccm.car_model_id)
         
         left outer join lcu_contract_condition_car_model_bonus cccmb 
         on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id 
         and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to) 
         
         left outer join lcu_contract_condition_car_model_bonus oldcmb
         on(cccm.contract_condition_car_model_id = oldcmb.contract_condition_car_model_id 
         and ccmb.discount between oldcmb.dependent_value_from and oldcmb.dependent_value_to)
         
         left outer join lcu_contract_condition_car_model newcccm 
         on (newcccm.car_model_id = cccm.car_model_id and newcccm.contract_condition_id = @newContractConditionId)
         
         left outer join lcu_contract_condition_car_model_bonus newcccmbd 
         on (newcccmbd.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and newcccmbd.is_default = 1) 
         
         left outer join lcu_contract_condition_car_model_bonus oldcccmbd 
         on (oldcccmbd.contract_condition_car_model_id = cccm.contract_condition_car_model_id and oldcccmbd.is_default = 1)
         
         left outer join lcu_contract_condition_car_model_bonus newcccmb 
         on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id 
		 and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to) 
		          
    where co.contract_id = @CustomerContractId and co.valid_until = cp.valid_until;
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @newContractConditionCarModelId, @oldContractCarModelBonusId, @carModelId, @carModelName, @carModelActive, @carModelActionCode, @carModelSortOrder, @carModelContractPeriodId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged, @preselectedOldBonus, @defaultOldDiscount, @defaultOldBonus, @newBonus;

  while @@FETCH_STATUS = 0
  begin

     if (@newContractConditionCarModelId is null) and (@carModelContractPeriodId is not null) begin
  
		execute dbo.generateNextId 'lcu_contract_condition_car_model', @newContractConditionCarModelId output;	
	    
		insert into lcu_contract_condition_car_model (
		  contract_condition_car_model_id,
		  contract_condition_id,
		  contract_period_id,
		  car_model_id,
		  active,
		  action_code,
		  sort_order
		)
		values (
		  @newContractConditionCarModelId,
		  @newContractConditionId,
		  @newContractPeriodId,
		  @carModelId,
		  @carModelActive,
		  @carModelActionCode,
		  @carModelSortOrder + 1000
		);     
     end;

  
     if (@newContractConditionCarModelId is not null) begin
  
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
		  @newContractConditionCarModelId,
		  @carCount,
		  @discount,
		  @bonus,
		  @advertisingSubsidy,
		  @carModelComment,
		  @bonusComment
		);

		declare @contractAdvertisingSubsidyId bigint;
  
		declare ccmbas_cursor cursor for 
			select newcas.contract_advertising_subsidy_id, ccmbas.advertising_subsidy
			from dcu_contract_car_model_bonus_advertising_subsidy ccmbas
			     join dcu_contract_advertising_subsidy cas on (cas.contract_advertising_subsidy_id = ccmbas.contract_advertising_subsidy_id)
				 join dcu_contract_advertising_subsidy newcas on (newcas.contract_id = @newContractId and newcas.application_from = cas.application_from)
			where ccmbas.contract_car_model_bonus_id = @oldContractCarModelBonusId;

		open ccmbas_cursor;

		fetch next from ccmbas_cursor 
		into @contractAdvertisingSubsidyId, @advertisingSubsidy;

  	    while @@FETCH_STATUS = 0
		begin  
		    print 'CAS';
  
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
    into @newContractConditionCarModelId, @oldContractCarModelBonusId, @carModelId, @carModelName, @carModelActive, @carModelActionCode, @carModelSortOrder, @carModelContractPeriodId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged, @preselectedOldBonus, @defaultOldDiscount, @defaultOldBonus, @newBonus;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;

END
go



begin transaction

select *
from v_contract_for_grid cg
where cg.mandant_id = 1 and cg.contract_type_name = 'BK mit Rahmenabkommen So.Zu.' and 
      cg.contract_state = 'E' and cg.responsible_sales_area_kam_user_name = 'Wilko Agsten';


declare @customerContractId bigint;

declare cc_cursor cursor for 
  select cg.contract_id
  from v_contract_for_grid cg
  where cg.mandant_id = 1 and cg.contract_type_name = 'BK mit Rahmenabkommen So.Zu.' and 
        cg.contract_state = 'E' and cg.responsible_sales_area_kam_user_name = 'Wilko Agsten' and cg.valid_until = '2016-12-31 23:59:59.999';
    
open cc_cursor;

fetch next from cc_cursor 
into @customerContractId;
    
while @@FETCH_STATUS = 0
begin
  execute dbo.createCustomerContract @customerContractId
 
  fetch next from cc_cursor 
  into @customerContractId;
end;

close cc_cursor;
deallocate cc_cursor;


rollback;
--commit;
go


DROP PROCEDURE dbo.createCustomerContract
DROP FUNCTION dbo.findCustomerContractConditionCarModelBonus
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP PROCEDURE dbo.generateNextId
go
