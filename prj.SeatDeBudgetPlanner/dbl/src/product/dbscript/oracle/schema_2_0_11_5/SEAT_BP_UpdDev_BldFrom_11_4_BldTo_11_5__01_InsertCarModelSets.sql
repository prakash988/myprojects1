/*
  Generation of new car model sets

  (c) 2020 Baader Computer, Roman Kunovsky
*/

insert into LCA_CAR_MODEL_SET (
  CAR_MODEL_SET_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE
)
values (
  18,
  2019,
  null,
  null,
  1
);

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  CAR_MODEL_SET_ID,
  ACTIVE,
  SORT_ORDER
)
select distinct cm.car_model_id*100+18, cm.car_model_id, 18, 1, cm.sort_order
from dpl_ps_volume_value psvv
     join lpl_value_context vc on (vc.value_context_id = psvv.value_context_id)
     join lpl_value_level vl on (vl.value_level_id = vc.value_level_id)
     join lca_car_model cm on (cm.car_model_id = vl.car_model_id)
where psvv.planning_sheet_id = 6001 and vc.value_context_type = 'P'
order by 2;


commit;
