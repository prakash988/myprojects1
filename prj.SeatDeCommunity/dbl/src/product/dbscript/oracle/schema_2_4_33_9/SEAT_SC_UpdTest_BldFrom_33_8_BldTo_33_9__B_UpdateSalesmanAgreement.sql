/*
  Alter objects

  (c) 2017 Baader Computer, Simon Kohout
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  42,
  18,
  205,
  205,
  to_date('2017-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  43,
  18,
  1000103,
  1000103,
 to_date('2017-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  44,
  18,
  1000121,
  1000121,
 to_date('2017-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  45,
  18,
  216,
  216,
 to_date('2017-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106012,
  10601,
  18,
 to_date('2017-12-28 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106022,
  10602,
  18,
 to_date('2017-12-28 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106032,
  10603,
  18,
  to_date('2017-12-28 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106042,
  10604,
  18,
  to_date('2017-12-28 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106052,
  10605,
  18,
  to_date('2017-12-28 11:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;