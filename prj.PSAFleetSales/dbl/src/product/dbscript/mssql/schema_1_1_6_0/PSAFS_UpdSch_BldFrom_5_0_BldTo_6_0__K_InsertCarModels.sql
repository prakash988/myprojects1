/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1206, 1, null, '508 SW alle Serienmodelle (inkl. RXH Hdi)');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1207, 2, null, 'C5');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1208, 1, null, 'Partner NFZ (Auﬂer Electric)');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1209, 1, null, 'Expert NZF');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1210, 2, null, 'Jumpy III NFZ');



commit
go