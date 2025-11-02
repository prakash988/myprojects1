/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1187,
  2,
  null,
  'C3 NEU (Live)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1188,
  2,
  null,
  'C3 NEU (Feel, Shine)'
);


commit
go










