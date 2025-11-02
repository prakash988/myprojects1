/*
  Updates contract types

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction; 
 
update lcu_contract_type
set active = 1, contract_usage_type = 'H'
where contract_type_code = 'BEHIN';
  
commit;