/*
  Updates the car model names

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = SUBSTRING(car_model_name, 2, LEN(car_model_name)-1)
where car_model_id < 3000 and mandant_id = 1 and car_model_name like '_308%';

update lca_car_model
set car_model_name = SUBSTRING(car_model_name, 2, LEN(car_model_name)-1)
where car_model_id < 3000 and mandant_id = 1 and car_model_name like '_Traveller%';

update lca_car_model
set car_model_name = SUBSTRING(car_model_name, 2, LEN(car_model_name)-1)
where car_model_id < 3000 and mandant_id = 1 and car_model_name like '_Expert%';

update lca_car_model
set car_model_name = SUBSTRING(car_model_name, 2, LEN(car_model_name)-1)
where car_model_id < 3000 and mandant_id = 1 and car_model_name like '_3008%';

update lca_car_model
set car_model_name = SUBSTRING(car_model_name, 2, LEN(car_model_name)-1)
where car_model_id < 3000 and mandant_id = 1 and car_model_name like '_508%';


commit
go


