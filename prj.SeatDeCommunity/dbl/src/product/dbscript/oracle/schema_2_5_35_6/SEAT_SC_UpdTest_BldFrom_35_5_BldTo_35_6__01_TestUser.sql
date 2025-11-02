insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID, 
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DA_EMAIL,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT)
values (
  1006,
  1006,
  'JULIAN',
  'Julian',
  'Hertzberg',
  'julian@test.test',
  'M',
  'julian@test.test',
  null,
  'A',
  to_date('2020-11-02', 'yyyy-mm-dd'));
  
insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT)
values (
  1006,
  1006,
  'A',
  99001,
  to_date('2020-11-02', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10061,
  1006,
  20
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
  1006,
  1006,
  'JULIAN',
  'Julian',
  'Hertzberg',
  'M',
  40789,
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
  10061,
  1006,
  'P2062R331'
);

insert into DCM_MEMBER(
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATION_TYPE,
  MEMBER_NAME,
  DEPARTMENT_ID
)
values (
  1006,
  1006,
  null,
  null,
  null,
  'N',
  'Julian Hertzberg',
  1);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10060,
  1006,
  20,
  to_date('2024-05-02', 'yyyy-mm-dd'));

commit;