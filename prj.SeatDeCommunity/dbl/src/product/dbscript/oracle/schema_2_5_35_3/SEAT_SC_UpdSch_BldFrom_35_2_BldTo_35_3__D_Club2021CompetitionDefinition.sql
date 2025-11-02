/*
  This script creates new summer competition "CLUB 2021"

  (c) 2022 Baader Computer, Marketa Jarkovska
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2021 */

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
  SORT_ORDER,
  DEPARTMENT_ID
)
values (
  58,
  'TOP VERKÄUFER 2021',
  'TOP VERKÄUFER 2021',
  'C2021',
  'C',
  to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2022-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2022-02-20 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1,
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
  58,
  to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2022-02-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2022-02-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  0
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE,
  SALE_BRAND
)
values (
  58001,
  58,
  'C2021_R',
  'R',
  'G'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE,
  SALE_BRAND
)
values (
  58002,
  58,
  'C2021_W',
  'W',
  'G'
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
  580011,
  58001,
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
  580021,
  58002,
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
  SELLING_END_DATE
)
values (
 5800101,
 58001,
 to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2022-02-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
 );


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 5800201,
 58002,
 to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2022-02-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2021-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  27,
  58,
  'I',
  'TOP VERKÄUFER 2021'
);


/* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  13,
  'TOP VERKÄUFER 2021',
  'C2021_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  13001,
  13,
  58001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  13002,
  13,
  58002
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
  1300101,
  13001,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 1300101,
 'C2021_SML_EXTRA_DRAW_R'
);


insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  1300201,
  13002,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 1300201,
 'C2021_SML_EXTRA_DRAW_W'
);

commit;