/*
  Update trophy step description
  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_STEP set LOTTERY_PRIZE_NAME ='Verlosung von 2 x 1 Ticket für die Incentive-Reise nach Island im September 2012', TROPHY_AWARD_DESCRIPTION=null where TROPHY_STEP_ID=1301;
update DSC_TROPHY_STEP set LOTTERY_PRIZE_NAME ='Verlosung von 2 x 1 Ticket für die Incentive-Reise nach Island im September 2012', TROPHY_AWARD_DESCRIPTION=null where TROPHY_STEP_ID=1401;
update DSC_TROPHY_STEP set LOTTERY_PRIZE_NAME ='Verlosung von 8 x 1 Ticket für den sportlichen Fahrerworkshop im Oktober 2012', TROPHY_AWARD_DESCRIPTION=null where TROPHY_STEP_ID=1501;
update DSC_TROPHY_STEP set LOTTERY_PRIZE_NAME ='Verlosung von 2 x 1 Ticket für den sportlichen Fahrerworkshop im Oktober 2012', TROPHY_AWARD_DESCRIPTION=null where TROPHY_STEP_ID=1601;


commit;

 -- rollback;

