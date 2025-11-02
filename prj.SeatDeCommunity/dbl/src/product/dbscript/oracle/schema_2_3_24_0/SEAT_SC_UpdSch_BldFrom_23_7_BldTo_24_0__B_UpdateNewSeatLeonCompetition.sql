/*
  This script updates the NEW SEAT LOTTERY competition

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = '3-FACHE PUNKTZAHL NEUER LEON'
where TROPHY_STEP_ID = 1701;

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = '3-FACHE LOSE NEUER LEON'
where TROPHY_STEP_ID = 1801;

commit;
