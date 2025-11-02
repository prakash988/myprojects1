/*
  Updates car models

  (c) 2011 Baader Computer, Roman Kunovsky
*/


insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE,
  SORT_ORDER
)
values (
  2004,
  20,
  2012,
  'VB',
  null,
  1,
  null
);

commit;