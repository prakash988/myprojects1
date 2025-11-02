/*
  This script changes the lottery trophy

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_START_DATE = to_date('2011-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID = 900;

update DSC_TROPHY
set TROPHY_NAME = null
where TROPHY_ID = 900;

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = '1 FAHRZEUG VERKAUFT', 
    LOTTERY_PRIZE_NAME = 'Verlosung von 10 x 2 Tickets für das Pokalspiel Fortuna Düsseldorf gegen Borussia Dortmund',
    TROPHY_AWARD_DESCRIPTION = 'Ein Los pro verkauftem Fahrzeug in der Kundenkategorie Privat'
where TROPHY_STEP_ID = 901;

commit;