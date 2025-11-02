/*
  New trophy definition

  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = 'SPITZENREITER'
where TROPHY_STEP_ID = 1901;

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = 'TOP 10'
where TROPHY_STEP_ID = 2001;

commit;

