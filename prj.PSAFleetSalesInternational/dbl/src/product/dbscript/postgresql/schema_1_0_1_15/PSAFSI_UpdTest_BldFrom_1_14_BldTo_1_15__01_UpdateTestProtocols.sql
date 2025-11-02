/*
  Update test protocols 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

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
  1011,
  101,
  5011,
  '2020-01-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  1,
  10,
  null,
  null	
);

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
  1012,
  101,
  5012,
  '2020-01-01 00:00:00.000',	
  '2020-06-30 23:59:59.999',	
  2,
  12,
  null,
  null	
);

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
  1013,
  101,
  5012,
  '2020-07-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  2,
  13,
  null,
  'updated discount +1%'	
);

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
  1014,
  101,
  5012,
  '2020-10-01 00:00:00.000',	
  '2020-12-31 23:59:59.999',	
  1,
  15,
  null,
  null	
);

commit;

