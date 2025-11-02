/*
  This script updates old competitions
  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set DISPLAY_END_DATE = to_date('2012-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (1, 4, 5);

update DSC_COMPETITION 
set EVALUATION_ACTIVE = 0
where COMPETITION_ID <> 7;

commit;