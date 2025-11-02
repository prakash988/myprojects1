/*
  Updates contract type.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lcu_contract_type set action_code_supported = 1
where contract_type_name = 'Sonderzusage' and contract_type_group_id = 101;

commit;