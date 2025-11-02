
/*
  Inserts test users 

  (c) 2016 Baader Computer, Simon Kohout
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
  408,
  10408,
  'SCHEFFEL',
  'Artur',
  'Scheffel',
  'M',
  '44563',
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
  54,
  408,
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
  409,
  10409,
  'REDLER',
  'Hannes',
  'Redler',
  'M',
  '44563',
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
  55,
  409,
  'P2062R350'
);

commit;
