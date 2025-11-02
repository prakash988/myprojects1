/*
  Inserts the CLUB prize definitions

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into DSC_CLUB_PRIZE (
  CLUB_PRIZE_ID,
  YEAR,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_NAME,
  PRIZE_CODE,
  PRIZE_NAME,
  NETTO_PRICE,
  BRUTTO_PRICE,
  IS_CALCULATED,
  LOTTERY_PRIZE_ID,
  TROPHY_SE_GROUP_ID
)
values (
  23,
  2018,
  '2018_SM_1',
  'Slot Machine',
  '2018_SM_11',
  '2 Tickets für "The Voice of Germany"',
  67.23,
  80.00,
  1,
  1000208,
  null
);

insert into DSC_CLUB_PRIZE (
  CLUB_PRIZE_ID,
  YEAR,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_NAME,
  PRIZE_CODE,
  PRIZE_NAME,
  NETTO_PRICE,
  BRUTTO_PRICE,
  IS_CALCULATED,
  LOTTERY_PRIZE_ID,
  TROPHY_SE_GROUP_ID
)
values (
  24,
  2018,
  '2018_SM_1',
  'Slot Machine',
  '2018_SM_12',
  'Beats Studio Kopfhörer',
  217.65,
  259,
  1,
  1000168,
  null
);

insert into DSC_CLUB_PRIZE (
  CLUB_PRIZE_ID,
  YEAR,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_NAME,
  PRIZE_CODE,
  PRIZE_NAME,
  NETTO_PRICE,
  BRUTTO_PRICE,
  IS_CALCULATED,
  LOTTERY_PRIZE_ID,
  TROPHY_SE_GROUP_ID
)
values (
  25,
  2018,
  '2018_SM_1',
  'Slot Machine',
  '2018_SM_13',
  'BeatsX In-Ear Headset',
  83.19,
  99,
  1,
  1000189,
  null
);

insert into DSC_CLUB_PRIZE (
  CLUB_PRIZE_ID,
  YEAR,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_NAME,
  PRIZE_CODE,
  PRIZE_NAME,
  NETTO_PRICE,
  BRUTTO_PRICE,
  IS_CALCULATED,
  LOTTERY_PRIZE_ID,
  TROPHY_SE_GROUP_ID
)
values (
  26,
  2018,
  '2018_SM_1',
  'Slot Machine',
  '2018_SM_14',
  'Beats Pill + Lautsprecher',
  120.17,
  143,
  1,
  1000188,
  null
);


commit;


