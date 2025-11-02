/*
  Updates summer competitions 2015 (for testing)

  (c) 2014 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2015-10-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2015-10-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 36;

update DSC_COMPETITION 
set DISPLAY_START_DATE = to_date('2015-10-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE = to_date('2015-10-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 37;


commit;