/*
  This script updates the NEW SEAT LOTTERY competition

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SALESMAN_REG_END_DATE = to_date('2012-10-31', 'yyyy-mm-dd')
where COMPETITION_ID = 9;


/* Category B3 */

update DSC_LOTTERY_PRIZE_CATEGORY
set PRIZE_TOTAL_COUNT = 205
where LOTTERY_PRIZE_CATEGORY_ID = 1004;

update DSC_LOTTERY_PRIZE
set PRIZE_NAME = 'SEAT Weste Herren',
    PRIZE_COUNT = 200
where LOTTERY_PRIZE_ID = 100401;

update DSC_LOTTERY_PRIZE
set PRIZE_NAME = 'SEAT Weste Damen',
    PRIZE_COUNT = 200
where LOTTERY_PRIZE_ID = 100402;


commit;
