/*
  This script creates new salesman competition "CLUB 2013"

  (c) 2013 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2013 */

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_SHORT_NAME,
  COMPETITION_CODE,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_ACTIVE,
  SORT_ORDER
)
values (
  10,
  'CLUB 2013',
  'CLUB 2013',
  'C2013',
  'C',
  to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  SALESMAN_REG_END_DATE
)
values (
  10,
  to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  10001,
  10,
  'C2013_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  10002,
  10,
  'C2013_W',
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
  100011,
  10001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  10,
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
  100021,
  10002,
  'Verkäufer Großkunden',
  'GK',
  'W',
  null,
  null,
  2,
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
 1000101,
 10001,
 to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1000102,
 10001,
 to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1000103,
 10001,
 to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1000201,
 10002,
 to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1000202,
 10002,
 to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1000203,
 10002,
 to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;