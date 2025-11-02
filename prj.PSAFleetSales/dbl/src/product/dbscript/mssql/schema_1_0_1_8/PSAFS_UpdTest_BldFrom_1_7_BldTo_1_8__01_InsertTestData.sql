/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Contacts --------------------------------

insert into dcu_customer (
  customer_id,
  dealer_id,
  responsible_dealer_person_id,
  preferred_sales_area_id,
  business_customer_number,
  customer_name,
  street,
  street_number,
  city,
  zip,
  phone,
  fax,
  email,
  www,
  customer_type,
  customer_buy_phase_state,
  customer_care_type,
  create_date,
  change_date
)
values (
  1001,
  1,
  null,
  null,
  '102437',
  'Accenture GmbH',
  'Campus Kronberg',
  '1',
  'Kronberg',
  '61476',
  '06196 / 5760',
  '06196 / 576613',
  null,
  null,
  'C',
  'F',
  'D',
  current_timestamp,
  current_timestamp
);

insert into dcu_customer_mandant_group (
  customer_mandant_group_id,
  peugeot_customer_id,
  citroen_customer_id,
  create_date,
  change_date
)
values (
  1,
  1,
  1001,
  current_timestamp,
  current_timestamp
);


commit;

