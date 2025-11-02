/*
  Update the contract type "Leasinggesellschaften"

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set contract_usage_type = 'L'
where contract_type_id in (3, 114);

update dcu_contract_history
set contract_usage_type = 'L'
where contract_type_id = 114;

update dcu_contract_history
set contract_usage_type = 'L'
where contract_type_id = 3 and contract_id in (select c.contract_id from dcu_contract c 
                                                             join dcu_contract_history ch on (c.last_contract_history_id = ch.contract_history_id)
                                               where ch.contract_state in ('A', 'B') and ch.contract_type_id = 3);

commit
go



