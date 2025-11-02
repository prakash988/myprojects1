/*
  This script creates new competition "TEAM-WETTBEWERB EA 198"

  (c) 2016 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


/* Insert new competition "TEAM-WETTBEWERB EA 198" */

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
  40,
  'TEAM-WETTBEWERB EA 198',
  'TEAM-WETTBEWERB EA 198',
  'STSS2016',
  'S',
  to_date('2016-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  2
);

insert into DSC_SALES_COMPETITION (
  COMPETITION_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE
)
values (
  40,
  to_date('2016-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  40001,
  40,
  'STSS2016_A',
  'A'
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  400011,
  40001,
  'Alle',
  'Alle',
  null,
  null,
  null,
  10,
  1
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  4000101,
  40001,
  to_date('2016-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
