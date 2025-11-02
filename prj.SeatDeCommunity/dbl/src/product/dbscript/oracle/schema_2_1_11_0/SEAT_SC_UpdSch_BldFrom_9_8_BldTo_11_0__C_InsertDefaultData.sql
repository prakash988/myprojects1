/*
  This script inserts/updates default data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_SALE_EVALUATION
set CANCELED = 0;
/
commit;
/

update DSY_SALESMAN
set SALESMAN_STATUS = 'G';
/
commit;
/


delete from DSC_SALE_EVALUATION_PERIOD;

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100101,
 1001,
 to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100102,
 1001,
 to_date('2011-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100103,
 1001,
 to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);



insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100201,
 1002,
 to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100202,
 1002,
 to_date('2011-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 100203,
 1002,
 to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
/
