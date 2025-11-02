/*
  This script creates new salesman competition "CLUB 2015"

  (c) 2014 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2015 */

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
  23,
  'CLUB 2015',
  'CLUB 2015',
  'C2015',
  'C',
  to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  23,
  to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  23001,
  23,
  'C2015_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  23002,
  23,
  'C2015_W',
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
  230011,
  23001,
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
  230021,
  23002,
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
 2300101,
 23001,
 to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300102,
 23001,
 to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300103,
 23001,
 to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300104,
 23001,
 to_date('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300201,
 23002,
 to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300202,
 23002,
 to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300203,
 23002,
 to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 2300204,
 23002,
 to_date('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
