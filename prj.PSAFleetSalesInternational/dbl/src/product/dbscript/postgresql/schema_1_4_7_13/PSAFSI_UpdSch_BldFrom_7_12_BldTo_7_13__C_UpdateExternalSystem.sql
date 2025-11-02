/*
  Inserts the "Financial Team" external system

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system 
set external_system_code = 'FT'
where external_system_id = 15;

commit;