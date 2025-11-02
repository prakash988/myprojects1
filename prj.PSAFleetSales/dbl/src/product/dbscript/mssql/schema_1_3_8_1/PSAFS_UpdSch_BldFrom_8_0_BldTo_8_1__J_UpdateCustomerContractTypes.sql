/*
  Updates the DS customer contract type 

  (c) 2021 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lcu_contract_type
set action_code_supported = 1
where contract_type_group_id = 201 and contract_type_name in (
  'Kommunen "X"',
  'Kundengruppe "A"',
  'Kundengruppe "A+1"',
  'Kundengruppe "A+2"',
  'Kundengruppe "A+3"',
  'Kundengruppe "A+4"',
  'Kundengruppe "K"',
  'Lieferabkommen "G"',
  'Rahmenabkommen "C"');

commit
go


