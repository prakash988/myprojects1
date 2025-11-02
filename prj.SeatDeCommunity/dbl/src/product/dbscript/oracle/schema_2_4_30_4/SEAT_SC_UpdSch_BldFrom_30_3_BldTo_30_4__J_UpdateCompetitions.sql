/*
  Updates summer competitions 2015

  (c) 2015 Baader Computer, Roman Kunovsky
*/

/* BEST SELLER JULI */

update DSC_COMPETITION
set DISPLAY_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    DISPLAY_END_DATE = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_END_DATE = to_date('2015-08-04 05:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 30;

update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_END_DATE = to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 30;

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID = 30001;



/* BEST SELLER AUGUST */

update DSC_COMPETITION
set DISPLAY_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    DISPLAY_END_DATE = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_END_DATE = to_date('2015-09-04 05:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 33;

update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_END_DATE = to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 33;

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID = 33001;



commit;

