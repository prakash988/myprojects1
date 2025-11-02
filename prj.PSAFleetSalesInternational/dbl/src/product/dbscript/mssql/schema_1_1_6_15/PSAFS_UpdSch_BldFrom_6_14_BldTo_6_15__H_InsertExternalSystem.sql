/*
  Inserts external system

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  299,
  3,
  'INITDS',
  'Initial data from Citroen (DS)'
);


commit;
go
