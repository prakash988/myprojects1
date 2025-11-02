/*
  Inserts new car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1268, 1, null, '508 Typ W2 Modell 2018');

commit;
go

