/*
  This script inserts acceptation of agreement

  (c) 2016 Baader Computer, Simon Kohout
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  38,
  17,
  205,
  205,
  to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  39,
  17,
  1000103,
  1000103,
 to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  40,
  17,
  1000121,
  1000121,
 to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  41,
  17,
  216,
  216,
 to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;

