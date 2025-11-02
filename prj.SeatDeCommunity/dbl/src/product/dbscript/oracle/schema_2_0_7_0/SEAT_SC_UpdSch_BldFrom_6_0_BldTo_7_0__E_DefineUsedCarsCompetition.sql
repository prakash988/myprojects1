/*
  This script defines used cars sales competition

  (c) 2010 Baader Computer, Roman Kunovsky
*/

insert into DSC_SALES_COMPETITION (
  SALES_COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALE_EVALUATION_ACTIVE
)
values (
  3,
  'GEBRAUCHTWAGEN 2011',
  'SUC2011',
  null,
  'S',
  to_date('2010-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  SALES_COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  3001,
  3,
  'SUC2011_UC',
  'U'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  30011,
  3001,
  'Gebrauchtwagenverkäufer',
  null,
  null,
  null
);

commit;