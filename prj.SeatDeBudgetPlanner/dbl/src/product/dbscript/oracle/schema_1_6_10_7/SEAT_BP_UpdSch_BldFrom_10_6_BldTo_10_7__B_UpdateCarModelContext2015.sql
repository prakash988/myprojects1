/*
  Updates of the car model context for 2015

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Insert new car models */

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  28,
  'Ibiza SUV SE276',
  'X28',
  0,
  39
);


/* Copy configuration from 2012 to 2013 */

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
  2015,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE,
  SORT_ORDER,
  DATA_SOURCE_TYPE
from LCA_CAR_MODEL_CONTEXT
where (YEAR = 2014);


/* Adjust the car model context for 2015  */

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
  1001,
  10,
  2015,
  null,
  0,
  null,
  null
);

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
  1101,
  11,
  2015,
  'VPR',
  0,
  null,
  null
);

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
  901,
  9,
  2015,
  'VPR',
  0,
  null,
  null
);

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
  601,
  6,
  2015,
  'VPR',
  0,
  null,
  null
);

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
  2801,
  28,
  2015,
  'VPR',
  1,
  null,
  null
);


delete from LCA_CAR_MODEL_CONTEXT
where CAR_MODEL_ID = 26 and YEAR = 2015;

commit;

