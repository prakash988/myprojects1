/*
  Creates new external GS actions

  (c) 2012 Baader Computer, Roman Kunovsky
*/

insert into TPL_GS_ACTION_DEF (
  GS_ACTION_DEF_ID,
  GS_KIND,
  ACTION_NAME,
  ACTION_STATE,
  CAR_MODEL_CODE_LIST,
  CUSTOMER_CATEGORY_LIST,
  ACTION_START_DATE,
  ACTION_END_DATE,
  REPORT_GROUP,
  VALUE_CONTEXT_TYPE
)
values (
  1,
  '111012AE25JahreNEU',
  '2011: 25 Jahre SEAT D AE Prämie 10-12 NEU',
  'B',
  '6J1;6J5;6J8;1P1;5P1;5P5;5P8;3R2;3R5',
  'PRIVAT;SERVICEP',
  to_date('2012-01-15', 'yyyy-mm-dd'),
  to_date('2012-05-15', 'yyyy-mm-dd'),
  'VKH',
  'S'
);

insert into TPL_GS_ACTION_DEF (
  GS_ACTION_DEF_ID,
  GS_KIND,
  ACTION_NAME,
  ACTION_STATE,
  CAR_MODEL_CODE_LIST,
  CUSTOMER_CATEGORY_LIST,
  ACTION_START_DATE,
  ACTION_END_DATE,
  REPORT_GROUP,
  VALUE_CONTEXT_TYPE
)
values (
  2,
  '110609AEF95',
  '2011: Fußball Mailing Fortuna Düsseldorf 06-09',
  'B',
  '6J1;6J5;6J8;1P1;5P1;5P5;5P8;3R2;3R5;710',
  'PRIVAT',
  to_date('2012-01-15', 'yyyy-mm-dd'),
  to_date('2012-05-15', 'yyyy-mm-dd'),
  'VKH',
  'S'
);

commit;
