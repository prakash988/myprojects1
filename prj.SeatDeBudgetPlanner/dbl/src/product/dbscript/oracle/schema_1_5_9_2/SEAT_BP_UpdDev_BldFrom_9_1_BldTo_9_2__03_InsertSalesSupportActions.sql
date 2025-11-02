/*
  Creates new sales support actions

  (c) 2011 Baader Computer, Roman Kunovsky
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
  400000793,
  '110910FarbeTchibo',
  '2011: Tchibo Kooperation Farb GS 09-10',
  'B',
  '6J1;6J5;6J8',
  'PRIVAT',
  to_date('2011-09-01', 'yyyy-mm-dd'),
  to_date('2012-03-31', 'yyyy-mm-dd'),
  'VKH',
  'S'
);

insert into ESR_GS_ACTION_DEF (
  GS_ACTION_DEF_ID,
  ACTION_NAME,
  EXTERNAL_GS_ACTION_DEF_ID
)
values (
  1,
  '110910FarbeTchibo',
  400000793
);


/* 3301 */

insert into DPL_PS_SS_ACTION (
  PS_SS_ACTION_ID,
  PLANNING_SHEET_ID,
  GS_ACTION_DEF_ID,
  ACTION_NAME,
  ACTION_START_DATE,
  ACTION_END_DATE,
  VALUE_CONTEXT_TYPE,
  SORT_ORDER
)
values (
  2,
  3301,
  1,
  null,
  null,
  null,
  null,
  2
);



commit;
