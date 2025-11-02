
/*
  Inserts test users 

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  SALESMAN_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  ACTIVE
)
values (
  406,
  10406,
  'SCHWARTZ',
  'Tom',
  'Schwartz',
  'M',
  '42153',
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
  52,
  406,
  'P2062R330'
);



insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  SALESMAN_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  ACTIVE
)
values (
  407,
  10407,
  'WEBER',
  'Julian',
  'Weber',
  'M',
  '42153',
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
  53,
  407,
  'P2062R350'
);


commit;