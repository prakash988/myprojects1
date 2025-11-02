/*
  Updates the CITROEN contract types

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update lcu_contract_type
set action_code_supported = 0
where contract_type_group_id = 101 and action_code_supported = 1;

commit
go

