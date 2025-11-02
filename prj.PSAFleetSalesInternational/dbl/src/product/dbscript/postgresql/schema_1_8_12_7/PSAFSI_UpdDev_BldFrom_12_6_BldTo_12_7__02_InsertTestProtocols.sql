/*
  Inserts test protocols (2024) 

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  18,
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
  18,
  'Protocol base conditions - National Indirect - Q1/2024',
  'dat',
  null,
  18,
  false	
);

insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_base_condition_code,
  protocol_base_condition_name,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  state,
  origin_type,
  default_discount_type, 	
  tco_usage_type,
  ccb_usage_type,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  518,
  '518',	
  'Protocol base conditions - National Indirect - Q1/2024',
  5003,
  1101,
  18,
  '2024-01-01 00:00:00.000',
  '2024-03-31 23:59:59.999',
  'R',
  'A',
  'N',	
  'P',
  'H',	
  1,
  '2023-12-28 16:00:00.000',
  1,
  '2023-12-28 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5181,
  518,
  1101,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5182,
  518,
  1102,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  is_default_car_model_version_defined,	
  sort_order
)
select
  518*1000 + sort_order,
  518,
  car_model_id,
  true,
  false,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1101;


insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  19,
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
  19,
  'Protocol base conditions - National Indirect - Q2/2024',
  'dat',
  null,
  19,
  false	
);


insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_base_condition_code,
  protocol_base_condition_name,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  state,
  origin_type,
  default_discount_type,	
  tco_usage_type,
  ccb_usage_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  519,
  '519',	
  'Protocol base conditions - National Indirect - Q2/2024',
  5003,
  1101,
  19,
  '2024-04-01 00:00:00.000',
  '2024-12-31 23:59:59.999',
  'R',
  'A',
  'N', 	
  'P',
  'H',	
  1,
  '2023-12-28 16:00:00.000',
  1,
  '2023-12-28 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5191,
  519,
  1101,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5192,
  519,
  1102,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  is_default_car_model_version_defined,
  sort_order
)
select
  519*1000 + sort_order,
  519,
  car_model_id,
  true,
  false,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1101;


/* Indirect */

insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  20,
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
  20,
  'Protocol base conditions - Local Indirect - Q1/2024',
  'dat',
  null,
  20,
  false	
);


insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_base_condition_code,
  protocol_base_condition_name,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  state, 	
  origin_type,
  default_discount_type,	
  tco_usage_type,
  ccb_usage_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  520,
  '520',	
  'Protocol base conditions - Local Indirect - Q1/2024',
  5004,
  1101,
  20,
  '2024-01-01 00:00:00.000',
  '2024-03-31 23:59:59.999',
  'R',	
  'A',
  'N',	
  'P',
  'H',	
  1,
  '2023-12-28 16:00:00.000',
  1,
  '2023-12-28 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5201,
  520,
  1111,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5202,
  520,
  1112,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  is_default_car_model_version_defined,
  sort_order
)
select
  520*1000 + sort_order,
  520,
  car_model_id,
  true,
  false,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1101;

insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  21,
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
  21,
  'Protocol base conditions - Local Indirect - Q2/2024',
  'dat',
  null,
  21,
  false	
);


insert into dpr_protocol_base_condition (
  protocol_base_condition_id,
  protocol_base_condition_code,
  protocol_base_condition_name,
  protocol_type_id,
  car_model_set_id,
  document_id,
  valid_since,
  valid_until,
  state,
  origin_type,	
  default_discount_type,	
  tco_usage_type,
  ccb_usage_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  521,
  '521',	
  'Protocol base conditions - Local Indirect - Q2/2024',
  5004,
  1101,
  21,
  '2024-04-01 00:00:00.000',
  '2024-12-31 23:59:59.999',
  'R',	
  'A',
  'N',	
  'P',
  'H',	
  1,
  '2022-12-21 16:00:00.000',
  1,
  '2022-12-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5211,
  521,
  1111,
  true
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5212,
  521,
  1112,
  false
);

