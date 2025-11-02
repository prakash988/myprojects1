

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
  declare @businessCustomerNumber varchar(10);
  declare @contractValidUntil datetime2;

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
	@contractTypeName = ct.contract_type_name,
	@businessCustomerNumber = c.business_customer_number,
	@contractValidUntil = co.valid_until
  from dcu_contract co
       join dcu_customer c on (c.customer_id = co.customer_id)
       join dsy_dealer d on (d.dealer_id = co.dealer_id)
       join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
	   join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
  where co.contract_id = @CustomerContractId;


  update dcu_contract
  set valid_until = '2019-03-31 23:59:59.999'
  where contract_id = @CustomerContractId;

  update dcu_contract_period
  set valid_until = '2019-03-31 23:59:59.999'
  where contract_id = @CustomerContractId and valid_until = @contractValidUntil;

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
  select 
    @newContractHistoryId,
	ch.contract_id,
	ch.contract_type_id,
	'E',
	0,
	(select user_id from dsy_user where login_name = 'kdsadmin'),
	'2019-04-01 23:15:00.000',
	null,
	ch.contract_usage_type

  from dcu_contract_history ch
       join dcu_contract co on (co.last_contract_history_id = ch.contract_history_id)
  where co.contract_id = @CustomerContractId;


  update dcu_contract
  set last_contract_history_id = @newContractHistoryId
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
	'2019-04-01 00:00:00.000',
	@contractValidUntil,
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

  set @contractTypeName = 'Sonderzusage "C" (Groﬂflotte)' 

  declare @contractTypeId bigint;
  set @contractTypeId = dbo.findContractTypeId(@mandantId, @contractTypeName);

  declare @contractUsageType varchar(1);
  select
    @contractUsageType = contract_usage_type
  from lcu_contract_type
  where contract_type_id = @contractTypeId;

  --declare @newContractHistoryId bigint;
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
	'A',
	0,
	(select user_id from dsy_user where login_name = 'kdsadmin'),
	'2019-04-01 11:30:00.000',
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
  where contract_type_id = @contractTypeId and valid_since = '2019-04-01 00:00:00.000';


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
    '2019-04-01 00:00:00.000',
	@contractValidUntil
  );

  /* Copy contract car models */
  declare @contractConditionCarModelId bigint;
  declare @carCount int;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @carModelComment varchar(max);
  declare @bonusComment varchar(max);
  
  declare ccmb_cursor cursor for 
    select
	  (select cccm2.contract_condition_car_model_id
	   from lcu_contract_condition_car_model cccm2
	        join lca_car_model cm2 on (cm2.car_model_id = cccm2.car_model_id)
	   where cccm2.contract_condition_id = @newContractConditionId and
	         cm2.lcdv_code = cm.lcdv_code
	   ) as contract_condition_car_model_id,
	  ccmb.car_count,
	  ccmb.discount,
	  ccmb.bonus,
	  ccmb.advertising_subsidy,
	  ccmb.car_model_comment,
	  ccmb.bonus_comment
	from dcu_contract_car_model_bonus ccmb
	     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
	where cp.contract_id = @CustomerContractId and cp.valid_until = '2019-03-31 23:59:59.999';	  
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @contractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment;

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
		  @carCount,
		  @discount,
		  @bonus,
		  @globalAdvertisingSubsidy,
		  @carModelComment,
		  @bonusComment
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

    end else
	begin
	  print 'Not found! ' + cast(@CustomerContractId as varchar);
	end;
  
    fetch next from ccmb_cursor 
    into @contractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;
  
END
go


