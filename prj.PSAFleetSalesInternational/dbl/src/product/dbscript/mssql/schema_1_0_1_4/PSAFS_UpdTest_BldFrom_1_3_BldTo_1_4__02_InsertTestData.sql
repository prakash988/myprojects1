/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Dealers --------------------------------

insert into dsy_dealer (
  dealer_id,
  dealer_number,
  mandant_id,
  dealer_name,
  street,
  street_number,
  city,
  zip,
  phone,
  fax,
  mobile,
  email,
  www,
  dealer_status_id,
  sales_area_id,
  sales_contract,
  service_contract,
  create_date,
  change_date
)
values (
  1006,
  '297005',
  1,
  'Autogalerie Köhler GmbH',
  'Heeser Straße',
  '56',
  'Siegen',
  '57072',
  '0271/230950',
  '0271/2309516',
  null,
  'julia.ottersbach@peugeotpartner-koehler.de',
  null,
  1,
  102,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_dealer (
  dealer_id,
  dealer_number,
  mandant_id,
  dealer_name,
  street,
  street_number,
  city,
  zip,
  phone,
  fax,
  mobile,
  email,
  www,
  dealer_status_id,
  sales_area_id,
  sales_contract,
  service_contract,
  create_date,
  change_date
)
values (
  6,
  '297005',
  2,
  'Autogalerie Köhler GmbH',
  'Heeser Straße',
  '56',
  'Siegen',
  '57072',
  '0271/230950',
  '0271/2309516',
  null,
  'julia.ottersbach@citroenpartner-koehler.de',
  null,
  1,
  2,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_dealer_mandant_group (
  dealer_mandant_group_id,
  peugeot_dealer_id,
  citroen_dealer_id,
  create_date,
  change_date
)
values (
  1,
  1006,
  6,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


commit;

