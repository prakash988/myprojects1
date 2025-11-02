/*
  This script updates the "Club 2013" period

  (c) 2013 Baader Computer, Jiri Pergl
*/

update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000101;


update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000102;

update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000103;


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 1000104,
 10001,
 to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

/* Bussiness period */
update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000201;


update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000202;

update DSC_SALE_EVALUATION_PERIOD set
  SALE_REGISTRATION_START_DATE = to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1000203;

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 1000204,
 10002,
 to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;