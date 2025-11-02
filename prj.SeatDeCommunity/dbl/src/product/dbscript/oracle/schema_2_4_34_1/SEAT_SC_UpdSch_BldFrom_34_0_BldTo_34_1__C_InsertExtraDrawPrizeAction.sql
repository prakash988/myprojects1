/*
  Inserts the extra lottery definition / actions for the TOP Verkaufer 2018

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  600101,
  6001,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 600101,
 'C2018_SML_EXTRA_DRAW_R'
);



insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  600201,
  6002,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 600201,
 'C2018_SML_EXTRA_DRAW_W'
);


commit;
