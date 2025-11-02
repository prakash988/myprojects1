/*
  Updates library data

  (c) 2014 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_customer_origin
set customer_origin_name = 'Innendienst'
where customer_origin_code = '33'
go


update lcu_contract_type
set contract_type_name = 'Sonderzusage', active = 1
where contract_type_group_id = 101 and contract_type_code = 'SZ'
go

update lcu_contract_type
set contract_type_name = 'Small fleet', active = 0
where contract_type_group_id = 101 and contract_type_code = 'S'
go

commit
go
