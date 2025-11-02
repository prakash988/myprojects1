/*
  Inserts test protocols (2021) 

  (c) 2021 Baader Computer, Kohout

*/

/*
  Inserts test protocols (2021) 

  (c) 2021 Baader Computer, Roman Kunovsky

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
  7,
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
  7,
  'Protocol base conditions - National Indirect - Q1/2022',
  'dat',
  null,
  7,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  507,
  '507',	
  'Protocol base conditions - National Indirect - Q2/2021',
  5003,
  1101,
  7,
  '2022-01-01 00:00:00.000',
  '2022-03-31 23:59:59.999',
  true,
  'A',
  1,
  '2021-12-16 16:00:00.000',
  1,
  '2021-12-16 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5071,
  507,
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
  5072,
  507,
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
  507*1000 + sort_order,
  507,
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
  8,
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
  8,
  'Protocol base conditions - National Indirect - Q2/2022',
  'dat',
  null,
  4,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  509,
  '509',	
  'Protocol base conditions - National Indirect - Q2/2022',
  5003,
  1101,
  8,
  '2022-04-01 00:00:00.000',
  '2022-12-31 23:59:59.999',
  true,
  'A',
  1,
  '2021-12-16 16:00:00.000',
  1,
  '2021-12-16 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5091,
  509,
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
  5092,
  509,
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
  509*1000 + sort_order,
  509,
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
  9,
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
  9,
  'Protocol base conditions - Local Indirect - Q1/2022',
  'dat',
  null,
  9,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  510,
  '510',	
  'Protocol base conditions - Local Indirect - Q1/2022',
  5004,
  1101,
  9,
  '2022-01-01 00:00:00.000',
  '2022-03-31 23:59:59.999',
  true,	
  'A',	
  1,
  '2022-01-21 16:00:00.000',
  1,
  '2022-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5101,
  510,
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
  5102,
  510,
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
  510*1000 + sort_order,
  510,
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
  10,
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
  10,
  'Protocol base conditions - Local Indirect - Q2/2022',
  'dat',
  null,
  10,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  511,
  '511',	
  'Protocol base conditions - Local Indirect - Q2/2022',
  5004,
  1101,
  10,
  '2022-04-01 00:00:00.000',
  '2022-12-31 23:59:59.999',
  true,	
  'A',
  1,
  '2022-01-21 16:00:00.000',
  1,
  '2022-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5111,
  511,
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
  5112,
  511,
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
  511*1000 + sort_order,
  511,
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
		403, 
		4,
       'P-PGE-2022-00001',
       '2022-01-01 00:00:00.000',
       '2022-12-31 23:59:59.999', 
		507,
        'A',
        1,
       '2022-01-21 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		'A',
        1,
       '2022-01-21 16:50:00.000',
       1,
       '2022-01-21 16:50:00.000',  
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
  4031,
  403,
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
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  4031,
  'PD-PGE-2022-00001',
  403,
  507001,
  '2022-01-01 00:00:00.000',	
  '2022-12-31 23:59:59.999',
  '2022-01-01 00:00:00.000',
  3,
  11.5,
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
       103,
       1,
       'P-PGE-2022-00002',
       '2022-01-01 00:00:00.000',
       '2022-12-31 23:59:59.999',
        510,
        'A',
        1,
       '2022-01-21 16:50:00.000', 
		null,
		false,
		false,
		'comment',
		'internal comment',
		'A',
        1,
       '2022-01-21 16:50:00.000',
       1,
       '2022-01-21 16:50:00.000',  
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
  1031,
  103,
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
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1031,
  'PD-PGE-2022-00002',
  103,
  505001,
  '2022-01-01 00:00:00.000',	
  '2022-12-31 23:59:59.999',
  '2022-01-01 00:00:00.000',
  1,
  10.0,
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
  car_model_comment,
  premium_comment,
  is_fleet_sales_inconsistency,
  is_profleets_inconsistency,	
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1032,
  'PD-PGE-2022-00003',
  103,
  505002,
  '2022-01-01 00:00:00.000',	
  '2022-12-31 23:59:59.999',
  '2022-01-01 00:00:00.000',
  1,
  15.0,
  null,
  null,
  false,
  false,
  false,
  null	
);

commit;


