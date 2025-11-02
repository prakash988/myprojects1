/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1221, 2, null, 'C1 (auﬂer Niveau Start)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1222, 2, null, 'C3 (alt)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1223, 2, null, 'C3 neu (auﬂer Niveau Live)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1224, 2, null, 'C4 (auﬂer Niveau Live)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1225, 2, null, 'C4 Cactus (auﬂer Niveau Start)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1226, 2, null, 'C4 Picasso Facelift (auﬂer Niveau Start)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1227, 2, null, 'Grand C4 Picasso Facelift (ohne Live)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1228, 2, null, 'Berlingo PKW');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1229, 2, null, 'Jumpy VP III B Kombi');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1230, 2, null, 'Jumpy VP III H Spacetourer');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1231, 2, null, 'Jumpy NFZ III');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1232, 2, null, 'Jumper III');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1233, 2, null, 'DS5 THERM');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1234, 2, null, 'DS5 Hybrid4');

commit
go