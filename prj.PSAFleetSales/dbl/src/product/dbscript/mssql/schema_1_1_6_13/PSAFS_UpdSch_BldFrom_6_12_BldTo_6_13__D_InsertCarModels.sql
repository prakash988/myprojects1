/*
  Inserts new car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = 'Berlingo Kastenwagen (Modell bis 2CB9)'
where mandant_id = 2 and car_model_type = 'B' and car_model_name = 'Berlingo Kastenwagen';

insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, active, is_specific_car_model, car_model_type) values (2277, 2, 2000, '2018-B-C00019', 'Berlingo Kastenwagen (ab Modell 2CK9)', 1, 0, 'B');


commit;
go

