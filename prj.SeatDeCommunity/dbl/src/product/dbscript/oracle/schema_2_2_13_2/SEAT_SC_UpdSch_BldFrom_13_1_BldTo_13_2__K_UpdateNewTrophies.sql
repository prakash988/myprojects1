/*
  New trophy definition

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = substr(TROPHY_STEP_NAME, 1, instr(TROPHY_STEP_NAME, ' (AUSGELAUFEN)'))
where TROPHY_ID = 200;

/*
select TROPHY_STEP_NAME
from DSC_TROPHY_STEP
where TROPHY_ID = 200;
*/

commit;


