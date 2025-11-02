/*
  Inserts test protocol authorization data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;

insert into dpr_protocol_authorization (
  protocol_authorization_id,
  market_mandant_id,
  protocol_authorization_type,	
  protocol_authorization_level,
  protocol_behavior,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  213,
  21,
  'M',
  'S',
  'S',
   1,
   '2021-10-17 20:00:00',
   1,
   '2021-10-17 20:00:00'
);

insert into dpr_protocol_authorization_car_model (
  protocol_authorization_car_model_id,
  protocol_authorization_id,
  car_model_type,
  car_model_id,
  external_car_line_id,	
  external_car_utilization_id)
 values (
  21301, 
  213,
  'T',
  null,
  null,
  null);

insert into dpr_protocol_authorization_car_model (
  protocol_authorization_car_model_id,
  protocol_authorization_id,
  car_model_type,
  car_model_id,
  external_car_line_id,	
  external_car_utilization_id	
)
select 
  21301 + (ROW_NUMBER () OVER (ORDER BY car_model_id)), 
  213,
  'M',
  car_model_id,
  null,
  null
from lca_car_model
where market_mandant_id = 21 and car_model_type = 'M';


insert into dpr_protocol_authorization_restriction (
  protocol_authorization_restriction_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  restriction_value_type,
  restriction_value,
  is_conflict,
  is_import_error	
)
values (
  213001,	
  21301,
  1001,	
  'P',
  16.5,
  false,
  false	
);

insert into dpr_protocol_authorization_restriction (
  protocol_authorization_restriction_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  restriction_value_type,
  restriction_value,
  is_conflict,
  is_import_error	
)
values (
  213002,	
  21302,
  1001,	
  'P',
  20.5,
  false,
  false	
);

insert into dpr_protocol_authorization_restriction (
  protocol_authorization_restriction_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  restriction_value_type,
  restriction_value,
  is_conflict,
  is_import_error	
)
values (
  213003,	
  21303,
  1002,	
  'P',
  15.5,
  false,
  false	
);

commit