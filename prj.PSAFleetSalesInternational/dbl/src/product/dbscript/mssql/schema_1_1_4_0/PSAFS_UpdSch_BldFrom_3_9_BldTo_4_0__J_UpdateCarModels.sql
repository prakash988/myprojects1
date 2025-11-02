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
  1143,
  2,
  null,
  'C-Elyséé'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1144,
  2,
  null,
  'Jumpy Kombi "Neues Modell"'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1145,
  2,
  null,
  'Spacetourer'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1146,
  2,
  null,
  'Jumpy "altes Modell" Westfalia'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1147,
  2,
  null,
  'Jumpy "altes Modell" NFZ L1'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1148,
  2,
  null,
  'Jumpy "altes Modell" NFZ L2'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1149,
  2,
  null,
  'Jumpy "neues Modell" NFZ XS'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1150,
  2,
  null,
  'Jumpy "neues Modell" NZF M'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1151,
  2,
  null,
  'Jumpy "neues Modell" NFZ XL'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1152,
  2,
  null,
  'Jumpy "altes Modell" Multispace'
);


--rollback
commit
go










