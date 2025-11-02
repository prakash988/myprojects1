/*
  Insert new car models.

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction
go

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1101, 1, '308 GT BlueHDi 180 EAT6 S+S');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1102, 1, '308 SW GT BlueHDi 180 EAT6 S+S');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1103, 1, '308 GTi by PEUGEOT Sport THP 270 S+S');


commit
go