/*
  This script creates new summer competition "CLUB 2019"

  (c) 2018 Baader Computer, Simon Kohout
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
  54,
  'TOP VERKÄUFER 2019',
  'TOP VERKÄUFER 2019',
  'C2019',
  'C',
  to_date('2019-01-02 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_SALES_COMPETITION (
  COMPETITION_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE
)
values (
  54,
  to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  54001,
  54,
  'C2019_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  54002,
  54,
  'C2019_W',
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
  540011,
  54001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  100,
  1800,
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
  540021,
  54002,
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
 5400101,
 54001,
 to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 5400201,
 54002,
 to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2019-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  22,
  54,
  'I',
  'TOP VERKÄUFER 2019'
);


/* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  9,
  'TOP VERKÄUFER 2019',
  'C2019_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  9001,
  9,
  54001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  9002,
  9,
  54002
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
  900101,
  9001,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 900101,
 'C2019_SML_EXTRA_DRAW_R'
);


insert into DSC_EXTRA_LT_DEF (
  EXTRA_LT_DEF_ID,
  LOTTERY_SE_GROUP_ID,
  EXTRA_LOTTERY_TICKET_TYPE,
  COINS,
  LOTTERY_TICKETS
)
values (
  900201,
  9002,
  'C',
  1,
  0
);

insert into DSC_EXTRA_CUSTOM_LT_DEF (
  EXTRA_LT_DEF_ID,
  CUSTOM_EXTRA_LT_CODE
)
values (
 900201,
 'C2019_SML_EXTRA_DRAW_W'
);


commit;
