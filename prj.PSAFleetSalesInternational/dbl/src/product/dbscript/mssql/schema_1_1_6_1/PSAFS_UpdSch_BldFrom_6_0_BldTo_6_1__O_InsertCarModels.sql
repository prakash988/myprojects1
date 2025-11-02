/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1266, 2, null, 'C3 (Live)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1267, 2, null, 'C3 (Feel, Shine)');

commit;
go

