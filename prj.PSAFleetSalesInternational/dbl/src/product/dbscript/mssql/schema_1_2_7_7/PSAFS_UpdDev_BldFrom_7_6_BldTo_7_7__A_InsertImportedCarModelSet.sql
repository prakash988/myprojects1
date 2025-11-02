/*
  Inserts new car model / car model set test data

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name,
  car_model_type,
  year,
  car_model_description,
  active,
  lcdv_code,
  full_lcdv_code,
  is_specific_car_model,
  state,
  is_significant,
  created_by,
  created_at,
  changed_by,
  changed_at
)
select
  ecmv.external_car_model_version_id + 20000,
  ecmv.mandant_id,
  '2019-I-P' + right('00000' + cast(external_car_model_version_id as varchar), 5),
  ecmv.car_model_version_name,
  'I',
  2019,
  null,
  1,
  substring(ecmv.lcdv_code, 1, 14),
  ecmv.lcdv_code,
  1,
  ecmv.state,
  ecmv.is_significant,
    1,
  '2019-09-03 14:00:00.000',
  1,
  '2019-09-03 14:00:00.000'

from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 1,
  ecmv.external_car_model_version_id + 20000,
  'L',
  1,
  ecmv.car_line_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 2,
  ecmv.external_car_model_version_id + 20000,
  'B',
  1,
  ecmv.car_body_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 3,
  ecmv.external_car_model_version_id + 20000,
  'D',
  1,
  ecmv.car_design_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 4,
  ecmv.external_car_model_version_id + 20000,
  'E',
  1,
  ecmv.car_engine_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 5,
  ecmv.external_car_model_version_id + 20000,
  'G',
  1,
  ecmv.car_gear_box_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 6,
  ecmv.external_car_model_version_id + 20000,
  'O',
  1,
  ecmv.car_country_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 7,
  ecmv.external_car_model_version_id + 20000,
  'C',
  1,
  ecmv.car_customer_segment_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (ecmv.external_car_model_version_id + 20000) * 10 + 8,
  ecmv.external_car_model_version_id + 20000,
  'U',
  1,
  ecmv.car_utilization_code
from eca_external_car_model_version ecmv
where ecmv.mandant_id = 1;


insert into lca_car_model_set (
  car_model_set_id,
  mandant_id,
  year,
  car_model_set_code,
  car_model_set_name,
  car_model_set_description,
  car_model_set_type,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  4,
  1,
  2019,
  '2019-I-P001',
  'Sonderzusage 2019',
  null,
  'I',
  1,
  1,
  '2019-09-03 14:00:00.000',
  1,
  '2019-09-03 14:00:00.000'
);



insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  mandant_id,
  year,
  car_model_type,
  next_car_model_number,
  next_car_model_set_number
)
values (
  3,
  1,
  2019,
  'I',
  (select count(*) from lca_car_model where mandant_id = 1 and year = 2019 and car_model_type = 'I') + 1,
  (select count(*) from lca_car_model_set where mandant_id = 1 and year = 2019 and car_model_set_type = 'I') + 1
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select
  cm.car_model_id - 20000 + 4000,
  4,
  cm.car_model_id,
  cm.car_model_id - 20000
from lca_car_model cm
where cm.mandant_id = 1 and cm.year = 2019 and cm.car_model_type = 'I';



insert into lcu_contract_condition (
  contract_condition_id,
  contract_type_id,
  car_model_set_id,
  valid_since,
  valid_until,
  is_car_count_required,
  is_default_bonus_shown,
  recommended_maximal_car_count,
  is_not_used_car_models_allowed,
  is_default_discount_recommended
)
select 
  138,
  ct.contract_type_id,
  4,
  '2019-01-01 00:00:00.000',
  '2019-12-31 23:59:59.999',
  ct.is_car_count_required_per_default,
  case ct.is_car_count_required_per_default when 0 then 1 else 0 end,
  null,
  ct.is_not_used_car_models_allowed_per_default,
  ct.is_default_discount_recommended_per_default
from lcu_contract_type ct
where ct.contract_type_id = 46;


insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  sort_order
)
select 
  1443 + (ROW_NUMBER() OVER (ORDER BY cmsi.sort_order)),
  138,
  cmsi.car_model_id,
  1,
  cmsi.sort_order
from lca_car_model_set_item cmsi
where cmsi.car_model_set_id = 4;


commit
go