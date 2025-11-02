/* 
  Updates the customer contract types  

  (c) 2017 Baader Computer, Roman Kunovsky

*/ 

BEGIN TRANSACTION 
go 

update lcu_contract_type
set for_non_mandant_customer = 1
where contract_type_id in (31, 32, 33, 34, 35, 36, 37);

commit
go 