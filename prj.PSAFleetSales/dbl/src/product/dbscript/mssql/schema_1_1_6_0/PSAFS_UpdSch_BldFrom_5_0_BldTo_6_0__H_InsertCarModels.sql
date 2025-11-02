/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1204, 2, null,'Jumper NFZ L1');

commit
go