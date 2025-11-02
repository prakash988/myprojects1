/*
  Inserts new user role SERVICE_PROVIDER

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into LSY_USER_ROLE_DEF (
  USER_ROLE_DEF_ID,
  USER_ROLE_CODE,
  USER_ROLE_NAME
)
values (
  13,
  'P2062R240',
  'SERVICE_PROVIDER'
);

commit;
