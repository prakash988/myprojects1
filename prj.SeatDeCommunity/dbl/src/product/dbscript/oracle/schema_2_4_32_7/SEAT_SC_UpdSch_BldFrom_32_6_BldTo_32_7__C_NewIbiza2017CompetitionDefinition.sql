/*
  This script creates new summer competition "New Ibiza"

  (c) 2017 Baader Computer, Simon Kohout
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


/* Insert new competition NEW IBIZA 2017 */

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
  49,
  'START WINNING',
  'IBIZA NEU (KJ1)',
  'SNI2017',
  'S',
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-09-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  2
);

insert into DSC_SALES_COMPETITION (
  COMPETITION_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  49,
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  null
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  49001,
  49,
  'SNI2017_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  49002,
  49,
  'SNI2017_W',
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  490011,
  49001,
  'VK Einzelkunden ñ Gruppe S',
  'EK1',
  'R',
  0,
  99,
  5,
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  490012,
  49001,
  'VK Einzelkunden ñ Gruppe M',
  'EK2',
  'R',
  100,
  499,
  5,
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  490013,
  49001,
  'VK Einzelkunden ñ Gruppe L1',
  'EK3',
  'R',
  500,
  999,
  5,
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  490014,
  49001,
  'VK Einzelkunden ñ Gruppe L2',
  'EK4',
  'R',
  1000,
  99999,
  5,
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
  TOP_SALESMEN_MIN_POINTS
)
values (
  490021,
  49002,
  'Verk‰ufer Groﬂkunden',
  'GK',
  'W',
  null,
  null,
  5,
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
  4900101,
  49001,
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  null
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
  4900201,
  49002,
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  null
);


commit;
