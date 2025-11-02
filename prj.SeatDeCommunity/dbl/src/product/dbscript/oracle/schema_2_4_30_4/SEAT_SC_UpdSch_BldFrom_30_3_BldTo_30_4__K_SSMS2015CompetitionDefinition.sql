/*
  This script creates new summer competition "BEST-SELLER SEPTEMBER (IBIZA CONNECT)"

  (c) 2015 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 5 and 100;


/* Insert new competition "BEST-SELLER SEPTEMBER (IBIZA CONNECT)" */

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
  34,
  'BEST-SELLER SEPTEMBER (IBIZA CONNECT)',
  'BEST-SELLER SEPTEMBER (IBIZA CONNECT)',
  'SSMS2015',
  'S',
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-10-04 05:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  5,
  26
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
  34,
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  34001,
  34,
  'SSMS2015_R',
  'R'
);


/* private salesman group */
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
  340011,
  34001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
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
  3400101,
  34001,
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
