/*
  This script updates the competition "Enjoy the competition 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Updates competition "Enjoy the competition 2014" */

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), EVALUATION_START_DATE = to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 20;

commit;