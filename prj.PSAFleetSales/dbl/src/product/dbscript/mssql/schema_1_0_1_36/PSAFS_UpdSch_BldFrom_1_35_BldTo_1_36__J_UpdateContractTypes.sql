/*
  Updates contract types.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction; 
 
update lcu_contract_type
set contract_type_name = 'Lieferabkommen lokal'
where contract_type_code = 'BKML';

commit;