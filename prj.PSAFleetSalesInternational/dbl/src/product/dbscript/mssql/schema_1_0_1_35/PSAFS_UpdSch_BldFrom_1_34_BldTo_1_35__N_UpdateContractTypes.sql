/*
  Updates contract types.

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- modification of Sonderprämie ASS 
update lcu_contract_type
set contract_usage_type = 'G'
where contract_type_group_id = 1 and contract_type_name = 'Sonderprämie ASS';


update dcu_contract_history
set contract_usage_type = 'G'
where (contract_type_id = (select contract_type_id from lcu_contract_type
						  where contract_type_group_id = 1 and contract_type_name = 'Sonderprämie ASS')) and 
       (contract_history_id = (select last_contract_history_id from dcu_contract where dcu_contract_history.contract_id = dcu_contract.contract_id));



commit;