/*
  Update car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction;

	insert into lca_car_model
	(car_model_id, mandant_id, car_model_name)
	values(1051, 1, '308 Lim Active bis HDI 92');
	
	update lca_car_model 
	set car_model_name = '308 Lim Active ab BlueHDI 120'
	where car_model_name = '308 Lim Diesel Serienmodelle';
	
	update lcu_contract_condition_car_model set car_model_id = (
									select car_model_id 
									from lca_car_model
									where car_model_name = '508 Lim Diesel Serienmodelle')
	where car_model_id = (
			select car_model_id 
			from lca_car_model
			where car_model_name = '508 Lim Facelift Diesel Serienmodelle');
	
	delete from lca_car_model
	where car_model_name = '508 Lim Facelift Diesel Serienmodelle';		
	
	update lcu_contract_condition_car_model set car_model_id = (
									select car_model_id 
									from lca_car_model
									where car_model_name = '508 SW Diesel Serienmodelle')
	where car_model_id = (
			select car_model_id 
			from lca_car_model
			where car_model_name = '508 SW Facelift Diesel Serienmodelle');
	
	delete from lca_car_model
	where car_model_name = '508 SW Facelift Diesel Serienmodelle';		
	
commit;