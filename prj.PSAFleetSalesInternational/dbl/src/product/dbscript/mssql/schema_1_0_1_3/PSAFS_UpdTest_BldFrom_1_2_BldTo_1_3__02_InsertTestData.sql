/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customers --------------------------------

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
  country_id,
  phone,
  phone2,
  fax,
  mobile,
  email,
  www
)
values (
  1,
  1001,
  10012,
  null,
  '102437',
  'Accenture GmbH',
  'Campus Kronberg',
  '1',
  'Kronberg',
  '61476',
  1,
  '06196 / 5760',
  null,
  '06196 / 576613',
  null,
  null,
  null
);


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
  country_id,
  phone,
  phone2,
  fax,
  mobile,
  email,
  www
)
values (
  2,
  1003,
  10032,
  null,
  '003913',
  'DBV-Service GmbH',
  'Claire-Waldoff-Straße',
  '7',
  'Berlin',
  '10117',
  1,
  '030 - 31 904 333/334',
  null,
  '030 - 31904 - 335',
  null,
  null,
  null
);


update dcu_customer 
set create_date = current_timestamp,  change_date = current_timestamp;


commit;

