/*
  This script updates the competition sort order

  (c) 2017 Baader Computer, Roman Kunovsky
*/

delete from DSC_SALE_EVALUATION_PERIOD
where SALE_EVALUATION_GROUP_ID in (48001, 48002);


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 4800101,
 48001,
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 null
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 4800102,
 48001,
 to_date('2017-03-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 28
);


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 4800201,
 48002,
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 null
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 4800202,
 48002,
 to_date('2017-03-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 28
);


update DSC_SALESMAN_GROUP_DEF
set
  TOP_SALESMEN_COUNT = 100,
  TOP_SALESMEN_MIN_POINTS = 2000
where SALESMAN_GROUP_DEF_ID = 480011;

update DSC_SALESMAN_GROUP_DEF
set 
  TOP_SALESMEN_COUNT = 10,
  TOP_SALESMEN_MIN_POINTS = 5000
where SALESMAN_GROUP_DEF_ID = 480021;




update DSC_COMPETITION
set EVALUATION_END_DATE = to_date('2017-09-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 49;

update DSC_SALES_COMPETITION
set SELLING_START_DATE = to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 49;


update DSC_SALE_EVALUATION_PERIOD
set SELLING_START_DATE = to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (49001, 49002);


commit;
