/*
  Inserts new car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, active, is_specific_car_model, car_model_type) values (2278, 1, 2000, '2018-B-P00228', 'Partner Kastenwagen (2PK9)', 1, 0, 'B');


commit;
go