insert into dpr_protocol_base_condition_car_model (
  protocol_base_condition_car_model_id,
  protocol_base_condition_id,
  car_model_id,
  active,
  is_default_car_model_version_defined,
  sort_order
)
select
  521*1000 + sort_order,
  521,
  car_model_id,
  true,
  false,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1101;


INSERT into dpr_protocol(
	protocol_id,
	customer_id,
	protocol_code,
	valid_since,
	valid_until,
	protocol_base_condition_id,
	protocol_state,
	protocol_state_changed_by,
	protocol_state_changed_at,
	responsible_user_group,
	is_sent_to_customer, 
	is_signed,
	comment, 
	internal_comment, 
	is_confidential,
	dealer_access_type,
	created_by,
	created_at,
	changed_by,
	changed_at,
	is_leaser_mandatory,
	kam_district_id, 
	sales_area_id,
	last_protocol_history_id,
	origin_type, 
	current_profitability_study_id,
	financing_type)
	VALUES (
		405, 
		4,
       'P-PGE-2024-00001',
       '2024-01-01 00:00:00.000',
       '2024-12-31 23:59:59.999', 
		518,
        'A',
        1,
       '2023-12-28 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		false,
		'A',
        1,
       '2023-12-28 16:50:00.000',
       1,
       '2023-12-28 16:50:00.000',  
		true,
		null,
		null,
		null,
		'A',
		null,
		'C');


insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  4051,
  405,
  1101
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_car_model_code,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  protocol_base_condition_reference_date,
  car_count,
  discount,
  discount_type,	
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  4051,
  'PD-PGE-2024-00001',
  405,
  518001,
  '2024-01-01 00:00:00.000',	
  '2024-12-31 23:59:59.999',
  '2024-01-01 00:00:00.000',
  3,
  11.5,
  'N',	
  null,
  null,
  false,
  false,
  false,
  null	
);

INSERT into dpr_protocol(
	protocol_id,
	customer_id,
	protocol_code,
	valid_since,
	valid_until,
	protocol_base_condition_id,
	protocol_state,
	protocol_state_changed_by,
	protocol_state_changed_at,
	responsible_user_group,
	is_sent_to_customer, 
	is_signed,
	comment, 
	internal_comment, 
	is_confidential,
	dealer_access_type,
	created_by,
	created_at,
	changed_by,
	changed_at,
	is_leaser_mandatory,
	kam_district_id, 
	sales_area_id,
	last_protocol_history_id,
	origin_type, 
	current_profitability_study_id,
	financing_type)
	VALUES (
       106,
       1,
       'P-PGE-2024-00002',
       '2024-01-01 00:00:00.000',
       '2024-12-31 23:59:59.999',
        520,
        'A',
        1,
       '2023-12-28 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		false,
		'A',
        1,
       '2023-12-28 16:50:00.000',
       1,
       '2023-12-28 16:50:00.000',  
		true,
		null,
		null,
		null,
		'A',
		null,
		'C');

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  1061,
  106,
  1111
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_car_model_code,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  protocol_base_condition_reference_date,
  car_count,
  discount,
  discount_type,	
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1061,
  'PD-PGE-2024-00002',
  106,
  520001,
  '2024-01-01 00:00:00.000',	
  '2024-12-31 23:59:59.999',
  '2024-01-01 00:00:00.000',
  1,
  10.0,
  'N',	
  null,
  null,
  false,
  false,
  false,
  null	
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_car_model_code,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  protocol_base_condition_reference_date,
  car_count,
  discount,
  discount_type,	
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,	
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1062,
  'PD-PGE-2024-00003',
  106,
  520002,
  '2024-01-01 00:00:00.000',	
  '2024-12-31 23:59:59.999',
  '2024-01-01 00:00:00.000',
  1,
  15.0,
  'N',	
  null,
  null,
  false,
  false,
  false,
  null	
);


update dpr_protocol_base_condition
set valid_until = '2024-12-31 23:59:59.999'
where protocol_base_condition_id in (516, 517);


commit;
