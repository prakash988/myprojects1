/*
  This script updates the competition definitions

  (c) 2013 Baader Computer, Roman Kunovsky
*/


update DSC_COMPETITION
set EVALUATION_END_DATE = to_date('2014-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 10;

update DSC_COMPETITION
set EVALUATION_END_DATE = to_date('2013-08-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 11;

update DSC_COMPETITION
set EVALUATION_END_DATE = to_date('2013-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 12;

commit;

