begin transaction;

update lcu_contract_type
set contract_usage_type = 'H'
where contract_type_id = 105;

update lcu_contract_type
set contract_usage_type = 'A'
where contract_type_id = 106;

update lcu_contract_type
set contract_usage_type = 'X'
where contract_type_id = 107;


commit;