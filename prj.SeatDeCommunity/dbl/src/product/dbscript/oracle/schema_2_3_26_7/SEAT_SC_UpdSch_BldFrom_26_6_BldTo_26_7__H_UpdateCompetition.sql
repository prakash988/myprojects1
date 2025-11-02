/*
  Update evaluation end date

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_LOTTERY_PRIZE
set PRIZE_COUNT = 50, 
    PRIZE_DESCRIPTION = 'Jetzt wird’s laut! Mit dem exklusiven Music Bob im SEAT Verkäufer Club Look hören Sie Ihre Musik wann und wo Sie wollen. Der Clou: Mit Bluetooth-Verbindung sparen Sie sich sogar den Kabelsalat.'
where LOTTERY_PRIZE_ID = 200301;

update DSC_LOTTERY_PRIZE_CATEGORY
set PRIZE_TOTAL_COUNT = 70
where LOTTERY_PRIZE_CATEGORY_ID = 2003;


update DSC_COMPETITION
set DISPLAY_END_DATE = to_date('2014-04-14 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 17;


update DSC_TROPHY_SE_GROUP 
set TROPHY_EVALUATION_START_DATE = to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    TROPHY_EVALUATION_END_DATE = to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID in (3600, 3700);



commit;