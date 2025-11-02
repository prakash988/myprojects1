/*
  This script updates "Club 2015"
  (c) 2015 Baader Computer, Jiri Pergl
*/


update dsc_competition
set display_end_date  = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 23;
commit;
