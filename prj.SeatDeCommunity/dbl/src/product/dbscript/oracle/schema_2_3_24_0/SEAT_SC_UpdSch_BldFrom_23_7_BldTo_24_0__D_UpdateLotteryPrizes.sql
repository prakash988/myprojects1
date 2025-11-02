/*
  This script updates the lottery prizes

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_LOTTERY_PRIZE_CATEGORY
set PRIZE_WINNER_TITLE = 'Herzlichen Glückwunsch, Sie haben gewonnen! Wählen Sie zwischen folgenden Preisen aus:';

update DSC_LOTTERY_PRIZE_CATEGORY
set PRIZE_WINNER_TITLE = 'Herzlichen Gückwunsch, Sie haben ein Freispiel gewonnen!'
where PRIZE_CATEGORY_CODE = 'SNSL2012_SML_A1';

update DSC_LOTTERY_DRAW
set LOTTERY_PRIZE_ID = null, DRAW_STATE = 'F', DRAW_DATE = null, SALESMAN_ID = null, USED_LOTTERY_TICKETS = null, EXTRA_LOTTERY_TICKETS = null
where exists (select 1 from DSC_LOTTERY_PRIZE lp where lp.LOTTERY_PRIZE_ID = DSC_LOTTERY_DRAW.LOTTERY_PRIZE_ID and lp.PRIZE_CODE = 'SNSL2012_SML_A1_REFUSE');

delete DSC_LOTTERY_PRIZE
where PRIZE_CODE = 'SNSL2012_SML_A1_REFUSE';

commit;