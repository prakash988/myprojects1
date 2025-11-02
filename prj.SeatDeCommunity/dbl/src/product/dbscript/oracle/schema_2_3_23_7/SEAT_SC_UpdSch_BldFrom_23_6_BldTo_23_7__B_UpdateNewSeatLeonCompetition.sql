/*
  This script updates the NEW SEAT LOTTERY competition

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set COMPETITION_NAME = 'NEUER SEAT LEON 2012'
where COMPETITION_ID = 9;

update DSC_LOTTERY
set NO_PRIZE_COUNT = 4500
where LOTTERY_ID = 1;

commit;
