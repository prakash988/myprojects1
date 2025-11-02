select 'contract overlapping' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date
from dcu_contract co
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where ch.contract_state not in ('C', 'F') and 
      exists (select 1 
              from dcu_contract co2
                   join dcu_contract_history ch2 on (ch2.contract_history_id = co2.last_contract_history_id) 
              where (co2.customer_id = co.customer_id) and (co2.contract_id <> co.contract_id) and 
                    ((co.valid_since between co2.valid_since and co2.valid_until) or (co.valid_until between co2.valid_since and co2.valid_until)) and
					ch2.contract_state not in ('C', 'F')              
              );
              

select 'missing starting contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date
from dcu_contract co
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (1 <> (select count(cp.contract_period_id) 
              from dcu_contract_period cp
              where (cp.contract_id = co.contract_id) and (cp.valid_since = co.valid_since)
              ));

              
select 'missing ending contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date
from dcu_contract co
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (1 <> (select count(cp.contract_period_id) 
              from dcu_contract_period cp
              where (cp.contract_id = co.contract_id) and (cp.valid_until = co.valid_until)
              ));

select 'gaps in contract periods' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date
from dcu_contract co
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (select count(*) from dcu_contract_period cp where (cp.contract_id = co.contract_id)) <>
      1 + (select count(*) 
       from dcu_contract_period cp 
       join dcu_contract_period pcp on (pcp.contract_id = cp.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
       where (cp.contract_id = co.contract_id));

select 'invalid contract condition in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2014-01-01'

select 'missing contract condition in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
	 join dsy_system_configuration sc on (sc.mandant_id = d.mandant_id)
where (cp.valid_since >= sc.customer_contract_period_split_required_since) and exists (
  select 1
  from lcu_contract_condition cc2
  where cc2.contract_type_id = ch.contract_type_id and
        cc2.valid_until >= cp.valid_since and
        cc2.valid_since <= cp.valid_until and
        cc2.contract_condition_id <> cp.contract_condition_id);

select 'invalid car models in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_car_model_bonus ccmb 
                            join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)  
              where ccmb.contract_period_id = cp.contract_period_id and cccm.contract_condition_id <> cc.contract_condition_id)

select 'invalid other car models in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_car_model_bonus ccmb 
                            join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)  
              where ccmb.contract_period_id = cp.contract_period_id and cccm.contract_period_id is not null and cccm.contract_period_id <> cp.contract_period_id)

select 'invalid customer contract special bonus in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_special_bonus csb 
                            join lcu_contract_condition_special_bonus ccsb on (ccsb.contract_condition_special_bonus_id = csb.contract_condition_special_bonus_id)  
              where csb.contract_period_id = cp.contract_period_id and ccsb.contract_condition_id <> cc.contract_condition_id);

select 'invalid special car models' as error, cccm.contract_condition_car_model_id, cccm.contract_period_id, ccmb.contract_period_id
from lcu_contract_condition_car_model cccm
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
where cccm.contract_period_id is not null and (cccm.contract_period_id <> ccmb.contract_period_id);


select 'invalid car bonus applications' as error, cba.car_bonus_application_id, c.business_customer_number, cba.sales_contract_date, cp.valid_since, cp.valid_until, cm.car_model_name, cba.discount, cba.bonus, ccmb.discount, ccmb.bonus, ct.contract_type_name,
  (select ccmb2.contract_car_model_bonus_id
   from dcu_contract_car_model_bonus ccmb2
        join lcu_contract_condition_car_model cccm2 on (cccm2.contract_condition_car_model_id = ccmb2.contract_condition_car_model_id)
        join dcu_contract_period cp2 on (cp2.contract_period_id = ccmb2.contract_period_id)
        join dcu_contract co2 on (co2.contract_id = cp2.contract_id)
        join dcu_contract_history ch2 on (ch2.contract_history_id = co2.last_contract_history_id)
   where (cba.sales_contract_date between cp2.valid_since and cp2.valid_until) and (cccm2.car_model_id = cm.car_model_id) and (co2.customer_id = c.customer_id) and (ch2.contract_state in ('A', 'E'))) as new_contract_car_model_bonus_id
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
where not exists (select 1 from dcu_contract_car_model_bonus ccmb
                                join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)   
                  where cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id and ccmb.bonus is not null and cba.sales_contract_date between cp.valid_since and cp.valid_until);

              