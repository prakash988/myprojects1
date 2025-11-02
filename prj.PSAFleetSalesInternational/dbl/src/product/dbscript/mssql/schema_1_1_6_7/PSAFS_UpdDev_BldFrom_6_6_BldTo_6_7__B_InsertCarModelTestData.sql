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
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10109,
  1,
  2018,
  '2018-P00009',
  '3008 Acess PureTech 130 STOP AND START - TEST',
  'The test car model - 3008 Acess PureTech 130 STOP & START',
  1,
  1,
  '2018-06-05 9:13:00.000',
  1,
  '2018-06-05 9:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101090,
  10109,
  'L',
  1,
  '1PP8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101091,
  10109,
  'E',
  1,
  '1.8'
);



insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101092,
  10109,
  'U',
  1,
  '1'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10110,
  1,
  2018,
  '2018-P00010',
  '3008 Allure PureTech 130 EAT STOP AND START - TEST' ,
  'The test car model - 3008 Allure PureTech 130 EAT STOP AND STAR',
  1,
  1,
  '2018-06-05 9:15:00.000',
  1,
  '2018-06-05 9:15:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101100,
  10110,
  'L',
  1,
  '1PP8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101101,
  10110,
  'E',
  0,
  '1.8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101102,
  10110,
  'E',
  0,
  '1.2'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101103,
  10110,
  'U',
  1,
  '2'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10111,
  1,
  2018,
  '2018-P00011',
  '3008 Allure BlueHDi 130 STOP AND START - TEST',
  'The test car model - 3008 Allure BlueHDi 130 STOP AND START',
  1,
  1,
  '2018-06-05 9:13:00.000',
  1,
  '2018-06-05 9:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101110,
  10111,
  'L',
  1,
  '1PP8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101111,
  10111,
  'E',
  0,
  '1.4'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101112,
  10111,
  'E',
  0,
  '1.8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101113,
  10111,
  'E',
  0,
  '1.2'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101114,
  10111,
  'U',
  1,
  '4'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10112,
  1,
  2018,
  '2018-P00012',
  '3008 GT BlueHDi 180 EAT8 STOP AND START - TEST',
  'The test car model - 3008 GT BlueHDi 180 EAT8 STOP AND START',
  1,
  1,
  '2018-06-05 9:13:00.000',
  1,
  '2018-06-05 9:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101120,
  10112,
  'L',
  1,
  '1PP8'
);



insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101121,
  10112,
  'U',
  1,
  '4'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  year,
  car_model_code,
  car_model_name,
  car_model_description,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  10113,
  1,
  2018,
  '2018-P00013',
  '3008 GT BlueHDi 180 EAT9 STOP AND START - TEST',
  'The test car model - 3008 GT BlueHDi 180 EAT9 STOP AND START',
  1,
  1,
  '2018-06-05 9:13:00.000',
  1,
  '2018-06-05 9:13:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101130,
  10113,
  'L',
  1,
  '1PP8'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101131,
  10113,
  'E',
  1,
  '1.4'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101132,
  10113,
  'U',
  1,
  '2'
);


insert into lca_car_model_set (
  car_model_set_id,
  mandant_id,
  year,
  car_model_set_code,
  car_model_set_name,
  car_model_set_description,
  active,
  created_by,
  created_at,
  changed_by,
  changed_at  
)
values (
  3,
  1,
  2018,
  '2018-P003',
  'Car model set #3',
  'Car model set #3',
  1,
  1,
  '2018-06-05 10:20:00.000',
  1,
  '2018-06-05 10:20:00.000'
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  301,
  3,
  10109,
  1
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  302,
  3,
  10110,
  2
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  303,
  3,
  10111,
  3
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  304,
  3,
  10112,
  4
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  305,
  3,
  10113,
  5
);


update dca_car_model_number_sequence
set next_car_model_number = 14,next_car_model_set_number=4
where car_model_number_sequence_id = 1;

commit
go