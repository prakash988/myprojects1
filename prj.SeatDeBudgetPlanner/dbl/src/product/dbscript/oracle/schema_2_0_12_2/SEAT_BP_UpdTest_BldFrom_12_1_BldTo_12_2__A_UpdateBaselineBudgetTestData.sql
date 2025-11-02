/*
  Inserts test data

  (c) 2021 Baader Computer, Roman Kunovsky
*/

insert into LCA_CAR_MODEL_SET (
  CAR_MODEL_SET_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE
)
select
  2001,
  2020,
  null,
  null,
  1
from dual
where not exists (select 1 from  LCA_CAR_MODEL_SET where YEAR = 2020);


insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEl_CONTEXT_ID,
  CAR_MODEL_SET_ID,
  CAR_MODEL_ID,
  SORT_ORDER
)
select
  200100 + cmc.CAR_MODEL_ID,
  2001,
  cmc.CAR_MODEL_ID,
  cmc.SORT_ORDER

from LCA_CAR_MODEL_CONTEXT cmc
where cmc.CAR_MODEL_SET_ID = (select max(CAR_MODEL_SET_ID) from LCA_CAR_MODEL_SET where YEAR = 2019) 
      and exists (select 1 from  LCA_CAR_MODEL_SET where CAR_MODEL_SET_ID = 2001);



insert into LCA_CAR_MODEL_SET (
  CAR_MODEL_SET_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE
)
select
  2101,
  2021,
  null,
  null,
  1
from dual
where not exists (select 1 from  LCA_CAR_MODEL_SET where YEAR = 2021);


insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEl_CONTEXT_ID,
  CAR_MODEL_SET_ID,
  CAR_MODEL_ID,
  SORT_ORDER
)
select
  210100 + cmc.CAR_MODEL_ID,
  2101,
  cmc.CAR_MODEL_ID,
  cmc.SORT_ORDER

from LCA_CAR_MODEL_CONTEXT cmc
where cmc.CAR_MODEL_SET_ID = (select max(CAR_MODEL_SET_ID) from LCA_CAR_MODEL_SET where YEAR = 2020) 
      and exists (select 1 from  LCA_CAR_MODEL_SET where CAR_MODEL_SET_ID = 2101);



update DBU_BASELINE_BUDGET
set CAR_MODEL_SET_ID = (select max(CAR_MODEL_SET_ID) from LCA_CAR_MODEL_SET where YEAR = (select py.YEAR from DPL_PLANNING_YEAR py where py.PLANNING_YEAR_ID = DBU_BASELINE_BUDGET.PLANNING_YEAR_ID)) 
where CAR_MODEL_SET_ID is null;


commit;