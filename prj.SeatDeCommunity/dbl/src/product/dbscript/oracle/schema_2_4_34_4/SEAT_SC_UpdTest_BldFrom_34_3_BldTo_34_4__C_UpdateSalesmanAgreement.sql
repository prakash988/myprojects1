/*
  Alter objects

  (c) 2018 Baader Computer, Simon Kohout
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  46,
  19,
  205,
  205,
  to_date('2018-10-03 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  47,
  19,
  1000103,
  1000103,
 to_date('2018-10-03 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  48,
  19,
  1000121,
  1000121,
 to_date('2018-10-03 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  49,
  19,
  216,
  216,
 to_date('2018-10-03 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106013,
  10601,
  19,
 to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106023,
  10602,
  19,
 to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106034,
  10603,
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106043,
  10604,
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106053,
  10605,
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;