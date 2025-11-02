/*
  Updates test data

  (c) 2014 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- users --------------------------------

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  active,
  contact_documentation_max_days,
  create_date,
  change_date
)
values (
  15,
  'SCHWARZ',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Johan',
  'Schwarz',
  null,
  1,
  1,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  150,
  15,
  8,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


insert into esy_sso_user (
 sso_user_id,
 user_ident,
 mandant_id,
 user_id,
 first_name,
 last_name,
 rrdi_number,
 active,
 create_date,
 change_date
)
values (
  15,
  '15',
  1,
  15,
  'Johan',
  'Schwarz',
  '196601', /* dealer_id = 1001 */
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  sso_user_id,
  salutation_id,
  job_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active,
  create_date,
  change_date
)
values (
  10011,
  1001,
  15,
  1,
  null,
  'Johan',
  'Schwarz',
  'johan.schwarz@peugeot.de',
  null,
  null,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go



insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  active,
  contact_documentation_max_days,
  create_date,
  change_date
)
values (
  16,
  'RIEDLER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Martin',
  'Riedler',
  null,
  1,
  1,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  160,
  16,
  6,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  161,
  16,
  6,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go



insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsible,
  create_date,
  change_date
)
values (
  80,
  8,
  103,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);



commit;

