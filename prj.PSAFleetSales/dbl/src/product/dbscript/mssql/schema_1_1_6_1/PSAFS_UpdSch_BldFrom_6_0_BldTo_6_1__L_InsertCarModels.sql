/*
  Inserts new car models

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go


insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1264, 2, null, 'Neuer C4 Cactus');

commit;
go

