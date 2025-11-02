/*
  Updates the car model data 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_type = 'I'
where exists (select 1 
              from lca_car_model_set_item cmsi
                   join lca_car_model_set cms on (cms.car_model_set_id = cmsi.car_model_set_id)
			  where cms.car_model_set_type = 'I' and lca_car_model.car_model_id = cmsi.car_model_id);


update dca_car_model_number_sequence
set car_model_type = 'M';


update lca_car_model
set car_model_code = replace(car_model_code, '2018-', '2018-' + car_model_type  + '-')
where car_model_code like '2018%';

update lca_car_model_set
set car_model_set_code = replace(car_model_set_code, '2018-', '2018-' + car_model_set_type  + '-')
where car_model_set_code like '2018%';


commit
go


