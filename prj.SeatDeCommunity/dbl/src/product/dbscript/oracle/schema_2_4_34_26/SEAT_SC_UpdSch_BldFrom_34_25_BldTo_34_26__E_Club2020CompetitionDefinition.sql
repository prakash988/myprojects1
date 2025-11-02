/*
  This script creates new summer competition "CLUB 2020"

  (c) 2019 Baader Computer, Simon Kohout
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2018 */

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_SHORT_NAME,
  COMPETITION_CODE,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_START_DATE,
  EVALUATION_END_DATE,
  SORT_ORDER
)
values (
  56,
  'TOP VERKÄUFER 2020',
  'TOP VERKÄUFER 2020',
  'C2020',
  'C',
  to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_SALES_COMPETITION (
  COMPETITION_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE,
  IS_PRIZE_GENERATION_EXECUTED
)
values (
  56,
  to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  0
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  56001,
  56,
  'C2020_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  56002,
  56,
  'C2020_W',
  'W'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT,
  TOP_SALESMEN_MIN_POINTS,
  TOP_SALESMEN_HIGHLIGHT_POINTS
)
values (
  560011,
  56001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  100,
  2500,
  1
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT,
  TOP_SALESMEN_MIN_POINTS,
  TOP_SALESMEN_HIGHLIGHT_POINTS
)
values (
  560021,
  56002,
  'Verkäufer Großkunden',
  'GK',
  'W',
  null,
  null,
  10,
  5000,
  1
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 5600101,
 56001,
 to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-01-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
 );


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 5600201,
 56002,
 to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-01-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  25,
  56,
  'I',
  'TOP VERKÄUFER 2020'
);


/* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  11,
  'TOP VERKÄUFER 2020',
  'C2020_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  11001,
  11,
  56001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  11002,
  11,
  56002
);

/*
  Inserts the extra lottery definition / actions

*/

insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  1100101,
  11001,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 1100101,
 'C2020_SML_EXTRA_DRAW_R'
);


insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  1100201,
  11002,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 1100201,
 'C2020_SML_EXTRA_DRAW_W'
);

commit;
