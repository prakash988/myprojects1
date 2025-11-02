/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_PRIZE ADD REFUSED_PRIZE_COUNT Number(10,0)
/

update DSC_PRIZE
set REFUSED_PRIZE_COUNT = PRIZE_COUNT
where REFUSED_BY is not null;

commit;

