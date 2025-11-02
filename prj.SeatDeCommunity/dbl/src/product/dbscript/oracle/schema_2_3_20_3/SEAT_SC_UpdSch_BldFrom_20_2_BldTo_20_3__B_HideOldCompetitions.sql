/*
  Hide the old competitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update DSC_COMPETITION 
set DISPLAY_END_DATE = to_date('2011-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss') 
where COMPETITION_ID in(2,3);

commit;