/*
  Inserts test protocol requests 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_id,
  protocol_base_condition_car_model_id,
  protocol_car_model_code,	
  valid_since,
  valid_until,
  car_count,
  discount,
  car_model_comment,
  premium_comment
)
values (
  4011,
  401,
  5011,
  'PD-PGE-2020-00001',	
  '2020-01-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  2,
  10.5,
  null,
  null	
);

insert into dpr_protocol_car_model (
  protocol_car_model_id,
  protocol_id,
  protocol_base_condition_car_model_id,
  protocol_car_model_code,	
  valid_since,
  valid_until,
  car_count,
  discount,
  car_model_comment,
  premium_comment
)
values (
  4012,
  401,
  5012,
  'PD-PGE-2020-00002',	
  '2020-01-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  1,
  12,
  null,
  null	
);


insert into dpr_protocol_request (
  protocol_request_id,
  protocol_id,
  protocol_request_code,
  protocol_request_type,
  protocol_base_condition_id,
  valid_since,
  valid_until,
  protocol_request_state,
  responsible_user_id,
  original_valid_since,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  4011,
  401,
  'R-PGE-2020-00001',
  'R',	
  501,
  '2020-12-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  'C',
  1,
  '2020-12-01 00:00:00.000',	
  1,
  '2020-11-24 23:00:00.000',	
  1,
  '2020-11-24 23:00:00.000');


insert into dpr_protocol_request_car_model (
  protocol_request_car_model_id,
  protocol_request_id,
  protocol_request_car_model_code,
  protocol_car_model_id,
  protocol_base_condition_car_model_id,
  current_car_count,
  current_discount,
  valid_since,
  valid_until,
  transform_type,
  requested_car_count,
  requested_discount,
  comment,
  state
)
values (
  40111,
  4011,
  'RD-PGE-2020-00001',	
  4011,
  null,
  2,
  10.5,
  null,	
  null,		
  null,
  null,
  null,
  null,	
  'N'	
);

insert into dpr_protocol_request_car_model (
  protocol_request_car_model_id,
  protocol_request_id,
  protocol_request_car_model_code,
  protocol_car_model_id,
  protocol_base_condition_car_model_id,
  current_car_count,
  current_discount,
  valid_since,
  valid_until,
  transform_type,
  requested_car_count,
  requested_discount,
  comment,
  state
)
values (
  40112,
  4011,
  'RD-PGE-2020-00002',	
  4012,
  null,
  1,
  12,
  null,	
  null,		
  null,
  null,
  null,
  null,	
  'N'	
);


commit;


