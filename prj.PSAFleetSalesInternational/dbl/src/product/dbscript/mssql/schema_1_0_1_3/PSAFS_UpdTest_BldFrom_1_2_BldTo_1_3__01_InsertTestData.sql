/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;


-- System data --------------------------------

insert into lsy_sales_area (
  sales_area_id,
  mandant_id,
  sales_area_code,
  sales_area_name
)
values (
  101,
  1,
  '22',
  '22'
);

insert into lsy_sales_area (
  sales_area_id,
  mandant_id,
  sales_area_code,
  sales_area_name
)
values (
  102,
  1,
  '24',
  '24'
);

insert into lsy_sales_area (
  sales_area_id,
  mandant_id,
  sales_area_code,
  sales_area_name
)
values (
  103,
  1,
  '34',
  '34'
);

insert into lsy_sales_area (
  sales_area_id,
  mandant_id,
  sales_area_code,
  sales_area_name
)
values (
  104,
  1,
  '35',
  '35'
);

insert into lsy_sales_area (
  sales_area_id,
  mandant_id,
  sales_area_code,
  sales_area_name
)
values (
  105,
  1,
  '36',
  '36'
);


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
  service_contract
)
values (
  1001,
  '196601',
  1,
  'Autohaus Pflanz GmbH',
  'Fredeburger Str.',
  '49',
  'Lennestadt',
  '57368',
  null,
  null,
  null,
  'info@autohaus-pflanz.de',
  null,
  1,
  101,
  1,
  1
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
  used_car_dealer_type_id
)
values (
  1002,
  '137703',
  1,
  'Löwen-Automobile Waldeck-Frankenberg GmbH & Co. KG',
  'Schloßstr.',
  '18',
  'Edertal',
  '34549',
  '05623/949827',
  '05623/4034',
  null,
  'spratte@krummel.de',
  null,
  1,
  102,
  1,
  0,
  1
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
  service_contract
)
values (
  1003,
  '111510',
  1,
  'Autohaus Wolf GmbH',
  'Mollenbachstr.',
  '39',
  'Leonberg',
  '71229',
  '07152/308030',
  '07152/308038',
  null,
  'info@autohaus-wolf-leo.de',
  null,
  1,
  103,
  1,
  0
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
  service_contract
)
values (
  1004,
  '113507',
  1,
  'Autohaus Stampfer GmbH',
  'Stäffeleswiesen',
  '10',
  'Heidenheim',
  '89522',
  '07321/27290',
  '07321/272920',
  null,
  'aa@autohaus-stampfer.de',
  null,
  1,
  104,
  1,
  0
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
  used_car_dealer_type_id
)
values (
  1005,
  '118308',
  1,
  'MAT GmbH',
  'Egglkofenstraße',
  '1',
  'Mühldorf',
  '84453',
  '08631/98470',
  '08631/984729',
  null,
  'manfred.fischer@peugeotpartner-matgmbh.de',
  null,
  1,
  105,
  1,
  0,
  1
);

-- Dealer persons ----------------------------

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10012,
  1001,
  null,
  '10012',
  1,
  'Friedemann',
  'Spratte',
  null,
  null,
  null,
  1
);

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10031,
  1003,
  null,
  '10031',
  1,
  'Alonso',
  'Gutjahr',
  null,
  null,
  null,
  1
);

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10032,
  1003,
  null,
  '10032',
  1,
  'Gerd',
  'Wolf',
  null,
  null,
  null,
  1
);


insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10041,
  1004,
  null,
  '10041',
  1,
  'Steffen',
  'Ullrich',
  null,
  null,
  null,
  1
);


insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10051,
  1005,
  null,
  '10051',
  1,
  'Manfred',
  'Fischer',
  null,
  null,
  null,
  1
);

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  user_id,
  person_ident,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  10052,
  1005,
  null,
  '10052',
  1,
  'Michael',
  'Kostner',
  null,
  null,
  null,
  1
);


update dsy_dealer 
set create_date = current_timestamp,  change_date = current_timestamp
where mandant_id = 1;

update dsy_dealer_person 
set create_date = current_timestamp,  change_date = current_timestamp
where dealer_id in (select dealer_id from dsy_dealer where mandant_id = 1)

commit;

