/*
  Inserts test users

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Users --------------------------------

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible
)
values (
  1,
  'SUPERVISOR',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Marcus',
  'Brown',
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  10,
  1,
  1,
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  11,
  1,
  1,
  2
);


commit;

