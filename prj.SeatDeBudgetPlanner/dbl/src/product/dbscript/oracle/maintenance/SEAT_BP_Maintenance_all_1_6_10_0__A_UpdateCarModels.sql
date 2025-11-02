/*
  Updates car models

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL
set CAR_MODEL_CODE = 'KG3'
where CAR_MODEL_ID = 25;

delete from LCA_CAR_MODEL_CONTEXT
where CAR_MODEL_ID = 25 and PLANNING_INSTRUMENT_TYPE is not null;

update LCA_CAR_MODEL_CONTEXT
set ACTIVE = 1, SORT_ORDER = null
where CAR_MODEL_ID = 25 and PLANNING_INSTRUMENT_TYPE is null;


commit;