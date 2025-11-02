/*
  Updates car models.

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction; 
 
insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_name
)
values (
  1084,
  1,
  '508 Lim GT BlueHDi 180 EAT6 STT'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_name
)
values (
  1085,
  1,
  '508 SW GT BlueHDi 180 EAT6 STT'
);
  
commit;