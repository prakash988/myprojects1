/*
  This script inserts acceptation of agreement

  (c) 2014 Baader Computer, Jiri Pergl
*/

delete from DSC_SALESMAN_AGREEMENT
where AGREEMENT_ID = 14; 

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  30,
  14,
  205,
  205,
  to_date('2015-06-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  31,
  14,
  1000103,
  1000103,
 to_date('2015-06-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  32,
  14,
  1000121,
  1000121,
 to_date('2015-06-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  33,
  14,
  216,
  216,
 to_date('2015-06-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;

