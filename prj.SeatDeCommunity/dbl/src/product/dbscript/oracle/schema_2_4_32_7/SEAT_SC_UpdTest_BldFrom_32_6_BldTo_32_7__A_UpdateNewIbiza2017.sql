/*
  Updates "New Ibiza 2017" (for testing)

  (c) 2016 Baader Computer, Simon Kohout
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2017-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2017-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 49;

update dsc_sales_competition 
set salesman_reg_start_date = to_date('2017-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 49;


update DSC_SALES_COMPETITION
set SELLING_START_DATE = to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_START_DATE = to_date('2017-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 49;


update DSC_SALE_EVALUATION_PERIOD
set SELLING_START_DATE = to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_START_DATE = to_date('2017-04-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (49001, 49002);


commit;