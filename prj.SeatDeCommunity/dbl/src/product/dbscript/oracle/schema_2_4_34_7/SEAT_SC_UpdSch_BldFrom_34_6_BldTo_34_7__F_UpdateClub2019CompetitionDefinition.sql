/*
  This script updates the competition "CLUB 2019"

  (c) 2018 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SELLING_END_DATE = to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 54;

update DSC_SALE_EVALUATION_PERIOD
set SELLING_END_DATE = to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (5400101, 5400201);


commit;
