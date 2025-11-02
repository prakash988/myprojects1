/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lca_car_model
set car_model_name = 'Jumper NFZ L1 / Kombi' 
where car_model_name = 'Jumper NFZ L1';

commit
go


