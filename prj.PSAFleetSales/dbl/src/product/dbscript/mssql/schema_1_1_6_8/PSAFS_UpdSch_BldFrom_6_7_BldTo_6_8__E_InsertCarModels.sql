/*
  Inserts new car models

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go


insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2146, 1, null, '208 Serienmodelle (keine GTi "by Peugeot Sport")', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2147, 1, null, '2008 Serienmodelle (keine Crossway)', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2148, 1, null, '308 Serienmodelle', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2149, 1, null, '3008 Serienmodelle (keine Crossway)', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2150, 1, null, '508 (1PW2) Serienmodelle', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2151, 1, null, '508 (1PR8) Serienmodelle (keine First Edition)', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2152, 1, null, '5008 Serienmodelle (keine Crossway)', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2153, 1, null, 'Rifter Serienmodelle', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2154, 1, null, 'Partner Kastenwagen (2PB9)', 1, 0);
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2155, 1, null, 'Expert Kastenwagen', 1, 0);


commit;
go

