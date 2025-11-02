/*
  This script creates new salesman competition 

  (c) 2011 Baader Computer, Roman Kunovsky
*/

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
  6,
  'ENDSPURT 2011',
  'ENDSPURT 2011',
  'SDEC2011',
  'S',
  to_date('2011-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1,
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
  6,
  to_date('2011-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  6001,
  6,
  'SDEC2011_R',
  'R'
);


insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT
)
values (
  60011,
  6001,
  'Händlergruppe 1: Jahresabsatzziel zwischen 0 und 99',
  'EK Gr.1',
  'R',
  0,
  99,
  10
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT
)
values (
  60012,
  6001,
  'Händlergruppe 2: Jahresabsatzziel zwischen 100 und 149',
  'EK Gr.2',
  'R',
  100,
  149,
  10
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT
)
values (
  60013,
  6001,
  'Händlergruppe 3: Jahresabsatzziel zwischen 150 und 299',
  'EK Gr.3',
  'R',
  150,
  299,
  10
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT
)
values (
  60014,
  6001,
  'Händlergruppe 4: Jahresabsatzziel zwischen 300 und 999',
  'EK Gr.4',
  'R',
  300,
  99999,
  10
);

commit;