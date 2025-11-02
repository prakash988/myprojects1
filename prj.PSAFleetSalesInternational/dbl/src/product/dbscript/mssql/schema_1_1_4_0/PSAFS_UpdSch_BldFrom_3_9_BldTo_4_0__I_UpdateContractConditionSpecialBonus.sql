/*
  Update customer contract special bonus

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_condition_special_bonus
set action_name = 'Barprämie NFZ 2016'
where action_name = 'Barprämie 2016';

commit
go


