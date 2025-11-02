/*
  Updates summer competitions 2015

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* UPGRADE WOCHEN */

update DSC_COMPETITION
set DISPLAY_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    DISPLAY_END_DATE = to_date('2015-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_END_DATE = to_date('2015-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 27;


update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_END_DATE = to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 27;

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID = 27001;


update DSC_SALESMAN_GROUP_DEF
set TOP_SALESMEN_COUNT = 3
where SALESMAN_GROUP_DEF_ID  in (270011, 270012, 270013, 270014);


delete from DSC_SALESMAN_GROUP_DEF
where SALE_EVALUATION_GROUP_ID = 27002;

delete from DSC_SALE_EVALUATION_PERIOD
where SALE_EVALUATION_GROUP_ID = 27002;

delete from DSC_SALE_EVALUATION_GROUP
where SALE_EVALUATION_GROUP_ID = 27002;


/* ENJOY2CONNECT */

update DSC_COMPETITION
set DISPLAY_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    DISPLAY_END_DATE = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 28;


update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 28;

delete from DSC_SALESMAN_GROUP_DEF
where SALE_EVALUATION_GROUP_ID = 28001;

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID = 28001;

delete from DSC_SALESMAN_GROUP_DEF
where SALE_EVALUATION_GROUP_ID = 28002;

delete from DSC_SALE_EVALUATION_PERIOD
where SALE_EVALUATION_GROUP_ID = 28002;

delete from DSC_SALE_EVALUATION_GROUP
where SALE_EVALUATION_GROUP_ID = 28002;


commit;

