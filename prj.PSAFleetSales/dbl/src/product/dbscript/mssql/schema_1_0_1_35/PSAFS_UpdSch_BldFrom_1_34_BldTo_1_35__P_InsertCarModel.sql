/*
  Insert new car models.

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction
go

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1104, 2, 'C3 Alle Modelle');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1105, 2, 'C4 Alle Modelle');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1106, 2, 'Berlingo Multispace Alle Modelle');


commit
go