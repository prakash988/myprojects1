/*
  This script creates new competition "DUEL 2016"

  (c) 2016 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 5 and 100;


/* Insert new competition "VERKÄUFER DUELL 2016 - BESTSELLER X-PERIENCE" */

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
  MASTER_COMPETITION_ID
)
values (
  45,
  'BESTSELLER X-PERIENCE',
  'BESTSELLER X-PERIENCE',
  'SSDX2016',
  'S',
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  5,
  43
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
  45,
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  45001,
  45,
  'SSDX2016_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  45002,
  45,
  'SSDX2016_W',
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
  450011,
  45001,
  'Privatkundengeschäft 0 – 89 Punkte',
  'Gruppe 1',
  'R',
  0,
  89,
  3,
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
  450012,
  45001,
  'Privatkundengeschäft 90 – 149 Punkte',
  'Gruppe 2',
  'R',
  90,
  149,
  3,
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
  450013,
  45001,
  'Privatkundengeschäft 150 – 249 Punkte',
  'Gruppe 3',
  'R',
  150,
  249,
  3,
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
  450014,
  45001,
  'Privatkundengeschäft über 250 Punkte',
  'Gruppe 4',
  'R',
  250,
  999999,
  3,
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
  450021,
  45002,
  'Flottengeschäft',
  'Flotten',
  'W',
  null,
  null,
  3,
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
  4500101,
  45001,
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  4500201,
  45002,
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
