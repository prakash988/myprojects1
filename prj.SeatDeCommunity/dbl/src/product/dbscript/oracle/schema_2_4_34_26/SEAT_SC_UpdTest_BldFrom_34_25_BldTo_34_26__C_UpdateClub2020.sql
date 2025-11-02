/*
  Updates "Club 2020" (for testing)

  (c) 2019 Baader Computer, Simon Kohout
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 56;

update dsc_sales_competition 
set
  SALE_REGISTRATION_START_DATE=to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE=to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALESMAN_REG_START_DATE=to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 56;

update DSC_SALE_EVALUATION_PERIOD
set
  SALE_REGISTRATION_START_DATE=to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE=to_date('2019-12-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in(5600101,5600201);
commit;