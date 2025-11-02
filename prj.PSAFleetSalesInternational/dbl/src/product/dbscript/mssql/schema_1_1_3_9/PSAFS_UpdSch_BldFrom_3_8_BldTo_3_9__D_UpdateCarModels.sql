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
  1129,
  2,
  null,
  'C4 Cactus'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1130,
  2,
  null,
  'Berlingo NFZ (auﬂer Electric)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1132,
  2,
  null,
  'Jumper NFZ'
);

/*

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1131,
  2,
  null,
  'Jumpy NFZ'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1133,
  2,
  null,
  'Jumper Kombi'
);

*/

update lca_car_model 
set car_model_name = 'Jumpy NFZ'
where car_model_name = 'Jumpy NFZ';


update lca_car_model 
set car_model_name = 'Jumper NFZ'
where car_model_name = 'Jumper NFZ';

update lca_car_model 
set car_model_name = 'Jumper Kombi'
where car_model_name = 'Jumper Kombi';



commit
go


