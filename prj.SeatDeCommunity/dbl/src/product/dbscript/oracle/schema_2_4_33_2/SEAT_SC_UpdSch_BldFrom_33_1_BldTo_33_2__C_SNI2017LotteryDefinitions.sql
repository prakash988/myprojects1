/*
  This script creates new salesman competition lottery "XXX"

  (c) 2014 Baader Computer, Jiri Pergl
*/


insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  3,
  'START WINNING',
  'SNI2017_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  3001,
  3,
  49001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  3002,
  3,
  49002
);


insert into DSC_LOTTERY_PERIOD (
  LOTTERY_PERIOD_ID,
  LOTTERY_ID,
  VALID_SINCE,
  VALID_UNTIL,
  NO_PRIZE_COUNT
)
values (
  301,
  3,
  to_date('2017-09-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-09-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  500
);


/* Category 1 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)
values (
  30101,
  301,
  'Welcome to Ibiza',
  'SNI2017_SML_1',
  null,
  null,
  'Welcome to Ibiza',
  'Herzlichen Glückwunsch, packen Sie schon mal Ihren Koffer, Sie haben soeben Ihr Ticket nach Ibiza gewonnen.',
  10,
  1,
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_DESCRIPTION,
  PRIZE_KIND_DESCRIPTION,
  PRIZE_IMAGE_ID,
  WON_PRIZE_IMAGE_ID,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  301011,
  30101,
  'Welcome to Ibiza',
  'SNI2017_SML_1_01',
  null,
  null,
  null,
  null,
  'O',
  10,
  1,
  1,
  1
);


commit;