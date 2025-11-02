/*
  This script updates the trophies

  (c) 2012 Baader Computer, Roman Kunovsky
*/

alter table DSC_TROPHY_STEP modify (TROPHY_AWARD_DESCRIPTION NVarChar2(200));

update DSC_TROPHY_STEP
set TROPHY_AWARD_DESCRIPTION = 'Mit dem neuen Leon sammeln Sie kräftig Punkte. Denn für jeden neuen SEAT Leon erhalten Sie die 3-fache Punktzahl.'
where TROPHY_STEP_ID = 1701;

update DSC_TROPHY_STEP
set TROPHY_AWARD_DESCRIPTION = 'Mit jedem neuen Leon sind Sie sofort an der SEAT Slot Machine. Denn für jeden neuen SEAT Leon erhalten Sie gleich 3 Lose.'
where TROPHY_STEP_ID = 1801;

update DSC_TROPHY_STEP
set TROPHY_AWARD_DESCRIPTION = 'Wow! Spitzenreiter. Das können nicht viele von sich behaupten. Das feiern wir mit einem zusätzlichen Freispiel.'
where TROPHY_STEP_ID = 1901;

update DSC_TROPHY_STEP
set TROPHY_AWARD_DESCRIPTION = '„Ich war noch niemals in den Top Ten….“ – diese Zeiten sind jetzt vorbei. Zum Glück für Sie gibt´s auch noch ein Freispiel obendrauf.'
where TROPHY_STEP_ID = 2001;

commit;