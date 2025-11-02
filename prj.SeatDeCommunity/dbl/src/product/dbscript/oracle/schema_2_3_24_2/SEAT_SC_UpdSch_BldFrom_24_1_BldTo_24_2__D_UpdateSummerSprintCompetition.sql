/*
  This script updates the NEW SEAT LOTTERY competition

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set DISPLAY_END_DATE = to_date('2012-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 8;

commit;
