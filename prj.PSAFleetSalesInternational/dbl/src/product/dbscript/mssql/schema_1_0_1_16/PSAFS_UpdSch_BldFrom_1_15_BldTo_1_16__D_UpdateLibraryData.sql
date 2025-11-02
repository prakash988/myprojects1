BEGIN TRANSACTION;

update lcu_contract_type
set contract_type_name = 'Fahrschulen'
where contract_type_id = 1
go

update lcu_contract_type
set contract_type_name = 'Autovermieter - regional'
where contract_type_id = 5
go


COMMIT;