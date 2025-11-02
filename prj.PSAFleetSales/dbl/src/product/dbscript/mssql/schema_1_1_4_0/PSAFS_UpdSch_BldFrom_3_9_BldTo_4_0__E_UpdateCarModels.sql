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
  1135,
  1,
  null,
  '308 GT BlueHDi 180'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1136,
  1,
  null,
  '308 SW GT THP 205 S+S'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1137,
  1,
  null,
  '3008 ALLURE BlueHDi 120 EAT6'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1138,
  1,
  null,
  '3008 ALLURE BlueHDi 120'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1139,
  1,
  null,
  '508 Lim Diesel ALLURE'
);
 
insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1140,
  1,
  null,
  '508 Lim GT'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1141,
  1,
  null,
  '508 SW Diesel ALLURE'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1142,
  1,
  null,
  '5008 Diesel ALLURE'
);


commit
go


