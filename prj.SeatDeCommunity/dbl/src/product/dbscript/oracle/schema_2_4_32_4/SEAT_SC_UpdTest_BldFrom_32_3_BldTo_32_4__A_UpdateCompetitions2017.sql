/*
  Updates "Club 2017" (for testing)

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2016-12-21 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2016-12-21 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 48;

update dsc_sales_competition 
set salesman_reg_start_date = to_date('2016-12-21 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 48;

commit;