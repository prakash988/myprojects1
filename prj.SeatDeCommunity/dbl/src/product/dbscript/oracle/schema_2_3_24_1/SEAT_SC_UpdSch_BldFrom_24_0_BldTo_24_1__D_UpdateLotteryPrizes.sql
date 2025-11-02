/*
  This script updates the lottery prizes

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_LOTTERY_PRIZE
set PRIZE_NAME = 'Intelia Focus Kaffeemaschine'
where PRIZE_CODE = 'SNSL2012_SML_C3_02';

commit;