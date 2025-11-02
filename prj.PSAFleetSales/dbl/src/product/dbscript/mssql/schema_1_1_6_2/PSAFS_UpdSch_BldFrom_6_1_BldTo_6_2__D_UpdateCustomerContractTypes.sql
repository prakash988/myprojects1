/*
  Inserts new customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set action_bonus_supported = 1
where contract_type_id in (125, 126, 127, 128);

commit
go


