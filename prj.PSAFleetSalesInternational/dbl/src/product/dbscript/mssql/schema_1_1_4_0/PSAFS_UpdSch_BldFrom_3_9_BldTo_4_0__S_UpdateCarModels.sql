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
  1182,
  1,
  null,
  'NEU! 3008 Facelift Benzin Serienmodelle'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1183,
  1,
  null,
  'NEU! 3008 Facelift Diesel Serienmodelle'
);


commit
go










