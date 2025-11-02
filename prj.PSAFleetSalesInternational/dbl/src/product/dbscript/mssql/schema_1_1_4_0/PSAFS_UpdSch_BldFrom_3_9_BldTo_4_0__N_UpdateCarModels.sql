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
  1167,
  1,
  null,
  '308 Lim Gti by Peugeot Sport THP 270 S+S'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1168,
  1,
  null,
  'Boxer NFZ nur L1 (inkl. Avantage)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1169,
  1,
  null,
  'Boxer NFZ ab L2 + Triebkopf (inkl. Avantage)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1170,
  1,
  null,
  'NEU! 2008 Facelift Access / Active'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1171,
  1,
  null,
  'NEU! 2008 Facelift Allure'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1172,
  1,
  null,
  'Boxer NFZ L1 (inkl. Avantage)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1173,
  1,
  null,
  'Boxer NFZ L2 (inkl. Avantage)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1174,
  1,
  null,
  'Boxer NFZ L3 (inkl. Avantage)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1175,
  1,
  null,
  'Boxer NFZ L4 (inkl. Avantage)'
);


commit
go










