/*
  Inserts the user agreement

  (c) 2018 Baader Computer, Roman Kunovsky
*/
insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  2021,
  (select user_id from dsy_user where portal_user_id = 202),
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  2031,
  (select user_id from dsy_user where portal_user_id = 203),
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  
insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  2081,
  (select user_id from dsy_user where portal_user_id = 208),
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  
  insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  2141,
  (select user_id from dsy_user where portal_user_id = 214),
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

  insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  2151,
  (select user_id from dsy_user where portal_user_id = 215),
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  
commit;