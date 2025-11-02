/*
  Updates the contract condition special bonus data

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_condition_special_bonus
set special_bonus_application_comment = 'Prämienbeantragung über Fleet Sales'
where special_bonus_application_comment = 'Beantragung Prämie über Fleet Sales'
go    

update lcu_contract_condition_special_bonus
set special_bonus_application_comment = 'Prämienbeantragung über S@lesCockpit'
where special_bonus_application_comment = 'Beantragung Prämie über S@lesCockpit'
go    

commit
go


