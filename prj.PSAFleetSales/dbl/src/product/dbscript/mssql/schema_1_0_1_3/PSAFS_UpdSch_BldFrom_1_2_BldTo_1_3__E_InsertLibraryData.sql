/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- System data --------------------------------

insert into lsy_used_car_dealer_type (
  used_car_dealer_type_id,
  used_car_dealer_type_code,
  used_car_dealer_type_name
)
values (
  1,
  'P',
  'Professional'
);

insert into lsy_used_car_dealer_type (
  used_car_dealer_type_id,
  used_car_dealer_type_code,
  used_car_dealer_type_name
)
values (
  2,
  'C',
  'Professional Center'
);


commit;

