/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1237, 1, null, 'NEU! 308 LIM alle Serienmodelle (ab Modelljahr C*)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1238, 1, null, 'NEU! 308 SW Serienmodelle (ab Modelljahr C*)');

commit
go

