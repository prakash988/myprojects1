/*
  Inserts new car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = '508 (Modell bis 2018) alle Serienmodelle'
where car_model_id = 1268;

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1269, 1, null, 'NEUER 508 (Modell ab 2018) alle Serienmodelle');

commit;
go

