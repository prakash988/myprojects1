/*
  Copy user approvals

  (c) 2020 Baader Computer, Marketa Jarkovska
*/

delete from TSY_USER_ROLE where USER_ROLE_CODE = 'P2062R240';
delete from TSY_USER_ROLE where USER_ROLE_CODE = 'P2062R230';
delete from TSY_USER_ROLE where USER_ROLE_CODE = 'P2062R340';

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
  1003,
  1003,
  'JAMES',
  'Gareth',
  'James',
  'james@test.test',
  'M',
  'james@test.test',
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
  1003,
  1003,
  'A',
  99001,
  to_date('2020-11-02', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10031,
  1003,
  17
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
  1003,
  1003,
  'JAMES',
  'Gareth',
  'James',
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
  10031,
  1003,
  'P2062R240'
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
  1003,
  1003,
  null,
  null,
  null,
  'N',
  'Gareth James',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10030,
  1003,
  1000,
  to_date('2020-11-02', 'yyyy-mm-dd'));
  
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
  1004,
  1004,
  'HASTIE',
  'Trevor',
  'Hastie',
  'hastie@test.test',
  'R',
  'hastie@test.test',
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
  1004,
  1004,
  'A',
  99001,
  to_date('2020-11-02', 'yyyy-mm-dd'));
  
insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  10041,
  1004,
  18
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
  1004,
  1004,
  'HASTIE',
  'Trevor',
  'Hastie',
  'R',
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
  10041,
  1004,
  'P2062R241'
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
  1004,
  1004,
  null,
  null,
  null,
  'N',
  'Trevor Hastie',
  2);

insert into DSC_USER_AGREEMENT(
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  10040,
  1004,
  1000,
  to_date('2020-11-02', 'yyyy-mm-dd'));

commit;