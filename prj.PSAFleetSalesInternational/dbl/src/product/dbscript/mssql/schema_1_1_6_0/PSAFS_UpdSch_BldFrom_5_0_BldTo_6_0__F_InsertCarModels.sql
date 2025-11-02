/*
  Inserts new car models

  (c) 2017 Baader Computer, Šimon Kohout

*/

begin transaction
go


insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1190, 1, null,'108 alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1191, 1, null,'208 alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1192, 1, null,'2008 alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1193, 1, null,'308 LIM alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1194, 1, null,'3008 alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1195, 1, null,'508 LIM alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1196, 1, null,'508 SW alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1197, 1, null,'5008');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1198, 1, null,'Partner Tepee');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1199, 1, null,'Partner KW');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1200, 1, null,'Traveller');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1201, 1, null,'Expert Kombi');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1202, 1, null,'Expert KW');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1203, 1, null,'Boxer KW');

commit
go