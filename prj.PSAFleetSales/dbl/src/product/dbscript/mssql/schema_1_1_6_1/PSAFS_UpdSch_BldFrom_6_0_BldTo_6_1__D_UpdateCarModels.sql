/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_condition_car_model
set car_model_id = (select car_model_id from lca_car_model where car_model_name = 'Expert NFZ')
where car_model_id = (select car_model_id from lca_car_model where car_model_name = 'Expert NZF');

delete from lca_car_model
where car_model_id = (select car_model_id from lca_car_model where car_model_name = 'Expert NZF');

commit
go

