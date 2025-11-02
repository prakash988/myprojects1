/*
  This script updates competition "New Ibiza"

  (c) 2017 Baader Computer, Simon Kohout
*/

update DSC_SALES_COMPETITION 
  set SALE_REGISTRATION_START_DATE=to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
  where COMPETITION_ID=49;

update DSC_SALE_EVALUATION_PERIOD
  set SALE_REGISTRATION_START_DATE=to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
  where SALE_EVALUATION_PERIOD_ID=4900101;
  
update DSC_SALE_EVALUATION_PERIOD
  set SALE_REGISTRATION_START_DATE=to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
  where SALE_EVALUATION_PERIOD_ID=4900201;
  
commit;
