/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customer persons --------------------------------

insert into dcu_customer_person (
  customer_person_id,
  customer_id,
  salutation_id,
  title,
  job_name,
  first_name,
  last_name,
  phone,
  phone2,
  mobile,
  email,
  birthday,
  is_main,
  is_driver,
  comment,
  create_date,
  change_date
)
values (
  11,
  1,
  1,
  null,
  'Verkaufer',
  'Marc',
  'Adler',
  '02224/4747',
  '02224/1717',
  null,
  'marc.adler@test.com',
  CONVERT(Datetime, '1900-02-04 00:00:00', 20),
  1,
  1,
  null,
  current_timestamp,
  current_timestamp
);

insert into dcu_customer_person (
  customer_person_id,
  customer_id,
  salutation_id,
  title,
  job_name,
  first_name,
  last_name,
  phone,
  phone2,
  mobile,
  email,
  birthday,
  is_main,
  is_driver,
  comment,
  create_date,
  change_date
)
values (
  12,
  1,
  1,
  null,
  'Verkaufer',
  'Eric',
  'Mann',
  '02224/6789',
  '02224/1718',
  null,
  'eric.mann@test.com',
  CONVERT(Datetime, '1900-09-20 00:00:00', 20),
  1,
  1,
  null,
  current_timestamp,
  current_timestamp
);


commit;


