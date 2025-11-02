
declare cp_cursor cursor for 
	select cp.contract_period_id, cc.contract_condition_id as old_contract_condition_id, newcc.contract_condition_id as new_contract_condition_id
	from dcu_contract_period cp
		 join dcu_contract co on (co.contract_id = cp.contract_id)
		 join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
		 join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
		 left outer join lcu_contract_condition newcc on (newcc.contract_type_id = ch.contract_type_id and (cp.valid_since between newcc.valid_since and newcc.valid_until))
		 join dcu_customer c on (c.customer_id = co.customer_id) 
	where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2016-01-01'


begin transaction
go

declare @contractPeriodId bigint;
declare @oldContractConditionId bigint;
declare @newContractConditionId bigint;


open cp_cursor;

fetch next from cp_cursor 
into @contractPeriodId, @oldContractConditionId, @newContractConditionId;
    
while @@FETCH_STATUS = 0
begin
  if (@newContractConditionId is not null) begin

	select 'update' as status, ccmb.contract_period_id, cccm.car_model_id, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus, cccmb.bonus as old_default_bonus, case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end as new_bonus
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	update ccmb
	set 
	  ccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id,
	  ccmb.bonus = case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;
/*
	update ccmb
	set 
	  ccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id,
	  ccmb.bonus = case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and newcccm.car_model_id = (
		   case
		     when cm.car_model_name = 'Boxer NFZ L1' then (select car_model_id from lca_car_model where car_model_name = 'Boxer NFZ L1 (inkl. Avantage)')
		     when cm.car_model_name = 'Boxer NFZ L2' then (select car_model_id from lca_car_model where car_model_name = 'Boxer NFZ L2 (inkl. Avantage)')
		     when cm.car_model_name = 'Boxer NFZ L3' then (select car_model_id from lca_car_model where car_model_name = 'Boxer NFZ L3 (inkl. Avantage)')
		     when cm.car_model_name = 'Boxer NFZ L4' then (select car_model_id from lca_car_model where car_model_name = 'Boxer NFZ L4 (inkl. Avantage)')
		     else null
		   end
		 ))
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	update cba
	set cba.contract_car_model_bonus_id = newccmb.contract_car_model_bonus_id
	from dca_car_bonus_application cba
	     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id) 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and newcccm.car_model_id = ( 
		   case
		     when cm.car_model_name = 'Boxer Avantage' then (select car_model_id from lca_car_model where car_model_name = 'Boxer NFZ L1 (inkl. Avantage)')
		     else null
		   end
		 ))
	     left outer join dcu_contract_car_model_bonus newccmb on (newccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and newccmb.contract_period_id = ccmb.contract_period_id)
		 
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;
*/

	select 'deleted' as status, ccmb.contract_period_id, ct.contract_type_name, cm.car_model_name, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus, cba.car_bonus_application_id, cba. dealer_id
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lcu_contract_condition cc on (cccm.contract_condition_id = cc.contract_condition_id)
		 join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
		 
		 left outer join dca_car_bonus_application cba on (cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id )
		 
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;
	
	delete from ccmbas
	from dcu_contract_car_model_bonus_advertising_subsidy ccmbas
	     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = ccmbas.contract_car_model_bonus_id)
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;
	
	
	delete from ccmb
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;

	update dcu_contract_period
	set contract_condition_id = @newContractConditionId
	where contract_period_id = @contractPeriodId;

  end else
    print 'Skipped contract period: ' + cast(@contractPeriodId as nvarchar(100));	
 
  fetch next from cp_cursor 
  into @contractPeriodId, @oldContractConditionId, @newContractConditionId;
end;

close cp_cursor;
deallocate cp_cursor;


select 'invalid contract condition in contract period' as error, c.business_customer_number, co.contract_id, cp.contract_period_id, cp.contract_condition_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2016-01-01'


select 'invalid car models in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_car_model_bonus ccmb 
                            join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)  
              where ccmb.contract_period_id = cp.contract_period_id and cccm.contract_condition_id <> cc.contract_condition_id)


commit
go


