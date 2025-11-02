/*
  Inserts new car models

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go

update lca_car_model
set car_model_name = 'PARTNER Tepee'
where car_model_name = 'Partner Tepee' and mandant_id = 1;

update lca_car_model
set car_model_name = 'TRAVELLER'
where car_model_name = 'Traveller' and mandant_id = 1;

update lca_car_model
set car_model_name = 'PARTNER KW'
where car_model_name = 'Partner KW' and mandant_id = 1;

update lca_car_model
set car_model_name = 'EXPERT Kombi'
where car_model_name = 'Expert Kombi' and mandant_id = 1;

update lca_car_model
set car_model_name = 'EXPERT KW'
where car_model_name = 'Expert KW' and mandant_id = 1;


insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1252, 1, null, '208 alle Serienmodelle (auﬂer GTi by Peugeot Sport)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1253, 1, null, '308 BENZINER alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1254, 1, null, '308 DIESEL alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1255, 1, null, '508 alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1256, 1, null, '2008 BENZINER alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1257, 1, null, '2008 DIESEL alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1258, 1, null, '3008 BENZINER alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1259, 1, null, '3008 DIESEL alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1260, 1, null, '3008 GT HDI 180');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1261, 1, null, '5008 BENZINER alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1262, 1, null, '5008 DIESEL alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1263, 1, null, 'Boxer');


commit;
go

