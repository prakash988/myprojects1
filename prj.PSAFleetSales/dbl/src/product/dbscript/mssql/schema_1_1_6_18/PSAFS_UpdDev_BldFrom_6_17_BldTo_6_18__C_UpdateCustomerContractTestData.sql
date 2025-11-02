
begin transaction
go

update dcu_contract
set valid_until = '2019-12-31 23:59:59.999'
where contract_id = 4;

update dcu_contract_period
set valid_until = '2019-12-31 23:59:59.999'
where contract_period_id = 401;

commit
go