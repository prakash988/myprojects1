/*
  Update customer contract types

  (c) 2018 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lcu_contract_type
set is_same_contract_conditions_for_contract_supported = 1
where contract_type_id in (45, 46, 47, 138, 139, 140, 238, 239, 240);

commit
go


