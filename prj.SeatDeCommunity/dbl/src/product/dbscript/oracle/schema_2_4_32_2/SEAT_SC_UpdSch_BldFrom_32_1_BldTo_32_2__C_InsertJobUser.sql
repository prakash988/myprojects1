/*
  Inserts the job user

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
  500,
  -1,
  'JOB',
  'System',
  'Job',
  null,
  1
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  5001,
  500,
  1
);

commit;