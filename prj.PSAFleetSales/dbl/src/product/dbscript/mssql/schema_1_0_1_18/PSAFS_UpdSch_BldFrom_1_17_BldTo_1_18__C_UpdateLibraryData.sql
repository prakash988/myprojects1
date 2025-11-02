/*
  Update library data

  (c) 2014 Baader Computer, Roman Kunovsky

*/

BEGIN TRANSACTION
go

/* System configuration */

insert into dsy_system_configuration (
  system_configuration_id,
  mandant_id,
  new_customer_contract_minimal_customer_total_vehicle_count,
  new_customer_contract_minimal_contract_total_vehicle_count,
  create_date,
  change_date 
)
values (
  1,
  1,
  10,
  5,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_system_configuration (
  system_configuration_id,
  mandant_id,
  new_customer_contract_minimal_customer_total_vehicle_count,
  new_customer_contract_minimal_contract_total_vehicle_count,
  create_date,
  change_date 
)
values (
  2,
  2,
  0,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


/* Region */

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  1,
  1,
  '1',
  'Ost',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  2,
  1,
  '2',
  'West',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  3,
  1,
  '3',
  'Süd',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  10,
  1,
  '10',
  'Sonstige',
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  101,
  2,
  '1',
  'Ost',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  102,
  2,
  '2',
  'West',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  103,
  2,
  '3',
  'Süd',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  110,
  2,
  '10',
  'Sonstige',
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


COMMIT
go