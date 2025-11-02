/*
  Update library data

  (c) 2014 Baader Computer, Roman Kunovsky

*/

BEGIN TRANSACTION
go

/* External system */

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  1,
  1,
  'OFSAP',
  'Old Fleet Sales (PEUGEOT)'
)
go

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  101,
  2,
  'OFSAC',
  'Old Fleet Sales (CITROEN)'
)
go

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  2,
  1,
  'BKOAP',
  'BKO (PEUGEOT)'
)
go

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  102,
  2,
  'BKOAC',
  'BKO (CITROEN)'
)
go

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  3,
  1,
  'OPVAP',
  'OPV (PEUGEOT)'
)
go

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name
)
values (
  103,
  2,
  'OPVAC',
  'OPV (CITROEN)'
)
go

COMMIT
go