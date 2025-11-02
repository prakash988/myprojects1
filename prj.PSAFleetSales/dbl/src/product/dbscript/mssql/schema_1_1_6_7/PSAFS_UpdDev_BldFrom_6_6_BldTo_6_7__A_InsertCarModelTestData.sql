/*
  Inserts new car model / car model set test data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

delete from lca_car_model_set_item
where car_model_set_id = 2;

delete from lca_car_model_attribute
where car_model_id in (10105, 10106, 10107, 10108, 20201, 20202, 20203, 20204);

delete from lca_car_model
where car_model_id in (10105, 10106, 10107, 10108, 20201, 20202, 20203, 20204);

delete from lca_car_model_set
where car_model_set_id = 2;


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
  10105,
  1,
  2018,
  '2018-P00005',
  '5008 alle Modelle (x)',
  'The test car model - 5008 alle Modelle',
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
  101050,
  10105,
  'L',
  1,
  '1PI5'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101051,
  10105,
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
  101052,
  10105,
  'E',
  1,
  '1.6'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101053,
  10105,
  'U',
  1,
  '8'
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
  10106,
  1,
  2018,
  '2018-P00006',
  '508 alle Modelle (x)',
  'The test car model - 508 alle Modelle',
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
  101060,
  10106,
  'L',
  1,
  '1PI5'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101061,
  10106,
  'E',
  0,
  '1.6'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101062,
  10106,
  'U',
  1,
  '9'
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
  10107,
  1,
  2018,
  '2018-P00007',
  '6008 alle Modelle (x)',
  'The test car model - 6008 alle Modelle',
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
  101070,
  10107,
  'L',
  1,
  '1PI6'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101071,
  10107,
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
  101072,
  10107,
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
  101073,
  10107,
  'U',
  1,
  '10'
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
  10108,
  1,
  2018,
  '2018-P00008',
  '608 alle Modelle (x)',
  'The test car model - 608 alle Modelle',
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
  101080,
  10108,
  'L',
  1,
  '1PI6'
);

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
values (
  101081,
  10108,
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
  101082,
  10108,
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
  101083,
  10108,
  'U',
  1,
  '10'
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
  2,
  1,
  2018,
  '2018-P002',
  'Car model set #2',
  'Car model set #2',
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
  201,
  2,
  10105,
  1
);


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  202,
  2,
  10106,
  2
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  203,
  2,
  10107,
  3
);

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
values (
  204,
  2,
  10108,
  4
);

update dca_car_model_number_sequence
set next_car_model_number = 9,next_car_model_set_number=3
where car_model_number_sequence_id = 1;


commit
go