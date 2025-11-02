/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


begin transaction;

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
  1001,
  'Promo code group #1001',
  true,
  1,
  '2020-09-24 15:00:00',
  1,
  '2020-09-24 15:00:00'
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
  1001,
  21,
  1001,
  'XA',
  'Promo code XA',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-09-24 15:00:00',
  1,
  '2020-09-24 15:00:00'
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
  1002,
  21,
  null,
  'XB',
  'Promo code BB',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-09-24 15:00:00',
  1,
  '2020-09-24 15:00:00'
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
  5001,
  21,
  '5001',
  'DE-PEU National Direct Protocol (test)',
  'X',
  'D',
  'N',
  'D',
  true,
  'S',
  'R',
  false,
  false,
  false,
	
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
  '2020-09-24 15:00:00',
  1,
  '2020-09-24 15:00:00'
);

insert into lca_car_model (
  car_model_id,
  market_mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  car_model_type,
  active,
  is_specific_car_model,
  is_update_enabled,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10501,
  21,
  2020,
  '2020-M-P00001',
  '2008 alle Modelle',
  'The test car model - 2008 alle Modelle',
  'M',
  true,
  false,
  true,
  1,
  '2020-09-24 9:13:00.000',
  1,
  '2018-09-24 9:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105010,
  10501,
  'L',
  true,
  '1PI4'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105011,
  10501,
  'U',
  true,
  '1'
);


insert into lca_car_model (
  car_model_id,
  market_mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  car_model_type,
  active,
  is_specific_car_model,
  is_update_enabled,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10502,
  21,
  2020,
  '2020-M-P00002',
  '208 alle Modelle',
  'The test car model - 208 alle Modelle',
  'M',	
  true,
  false,
  true,
  1,
  '2020-09-24 9:15:00.000',
  1,
  '2020-09-24 9:15:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105020,
  10502,
  'L',
  true,
  '1PIA'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105021,
  10502,
  'U',
  true,
  '1'
);


insert into lca_car_model (
  car_model_id,
  market_mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  car_model_type,
  active,
  is_specific_car_model,
  is_update_enabled,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10503,
  21,
  2020,
  '2020-M-P00003',
  '3008 alle Modelle',
  'The test car model - 3008 alle Modelle',
  'M',
  true,
  false,
  true,
  1,
  '2020-09-24 9:20:00.000',
  1,
  '2020-09-24 9:20:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105030,
  10503,
  'L',
  true,
  '1PTB'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105031,
  10503,
  'U',
  true,
  '1'
);


insert into lca_car_model (
  car_model_id,
  market_mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  car_model_type,
  active,
  is_specific_car_model,
  is_update_enabled,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10504,
  21,
  2020,
  '2020-M-P00004',
  '308 alle Modelle',
  'The test car model - 308 alle Modelle',
  'M',	
  true,
  false,
  true,	
  1,
  '2020-09-24 9:20:00.000',
  1,
  '2020-09-24 9:20:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105040,
  10504,
  'L',
  true,
  '1PT9'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  105041,
  10504,
  'U',
  true,
  '1'
);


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
values (
  1001,
  21,
  2020,
  '2020-M-P001',
  'Car model set #1',
  'Car model set #1',
  'M',	
  true,
  1,
  '2020-09-24 10:20:00.000',
  1,
  '2020-09-24 10:20:00.000'
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  100101,
  1001,
  10501,
  1
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  100102,
  1001,
  10502,
  2
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  100103,
  1001,
  10503,
  3
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  100104,
  1001,
  10504,
  4
);


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  market_mandant_id,
  year,
  car_model_type,	
  next_car_model_number,
  next_car_model_set_number
)
values (
  101,
  21,
  2020,
  'M',
  5,
  2
);



insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  is_buyback,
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
  501,
  5001,
  1001,
  null,
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  false,
  false,
  false,
  false,
  false,
  null,
  1,
  '2020-09-24 10:20:00.000',
  1,
  '2020-09-24 10:20:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5011,
  501,
  1001,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5012,
  501,
  1002,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  sort_order
)
values (
  5011,
  501,
  10501,
  true,
  1
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  sort_order
)
values (
  5012,
  501,
  10502,
  true,
  2
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  sort_order
)
values (
  5013,
  501,
  10503,
  true,
  3
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  sort_order
)
values (
  5014,
  501,
  10504,
  true,
  4
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50111,
  5011,
  0,
  10.99,
  0,
  false
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50112,
  5011,
  11,
  11.99,
  5,
  true
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50113,
  5011,
  12,
  99.99,
  5,
  false
);


insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50121,
  5012,
  0,
  11.99,
  0,
  false
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50122,
  5012,
  12,
  12.99,
  6,
  true
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50123,
  5012,
  13,
  99.99,
  6,
  false
);


insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50131,
  5013,
  0,
  12.99,
  0,
  false
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50132,
  5013,
  13,
  13.99,
  7,
  true
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50133,
  5013,
  14,
  99.99,
  7,
  false
);


insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50141,
  5014,
  0,
  14.99,
  0,
  false
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50142,
  5014,
  15,
  15.99,
  9,
  true
);

insert into dpr_protocol_base_condition_car_model_bonus (
  protocol_base_condition_car_model_bonus_id,
  protocol_base_condition_car_model_id,
  dependent_value_from,
  dependent_value_to,
  bonus,
  is_default
)
values (
  50143,
  5014,
  16,
  99.99,
  9,
  false
);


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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  101,
  1,
  null,
  'P-PGE-2020-00001',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  501,
  'B',
  1,
  '2020-09-24 10:20:00.000',
  'O',
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'N',
  1,
  '2020-09-24 10:20:00.000',
  1,
  '2020-09-24 10:20:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  1011,
  101,
  1001
);


commit;
