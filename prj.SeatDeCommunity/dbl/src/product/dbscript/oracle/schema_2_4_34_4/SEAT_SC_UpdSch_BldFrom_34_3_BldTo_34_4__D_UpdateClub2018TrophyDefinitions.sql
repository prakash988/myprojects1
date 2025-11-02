/*
  Updates trophy definition

  (c) 2018 Baader Computer, Simon Kohout
*/

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = 'KUNDENAUFTRAG SEPTEMBER', TROPHY_AWARD_DESCRIPTION = ' '
where TROPHY_ID in (6050, 6055);


commit;
