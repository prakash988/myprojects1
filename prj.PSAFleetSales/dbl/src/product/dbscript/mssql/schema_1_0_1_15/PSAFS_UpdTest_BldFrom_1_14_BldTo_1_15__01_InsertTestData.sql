/*
  Updates test data

  (c) 2013 Baader Computer, Roman Kunovsky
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
  14,
  'SCHMIT',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Ulrich',
  'Schmit',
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
  140,
  14,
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
  14,
  '14',
  1,
  14,
  'Ulrich',
  'Schmit',
  '137703', /* dealer_id = 1002 */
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
  10021,
  1002,
  14,
  1,
  null,
  'Ulrich',
  'Schmit',
  'ulrich.schmit@peugeot.de',
  null,
  null,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


commit;

