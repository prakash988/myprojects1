/*
  Updates contract types.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction; 
 
update lcu_contract_type
set action_bonus_supported = 1
where contract_type_group_id = 101 and contract_type_name = 'Kundengruppe "H"';

commit;