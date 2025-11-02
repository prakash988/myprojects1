/*
  Updates "Club 2019" (for testing)

  (c) 2018 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2018-12-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2018-12-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 54;

update dsc_sales_competition 
set salesman_reg_start_date = to_date('2018-12-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 54;

commit;