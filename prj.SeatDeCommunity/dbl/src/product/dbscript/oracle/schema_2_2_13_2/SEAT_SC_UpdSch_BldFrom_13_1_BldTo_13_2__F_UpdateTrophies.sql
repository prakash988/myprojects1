/*
  This script updates trophy definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_STEP
set BONUS = 75, BONUS_TYPE = 'C'
where TROPHY_STEP_ID = 202;

update DSC_TROPHY_STEP
set BONUS = 100, BONUS_TYPE = 'C'
where TROPHY_STEP_ID = 203;

update DSC_TROPHY_STEP
set BONUS = 150, BONUS_TYPE = 'C'
where TROPHY_STEP_ID = 204;

update DSC_TROPHY_STEP
set BONUS = 200, BONUS_TYPE = 'C'
where TROPHY_STEP_ID = 205;

update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_END_DATE = to_date('2011-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID = 200;

commit;