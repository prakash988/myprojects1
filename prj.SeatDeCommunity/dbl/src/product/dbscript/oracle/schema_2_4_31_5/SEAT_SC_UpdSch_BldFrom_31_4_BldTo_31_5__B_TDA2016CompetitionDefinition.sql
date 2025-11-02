/*
  This script creates new dealer competitions "TOP Dealer Award 2016"

  (c) 2016 Baader Computer, Roman Kunovský
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 100;


/* Insert new competition KONSTANZWERTUNG 2016 */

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
  41,
  'KONSTANZWERTUNG 2016',
  'KONSTANZWERTUNG 2016',
  'A2016',
  'A',
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  101
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  41,
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  4101,
  41,
  'CSI: allgemeine Zufriedenheit',
  'A2016_01',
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
  4102,
  41,
  'CSS: Indexwert zur Rechnungserklärung',
  'A2016_02',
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
  4103,
  41,
  'CSS: Aktives Probefahrtangebot',
  'A2016_03',
  100,
  3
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
  4104,
  41,
  'CSS: Loyalität und Wiederkauf',
  'A2016_04',
  100,
  4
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
  4104,
  41,
  'April',
  'Apr',
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4105,
  41,
  'Mai',
  'Mai',
  TO_DATE('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4106,
  41,
  'Juni',
  'Jun',
  TO_DATE('2016-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4107,
  41,
  'Juli',
  'Jul',
  to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4108,
  41,
  'August',
  'Aug',
  TO_DATE('2016-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4109,
  41,
  'September',
  'Sep',
  TO_DATE('2016-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4101,
  41,
  'Gruppe 1: 0-89',
  'Gruppe 1',
  'A2016_1',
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
  4102,
  41,
  'Gruppe 2: 90-149',
  'Gruppe 2',
  'A2016_2',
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
  4103,
  41,
  'Gruppe 3: 150-249',
  'Gruppe 3',
  'A2016_3',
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
  4104,
  41,
  'Gruppe 4: ab 250',
  'Gruppe 4',
  'A2016_4',
  250,
  99999,
  10,
  0
);



update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER > 101;


/* Insert new competition AUFSTEIGERWERTUNG 2016 */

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
  42,
  'AUFSTEIGERWERTUNG 2016',
  'AUFSTEIGERWERTUNG 2016',
  'DS2016',
  'D',
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  102
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  42,
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  4201,
  42,
  'CSI: allgemeine Zufriedenheit',
  'DS2016_01',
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
  4202,
  42,
  'CSS: Indexwert zur Rechnungserklärung',
  'DS2016_02',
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
  4203,
  42,
  'CSS: Aktives Probefahrtangebot',
  'DS2016_03',
  100,
  3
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
  4204,
  42,
  'CSS: Loyalität und Wiederkauf',
  'DS2016_04',
  100,
  4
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
  4203,
  42,
  'März',
  'Mar',
  to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4204,
  42,
  'April',
  'Apr',
  to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4205,
  42,
  'Mai',
  'Mai',
  to_date('2016-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4206,
  42,
  'Juni',
  'Jun',
  to_date('2016-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4207,
  42,
  'Juli',
  'Jul',
  to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4208,
  42,
  'August',
  'Aug',
  to_date('2016-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4209,
  42,
  'September',
  'Sep',
  to_date('2016-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  4201,
  42,
  'Alle Händler',
  'Alle Händler',
  'DS2016_1',
  null,
  null,
  10,
  0
);

commit;