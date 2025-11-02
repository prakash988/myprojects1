/*
  This script generates new database objects

  (c) 2013 Baader Computer, Jiri Pergl
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  22,
  10,
  205,
  205,
  to_date('2013-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  23,
  10,
  1000103,
  1000103,
 to_date('2013-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  24,
  10,
  1000121,
  1000121,
 to_date('2013-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  25,
  10,
  216,
  216,
  to_date('2013-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;

