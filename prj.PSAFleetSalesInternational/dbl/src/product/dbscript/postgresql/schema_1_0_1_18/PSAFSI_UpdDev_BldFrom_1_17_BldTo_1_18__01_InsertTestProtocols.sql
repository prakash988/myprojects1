/*
  Inserts test protocols 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lca_car_model (
  car_model_id,
  market_mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  car_model_type,
  lcdv_code,
  full_lcdv_code,
  active,
  state,
  is_significant,
  is_specific_car_model,
  is_update_enabled,
  created_by,
  created_at,
  changed_by,
  changed_at
)
select 
  cm.car_model_id + 1000,
  cm.market_mandant_id,
  2020,
  replace(cm.car_model_code, '2019-I', '2020-I-DE'),
  cm.car_model_name,
  cm.car_model_description,
  cm.car_model_type,
  cm.lcdv_code,
  cm.full_lcdv_code,
  cm.active,
  cm.state,
  cm.is_significant,
  cm.is_specific_car_model,
  cm.is_update_enabled,
  cm.created_by,
  cm.created_at,
  cm.changed_by,
  cm.changed_at

from lca_car_model cm
     join lca_car_model_set_item cmsi on (cmsi.car_model_id = cm.car_model_id)
where cmsi.car_model_set_id = 4;	 


insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value	
)
select 
  cma.car_model_attribute_id + 10000,
  cma.car_model_id + 1000,
  cma.attribute_type,
  cma.included,
  cma.value	
from lca_car_model_attribute cma 
     join lca_car_model cm on (cm.car_model_id = cma.car_model_id)
     join lca_car_model_set_item cmsi on (cmsi.car_model_id = cm.car_model_id)
where cmsi.car_model_set_id = 4;	 


insert into lca_car_model_set (
  car_model_set_id,
  market_mandant_id,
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
select 
  1002,
  market_mandant_id,
  2020,
  '2020-I-DE-P001',
  'Imported car model set 2020',
  car_model_set_description,
  car_model_set_type,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at
from lca_car_model_set
where car_model_set_id = 4;

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  car_model_set_item_id + 1000,
  1002,
  cmsi.car_model_id + 1000,
  cmsi.sort_order

from lca_car_model_set_item cmsi
where cmsi.car_model_set_id = 4;	 


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  market_mandant_id,
  car_model_type,
  year,
  next_car_model_number,	
  next_car_model_set_number
)
values (
  102,
  21,
  'I',
  2020,
  495,
  2
);




insert into dpr_promo_code_group (
  promo_code_group_id,
  promo_code_group_name,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  1011,
  'Promo code group #1011',
  true,
  1,
  '2020-11-12 16:00:00.000',
  1,
  '2020-11-12 16:00:00.000'
);


insert into dpr_promo_code (
  promo_code_id,
  market_mandant_id,
  promo_code_group_id,
  promo_code,
  promo_code_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  1011,
  21,
  1011,
  'YA',
  'Promo code YA',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-11-12 16:00:00.000',
  1,
  '2020-11-12 16:00:00.000'
);

insert into dpr_promo_code (
  promo_code_id,
  market_mandant_id,
  promo_code_group_id,
  promo_code,
  promo_code_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  1012,
  21,
  null,
  'YB',
  'Promo code BB',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-11-12 16:00:00.000',
  1,
  '2020-11-12 16:00:00.000'
);


insert into dpr_protocol_type (
  protocol_type_id,
  market_mandant_id,
  protocol_type_code,
  protocol_type_name,
  protocol_usage_type,
  protocol_bonus_type,
  protocol_level,
  protocol_sales_type,
  protocol_buyback_type,
  active,
  car_model_set_type,
  protocol_creation_strategy,
  is_car_count_required,
  is_imported_car_model_supported,
  is_custom_car_model_supported,
  for_mandant_customer,
  for_non_mandant_customer,
  action_code_supported,
  action_bonus_supported,
  is_not_used_car_models_allowed_per_default,
  is_default_discount_recommended_per_default,
  is_same_dealer_number_for_customer_supported,
  is_same_contract_conditions_for_contract_supported,
  new_customer_contract_minimal_customer_total_vehicle_count,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  5002,
  21,
  '5002',
  'DE-PEU Sonderzusage (test)',
  'X',
  'D',
  'N',
  'D',
  'N',
  true,
  'C',
  'R',
  false,
  true,
  true,
	
  false,
  false,
  false,
  false,
  false,
  false,
  false,
  false,
  null,
	
  1,
  '2020-11-12 16:00:00.000',
  1,
  '2020-11-12 16:00:00.000'
);


insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  2,
  null,
  null,
  'B',
  0,
  0
);

insert into dre_document (
   document_id,
   name,
   filename,
   comment,
   resource_data_id,
   temporal
)
values (
  2,
  'Protocol base conditions #2',
  'dat',
  null,
  2,
  false	
);



insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_base_condition_name,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  is_not_used_car_models_allowed,
  is_car_count_required,
  is_default_bonus_shown,
  is_default_discount_recommended,
  recommended_maximal_car_count,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  502,
  'DE-PEU Sonderzusage (test)',
  5002,
  1002,
  2,
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  false,
  false,
  false,
  false,
  null,
  1,
  '2020-11-12 16:00:00.000',
  1,
  '2020-11-12 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5021,
  502,
  1011,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5022,
  502,
  1012,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  sort_order
)
select
  502*1000 + sort_order,
  502,
  car_model_id,
  true,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1002;


insert into dpr_protocol (
  protocol_id,
  customer_id,
  follow_up_protocol_id,
  protocol_code,
  valid_since,
  valid_until,
  protocol_base_condition_id,
  protocol_state,
  protocol_state_changed_by,
  protocol_state_changed_at,
  responsible_user_group,
  new_protocol_not_required,
  is_sent_to_customer,
  is_signed,
  comment,
  internal_comment,
  dealer_access_type,
  is_leaser_mandatory,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  502,
  5,
  null,
  'P-PGE-2020-00005',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  502,
  'P',
  1,
  '2020-11-12 16:50:00.000',
  null,
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'N',
  true,
  1,
  '2020-11-12 16:50:00.000',
  1,
  '2020-11-12 16:50:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  5021,
  502,
  1011
);

update dcu_customer
set last_protocol_id = 502
where customer_id = 5;

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  car_count,
  discount,
  car_model_comment,
  premium_comment
)
values (
  5021,
  502,
  502001,
  '2020-01-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  2,
  10.5,
  null,
  null	
);

commit;


