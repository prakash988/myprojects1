/*
  This script creates new dealer competition "Dealer Award 2015"

  (c) 2015 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 100;


/* Insert new competition DEALER 2015 */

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
  24,
  'KONSTANZWERTUNG 2015',
  'KONSTANZWERTUNG 2015',
  'A2015',
  'A',
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  101
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  24,
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  2401,
  24,
  'CSI: Gesamtzufriedenheit',
  'A2015_01',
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
  2402,
  24,
  'SSI: Vorstellung Kundendienst-Berater',
  'A2015_02',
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
  2403,
  24,
  'SSI: Aktives Probefahrtangebot',
  'A2015_03',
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
  2404,
  24,
  'April',
  'Apr',
  to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2405,
  24,
  'Mai',
  'Mai',
  TO_DATE('2015-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2406,
  24,
  'Juni',
  'Jun',
  TO_DATE('2015-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2407,
  24,
  'Juli',
  'Jul',
  to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2408,
  24,
  'August',
  'Aug',
  TO_DATE('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2409,
  24,
  'September',
  'Sep',
  TO_DATE('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2410,
  24,
  'Oktober',
  'Okt',
  TO_DATE('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2411,
  24,
  'November',
  'Nov',
  to_date('2015-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2412,
  24,
  'Dezember',
  'Dez',
  to_date('2015-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2401,
  24,
  'Wertungsgruppe 1: 0-89 AK',
  'Gruppe 1',
  'A2015_1',
  0,
  89,
  10,
  0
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
  2402,
  24,
  'Wertungsgruppe 2: 90-149 AK',
  'Gruppe 2',
  'A2015_2',
  90,
  149,
  10,
  0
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
  2403,
  24,
  'Wertungsgruppe 3: 150-249 AK',
  'Gruppe 3',
  'A2015_3',
  150,
  249,
  10,
  0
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
  2404,
  24,
  'Wertungsgruppe 4: ab 250 AK',
  'Gruppe 4',
  'A2015_4',
  250,
  99999,
  10,
  0
);

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 101;


/* Insert new competition SPRINTWERTUNG 2014 */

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
  25,
  'AUFSTEIGERWERTUNG 2015',
  'AUFSTEIGERWERTUNG 2015',
  'DS2015',
  'D',
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  102
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  25,
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  2501,
  25,
  'CSI (Gesamt zufridenheit)',
  'DS2015_01',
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
  2502,
  25,
  'Vorstellung KD-Berater',
  'DS2015_02',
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
  2503,
  25,
  'Aktives Probefahrtangebot',
  'DS2015_03',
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
  2503,
  25,
  'März',
  'Mar',
  to_date('2015-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2504,
  25,
  'April',
  'Apr',
  to_date('2015-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2505,
  25,
  'Mai',
  'Mai',
  to_date('2015-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2506,
  25,
  'Juni',
  'Jun',
  to_date('2015-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2507,
  25,
  'Juli',
  'Jul',
  to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2508,
  25,
  'August',
  'Aug',
  to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2509,
  25,
  'September',
  'Sep',
  to_date('2015-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2510,
  25,
  'Oktober',
  'Okt',
  to_date('2015-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2511,
  25,
  'November',
  'Nov',
  to_date('2015-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2512,
  25,
  'Dezember',
  'Dez',
  to_date('2015-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  2501,
  25,
  'Alle Händler',
  'Alle Händler',
  'DS2015_1',
  null,
  null,
  10,
  0
);

commit;