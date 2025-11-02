/*
  This script creates new salesman competition "ENJOY2DRIVE 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


/* Insert new competition ENJOY2DRIVE 2014 */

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
  17,
  'ENJOY2DRIVE 2014',
  'ENJOY2DRIVE 2014',
  'SE2D2014',
  'S',
  to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-04-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  2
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
  17,
  to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  17001,
  17,
  'SE2D2014_R',
  'R'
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
  170011,
  17001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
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
 1700101,
 17001,
 to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-02-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2014-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  5,
  17,
  'I',
  'ENJOY2DRIVE 2014'
);


commit;
