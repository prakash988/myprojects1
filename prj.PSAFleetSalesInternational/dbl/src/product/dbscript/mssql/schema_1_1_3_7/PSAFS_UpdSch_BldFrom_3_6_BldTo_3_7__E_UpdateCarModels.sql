/*
  Update car models

  (c) 2015 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model
set car_model_name = 'Berlingo Multispace'
where car_model_name = 'BERLINGO Multispace';

update lca_car_model
set car_model_name = 'DS3 Cabrio'
where car_model_name = 'DS3 CABRIO';

update lca_car_model
set car_model_name = 'Nemo NFZ'
where car_model_name = 'NEMO NFZ';

update lca_car_model
set car_model_name = 'C5 / C5 Tourer'
where car_model_name = 'C5/C5 Cross Tourer';

update lca_car_model
set car_model_name = 'Jumpy Multispace'
where car_model_name = 'JUMPY Multispace auﬂer JUMPY Westfalia';

update lca_car_model
set car_model_name = 'Jumpy Westfalia'
where car_model_name = 'JUMPY Westfalia';






insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1114,
  2,
  null,
  'C1 (Start, Live, Feel)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1115,
  2,
  null,
  'C1 (Shine)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1116,
  2,
  null,
  'Berlingo NFZ L1'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1117,
  2,
  null,
  'Berlingo NFZ L2'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1118,
  2,
  null,
  'Jumpy NFZ L1'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1119,
  2,
  null,
  'Jumpy NFZ L2'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1120,
  2,
  null,
  'Jumper NFZ L1'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1121,
  2,
  null,
  'Jumper NFZ L2'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1122,
  2,
  null,
  'Jumper NFZ L3 / L4'
);



commit
go


