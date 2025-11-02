/*
  Insert new car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1038, 1, 'Expert Tepee Patagonia Westfalia');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1039, 1, 'Boxer Kombi Komfort');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1040, 1, 'Boxer Kombi Luxus');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1041, 1, 'Partner NFZ L1 (exkl. Electric)');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1042, 1, 'Partner NFZ L2 (exkl. Electric)');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1043, 1, 'Expert NFZ L1');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1044, 1, 'Expert NFZ L2');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1045, 1, 'Boxer NFZ L1');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1046, 1, 'Boxer NFZ L2');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1047, 1, 'Boxer NFZ L3');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1048, 1, 'Boxer NFZ L4');

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1049, 1, 'Boxer NFZ Triebkopf');

commit;