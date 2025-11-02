
declare cc_cursor cursor for 
	select cc.contract_condition_id, cc.contract_type_id, cc.valid_since, cc.valid_until, 
	       cc.is_car_count_required, cc.is_default_bonus_shown, cc.is_default_discount_recommended, 
		   cc.is_not_used_car_models_allowed, cc.recommended_maximal_car_count
	from lcu_contract_condition cc
	where cc.valid_since = '2018-01-01'



begin transaction
go

--select count(*) from lcu_contract_condition;
--select count(*) from lcu_contract_condition_car_model;
--select count(*) from lcu_contract_condition_car_model_bonus;

declare @newContractConditionId bigint;
declare @contractConditionId bigint;
declare @contractTypeId bigint;
declare @validSince datetime2(3);
declare @validUntil datetime2(3);
declare @isCarCountRequired bit;
declare @isDefaultBonusShown bit;
declare @isDefaultDiscountRecommended bit;
declare @isNotUsedCarModelsAllowed bit;
declare @recommendedMaximalCarCount Int;

declare @newValidSince datetime2(3);
set @newValidSince = '2019-01-01 00:00:00:000';

declare @newValidUntil datetime2(3);
set @newValidUntil = '2019-12-31 23:59:59:999';

open cc_cursor;

fetch next from cc_cursor 
into @contractConditionId, @contractTypeId, @validSince, @validUntil, @isCarCountRequired, @isDefaultBonusShown, @isDefaultDiscountRecommended, @isNotUsedCarModelsAllowed, @recommendedMaximalCarCount;
    
while @@FETCH_STATUS = 0
begin

  
/*  update lcu_contract_condition
  set valid_until = dateadd(ms, -1, @newValidSince)
  where contract_condition_id = @contractConditionId;
*/    
  /* Inserts new contract conditions */

  set @newContractConditionId = @contractConditionId + 20;

  insert into lcu_contract_condition (
    contract_condition_id,
    contract_type_id,
    valid_since,
    valid_until,
    is_car_count_required,
    is_default_bonus_shown,
	is_default_discount_recommended,
	is_not_used_car_models_allowed,
    recommended_maximal_car_count
  )
  values (
    @newContractConditionId,
    @contractTypeId,
    @newValidSince,
    @newValidUntil,
    @isCarCountRequired,
    @isDefaultBonusShown,
	@isDefaultDiscountRecommended,
	@isNotUsedCarModelsAllowed,
    @recommendedMaximalCarCount
  );

  
 /* Copy contract condition car models */
  declare @contractConditionCarModelId bigint;
  declare @carModelId bigint;
  declare @active bit;
  declare @actionCode varchar(30);
  declare @sortOrder int;
  
  declare cccm_cursor cursor for 
    select cccm.contract_condition_car_model_id, cccm.car_model_id, cccm.active, cccm.action_code
    from lcu_contract_condition_car_model cccm
    where cccm.contract_condition_id = @contractConditionId
    order by cccm.sort_order;
    
  open cccm_cursor;

  fetch next from cccm_cursor 
  into @contractConditionCarModelId, @carModelId, @active, @actionCode;

  set @sortOrder = 0;	

  while @@FETCH_STATUS = 0
  begin
	declare @newContractConditionCarModelId bigint;
  
    select @newContractConditionCarModelId = max(contract_condition_car_model_id) + 1 
    from lcu_contract_condition_car_model; 
    
    insert into lcu_contract_condition_car_model (
      contract_condition_car_model_id,
      contract_condition_id,
      car_model_id,
      active,
      action_code,
      sort_order
    )
    values (
      @newContractConditionCarModelId,
      @newContractConditionId,
      @carModelId,
      @active,
      @actionCode,
      @sortOrder
    );
  
    /* Copy contract condition car model bonuses */
    
    declare @discountFrom numeric(4,2);
    declare @discountTo numeric(4,2);
    declare @bonus numeric(4,2);
    declare @isDefault bit;
    
    declare cccmb_cursor cursor for 
      select cccmb.dependent_value_from, cccmb.dependent_value_to, cccmb.bonus, cccmb.is_default
      from lcu_contract_condition_car_model_bonus cccmb
      where cccmb.contract_condition_car_model_id = @contractConditionCarModelId
      order by cccmb.dependent_value_from;
    
    open cccmb_cursor;

    fetch next from cccmb_cursor 
    into @discountFrom, @discountTo, @bonus, @isDefault;
    
    while @@FETCH_STATUS = 0
    begin
      
      declare @newContractConditionCarModelBonusId bigint;
  
      select @newContractConditionCarModelBonusId = max(contract_condition_car_model_bonus_id) + 1 
      from lcu_contract_condition_car_model_bonus 
      where ((@newContractConditionId >= 1000) and (contract_condition_car_model_bonus_id >= 10000)) or
            ((@newContractConditionId < 1000) and (contract_condition_car_model_bonus_id < 10000));
  
    
      insert into lcu_contract_condition_car_model_bonus (
        contract_condition_car_model_bonus_id,
        contract_condition_car_model_id,
        dependent_value_from,
        dependent_value_to,
        bonus,
        is_default
      )
      values (
        @newContractConditionCarModelBonusId,
        @newContractConditionCarModelId,
        @discountFrom,
        @discountTo,
        @bonus + 1,
        @isDefault
      );    
    
      fetch next from cccmb_cursor 
      into @discountFrom, @discountTo, @bonus, @isDefault;
    end;
    
    close cccmb_cursor;
    deallocate cccmb_cursor;

  
    set @sortOrder = @sortOrder + 5;	

    fetch next from cccm_cursor 
    into @contractConditionCarModelId, @carModelId, @active, @actionCode;
  
  end 
  close cccm_cursor;
  deallocate cccm_cursor;
   


  fetch next from cc_cursor 
  into @contractConditionId, @contractTypeId, @validSince, @validUntil, @isCarCountRequired, @isDefaultBonusShown, @isDefaultDiscountRecommended, @isNotUsedCarModelsAllowed, @recommendedMaximalCarCount;
end;

close cc_cursor;
deallocate cc_cursor;


--select count(*) from lcu_contract_condition;
--select count(*) from lcu_contract_condition_car_model;
--select count(*) from lcu_contract_condition_car_model_bonus;

commit
go
