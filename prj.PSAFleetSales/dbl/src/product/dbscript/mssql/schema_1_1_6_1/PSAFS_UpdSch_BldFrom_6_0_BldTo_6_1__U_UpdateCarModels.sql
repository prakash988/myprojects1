/*
  Update the car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = '508 (Modell W2) alle Serienmodelle'
where car_model_id = 1268;

commit;
go

