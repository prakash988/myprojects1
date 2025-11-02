/*
  Updates the customer contract types Kundengruppe "G+1", Kundengruppe "G+2" 

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

delete from lcu_contract_type_user_role
where contract_type_id in (110, 111) and user_role_def_id = 10;


commit;
go


