/*
  Inserts new car models

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1211, 1, null, '108 Allure und Top Allure');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1212, 1, null, '208 (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1213, 1, null, '2008 (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1214, 1, null, '308 LIM (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1215, 1, null, '308 SW (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1216, 1, null, '308 Gti (auﬂer Sondermodelle)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1217, 1, null, '3008 (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1218, 1, null, 'NEU ! 5008 (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1219, 1, null, 'Partner Tepee (auﬂer Access)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1220, 1, null, 'Partner KW (auﬂer Electric)');

commit
go