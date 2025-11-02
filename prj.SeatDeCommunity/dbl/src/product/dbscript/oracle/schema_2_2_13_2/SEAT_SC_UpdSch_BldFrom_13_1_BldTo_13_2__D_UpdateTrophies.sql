/*
  This script updates trophy definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_STEP
set BONUS = 1000
where TROPHY_STEP_ID = 202;

update DSC_TROPHY_STEP
set BONUS = 1500
where TROPHY_STEP_ID = 203;

update DSC_TROPHY_STEP
set BONUS = 2000
where TROPHY_STEP_ID = 204;

update DSC_TROPHY_STEP
set BONUS = 2500
where TROPHY_STEP_ID = 205;

commit;