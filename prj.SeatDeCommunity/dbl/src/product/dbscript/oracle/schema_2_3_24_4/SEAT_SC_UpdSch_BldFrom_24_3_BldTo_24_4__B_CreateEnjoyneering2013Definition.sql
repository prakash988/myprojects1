/*
  This script creates new salesman competition "Enjoyneering 2013"

  (c) 2012 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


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
  11,
  'ENJOYNEERING 2013',
  'ENJOYNEERING 2013',
  'SE2013',
  'S',
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  11,
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  11001,
  11,
  'SE2013_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  11002,
  11,
  'SE2013_W',
  'W'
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
  110011,
  11001,
  'H‰ndlergruppe 1: AKís zwischen 0 und 99',
  'EK Gr.1',
  'R',
  0,
  99,
  4,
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
  110012,
  11001,
  'H‰ndlergruppe 2: AKís zwischen 100 und 149',
  'EK Gr.2',
  'R',
  100,
  149,
  4,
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
  110013,
  11001,
  'H‰ndlergruppe 3: AKís zwischen 150 und 299',
  'EK Gr.3',
  'R',
  150,
  299,
  4,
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
  110014,
  11001,
  'H‰ndlergruppe 4: AKísl zwischen 300 und 999',
  'EK Gr.4',
  'R',
  300,
  99999,
  4,
  1
);

/* business salesman group */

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
  110021,
  11002,
  'Verk‰ufer Groﬂkunden: AKís alle',
  'GK Gr.1',
  'W',
  null,
  null,
  4,
  1
);

commit;