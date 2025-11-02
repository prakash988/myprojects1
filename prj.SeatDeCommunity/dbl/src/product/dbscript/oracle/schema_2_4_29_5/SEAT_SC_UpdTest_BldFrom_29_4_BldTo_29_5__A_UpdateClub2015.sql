/*
  Updates "Club 2015"

  (c) 2014 Baader Computer, Jiri Pergl
*/

update dsc_competition 
set evaluation_start_date = to_date('2014-12-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), display_start_date = to_date('2014-12-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 23;

update dsc_sales_competition 
set salesman_reg_start_date = to_date('2014-12-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 23;

commit;