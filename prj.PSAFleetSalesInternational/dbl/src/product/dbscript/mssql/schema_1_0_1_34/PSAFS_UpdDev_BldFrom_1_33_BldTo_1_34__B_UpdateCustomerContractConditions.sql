
declare cc_cursor cursor for 
	select cc.contract_condition_id, cc.contract_type_id, cc.valid_since, cc.valid_until
	from lcu_contract_condition cc
	where cc.valid_since = '2014-08-01'



begin transaction
go

declare @newContractConditionId bigint;
declare @contractConditionId bigint;
declare @contractTypeId bigint;
declare @validSince datetime2(3);
declare @validUntil datetime2(3);

declare @newValidSince datetime2(3);
set @newValidSince = '2015-01-01 00:00:00:000';

declare @newValidUntil datetime2(3);
set @newValidUntil = '2015-12-31 23:59:59:999';

open cc_cursor;

fetch next from cc_cursor 
into @contractConditionId, @contractTypeId, @validSince, @validUntil;
    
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
    valid_until
  )
  values (
    @newContractConditionId,
    @contractTypeId,
    @newValidSince,
    @newValidUntil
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
    from lcu_contract_condition_car_model 
    where ((@newContractConditionId >= 1000) and (contract_condition_car_model_id >= 1000)) or
          ((@newContractConditionId < 1000) and (contract_condition_car_model_id < 1000));
    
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
      select cccmb.discount_from, cccmb.discount_to, cccmb.bonus, cccmb.is_default
      from lcu_contract_condition_car_model_bonus cccmb
      where cccmb.contract_condition_car_model_id = @contractConditionCarModelId
      order by cccmb.discount_from;
    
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
        discount_from,
        discount_to,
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
  into @contractConditionId, @contractTypeId, @validSince, @validUntil;
end;

close cc_cursor;
deallocate cc_cursor;


--select * from lcu_contract_condition;
--select * from lcu_contract_condition_car_model;
--select * from lcu_contract_condition_car_model_bonus;

commit
go
