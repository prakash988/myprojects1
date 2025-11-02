/*
  Update of the customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


delete from lcu_contract_type_workflow
where contract_type_id in (127, 128);

delete from lcu_contract_type_report
where contract_type_id in (127, 128);

delete from lcu_contract_type_user_role
where contract_type_id in (127, 128);


delete from cccmb
from lcu_contract_condition_car_model_bonus cccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = cccmb.contract_condition_car_model_id)
	 join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
where cc.contract_type_id in (127, 128);

delete from cccm
from lcu_contract_condition_car_model cccm 
	 join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
where cc.contract_type_id in (127, 128);

delete from ccsb
from lcu_contract_condition_special_bonus ccsb 
	 join lcu_contract_condition cc on (cc.contract_condition_id = ccsb.contract_condition_id)
where cc.contract_type_id in (127, 128);


delete from lcu_contract_condition
where contract_type_id in (127, 128);

delete from lcu_contract_type
where contract_type_id in (127, 128);


commit
go


