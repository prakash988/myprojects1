/*
  This script updates the competition "Urban Challenge 2013"

  (c) 2013 Baader Computer, Jiri Pergl
*/

/* Updates competition Enjoy competition 2013 */

update DSC_COMPETITION set DISPLAY_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), EVALUATION_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 13;

commit;