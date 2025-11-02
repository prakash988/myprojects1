/*
  This script updates old competitions
  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_COMPETITION 
set DISPLAY_END_DATE = to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (4, 5);

commit;