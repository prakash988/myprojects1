/*
  Inserts test protocol authorization data (2021) 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dpr_protocol_authorization (
  protocol_authorization_id,
  market_mandant_id,
  protocol_authorization_level,
  protocol_behavior,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  211,
  21,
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
  car_model_id,
  external_car_line_id,	
  external_car_utilization_id	
)
select 
  21100 + (ROW_NUMBER () OVER (ORDER BY car_model_id)), 
  211,
  car_model_id,
  null,
  null
from lca_car_model
where market_mandant_id = 21 and car_model_type = 'M';

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  211001,	
  21101,
  1001,	
  'P',
  20.5,
  false,
  false	
);

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  211002,	
  21102,
  1002,	
  'P',
  19.0,
  false,
  false	
);

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  211003,	
  21102,
  1101,	
  'P',
  20.0,
  false,
  false	
);


insert into dpr_protocol_authorization (
  protocol_authorization_id,
  market_mandant_id,
  protocol_authorization_level,
  protocol_behavior,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  212,
  21,
  'S',
  'T',
   1,
   '2021-10-17 20:00:00',
   1,
   '2021-10-17 20:00:00'
);

insert into dpr_protocol_authorization_car_model (
  protocol_authorization_car_model_id,
  protocol_authorization_id,
  car_model_id,
  external_car_line_id,	
  external_car_utilization_id	
)
select 
  21200 + (ROW_NUMBER () OVER (ORDER BY ecl.car_line_code, ecu.car_utilization_code)), 
  212,
  null,
  ecl.external_car_line_id,
  ecu.external_car_utilization_id
from eca_external_car_line ecl, eca_external_car_utilization ecu
where ecl.market_mandant_id = 21 and ecu.market_mandant_id = 21;

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  212001,	
  21201,
  1001,	
  'P',
  21.0,
  false,
  false	
);

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  212002,	
  21202,
  1002,	
  'P',
  22.0,
  false,
  false	
);

insert into dpr_protocol_authorization_discount (
  protocol_authorization_discount_id,
  protocol_authorization_car_model_id,
  promo_code_id,	
  discount_value_type,
  discount,
  is_conflict,
  is_import_error	
)
values (
  212003,	
  21202,
  1101,	
  'P',
  20.5,
  false,
  false	
);

commit;