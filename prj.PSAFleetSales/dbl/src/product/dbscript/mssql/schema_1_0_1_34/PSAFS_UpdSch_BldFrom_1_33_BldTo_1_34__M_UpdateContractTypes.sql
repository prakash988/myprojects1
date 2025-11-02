/*
  Updates contract types.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction;

-- modification of Behörde
update lcu_contract_type
set contract_usage_type = 'X'
where contract_type_group_id = 1 and contract_type_name = 'Behörde';


update dcu_contract_history
set contract_usage_type = 'X'
where (contract_type_id = (select contract_type_id from lcu_contract_type
						  where contract_type_group_id = 1 and contract_type_name = 'Behörde')) and 
       (contract_history_id = (select last_contract_history_id from dcu_contract where dcu_contract_history.contract_id = dcu_contract.contract_id));


-- modification of Taxiunternehmen
update lcu_contract_type
set contract_usage_type = 'T'
where contract_type_group_id = 1 and contract_type_name = 'Taxiunternehmen';


update dcu_contract_history
set contract_usage_type = 'T'
where (contract_type_id = (select contract_type_id from lcu_contract_type
						  where contract_type_group_id = 1 and contract_type_name = 'Taxiunternehmen')) and 
       (contract_history_id = (select last_contract_history_id from dcu_contract where dcu_contract_history.contract_id = dcu_contract.contract_id));


-- modification of Fahrschulen
update lcu_contract_type
set contract_usage_type = 'F'
where contract_type_group_id = 1 and contract_type_name = 'Fahrschulen';


update dcu_contract_history
set contract_usage_type = 'F'
where (contract_type_id = (select contract_type_id from lcu_contract_type
						  where contract_type_group_id = 1 and contract_type_name = 'Fahrschulen')) and 
       (contract_history_id = (select last_contract_history_id from dcu_contract where dcu_contract_history.contract_id = dcu_contract.contract_id));


commit;