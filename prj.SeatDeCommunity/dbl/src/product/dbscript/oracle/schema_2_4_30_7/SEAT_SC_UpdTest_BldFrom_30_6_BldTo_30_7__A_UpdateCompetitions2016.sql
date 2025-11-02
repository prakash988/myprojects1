/*
  Updates "Club 2015" (for testing)

  (c) 2014 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2015-12-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2015-12-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 39;

update dsc_sales_competition 
set salesman_reg_start_date = to_date('2015-12-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 39;

commit;