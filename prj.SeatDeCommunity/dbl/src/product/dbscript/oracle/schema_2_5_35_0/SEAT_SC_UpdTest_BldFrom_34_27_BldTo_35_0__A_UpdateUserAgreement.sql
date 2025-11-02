/*
  Inserts user agreements

  (c) 2020 Baader Computer, Simon Kohout
*/



insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  AGREEMENT_ID, 
  USER_ID, 
  AGREEMENT_DATE)
values (
  50,
  20,
  205,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  AGREEMENT_ID, 
  USER_ID, 
  AGREEMENT_DATE)
values (
  51,
  20,
  1000103,
 to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  AGREEMENT_ID, 
  USER_ID, 
  AGREEMENT_DATE)
values (
  52,
  20,
  1000121,
 to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106015,
  10601,
  20,
 to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106025,
  10602,
  20,
 to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106035,
  10603,
  20,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106045,
  10604,
  20,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106055,
  10605,
  20,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  990012,
  99001,
  20,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  990032,
  (select user_id from dsy_user where portal_user_id = 99003),
  20,
  to_date('2020-03-13 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


commit;