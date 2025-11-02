/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- System data --------------------------------

insert into lsy_country (
  country_id,
  country_code,
  country_name
)
values (
  1,
  'DEU',
  'Deutschland'
);



commit;

