/*
  Inserts new car models

  (c) 2017 Baader Computer, Šimon Kohout

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1205, 1, null,'NEU ! 5008 alle Serienmodelle');

commit
go