/*
  Updates car models

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL_CONTEXT
set PLANNING_INSTRUMENT_TYPE = null
where CAR_MODEL_ID in (19, 21) and (YEAR = 2013);

commit;
