
begin transaction;

update cccmb
set cccmb.action_bonus = 11.00
from lcu_contract_condition_car_model_bonus cccmb
     join lcu_contract_condition_car_model cccm on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lca_car_model cm on (cccm.car_model_id = cm.car_model_id)
where cccmb.action_bonus = 12.00 and cm.car_model_name = 'C3 Selection' and cc.valid_since = '2015-07-07 00:00:00.000' and cc.contract_type_id = 106;



update ccmb
set ccmb.action_bonus = 11.00
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lca_car_model cm on (cccm.car_model_id = cm.car_model_id)
where ccmb.action_bonus = 12.00 and cm.car_model_name = 'C3 Selection' and cc.valid_since = '2015-07-07 00:00:00.000' and cc.contract_type_id = 106;



commit;
