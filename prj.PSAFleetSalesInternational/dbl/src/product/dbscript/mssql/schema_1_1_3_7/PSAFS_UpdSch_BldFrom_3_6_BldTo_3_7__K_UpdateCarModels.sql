/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update lca_car_model
set car_model_name = '508 RXH Hybrid' 
where car_model_name = '508 RXH HYbrid4';


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1123,
  1,
  null,
  'RCZ / RCZ R'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1124,
  1,
  null,
  'Boxer NFZ'
);


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1125,
  1,
  null,
  '308 Lim Serienmodelle'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1126,
  1,
  null,
  '308 SW Serienmodelle'
);


commit
go


