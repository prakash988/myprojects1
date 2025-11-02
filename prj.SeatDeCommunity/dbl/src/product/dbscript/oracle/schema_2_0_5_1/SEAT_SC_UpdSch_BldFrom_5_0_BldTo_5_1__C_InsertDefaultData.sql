/*
  This script inserts default data

  (c) 2010 Baader Computer, Roman Kunovsky
*/

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE
)
values (
  1,
  'A1',
  1
);

insert into DSC_SALES_COMPETITION (
  SALES_COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  CAR_REGISTRATION_START_DATE,
  CAR_REGISTRATION_END_DATE
)
values (
  1,
  'CLUB 2011',
  'C2011',
  null,
  'C',
  to_date('2010-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALES_COMPETITION (
  SALES_COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  CAR_REGISTRATION_START_DATE,
  CAR_REGISTRATION_END_DATE
)
values (
  2,
  'FRÜHJAHRSWETTBEWERB 2011',
  'S2011',
  null,
  'C',
  to_date('2010-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
