/*
  Updates the customer contract type 

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set contract_type_name = 'Verband TYP1'
where contract_type_id = 6;

commit
go


