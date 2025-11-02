/*
  This script updates the competition "TEAM-WETTBEWERB EA 189"

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SELLING_START_DATE = to_date('2016-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REPORTING_START_DATE = to_date('2016-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 40;

update DSC_SALE_EVALUATION_PERIOD
set SELLING_START_DATE = to_date('2016-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REPORTING_START_DATE = to_date('2016-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 4000101;

commit;
