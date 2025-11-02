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
  1082,
  1,
  '3008 ALLURE'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_name
)
values (
  1083,
  1,
  '5008 ALLURE'
);
  
commit;