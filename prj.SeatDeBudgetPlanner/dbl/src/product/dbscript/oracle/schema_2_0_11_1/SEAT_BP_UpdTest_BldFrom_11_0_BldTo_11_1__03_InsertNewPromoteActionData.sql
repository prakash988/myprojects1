/*
  Inserts new test promote action

  (c) 2019 Baader Computer, Roman Kunovsky
*/

insert into DPA_PROMOTE_ACTION (
  PROMOTE_ACTION_ID,
  PROMOTE_ACTION_CODE,
  PROMOTE_ACTION_NAME,
  PROMOTE_ACTION_TYPE,
  PLANNING_YEAR_ID,
  VALID_SINCE,
  VALID_UNTIL,
  DATA_SOURCE_TYPE,
  VOLUME_BASIS_VERSION_ID,
  CREATED_BY,
  CREATED_AT,
  CHANGED_BY,
  CHANGED_AT
)
values (
  1,
  '2019-0001',
  'Test action #1',
  'S',
  19,
  to_date('2019-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  'AK',
  193011,
  1,
  to_date('2019-07-30 13:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  1,
  to_date('2019-07-30 13:15:00', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DPA_PA_CAR_MODEL (
  PROMOTE_ACTION_CAR_MODEL_ID,
  PROMOTE_ACTION_ID,
  CAR_MODEL_ID,
  INCLUDED
)
values (
  101,
  1,
  4,
  0
);

insert into DPA_PA_CAR_MODEL (
  PROMOTE_ACTION_CAR_MODEL_ID,
  PROMOTE_ACTION_ID,
  CAR_MODEL_ID,
  INCLUDED
)
values (
  102,
  1,
  7,
  0
);


insert into DPA_PA_CUSTOMER_CATEGORY (
  PA_CUSTOMER_CATEGORY_ID,
  PROMOTE_ACTION_ID,
  CUSTOMER_CATEGORY_ID,
  INCLUDED
)
values (
  101,
  1,
  10,
  1
);

update DSY_SYS_CONFIGURATION
set NEXT_PROMOTE_ACTION_NUMBER = 2;

commit;