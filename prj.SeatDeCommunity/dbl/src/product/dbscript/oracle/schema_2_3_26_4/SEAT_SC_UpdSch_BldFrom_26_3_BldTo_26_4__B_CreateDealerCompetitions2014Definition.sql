/*
  This script creates new dealer competition "Dealer Award 2014"

  (c) 2014 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 100;


/* Insert new competition DEALER 2014 */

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
  18,
  'KONSTANZWERTUNG 2014',
  'KONSTANZWERTUNG 2014',
  'A2014',
  'A',
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  101
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  18,
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  1801,
  18,
  'CSI: Gesamtzufriedenhei',
  'A2014_01',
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
  1802,
  18,
  'SSI: Vorstellung Kundendienst-Berater',
  'A2014_02',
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
  1803,
  18,
  'SSI: Aktives Probefahrtangebot',
  'A2014_03',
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
  1804,
  18,
  'April',
  'Apr',
  to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1805,
  18,
  'Mai',
  'Mai',
  TO_DATE('2014-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1806,
  18,
  'Juni',
  'Jun',
  TO_DATE('2014-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1807,
  18,
  'Juli',
  'Jul',
  to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1808,
  18,
  'August',
  'Aug',
  TO_DATE('2014-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1809,
  18,
  'September',
  'Sep',
  TO_DATE('2014-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1810,
  18,
  'Oktober',
  'Okt',
  TO_DATE('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1811,
  18,
  'November',
  'Nov',
  to_date('2014-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1812,
  18,
  'Dezember',
  'Dez',
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1801,
  18,
  'Wertungsgruppe 1: 0-89 AK',
  'Gruppe 1',
  'A2014_1',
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
  1802,
  18,
  'Wertungsgruppe 2: 90-149 AK',
  'Gruppe 2',
  'A2014_2',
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
  1803,
  18,
  'Wertungsgruppe 3: 150-249 AK',
  'Gruppe 3',
  'A2014_3',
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
  1804,
  18,
  'Wertungsgruppe 4: ab 250 AK',
  'Gruppe 4',
  'A2014_4',
  250,
  99999,
  3,
  225
);

update DSC_DEALER_GROUP_DEF 
set TOP_DEALER_COUNT = 10, TOP_DEALER_MIN_POINTS = 0
where COMPETITION_ID = 18;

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
  19,
  'AUFSTEIGERWERTUNG 2014',
  'AUFSTEIGERWERTUNG 2014',
  'DS2014',
  'D',
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  102
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  19,
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  1901,
  19,
  'CSI (Gesamt zufridenheit)',
  'DS2014_01',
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
  1902,
  19,
  'Vorstellung KD-Berater',
  'DS2014_02',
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
  1903,
  19,
  'Aktives Probefahrtangebot',
  'DS2014_03',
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
  1903,
  19,
  'März',
  'Mar',
  to_date('2014-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1904,
  19,
  'April',
  'Apr',
  to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1905,
  19,
  'Mai',
  'Mai',
  to_date('2014-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1906,
  19,
  'Juni',
  'Jun',
  to_date('2014-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1907,
  19,
  'Juli',
  'Jul',
  to_date('2014-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1908,
  19,
  'August',
  'Aug',
  to_date('2014-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1909,
  19,
  'September',
  'Sep',
  to_date('2014-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1910,
  19,
  'Oktober',
  'Okt',
  to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1911,
  19,
  'November',
  'Nov',
  to_date('2014-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1912,
  19,
  'Dezember',
  'Dez',
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  1901,
  19,
  'Alle Händler',
  'Alle Händler',
  'DS2014_1',
  null,
  null,
  10,
  0
);

commit;