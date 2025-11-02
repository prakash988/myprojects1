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
  1178,
  1,
  null,
  'NEU! 3008 Serienmodelle'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1179,
  1,
  null,
  'NEU! 3008 Access / Active'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1180,
  1,
  null,
  'NEU! 3008 Allure / GT'
);




commit
go










