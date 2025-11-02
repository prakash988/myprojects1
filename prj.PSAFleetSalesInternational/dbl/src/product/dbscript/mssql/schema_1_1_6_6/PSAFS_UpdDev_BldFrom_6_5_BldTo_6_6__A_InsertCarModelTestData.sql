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
  10101,
  1,
  2018,
  '2018-P00001',
  '2008 alle Modelle',
  'The test car model - 2008 alle Modelle',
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
  101010,
  10101,
  'L',
  1,
  '1PI4'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101011,
  10101,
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
  10102,
  1,
  2018,
  '2018-P00002',
  '208 alle Modelle',
  'The test car model - 208 alle Modelle',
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
  101020,
  10102,
  'L',
  1,
  '1PIA'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101021,
  10102,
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
  10103,
  1,
  2018,
  '2018-P00003',
  '3008 alle Modelle',
  'The test car model - 3008 alle Modelle',
  1,
  1,
  '2018-06-05 9:20:00.000',
  1,
  '2018-06-05 9:20:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101030,
  10103,
  'L',
  1,
  '1PTB'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101031,
  10103,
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
  10104,
  1,
  2018,
  '2018-P00004',
  '308 alle Modelle',
  'The test car model - 308 alle Modelle',
  1,
  1,
  '2018-06-05 9:20:00.000',
  1,
  '2018-06-05 9:20:00.000'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101040,
  10104,
  'L',
  1,
  '1PT9'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101041,
  10104,
  'U',
  1,
  '1'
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
  1,
  1,
  2018,
  '2018-P001',
  'Car model set #1',
  'Car model set #1',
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
  101,
  1,
  10101,
  1
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  102,
  1,
  10102,
  2
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  103,
  1,
  10103,
  3
);


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  mandant_id,
  year,
  next_car_model_number,
  next_car_model_set_number
)
values (
  1,
  1,
  2018,
  5,
  2
);



commit
go