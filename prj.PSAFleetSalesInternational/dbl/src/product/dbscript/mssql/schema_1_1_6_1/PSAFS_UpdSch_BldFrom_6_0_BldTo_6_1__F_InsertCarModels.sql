/*
  Inserts new car models

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1239, 1, null, '508 RXH alle Serienmodelle');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1240, 1, null, '5008 alle Serienmodelle');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1241, 1, null, '308 LIM Serienmodelle (Modelljahr B*)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1242, 1, null, '308 SW Serienmodelle (Modelljahr B*)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1243, 1, null, 'NEU! 308 LIM Serienmodelle (ab Modelljahr C*)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1244, 1, null, '3008 Serienmodelle (Modell 1PP8)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1245, 1, null, '5008 Serienmodelle (Modell 1PTC)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1246, 1, null, 'NEU ! 5008 Serienmodelle (Modell 1PP7)');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1247, 1, null, '508 RXH Serienmodelle');

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1248, 2, null, 'Neuer C4 Picasso');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1249, 2, null, 'Neuer Grand C4 Picasso');
insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name) values (1250, 2, null, 'C3 Aircross');

commit;
go

