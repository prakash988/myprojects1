/*
  This script changes the lottery trophy

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set TROPHY_EVALUATION_END_DATE = to_date('2011-12-12 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), SALE_REGISTRATION_END_DATE = to_date('2011-12-12 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID = 900;

update DSC_TROPHY_STEP
set LOTTERY_PRIZE_NAME = 'Verlosung von 5 x 2 Tickets für das Pokalspiel Fortuna Düsseldorf gegen Borussia Dortmund',
    LOTTERY_PRIZES = 5
where TROPHY_STEP_ID = 901;

commit;