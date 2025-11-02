/*
  This script creates new salesman competition "Enjoy2Drive 2013"

  (c) 2013 Baader Computer, Roman Kunovský
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 3 and 100;


/* Insert new competition ENJOY2DRIVE 2013 */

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
  13,
  'URBAN CHALLENGE 2013',
  'URBAN CHALLENGE 2013',
  'SUCH2013',
  'S',
  to_date('2013-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  3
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
  13,
  to_date('2013-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  13001,
  13,
  'SUCH2013_R',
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
  130011,
  13001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  2,
  1
);

commit;