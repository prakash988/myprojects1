/**
 * Updates car model contexts
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

/* Rename car models */

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Mii SE120'
where CAR_MODEL_ID = 15;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Ibiza SE270 5D'
where CAR_MODEL_ID = 17;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Toledo SE251'
where CAR_MODEL_ID = 25;


/* Change car model sort order */

update LCA_CAR_MODEL
set SORT_ORDER = 151
where CAR_MODEL_ID = 5;

update LCA_CAR_MODEL
set SORT_ORDER = 51
where CAR_MODEL_ID = 19;

update LCA_CAR_MODEL
set SORT_ORDER = 50
where CAR_MODEL_ID = 5;


update LCA_CAR_MODEL
set SORT_ORDER = 93
where CAR_MODEL_ID = 25;

update LCA_CAR_MODEL
set SORT_ORDER = 92
where CAR_MODEL_ID = 7;


/* Insert new car models */

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  26,
  'Ibiza ST SE273',
  'X26',
  0,
  38
);

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  27,
  'Tribu SE376',
  'X27',
  0,
  91
);


/* Copy configuration from 2012 to 2013 */

delete LCA_CAR_MODEL_CONTEXT
where CAR_MODEL_CONTEXT_ID in (2004, 2005);

update LCA_CAR_MODEL_CONTEXT
set PLANNING_INSTRUMENT_TYPE = null
where CAR_MODEL_CONTEXT_ID = 2003;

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
  2013,
  PLANNING_INSTRUMENT_TYPE,
  ACTIVE,
  SORT_ORDER,
  DATA_SOURCE_TYPE
from LCA_CAR_MODEL_CONTEXT
where (YEAR = 2012) and (CAR_MODEL_ID not in (23, 24, 25));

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
  2504,
  25,
  2013,
  null,
  null,
  49,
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
  2505,
  25,
  2013,
  'VPR',
  1,
  49,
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
  2603,
  26,
  2013,
  'VPR',
  1,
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
  2703,
  27,
  2013,
  'VPR',
  1,
  null,
  null
);


commit;