CREATE PROCEDURE dbo.updateCustomerContract(@CustomerContractId bigint) AS
BEGIN
  declare @globalAdvertisingSubsidy numeric(10,2);
  declare @advertisingSubsidy numeric(10,2);

  declare @contractPeriodId bigint;
  declare @contractConditionId bigint;
  declare @oldContractId bigint;

  select 
    @contractPeriodId = cp.contract_period_id,
	@contractConditionId = cp.contract_condition_id,
	@globalAdvertisingSubsidy = co.global_advertising_subsidy,
	@oldContractId = oldco.contract_id 
  from dcu_contract co
       join dcu_contract_period cp on (cp.contract_id = co.contract_id and co.valid_until = cp.valid_until)
	   join v_contract_for_grid oldco on (oldco.customer_id = co.customer_id and oldco.contract_state = 'E' and oldco.contract_type_name = 'Sonderzusage "G" (Groﬂflotte)' and oldco.valid_until = '2019-03-31 23:59:59.999')
  where co.contract_id = @CustomerContractId;

  delete from  ccmas
  from dcu_contract_car_model_bonus_advertising_subsidy ccmas 
       join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = ccmas.contract_car_model_bonus_id)
  where contract_period_id = @contractPeriodId;


  delete from dcu_contract_car_model_bonus
  where contract_period_id = @contractPeriodId;


  /* Copy contract car models */
  declare @contractConditionCarModelId bigint;
  declare @carCount int;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @carModelComment varchar(max);
  declare @bonusComment varchar(max);
  declare @carModelCode varchar(100);
  
  declare ccmb_cursor cursor for 
    select
	  (select cccm2.contract_condition_car_model_id
	   from lcu_contract_condition_car_model cccm2
	        join lca_car_model cm2 on (cm2.car_model_id = cccm2.car_model_id)
	   where cccm2.contract_condition_id = @contractConditionId and
	         cm2.lcdv_code = cm.lcdv_code
	   ) as contract_condition_car_model_id,
	  ccmb.car_count,
	  ccmb.discount,
	  ccmb.bonus,
	  ccmb.advertising_subsidy,
	  ccmb.car_model_comment,
	  ccmb.bonus_comment,
	  cm.car_model_code
	from dcu_contract_car_model_bonus ccmb
	     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
	where cp.contract_id = @oldContractId and cp.valid_until = '2019-03-31 23:59:59.999';	  
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @contractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @carModelCode;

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
		  @contractPeriodId,
		  @contractConditionCarModelId,
		  @carCount,
		  @discount,
		  @bonus,
		  @globalAdvertisingSubsidy,
		  @carModelComment,
		  @bonusComment
		);


			
		declare @contractAdvertisingSubsidyId bigint;
  
		declare ccmbas_cursor cursor for 
			select cas.contract_advertising_subsidy_id, cas.advertising_subsidy
			from dcu_contract_advertising_subsidy cas
			where cas.contract_id = @CustomerContractId;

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

    end else
	begin
	  print 'Not found! ' + cast(@CustomerContractId as varchar) + ' ' + cast(@contractPeriodId as varchar) + ' ' + cast(@contractConditionId as varchar)  +  ' car model: ' + @carModelCode;
	end;
  
    fetch next from ccmb_cursor 
    into @contractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @carModelCode;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;
END
go



begin transaction

declare @customerContractId bigint;
declare @mandantId bigint;
declare @businessCustomerNumber varchar(10);

declare cc_cursor cursor for 
  select cg.contract_id, cg.mandant_id, cg.business_customer_number
  from v_contract_for_grid cg
  where cg.contract_type_name in ('Sonderzusage "G" (Groﬂflotte)') and
        cg.mandant_id = 3 and
	    cg.contract_state = 'A';
		 --and   cg.valid_since = '2019-04-01 00:00:00.000';
    
open cc_cursor;

fetch next from cc_cursor 
into @customerContractId, @mandantId, @businessCustomerNumber;
    
while @@FETCH_STATUS = 0
begin
  execute dbo.createCustomerContract @customerContractId
 
  fetch next from cc_cursor 
  into @customerContractId, @mandantId, @businessCustomerNumber;
end;

close cc_cursor;
deallocate cc_cursor;


--rollback
commit;
go


DROP PROCEDURE dbo.updateCustomerContract
DROP PROCEDURE dbo.createCustomerContract
DROP FUNCTION dbo.findCustomerContractConditionCarModelBonus
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP PROCEDURE dbo.generateNextId
go
