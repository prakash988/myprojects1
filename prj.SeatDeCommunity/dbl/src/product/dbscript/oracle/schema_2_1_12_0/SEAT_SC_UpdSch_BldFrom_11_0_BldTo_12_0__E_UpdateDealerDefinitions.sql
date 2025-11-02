/*
  This script updates competition definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set EVALUATION_ACTIVE = 0
where COMPETITION_ID = 5;

commit;