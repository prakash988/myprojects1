/*
  Inserts test protocols (2023) 

  (c) 2022 Baader Computer, Roman Kunovsky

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
  12,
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
  12,
  'Protocol base conditions - National Indirect - Q1/2023',
  'dat',
  null,
  12,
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
  is_prepared,
  origin_type,
  default_discount_type, 	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  512,
  '512',	
  'Protocol base conditions - National Indirect - Q1/2023',
  5003,
  1101,
  12,
  '2023-01-01 00:00:00.000',
  '2023-03-31 23:59:59.999',
  true,
  'A',
  'N',	
  1,
  '2022-12-16 16:00:00.000',
  1,
  '2022-12-16 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5121,
  512,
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
  5122,
  512,
  1102,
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
  512*1000 + sort_order,
  512,
  car_model_id,
  true,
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
  13,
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
  13,
  'Protocol base conditions - National Indirect - Q2/2023',
  'dat',
  null,
  13,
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
  is_prepared,
  origin_type,
  default_discount_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  513,
  '513',	
  'Protocol base conditions - National Indirect - Q2/2023',
  5003,
  1101,
  13,
  '2023-04-01 00:00:00.000',
  '2023-12-31 23:59:59.999',
  true,
  'A',
  'N', 	
  1,
  '2022-12-16 16:00:00.000',
  1,
  '2022-12-16 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5131,
  513,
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
  5132,
  513,
  1102,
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
  513*1000 + sort_order,
  513,
  car_model_id,
  true,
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
  14,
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
  14,
  'Protocol base conditions - Local Indirect - Q1/2023',
  'dat',
  null,
  14,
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
  is_prepared,
  origin_type,
  default_discount_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  514,
  '514',	
  'Protocol base conditions - Local Indirect - Q1/2023',
  5004,
  1101,
  14,
  '2023-01-01 00:00:00.000',
  '2023-03-31 23:59:59.999',
  true,	
  'A',
  'N',	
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
  5141,
  514,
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
  5142,
  514,
  1112,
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
  514*1000 + sort_order,
  514,
  car_model_id,
  true,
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
  15,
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
  15,
  'Protocol base conditions - Local Indirect - Q2/2023',
  'dat',
  null,
  15,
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
  is_prepared,
  origin_type,	
  default_discount_type,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  515,
  '515',	
  'Protocol base conditions - Local Indirect - Q2/2023',
  5004,
  1101,
  10,
  '2023-04-01 00:00:00.000',
  '2023-12-31 23:59:59.999',
  true,	
  'A',
  'N',	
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
  5151,
  515,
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
  5152,
  515,
  1112,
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
  515*1000 + sort_order,
  515,
  car_model_id,
  true,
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
	dealer_access_type,
	created_by,
	created_at,
	changed_by,
	changed_at,
	is_leaser_mandatory,
	kam_district_id, 
	sales_area_id,
	last_protocol_history_id,
	minimal_retention_in_months,
	maximal_mileage,
	origin_type, 
	current_profitability_study_id,
	financing_type)
	VALUES (
		404, 
		4,
       'P-PGE-2023-00001',
       '2023-01-01 00:00:00.000',
       '2023-12-31 23:59:59.999', 
		512,
        'A',
        1,
       '2022-12-21 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		'A',
        1,
       '2022-12-21 16:50:00.000',
       1,
       '2022-12-21 16:50:00.000',  
		true,
		null,
		null,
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
  4041,
  404,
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
  4041,
  'PD-PGE-2023-00001',
  404,
  512001,
  '2023-01-01 00:00:00.000',	
  '2023-12-31 23:59:59.999',
  '2023-01-01 00:00:00.000',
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
	dealer_access_type,
	created_by,
	created_at,
	changed_by,
	changed_at,
	is_leaser_mandatory,
	kam_district_id, 
	sales_area_id,
	last_protocol_history_id,
	minimal_retention_in_months,
	maximal_mileage,
	origin_type, 
	current_profitability_study_id,
	financing_type)
	VALUES (
       105,
       1,
       'P-PGE-2023-00002',
       '2023-01-01 00:00:00.000',
       '2023-12-31 23:59:59.999',
        514,
        'A',
        1,
       '2022-12-21 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		'A',
        1,
       '2022-12-21 16:50:00.000',
       1,
       '2022-12-21 16:50:00.000',  
		true,
		null,
		null,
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
  1051,
  105,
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
  1051,
  'PD-PGE-2023-00002',
  105,
  514001,
  '2023-01-01 00:00:00.000',	
  '2023-12-31 23:59:59.999',
  '2023-01-01 00:00:00.000',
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
  1052,
  'PD-PGE-2023-00003',
  105,
  514002,
  '2023-01-01 00:00:00.000',	
  '2023-12-31 23:59:59.999',
  '2023-01-01 00:00:00.000',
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

commit;



