/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  DEALER_NUMBER,
  ACTIVE
)
values (
  99001,
  99001,
  'BROWN',
  'Markus',
  'Brown',
  'SEAT',
  1
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  990011,
  99001,
  1
);

commit;