/*
  This script updates new salesman competition "CLUB 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set DISPLAY_END_DATE = to_date('2015-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 16;


commit;
