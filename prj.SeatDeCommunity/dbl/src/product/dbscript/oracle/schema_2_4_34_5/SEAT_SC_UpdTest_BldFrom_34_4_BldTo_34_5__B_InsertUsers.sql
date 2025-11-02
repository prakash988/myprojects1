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
  99004,
  99004,
  'LIPPERT',
  'Claus',
  'Lippert',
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
  71,
  99004,
  'P2062R300'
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
  99005,
  99005,
  'STAUFFER',
  'Alfons',
  'Stauffer',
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
  72,
  99005,
  'P2062R300'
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
  99006,
  99006,
  'HARDT',
  'Erik',
  'Hardt',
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
  73,
  99006,
  'P2062R100'
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  74,
  99006,
  'P2062R300'
);

commit;