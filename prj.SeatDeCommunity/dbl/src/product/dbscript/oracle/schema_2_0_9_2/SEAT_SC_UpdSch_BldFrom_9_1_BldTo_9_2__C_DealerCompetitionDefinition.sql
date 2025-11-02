/*
  Definition of the dealer competitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_ACTIVE,
  SORT_ORDER
)
values (
  4,
  'HÄNDLER AWARD 2011',
  'A2011',
  null,
  'A',
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1,
  101
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  4,
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);



insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_ACTIVE,
  SORT_ORDER
)
values (
  5,
  'SPRINTWERTUNG TERTIAL 1',
  'DT12011',
  null,
  'D',
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1,
  102
);

insert into DSC_DEALER_COMPETITION (
  COMPETITION_ID,
  SALE_REPORTING_START_DATE,
  SALE_REPORTING_END_DATE
)
values (
  5,
  to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
