/*
  This script updates competition definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_END_DATE = to_date('2011-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (100101, 100201);

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_END_DATE = to_date('2011-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (100102, 100202);

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_END_DATE = to_date('2012-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (100103, 100203);

update DSC_SALES_COMPETITION
set SALE_REGISTRATION_END_DATE = to_date('2012-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 1;

commit;