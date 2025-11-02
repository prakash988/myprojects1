/*
select cp.contract_period_id, co.contract_id, co.valid_since, cp.valid_since, co.valid_until, cp.valid_until, cm.car_model_name, ccmb.discount, ccmb.bonus, cccm2.contract_condition_car_model_id,
       (select max(cba.sales_contract_date) from dca_car_bonus_application cba where cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id), cc.contract_condition_id
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
  
     join lcu_contract_condition cpcc on (cpcc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     
     left outer join lcu_contract_condition cc on (cc.contract_type_id = cpcc.contract_type_id and cc.valid_since = '2014-01-01')
     left outer join lcu_contract_condition_car_model cccm2 on (cccm2.contract_condition_id = cc.contract_condition_id and cccm2.car_model_id = cm.car_model_id)
     left outer join lca_car_model cm2 on (cm2.car_model_id = cccm2.car_model_id)

     
where cp.valid_since >= '2013-11-01' and d.mandant_id = 1 and c.business_customer_number = '102339'
order by cp.contract_period_id, cccm.sort_order    
*/

begin transaction
go

insert into dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until
)
values (
  1000001,
  1052762,
  1097778,
  '2014-01-01 00:00:00.000',  
  '2014-04-25 23:59:59.999'
);

update dcu_contract_period
set valid_until = '2013-12-31 23:59:59.999'
where contract_period_id = 1052762;

insert into dcu_contract_car_model_bonus
select ((select min(contract_car_model_bonus_id) from dcu_contract_car_model_bonus where contract_car_model_bonus_id>1) - row_number() over(order by contract_car_model_bonus_id) ) as contract_car_model_bonus_id, 
        1000001 as contract_period_id, cccm2.contract_condition_car_model_id, ccmb.car_count, ccmb.discount, ccmb.bonus,
       ccmb.advertising_subsidy, ccmb.car_model_comment, ccmb.create_date, ccmb.create_user_id, ccmb.change_date,
       ccmb.change_user_id, ccmb.bonus_comment
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
  
     join lcu_contract_condition cpcc on (cpcc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     
     join lcu_contract_condition cc on (cc.contract_type_id = cpcc.contract_type_id and cc.valid_since = '2014-01-01')
     join lcu_contract_condition_car_model cccm2 on (cccm2.contract_condition_id = cc.contract_condition_id and cccm2.car_model_id = cm.car_model_id)
     
where cp.contract_period_id = 1052762
; 

/*
select ccmb2.contract_car_model_bonus_id, cba.*
from dca_car_bonus_application cba
     join dcu_contract_car_model_bonus ccmb on (cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract_period cp2 on (cp.contract_id = cp2.contract_id and cp2.valid_since = '2014-01-01 00:00:00.000')
     join lcu_contract_condition cc2 on (cc2.contract_condition_id = cp2.contract_condition_id and cc2.valid_since = '2014-01-01')
     join lcu_contract_condition_car_model cccm2 on (cccm2.contract_condition_id = cc2.contract_condition_id and cccm2.car_model_id = cccm.car_model_id)
     join dcu_contract_car_model_bonus ccmb2 on (ccmb2.contract_period_id = cp2.contract_period_id and ccmb2.contract_condition_car_model_id = cccm2.contract_condition_car_model_id)
       
where cp.contract_period_id = 1052762 and not (cba.sales_contract_date between cp.valid_since and cp.valid_until)
; 
*/
    
update cba
set cba.contract_car_model_bonus_id = ccmb2.contract_car_model_bonus_id
--select ccmb2.contract_car_model_bonus_id, cba.*
from dca_car_bonus_application cba
     join dcu_contract_car_model_bonus ccmb on (cba.contract_car_model_bonus_id = ccmb.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract_period cp2 on (cp.contract_id = cp2.contract_id and cp2.valid_since = '2014-01-01 00:00:00.000')
     join lcu_contract_condition cc2 on (cc2.contract_condition_id = cp2.contract_condition_id and cc2.valid_since = '2014-01-01')
     join lcu_contract_condition_car_model cccm2 on (cccm2.contract_condition_id = cc2.contract_condition_id and cccm2.car_model_id = cccm.car_model_id)
     join dcu_contract_car_model_bonus ccmb2 on (ccmb2.contract_period_id = cp2.contract_period_id and ccmb2.contract_condition_car_model_id = cccm2.contract_condition_car_model_id)
       
where cp.contract_period_id = 1052762 and not (cba.sales_contract_date between cp.valid_since and cp.valid_until)
; 


commit
--rollback
go



select cc.contract_condition_id, cccm.contract_condition_car_model_id, ct.contract_type_code, ct.contract_type_name, cm.car_model_name, cccm.sort_order, cccmb.discount_from, cccmb.discount_to, cccmb.bonus, cccmb.is_default
from lcu_contract_condition cc
     join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
     join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_id = cc.contract_condition_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
where ctg.mandant_id = 1 and cc.valid_since = '2014-01-01'    
order by ct.contract_type_code, cccm.sort_order, cccmb.discount_from


begin transaction
go

insert into dcu_contract_car_model_bonus (
  contract_car_model_bonus_id,
  contract_period_id,
  contract_condition_car_model_id,
  discount,
  bonus
)
values (
  999972,
  1000001,
  1097787,
  25.00,
  12.00
); 

commit
go
