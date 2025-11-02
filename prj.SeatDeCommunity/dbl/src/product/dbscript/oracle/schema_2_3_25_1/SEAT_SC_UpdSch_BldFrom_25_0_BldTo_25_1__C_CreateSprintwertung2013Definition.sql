/*
  This script creates new dealer competition "SPRINTWERTUNG 2013"

  (c) 2013 Baader Computer, Roman Kunovský
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 101;


/* Insert new competition SPRINTWERTUNG 2013 */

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
  15,
  'SPRINTWERTUNG 2013',
  'SPRINTWERTUNG 2013',
  'DS2013',
  'D',
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  102
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  15,
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


/* Dealer evaluation groups */

insert into DSC_DEALER_EVALUATION_GROUP (
  DEALER_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  GROUP_NAME,
  GROUP_CODE,
  NORMALIZED_REFERENCE_VALUE,
  SORT_ORDER
)
values (
  1501,
  15,
  'CSI (Gesamt zufridenheit)',
  'DS2013_01',
  100,
  1
);

insert into DSC_DEALER_EVALUATION_GROUP (
  DEALER_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  GROUP_NAME,
  GROUP_CODE,
  NORMALIZED_REFERENCE_VALUE,
  SORT_ORDER
)
values (
  1502,
  15,
  'Vorstellung KD-Berater',
  'DS2013_02',
  100,
  2
);

insert into DSC_DEALER_EVALUATION_GROUP (
  DEALER_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  GROUP_NAME,
  GROUP_CODE,
  NORMALIZED_REFERENCE_VALUE,
  SORT_ORDER
)
values (
  1503,
  15,
  'Aktives Probefahrtangebot',
  'DS2013_03',
  100,
  3
);



/* Dealer evaluation periods */

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1503,
  15,
  'März',
  'Mar',
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  0
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1504,
  15,
  'April',
  'Apr',
  to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1505,
  15,
  'Mai',
  'Mai',
  to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1506,
  15,
  'Juni',
  'Jun',
  to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1507,
  15,
  'Juli',
  'Jul',
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1508,
  15,
  'August',
  'Aug',
  to_date('2013-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1509,
  15,
  'September',
  'Sep',
  to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1510,
  15,
  'Oktober',
  'Okt',
  to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1511,
  15,
  'November',
  'Nov',
  to_date('2013-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  1512,
  15,
  'Dezember',
  'Dez',
  to_date('2013-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);


/* Dealer group definitions */

insert into DSC_DEALER_GROUP_DEF (
  DEALER_GROUP_DEF_ID,
  COMPETITION_ID,
  DEALER_GROUP_NAME,
  DEALER_GROUP_SHORT_NAME,
  DEALER_GROUP_CODE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_DEALER_COUNT,
  TOP_DEALER_MIN_POINTS
)
values (
  1501,
  15,
  'Alle Händler',
  'Alle Händler',
  'DS2013_1',
  null,
  null,
  10,
  0
);



commit;