/*
  Inserts new test user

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
  99003,
  99003,
  'BLACK',
  'Joe',
  'Black',
  'SEAT',
  1
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  990031,
  99003,
  13
);


insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  99003,
  99003,
  'BLACK',
  'Joe',
  'Black',
  'M',
  'SEAT',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  70,
  99003,
  'P2062R240'
);


commit;