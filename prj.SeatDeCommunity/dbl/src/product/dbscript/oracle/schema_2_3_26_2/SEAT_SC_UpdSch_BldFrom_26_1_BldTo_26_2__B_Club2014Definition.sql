/*
  This script creates new salesman competition "CLUB 2014"

  (c) 2013 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2014 */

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
  16,
  'CLUB 2014',
  'CLUB 2014',
  'C2014',
  'C',
  to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  16,
  to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  16001,
  16,
  'C2014_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  16002,
  16,
  'C2014_W',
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
  160011,
  16001,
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
  160021,
  16002,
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
 1600101,
 16001,
 to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600102,
 16001,
 to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600103,
 16001,
 to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600104,
 16001,
 to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600201,
 16002,
 to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600202,
 16002,
 to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600203,
 16002,
 to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1600204,
 16002,
 to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
