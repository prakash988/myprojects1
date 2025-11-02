/**
 * Updates car model contexts
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

/* Rename car models */

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Leon SC SE370.1 3D'
where CAR_MODEL_ID = 19;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'A-SUV SE376'
where CAR_MODEL_ID = 27;


/* Copy configuration from 2013 to 2014 */

delete from LCA_CAR_MODEL_CONTEXT
where YEAR = 2014;

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE,
  SORT_ORDER,
  DATA_SOURCE_TYPE
)
select 
  CAR_MODEL_CONTEXT_ID + 1,
  CAR_MODEL_ID,
  2014,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE,
  SORT_ORDER,
  DATA_SOURCE_TYPE
from LCA_CAR_MODEL_CONTEXT
where (YEAR = 2013);

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE,
  SORT_ORDER,
  DATA_SOURCE_TYPE
)
values (
  505,
  5,
  2014,
  null,
  0,
  null,
  null
);


commit;
