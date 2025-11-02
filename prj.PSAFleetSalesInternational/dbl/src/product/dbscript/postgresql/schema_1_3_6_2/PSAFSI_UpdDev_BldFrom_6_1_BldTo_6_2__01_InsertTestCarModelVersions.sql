/*
  Updates the test car model versions

  (c) 2020 Baader Computer, Simon Kohout

*/

begin transaction;
insert into lca_car_model_version (car_model_version_id,car_model_id,external_car_model_version_id,sort_order) values (1,21001,1,1);

insert into lca_car_model_version (car_model_version_id,car_model_id,external_car_model_version_id,sort_order) 
select (row_number() OVER () +10 )as rnum ,10501,external_car_model_version_id,(row_number() OVER ())as rnum from eca_external_car_model_version where car_line_code='1PI4' and market_mandant_id=21; 

commit;


