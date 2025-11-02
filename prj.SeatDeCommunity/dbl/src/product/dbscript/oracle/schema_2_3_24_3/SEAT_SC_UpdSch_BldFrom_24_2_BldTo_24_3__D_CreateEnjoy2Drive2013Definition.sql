/*
  This script creates new salesman competition "Enjoy2Drive 2013"

  (c) 2013 Baader Computer, Roman Kunovský
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


/* Insert new competition ENJOY2DRIVE 2013 */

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
  12,
  'ENJOY2DRIVE 2013',
  'ENJOY2DRIVE 2013',
  'SE2D2013',
  'S',
  to_date('2013-01-31 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1,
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
  12,
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  12001,
  12,
  'SE2D2013_R',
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
  120011,
  12001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  1,
  1
);

commit;