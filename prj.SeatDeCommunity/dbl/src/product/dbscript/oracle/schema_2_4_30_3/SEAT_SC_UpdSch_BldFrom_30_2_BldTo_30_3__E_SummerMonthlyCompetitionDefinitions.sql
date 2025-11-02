/*
  This script creates new summer monthly competitions

  (c) 2015 Baader Computer, Roman Kunovsky
*/


/* Update of the competition "Salesman of the month 2015" */

update DSC_COMPETITION
set COMPETITION_NAME = 'VERKÄUFER DES MONATS',
    COMPETITION_SHORT_NAME = 'VERKÄUFER DES MONATS',
    COMPETITION_CODE = 'SSM2015', /* Seasonal - Salesman of the month */
    DISPLAY_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    DISPLAY_END_DATE = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 26;


update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 26;



update DSC_SALE_EVALUATION_GROUP 
set SALE_EVALUATION_CODE = 'SSM2015_R'
where SALE_EVALUATION_GROUP_ID = 26001;

delete from DSC_SALESMAN_GROUP_DEF
where SALE_EVALUATION_GROUP_ID = 26001;

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_END_DATE = to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID = 26001;



delete from DSC_SALESMAN_GROUP_DEF
where SALE_EVALUATION_GROUP_ID = 26002;

delete from DSC_SALE_EVALUATION_PERIOD
where SALE_EVALUATION_GROUP_ID = 26002;

delete from DSC_SALE_EVALUATION_GROUP
where SALE_EVALUATION_GROUP_ID = 26002;



update DSC_COMPETITION_SHORTCUT
set COMPETITION_SHORTCUT_NAME = 'VERKÄUFER DES MONATS'
where COMPETITION_SHORTCUT_ID = 10;


commit;
