/*
  Inserts test protocols (2021) 

  (c) 2021 Baader Computer, Roman Kunovsky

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
  2021,
  replace(cm.car_model_code, '2020-M', '2021-M-DE'),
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
where cmsi.car_model_set_id = 1001;	 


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
where cmsi.car_model_set_id = 1001;	 


insert into lca_car_model_set (
  car_model_set_id,
  market_mandant_id,
  year,
  car_model_set_code,
  car_model_set_name,
  car_model_set_description,
  car_model_set_type,
  active,
  is_available_for_dealers,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
select 
  1101,
  market_mandant_id,
  2021,
  '2021-M-DE-P001',
  'Car model set #1',
  car_model_set_description,
  car_model_set_type,
  active,
  false,
  created_by,
  created_at,
  changed_by,
  changed_at
from lca_car_model_set
where car_model_set_id = 1001;

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  car_model_set_item_id + 1000,
  1101,
  cmsi.car_model_id + 1000,
  cmsi.sort_order

from lca_car_model_set_item cmsi
where cmsi.car_model_set_id = 1001;	 


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  market_mandant_id,
  car_model_type,
  year,
  next_car_model_number,	
  next_car_model_set_number
)
values (
  201,
  21,
  'M',
  2021,
  5,
  2
);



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
  2021,
  replace(cm.car_model_code, '2020-I', '2021-I'),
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
where cmsi.car_model_set_id = 1002;	 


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
where cmsi.car_model_set_id = 1002;	 


insert into lca_car_model_set (
  car_model_set_id,
  market_mandant_id,
  year,
  car_model_set_code,
  car_model_set_name,
  car_model_set_description,
  car_model_set_type,
  active,
  is_available_for_dealers,	
  created_by,
  created_at,
  changed_by,
  changed_at
)
select 
  1102,
  market_mandant_id,
  2021,
  '2021-I-DE-P001',
  'Imported car model set 2021',
  car_model_set_description,
  car_model_set_type,
  active,
  false,
  created_by,
  created_at,
  changed_by,
  changed_at
from lca_car_model_set
where car_model_set_id = 1002;

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  car_model_set_item_id + 1000,
  1102,
  cmsi.car_model_id + 1000,
  cmsi.sort_order

from lca_car_model_set_item cmsi
where cmsi.car_model_set_id = 1002;	 


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  market_mandant_id,
  car_model_type,
  year,
  next_car_model_number,	
  next_car_model_set_number
)
values (
  202,
  21,
  'I',
  2021,
  495,
  2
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
  1101,
  21,
  1001,
  'DA',
  'Promo code DA',
  '2021-01-01 00:00:00.000',
  '2099-12-31 23:59:59.999',
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2020-01-21 16:00:00.000'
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
  1102,
  21,
  null,
  'DB',
  'Promo code DB',
  '2021-01-01 00:00:00.000',
  '2099-12-31 23:59:59.999',
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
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
  1111,
  21,
  1011,
  'LA',
  'Promo code LA',
  '2021-01-01 00:00:00.000',
  '2099-12-31 23:59:59.999',
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2020-01-21 16:00:00.000'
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
  1112,
  21,
  null,
  'LB',
  'Promo code LB',
  '2021-01-01 00:00:00.000',
  '2099-12-31 23:59:59.999',
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
);

insert into dpr_protocol_type (
  protocol_type_id,
  market_mandant_id,
  protocol_type_code,
  protocol_type_name,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  5003,
  21,
  '5003',
  'DE-PEU National Indirect Procol (test)',
  'D', 	
  'N',
  'I',
  'N',
  true,
  'S',
  'R',
  false,
  false,
  false,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  5004,
  21,
  '5004',
  'DE-PEU Local Indirect Procol (test)',
  'D', 	
  'L',
  'I',
  'N',
  true,
  'S',
  'R',
  false,
  false,
  false,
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
  3,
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
  3,
  'Protocol base conditions - National Indirect - Q1/2021',
  'dat',
  null,
  3,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  503,
  '503',	
  'Protocol base conditions - National Indirect - Q1/2021',
  5003,
  1101,
  3,
  '2021-01-01 00:00:00.000',
  '2021-03-31 23:59:59.999',
  true,	
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5031,
  503,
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
  5032,
  503,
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
  503*1000 + sort_order,
  503,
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
  4,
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
  4,
  'Protocol base conditions - National Indirect - Q2/2021',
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  504,
  '504',	
  'Protocol base conditions - National Indirect - Q2/2021',
  5003,
  1101,
  4,
  '2021-04-01 00:00:00.000',
  '2021-12-31 23:59:59.999',
  true,	
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5041,
  504,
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
  5042,
  504,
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
  504*1000 + sort_order,
  504,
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
  5,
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
  5,
  'Protocol base conditions - Local Indirect - Q1/2021',
  'dat',
  null,
  5,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  505,
  '505',	
  'Protocol base conditions - Local Indirect - Q1/2021',
  5004,
  1101,
  5,
  '2021-01-01 00:00:00.000',
  '2021-03-31 23:59:59.999',
  true,	
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5051,
  505,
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
  5052,
  505,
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
  505*1000 + sort_order,
  505,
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
  6,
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
  6,
  'Protocol base conditions - Local Indirect - Q2/2021',
  'dat',
  null,
  6,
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
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  506,
  '506',	
  'Protocol base conditions - Local Indirect - Q2/2021',
  5004,
  1101,
  6,
  '2021-04-01 00:00:00.000',
  '2021-12-31 23:59:59.999',
  true,	
  1,
  '2021-01-21 16:00:00.000',
  1,
  '2021-01-21 16:00:00.000'
);

insert into dpr_protocol_base_condition_promo_code (
  protocol_base_condition_promo_code_id,
  protocol_base_condition_id,
  promo_code_id,
  is_default
)
values (
  5061,
  506,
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
  5062,
  506,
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
  506*1000 + sort_order,
  506,
  car_model_id,
  true,
  sort_order
from lca_car_model_set_item
where car_model_set_id = 1101;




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
  402,
  4,
  null,
  'P-PGE-2021-00001',
  '2021-01-01 00:00:00.000',
  '2021-12-31 23:59:59.999',
  503,
  'A',
  1,
  '2021-01-21 16:50:00.000',
  null,
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'A',
  true,
  1,
  '2021-01-21 16:50:00.000',
  1,
  '2021-01-21 16:50:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  4021,
  402,
  1101
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_car_model_code,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  car_count,
  discount,
  car_model_comment,
  premium_comment,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  4021,
  'PD-PGE-2021-00001',
  402,
  503001,
  '2021-01-01 00:00:00.000',	
  '2021-12-31 23:59:59.999',	
  3,
  11.5,
  null,
  null,
  false,
  null	
);

update dpr_protocol
set follow_up_protocol_id = 402
where protocol_id = 401;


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
  102,
  1,
  null,
  'P-PGE-2021-00002',
  '2021-01-01 00:00:00.000',
  '2021-12-31 23:59:59.999',
  505,
  'A',
  1,
  '2021-01-21 16:50:00.000',
  null,
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'A',
  true,
  1,
  '2021-01-21 16:50:00.000',
  1,
  '2021-01-21 16:50:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  1021,
  102,
  1111
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_car_model_code,
  protocol_id,
  protocol_base_condition_car_model_id,
  valid_since,
  valid_until,
  car_count,
  discount,
  car_model_comment,
  premium_comment,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1021,
  'PD-PGE-2021-00002',
  102,
  505001,
  '2021-01-01 00:00:00.000',	
  '2021-12-31 23:59:59.999',	
  1,
  10.0,
  null,
  null,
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
  car_count,
  discount,
  car_model_comment,
  premium_comment,
  is_deleted,
  deleted_in_protocol_request_id	
)
values (
  1022,
  'PD-PGE-2021-00003',
  102,
  505002,
  '2021-01-01 00:00:00.000',	
  '2021-12-31 23:59:59.999',	
  1,
  15.0,
  null,
  null,
  false,
  null	
);

update dpr_protocol
set follow_up_protocol_id = 102
where protocol_id = 101;



update dpr_promo_code
set promo_code_name = 'Promo code XB'
where promo_code_id = 1002;

update dpr_promo_code
set promo_code_name = 'Promo code YB'
where promo_code_id = 1012;



commit;

