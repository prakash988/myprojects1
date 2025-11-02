/*
  This script creates new dealer competition "Dealer Award 2013"

  (c) 2013 Baader Computer, Roman Kunovský
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 100;


/* Insert new competition DEALER 2013 */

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
  14,
  'HÄNDLER AWARD 2013',
  'HÄNDLER AWARD 2013',
  'A2013',
  'A',
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  101
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  14,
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
  1401,
  14,
  'CSI (Gesamt zufridenheit "After Sales")',
  'A2013_01',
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
  1402,
  14,
  'Vorstellung KD-Berater (Q21 aus "Sales")',
  'A2013_02',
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
  1403,
  14,
  'Aktives Probefahrtangebot (Q7 aus "Sales")',
  'A2013_03',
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
  PERIOD_END_DATE
)
values (
  1404,
  14,
  'April',
  'Apr',
  to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1405,
  14,
  'Mai',
  'Mai',
  to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1406,
  14,
  'Juni',
  'Jun',
  to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1407,
  14,
  'Juli',
  'Jul',
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1408,
  14,
  'August',
  'Augl',
  to_date('2013-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1409,
  14,
  'September',
  'Sep',
  to_date('2013-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1410,
  14,
  'Oktober',
  'Okt',
  to_date('2013-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1411,
  14,
  'November',
  'Nov',
  to_date('2013-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE
)
values (
  1412,
  14,
  'Dezember',
  'Dez',
  to_date('2013-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  1401,
  14,
  'Händlergruppe 1: 0-89 AK',
  'Händler Gruppe 1',
  'A2013_1',
  0,
  89,
  3,
  225
);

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
  1402,
  14,
  'Händlergruppe 2: 90-149 AK',
  'Händler Gruppe 2',
  'A2013_2',
  90,
  149,
  3,
  225
);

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
  1403,
  14,
  'Händlergruppe 3: 150-249 AK',
  'Händler Gruppe 3',
  'A2013_3',
  150,
  249,
  3,
  225
);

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
  1404,
  14,
  'Händlergruppe 4: ab 250 AK',
  'Händler Gruppe 4',
  'A2013_4',
  250,
  99999,
  3,
  225
);


commit;