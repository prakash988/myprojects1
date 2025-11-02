/*
  Inserts car model data

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_STEP
set TROPHY_AWARD_DESCRIPTION = TROPHY_AWARD_DESCRIPTION || '.'
where TROPHY_ID in (5400, 5410, 5500, 5510, 5600, 5610);

commit;