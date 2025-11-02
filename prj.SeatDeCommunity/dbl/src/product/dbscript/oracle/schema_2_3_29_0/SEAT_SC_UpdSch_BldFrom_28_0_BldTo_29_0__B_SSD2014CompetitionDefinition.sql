/*
  This script creates new duel competition "VERKÄUFER DUELL 2014"

  (c) 2014 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 4 and 100;


/* Insert new competition "VERKÄUFER DUELL 2014" */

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
  22,
  'VERKÄUFER DUELL 2014',
  'VERKÄUFER DUELL 2014',
  'SSD2014',
  'S',
  to_date('2014-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  4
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
  22,
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-09 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-09 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  22001,
  22,
  'SSD2014_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  22002,
  22,
  'SSD2014_W',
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
  220011,
  22001,
  'Händlergruppe 1: Jahresabsatzziel zwischen 0 und 99',
  'EK Gr.1',
  'R',
  0,
  99,
  30,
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
  220012,
  22001,
  'Händlergruppe 2: Jahresabsatzziel zwischen 100 und 149',
  'EK Gr.2',
  'R',
  100,
  149,
  30,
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
  220013,
  22001,
  'Händlergruppe 3: Jahresabsatzziel zwischen 150 und 299',
  'EK Gr.3',
  'R',
  150,
  299,
  30, 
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
  220014,
  22001,
  'Händlergruppe 4: Jahresabsatzziel zwischen 300 und 999',
  'EK Gr.4',
  'R',
  300,
  99999,
  30,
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
  220021,
  22002,
  'Verkäufer Großkunden: Jahresabsatzziel alle',
  'GK Gr.1',
  'W',
  null,
  null,
  15,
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
  2200101,
  22001,
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-09 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
  2200201,
  22002,
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-09 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  8,
  22,
  'I',
  'VERKÄUFER DUELL 2014'
);

commit;
