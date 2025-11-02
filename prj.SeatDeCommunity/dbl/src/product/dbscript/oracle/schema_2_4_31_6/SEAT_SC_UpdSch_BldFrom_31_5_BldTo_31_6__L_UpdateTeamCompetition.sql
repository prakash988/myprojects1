/*
  This script update the order of the sales competitions

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set COMPETITION_NAME = 'TEAM-CHALLENGE VERKAUF ' || '&' || ' SERVICE', 
    COMPETITION_SHORT_NAME = 'TEAM-CHALLENGE VERKAUF ' || '&' || ' SERVICE'
where COMPETITION_ID = 40;

update DSC_COMPETITION_SHORTCUT 
set COMPETITION_SHORTCUT_NAME = 'TEAM-CHALLENGE VERKAUF ' || '&' || ' SERVICE'
where COMPETITION_ID = 40;

commit;
