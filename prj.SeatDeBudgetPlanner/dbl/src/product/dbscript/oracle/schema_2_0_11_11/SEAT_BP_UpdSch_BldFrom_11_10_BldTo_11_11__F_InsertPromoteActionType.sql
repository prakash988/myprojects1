/*
  Inserts new promote action type "Boni"

  (c) 2020 Baader Computer
*/

insert into LPA_PROMOTE_ACTION_TYPE (
  PROMOTE_ACTION_TYPE_ID,
  PROMOTE_ACTION_TYPE_GROUP_ID,
  PROMOTE_ACTION_TYPE_CODE,
  PROMOTE_ACTION_TYPE_NAME,
  BUDGET_STRATEGY_TYPE,
  external_action_type,
  default_data_source_type,
  default_sales_type,
  sort_order
)
values (
  13,
  1,
  'C_001_03',
  'Boni',
  'P',
  'I',
  'AK',
  'D',
  3
);

commit;