/*
  This script updates the dealer competitions A2015 and DS2015

  (c) 2015 Baader Computer, Jiri Pergl
*/

update dsc_competition
  set display_start_date = to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
  where competition_id in (24,25);
  

commit;