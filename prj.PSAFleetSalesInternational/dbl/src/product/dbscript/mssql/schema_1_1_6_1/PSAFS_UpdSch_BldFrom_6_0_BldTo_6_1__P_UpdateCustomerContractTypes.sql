/*
  Updates the customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set action_bonus_supported = 1
where contract_type_group_id = 101 and
      contract_type_name in ('Kundengruppe "G"', 'Kundengruppe "G+1"', 'Kundengruppe "G+2"', 'Kundengruppe "G+3"', 'Kundengruppe "G+4"'); 

commit
go


