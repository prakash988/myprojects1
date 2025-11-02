/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106011,
  10601,
  17,
 to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106021,
  10602,
  17,
 to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106031,
  10603,
  17,
  to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));


insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106041,
  10604,
  17,
  to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

insert into DSC_SALESMAN_AGREEMENT (
  SALESMAN_AGREEMENT_ID,
  SALESMAN_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
values (
  106051,
  10605,
  17,
  to_date('2016-12-21 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));

commit;