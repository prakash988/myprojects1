/*
  Copy user approvals

  (c) 2020 Baader Computer, Marketa Jarkovska
*/

insert into LSY_USER_ROLE_DEF (
  USER_ROLE_DEF_ID,
  USER_ROLE_CODE, 
  USER_ROLE_NAME)
values (
  14,
  'P2062R400',
  'SERVICE MANAGER'
  );
  
insert into LSY_USER_ROLE_DEF (
  USER_ROLE_DEF_ID,
  USER_ROLE_CODE, 
  USER_ROLE_NAME)
values (
  15,
  'P2062R410',
  'SERVICE ADVISOR'
  );
  
insert into LSY_USER_ROLE_DEF (
  USER_ROLE_DEF_ID,
  USER_ROLE_CODE, 
  USER_ROLE_NAME)
values (
  16,
  'P2062R420',
  'SPARE PARTS MANAGER'
  );

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  DEPARTMENT_ID,
  AGREEMENT_CODE,
  COMPETITION_GROUP_TYPE,
  ACTIVE,
  SYSTEM_MESSAGE_ID
)
values (
  1000,
  2,
  'A_2020_10_01',
  'S',
  1,
  null
);

commit;