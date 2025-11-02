/*
  Inserts new car model / car model set test data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  is_specific_car_model,
  car_model_type,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10114,
  1,
  2018,
  '2018-M-P00014',
  'Expert Kombi L1 BlueHDi 100 - TEST',
  'The test car model - Expert Kombi L1 BlueHDi 100',
  1,
  0,
  'M',
  1,
  '2018-07-24 11:13:00.000',
  1,
  '2018-07-24 11:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101140,
  10114,
  'L',
  1,
  '1PK0'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101141,
  10114,
  'B',
  1,
  'NM'
);



insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101142,
  10114,
  'D',
  1,
  'L'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101143,
  10114,
  'D',
  1,
  'H'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101144,
  10114,
  'D',
  1,
  'F'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101145,
  10114,
  'U',
  0,
  'VP'
);


update dca_car_model_number_sequence
set next_car_model_number = 15
where car_model_number_sequence_id = 1;


/* CIT */

insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  is_specific_car_model,
  car_model_type,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10201,
  2,
  2018,
  '2018-M-C00001',
  'C1 5-Türer VTi 72 Stop&Start Feel - TEST',
  'The test car model - C1 5-Türer VTi 72 Stop&Start Feel',
  1,
  0,
  'M',
  1,
  '2018-07-24 11:13:00.000',
  1,
  '2018-07-24 11:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102010,
  10201,
  'L',
  1,
  '1CB1'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102011,
  10201,
  'B',
  1,
  'A5'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102012,
  10201,
  'D',
  1,
  'K'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102013,
  10201,
  'D',
  1,
  'N'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102014,
  10201,
  'E',
  0,
  'PH'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  102015,
  10201,
  'E',
  0,
  'MA'
);

update dca_car_model_number_sequence
set next_car_model_number = 15
where car_model_number_sequence_id = 1;

insert into dca_car_model_number_sequence(car_model_number_sequence_id,mandant_id,year,next_car_model_number,next_car_model_set_number,car_model_type) values (2,2,2018,2,1,'M');

commit
go