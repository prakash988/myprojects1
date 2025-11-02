
declare cba_cursor cursor for 
	select cba.car_bonus_application_id, cba.contract_car_model_bonus_id as old_contract_car_model_bonus_id, newccmb.contract_car_model_bonus_id as new_contract_car_model_bonus_id
	from dca_car_bonus_application cba
		 join dcu_customer c on (c.customer_id = cba.customer_id)
		 join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
         join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
		 join dcu_contract co on (co.contract_id = cp.contract_id)
		 join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
		 join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
		 left outer join lcu_contract_condition newcc on (newcc.contract_type_id = ch.contract_type_id and (cba.sales_contract_date between newcc.valid_since and newcc.valid_until))
		 left outer join dcu_contract_period newcp on (newcp.contract_condition_id = newcc.contract_condition_id and newcp.contract_id = cp.contract_id and (cba.sales_contract_date between newcp.valid_since and newcp.valid_until))   
         left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = newcp.contract_condition_id and newcccm.car_model_id = cccm.car_model_id)
         left outer join dcu_contract_car_model_bonus newccmb on (newccmb.contract_period_id = newcp.contract_period_id and newccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id)
   		 
		 
	where not exists (select 1 from dcu_contract_car_model_bonus ccmb
									join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
					  where cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id and ccmb.bonus is not null and cba.sales_contract_date between cp.valid_since and cp.valid_until);


begin transaction
go

declare @carBonusApplicationId bigint;
declare @oldContractCarModelBonusId bigint;
declare @newContractCarModelBonusId bigint;


open cba_cursor;

fetch next from cba_cursor 
into @carBonusApplicationId, @oldContractCarModelBonusId, @newContractCarModelBonusId;
    
while @@FETCH_STATUS = 0
begin
  if (@newContractCarModelBonusId is not null) begin

	update dca_car_bonus_application
	set contract_car_model_bonus_id = @newContractCarModelBonusId
	where car_bonus_application_id = @carBonusApplicationId;

  end else
    print 'Skipped car bonus application: ' + cast(@carBonusApplicationId as nvarchar(100));	
 
  fetch next from cba_cursor 
  into @carBonusApplicationId, @oldContractCarModelBonusId, @newContractCarModelBonusId;
end;

close cba_cursor;
deallocate cba_cursor;


select 'invalid car bonus applications' as error, c.business_customer_number, cba.sales_contract_date, cp.valid_since, cp.valid_until
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
where not exists (select 1 from dcu_contract_car_model_bonus ccmb
                                join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
                  where cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id and ccmb.bonus is not null and cba.sales_contract_date between cp.valid_since and cp.valid_until);


rollback
go


