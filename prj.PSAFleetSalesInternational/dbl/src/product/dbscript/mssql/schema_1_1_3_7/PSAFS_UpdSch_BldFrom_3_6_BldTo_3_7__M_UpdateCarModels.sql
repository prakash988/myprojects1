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
  1127,
  1,
  null,
  '508 RXH Hybrid4'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1128,
  1,
  null,
  '508 BL / Allure / GT / RXH HDi 180'
);

commit
go


