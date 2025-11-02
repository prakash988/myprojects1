/*
  This script creates new salesman competition "CLUB 2012"

  (c) 2012 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2012 */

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
  7,
  'CLUB 2012',
  'CLUB 2012',
  'C2012',
  'C',
  to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  7,
  to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  7001,
  7,
  'C2012_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  7002,
  7,
  'C2012_W',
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
  TOP_SALESMEN_COUNT
)
values (
  70011,
  7001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  10
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT
)
values (
  70021,
  7002,
  'Verkäufer Großkunden',
  'GK',
  'W',
  null,
  null,
  2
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
 700101,
 7001,
 to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 700102,
 7001,
 to_date('2012-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 700103,
 7001,
 to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 700201,
 7002,
 to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 700202,
 7002,
 to_date('2012-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 700203,
 7002,
 to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;