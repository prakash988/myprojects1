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
  1164,
  1,
  null,
  '508 Serienmodelle (exkl. RXH Hybrid)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1165,
  1,
  null,
  '508 Business Line / Allure / GT / RXH 180'
);


commit
go










