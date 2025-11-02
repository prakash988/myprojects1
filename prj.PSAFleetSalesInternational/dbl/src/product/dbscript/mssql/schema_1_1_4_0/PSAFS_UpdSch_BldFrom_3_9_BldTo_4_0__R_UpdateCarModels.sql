/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1181,
  1,
  null,
  'NEU! 3008 Serienmodelle (auﬂer Allure / GT)'
);


commit
go










