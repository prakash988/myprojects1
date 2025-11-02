/*
  Inserts planning year 2021

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2021-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1;

insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR
)
values (
  21,
  2021
);

insert into LCA_CAR_MODEL_SET (
  CAR_MODEL_SET_ID,
  YEAR,
  ACTIVE
)
values (
  2,
  2021,
  1
);

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  ACTIVE,
  SORT_ORDER,
  CAR_MODEL_SET_ID
)
select 
  2000 + CAR_MODEL_ID,
  CAR_MODEL_ID,
  ACTIVE,
  SORT_ORDER,
  2
from LCA_CAR_MODEL_CONTEXT
where CAR_MODEL_SET_ID = 1; 


insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER 
)
select
  BASELINE_BUDGET_CC_CONTEXT_ID + 1000,
  21,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER 
from LBU_BB_CC_CONTEXT
where PLANNING_YEAR_ID = 22 and CC_STRUCTURE_ID = 1;



insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
select
  S_DPL_PLANNING_INSTRUMENT.nextval,
  py.PLANNING_YEAR_ID,
  'VFC'
from DPL_PLANNING_YEAR py
where py.YEAR = 2021 and not exists (select 1 from DPL_PLANNING_INSTRUMENT pi where pi.PLANNING_YEAR_ID = py.PLANNING_YEAR_ID and pi.PLANNING_INSTRUMENT_TYPE = 'VFC');

insert into DPL_FORECAST_PI (
  FORECAST_PI_ID,
  PLANNING_INSTRUMENT_ID,
  FORECAST_PERIOD_TYPE
)
select
  S_DPL_FORECAST_PI.nextval,
  pi.planning_instrument_id,
  fpt.forecast_period_type
from (
  select 'FC00' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC01' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC02' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC03' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC04' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC05' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC06' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC07' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC08' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC09' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC10' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC11' as FORECAST_PERIOD_TYPE
  from dual
  union all
  select 'FC12' as FORECAST_PERIOD_TYPE
  from dual
  ) fpt,
  DPL_PLANNING_YEAR py
     join DPL_PLANNING_INSTRUMENT pi on (pi.planning_year_id = py.planning_year_id)
where py.year = 2021 and pi.planning_instrument_type = 'VFC' and
   not exists (select 1 from DPL_FORECAST_PI fpi where fpi.planning_instrument_id = pi.planning_instrument_id and fpi.forecast_period_type = fpt.forecast_period_type);


commit;