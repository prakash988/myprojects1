/*
  Updates new customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set active = 0
where contract_type_id in (121, 122, 123);


delete from ctur
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ctur.user_role_def_id = 5 and ct.contract_type_group_id = 101 and not ct.contract_type_name in ('Sonderzusage "K"', 'Small fleet');


commit
go


