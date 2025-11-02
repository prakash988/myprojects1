/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- System data --------------------------------

insert into lsy_salutation (
  salutation_id,
  salutation_code,
  salutation_name
)
values (
  1,
  'H',
  'Herr'
);

insert into lsy_salutation (
  salutation_id,
  salutation_code,
  salutation_name
)
values (
  2,
  'F',
  'Frau'
);


insert into lsy_dealer_status (
  dealer_status_id,
  status_code,
  status_name
)
values (
  1,
  '1',
  'active'
);


commit;

