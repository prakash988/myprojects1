/*
  Update the "basic" car models

  (c) 2018 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lca_car_model
set year = 2000 
where car_model_type = 'B' and year = 2018;

commit
go