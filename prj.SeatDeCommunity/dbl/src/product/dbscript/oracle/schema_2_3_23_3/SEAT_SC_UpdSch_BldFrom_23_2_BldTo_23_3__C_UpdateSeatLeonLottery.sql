/*
  This script updates new salesman competition lottery "NEW SEAT LEON"

  (c) 2012 Baader Computer, Roman Kunovsky
*/


insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  LOTTERY_TICKETS
)
values (
  100104,
  1001,
  'C',
  1
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 100104,
 'SNSL2012_SML_PRIZE_R'
);



insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  LOTTERY_TICKETS
)
values (
  100204,
  1002,
  'C',
  1
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 100204,
 'SNSL2012_SML_PRIZE_W'
);


commit;