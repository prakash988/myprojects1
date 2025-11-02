/*
  This script insert intos/updates default data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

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
  401,
  4,
  'Januar',
  'Jan',
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  402,
  4,
  'Februar',
  'Feb',
  to_date('2011-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  403,
  4,
  'März',
  'Mar',
  to_date('2011-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  404,
  4,
  'April',
  'Apr',
  to_date('2011-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  405,
  4,
  'Mai',
  'Mai',
  to_date('2011-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  406,
  4,
  'Juni',
  'Jun',
  to_date('2011-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  407,
  4,
  'Juli',
  'Jul',
  to_date('2011-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  408,
  4,
  'August',
  'Augl',
  to_date('2011-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  409,
  4,
  'September',
  'Sep',
  to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  410,
  4,
  'Oktober',
  'Okt',
  to_date('2011-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  411,
  4,
  'November',
  'Nov',
  to_date('2011-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  412,
  4,
  'Dezember',
  'Dez',
  to_date('2011-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  401,
  4,
  'Kundenzufriedenheit: CSS Sales Gesamtergebnis',
  'A2011_01',
  1020,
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
  402,
  4,
  'Kundenzufriedenheit: CSS Sales Aktives Anbieten Probefahrt',
  'A2011_02',
  720,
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
  403,
  4,
  'Kundenzufriedenheit: CSI After Sales Gesamtergebnis',
  'A2011_03',
  1200,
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
  404,
  4,
  'Vertriebsergebnisse: Zielerreichung je Monat (alle Modelle)',
  'A2011_04',
  null,
  4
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
  405,
  4,
  'Vertriebsergebnisse: Zielerreichung Ibiza ST Kombi',
  'A2011_05',
  null,
  5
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
  406,
  4,
  'Vertriebsergebnisse: Zielerreichung Exeo + Exeo ST Kombi',
  'A2011_06',
  null,
  6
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
  407,
  4,
  '??? The name has to be specify ???',
  'A2011_07',
  null,
  7
);


/* Dealer group definitions */

insert into DSC_DEALER_GROUP_DEF (
  DEALER_GROUP_DEF_ID,
  COMPETITION_ID,
  DEALER_GROUP_NAME,
  DEALER_GROUP_SHORT_NAME,
  DEALER_GROUP_CODE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  401,
  4,
  'Händlergruppe 1: Jahresabsatzziel zwischen 50 und 149',
  'Händler Gruppe 1',
  'A2011_1',
  50,
  149
);

insert into DSC_DEALER_GROUP_DEF (
  DEALER_GROUP_DEF_ID,
  COMPETITION_ID,
  DEALER_GROUP_NAME,
  DEALER_GROUP_SHORT_NAME,
  DEALER_GROUP_CODE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  402,
  4,
  'Händlergruppe 2: Jahresabsatzziel zwischen 150 und 249',
  'Händler Gruppe 2',
  'A2011_2',
  150,
  249
);

insert into DSC_DEALER_GROUP_DEF (
  DEALER_GROUP_DEF_ID,
  COMPETITION_ID,
  DEALER_GROUP_NAME,
  DEALER_GROUP_SHORT_NAME,
  DEALER_GROUP_CODE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  403,
  4,
  'Händlergruppe 3: Jahresabsatzziel 250 und mehr',
  'Händler Gruppe 3',
  'A2011_3',
  250,
  999
);

commit;