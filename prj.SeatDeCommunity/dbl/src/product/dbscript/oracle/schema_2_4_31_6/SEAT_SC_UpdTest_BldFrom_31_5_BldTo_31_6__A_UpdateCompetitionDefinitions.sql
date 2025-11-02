/*
  This script updates the competition "DUEL 2016" for the test purposes

  (c) 2016 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    EVALUATION_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (43, 44, 45, 46, 47);

update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REPORTING_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (43, 44, 45, 46, 47);

update DSC_SALE_EVALUATION_PERIOD 
set SALE_REGISTRATION_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REPORTING_START_DATE = to_date('2016-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (
  43001, 43002,
  44001, 44002,
  45001, 45002,
  46001, 46002,
  47001, 47002);

commit;
