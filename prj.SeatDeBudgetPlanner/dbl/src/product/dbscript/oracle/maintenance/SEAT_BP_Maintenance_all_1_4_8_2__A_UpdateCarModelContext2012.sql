/**
 * Updates car model contexts
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE
)
values (
  2005,
  20,
  2012,
  'VFC',
  1
);

update LCA_CAR_MODEL_CONTEXT
set PLANNING_INSTRUMENT_TYPE = null
where CAR_MODEL_CONTEXT_ID = 103;

commit;
