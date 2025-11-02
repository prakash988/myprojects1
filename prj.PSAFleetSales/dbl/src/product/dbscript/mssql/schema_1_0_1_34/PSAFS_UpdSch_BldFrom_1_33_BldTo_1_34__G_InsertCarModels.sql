/*
  Insert new car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1034, 1, '308 SW NEU Access');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1035, 1, '308 SW NEU Active/Allure');

commit;