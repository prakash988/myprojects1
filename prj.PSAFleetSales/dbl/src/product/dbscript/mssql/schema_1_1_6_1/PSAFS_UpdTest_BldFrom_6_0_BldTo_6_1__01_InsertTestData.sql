/*
  Updates test data

  (c) 2018 Baader Computer, Roman Kunovsky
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
  20,
  'JRIEBER',
  '356a192b7913b04c54574d18c28d46e6395428ab', /* 1 */ 
  'Joachim',
  'Rieber',
  'joachim.rieber@test.bc',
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
  200,
  20,
  17,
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
  201,
  20,
  17,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


commit;

