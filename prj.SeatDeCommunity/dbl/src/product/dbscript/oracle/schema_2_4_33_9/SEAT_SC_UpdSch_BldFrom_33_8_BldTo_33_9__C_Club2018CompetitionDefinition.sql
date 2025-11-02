/*
  This script creates new summer competition "CLUB 2018"

  (c) 2017 Baader Computer, Simon Kohout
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
  51,
  'TOP VERKÄUFER 2018',
  'TOP VERKÄUFER 2018',
  'C2018',
  'C',
  to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  51,
  to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  51001,
  51,
  'C2018_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  51002,
  51,
  'C2018_W',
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
  510011,
  51001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  10,
  1,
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
  510021,
  51002,
  'Verkäufer Großkunden',
  'GK',
  'W',
  null,
  null,
  2,
  1,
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
 5100101,
 51001,
 to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2019-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 5100201,
 51002,
 to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2019-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);




insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  19,
  51,
  'I',
  'TOP VERKÄUFER 2018'
);


/* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  51,
  'TOP VERKÄUFER 2018',
  'C2018_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  51001,
  51,
  51001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  51002,
  51,
  51002
);

commit;
