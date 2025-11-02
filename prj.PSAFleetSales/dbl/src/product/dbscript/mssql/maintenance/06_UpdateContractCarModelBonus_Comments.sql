/*select ccmb.*, pccmb.*
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_contract_period pcp on (pcp.contract_id = co.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
     left outer join lcu_contract_condition_car_model pcccm on (pcccm.contract_condition_id = pcp.contract_condition_id and pcccm.car_model_id = cccm.car_model_id)
     left outer join dcu_contract_car_model_bonus pccmb on (pccmb.contract_period_id = pcp.contract_period_id and pccmb.contract_condition_car_model_id = pcccm.contract_condition_car_model_id)
where d.mandant_id = 1 and cp.valid_since = '2014-05-01' and ccmb.discount = pccmb.discount and ccmb.bonus = pccmb.bonus and ccmb.create_date >= '2014-07-03' 
*/

begin transaction
go

update ccmb
set ccmb.car_model_comment = pccmb.car_model_comment
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_contract_period pcp on (pcp.contract_id = co.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
     left outer join lcu_contract_condition_car_model pcccm on (pcccm.contract_condition_id = pcp.contract_condition_id and pcccm.car_model_id = cccm.car_model_id)
     left outer join dcu_contract_car_model_bonus pccmb on (pccmb.contract_period_id = pcp.contract_period_id and pccmb.contract_condition_car_model_id = pcccm.contract_condition_car_model_id)
where d.mandant_id = 1 and cp.valid_since = '2014-05-01' and ccmb.discount = pccmb.discount and ccmb.bonus = pccmb.bonus and ccmb.create_date >= '2014-07-03' and ccmb.car_model_comment is null and pccmb.car_model_comment is not null;


update ccmb
set ccmb.bonus_comment = pccmb.bonus_comment
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_contract_period pcp on (pcp.contract_id = co.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
     left outer join lcu_contract_condition_car_model pcccm on (pcccm.contract_condition_id = pcp.contract_condition_id and pcccm.car_model_id = cccm.car_model_id)
     left outer join dcu_contract_car_model_bonus pccmb on (pccmb.contract_period_id = pcp.contract_period_id and pccmb.contract_condition_car_model_id = pcccm.contract_condition_car_model_id)
where d.mandant_id = 1 and cp.valid_since = '2014-05-01' and ccmb.discount = pccmb.discount and ccmb.bonus = pccmb.bonus and ccmb.create_date >= '2014-07-03' and ccmb.bonus_comment is null and pccmb.bonus_comment is not null;



update ccmb
set ccmb.car_model_comment = pccmb.car_model_comment
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_contract_period pcp on (pcp.contract_id = co.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
     left outer join lcu_contract_condition_car_model pcccm on (pcccm.contract_condition_id = pcp.contract_condition_id and pcccm.car_model_id = cccm.car_model_id)
     left outer join dcu_contract_car_model_bonus pccmb on (pccmb.contract_period_id = pcp.contract_period_id and pccmb.contract_condition_car_model_id = pcccm.contract_condition_car_model_id)
where d.mandant_id = 1 and cp.valid_since = '2014-07-01' and ccmb.discount = pccmb.discount and ccmb.bonus = pccmb.bonus and ccmb.create_date >= '2014-07-03' and ccmb.car_model_comment is null and pccmb.car_model_comment is not null;


update ccmb
set ccmb.bonus_comment = pccmb.bonus_comment
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_contract_period pcp on (pcp.contract_id = co.contract_id and (dateadd(ms, 1, pcp.valid_until) = cp.valid_since))
     left outer join lcu_contract_condition_car_model pcccm on (pcccm.contract_condition_id = pcp.contract_condition_id and pcccm.car_model_id = cccm.car_model_id)
     left outer join dcu_contract_car_model_bonus pccmb on (pccmb.contract_period_id = pcp.contract_period_id and pccmb.contract_condition_car_model_id = pcccm.contract_condition_car_model_id)
where d.mandant_id = 1 and cp.valid_since = '2014-07-01' and ccmb.discount = pccmb.discount and ccmb.bonus = pccmb.bonus and ccmb.create_date >= '2014-07-03' and ccmb.bonus_comment is null and pccmb.bonus_comment is not null;



commit
go







