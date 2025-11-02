/*
  Inserts the "Financial Team" external system

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  15, 
  'FP',
  'Financial Team'	
);

commit;