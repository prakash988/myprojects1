/*
  This script inserts acceptation of agreement

  (c) 2014 Baader Computer, Jiri Pergl
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  26,
  12,
  205,
  205,
  to_date('2014-11-24 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  27,
  12,
  1000103,
  1000103,
 to_date('2014-11-24 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  28,
  12,
  1000121,
  1000121,
 to_date('2014-11-24 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  AGREEMENT_ID, 
  SALESMAN_ID, 
  CREATE_USER_ID, 
  AGREEMENT_DATE)
values (
  29,
  12,
  216,
  216,
 to_date('2014-11-24 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;

