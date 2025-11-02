/*
  Updates the system data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_financing_type
set financing_type_name = 'Financing'
where financing_type_id = 2;

update lsy_financing_type
set financing_type_name = 'Cash'
where financing_type_id = 3;

commit;

