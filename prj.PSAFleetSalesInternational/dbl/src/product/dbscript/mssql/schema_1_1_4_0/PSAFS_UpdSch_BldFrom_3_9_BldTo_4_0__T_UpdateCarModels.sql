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
  1184,
  2,
  null,
  'C3 NEU'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1185,
  2,
  null,
  'C4 Picasso Facelift'
);


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1186,
  2,
  null,
  'Grand C4 Picasso Facelift'
);


update lca_car_model
set car_model_name = 'Grand C4 Picasso'
where car_model_name = 'C4 (Grand) Picasso';


commit
go










