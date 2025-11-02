/*
  Update a car model.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lca_car_model
set car_model_name = '508 Serienmodelle (LIM, SW, RXH Diesel)'
where car_model_name = '508 RXH' and mandant_id = 1;

update lca_car_model
set car_model_name = '508 RXH'
where car_model_name = '508 Serienmodelle (LIM, SW, RXH Diesel)' and mandant_id = 1;


update lca_car_model
set car_model_name = '508 Serienmodelle (LIM, SW, RXH Diesel)'
where car_model_name = '508 Serienmodelle' and mandant_id = 1;

commit;
--rollback