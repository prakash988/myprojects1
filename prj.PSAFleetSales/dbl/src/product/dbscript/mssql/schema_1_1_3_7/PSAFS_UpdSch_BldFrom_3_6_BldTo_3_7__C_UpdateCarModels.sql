/*
  Update car models

  (c) 2015 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = '108 Basis'
where car_model_name = '108 (Basismodell)';

update lca_car_model
set car_model_name = '108 Active / Allure'
where car_model_name = '108 Active / Allure inkl. TOP!';

update lca_car_model
set car_model_name = '308 Lim Serienmodelle inkl. GT & Gti'
where car_model_name = '308 Lim Serienmodelle';

update lca_car_model
set car_model_name = '308 SW Serienmodelle inkl. GT'
where car_model_name = '308 SW Serienmodelle';

update lca_car_model
set car_model_name = '508 Serienmodelle (exkl. RXH)'
where car_model_name = '508 Serienmodelle (LIM, SW, RXH Diesel)';

update lca_car_model
set car_model_name = '208 Allure / GTI (exkl. 30th Edition)'
where car_model_name = '208 Allure / XY / GTI (exkl. 30th Edition)';

update lca_car_model
set car_model_name = '308 Lim Allure / GT & Gti'
where car_model_name = '308 Lim Allure / GT';

update lca_car_model
set car_model_name = '308 SW Access / Active'
where car_model_name = '308 SW Access / Active / Business Line Niv.1';

update lca_car_model
set car_model_name = '308 SW Business Line / Allure / GT'
where car_model_name = '308 SW Business Line Niv. 2 / Allure / GT';


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1110,
  1,
  null,
  'Expert NFZ Patagonia Westfalia'
);


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1111,
  1,
  null,
  '508 Access / Active'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1112,
  1,
  null,
  '508 Business Line / Allure / GT'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1113,
  1,
  null,
  'Boxer Kombi'
);

commit
go


