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
  1,
  2,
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
  2,
  2,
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
  3,
  2,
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
  4,
  2,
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
  5,
  2,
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
  1,
  '999',
  2,
  'CITROEN Commerce GmbH',
  'Widdersdorfer Str.',
  '345',
  'Köln',
  '50933',
  '0221/498770',
  '0221/4987766',
  null,
  'niederlassung.koeln@citroen-koeln.de',
  'www.citroen-in-koeln.de',
  1,
  2,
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
  service_contract
)
values (
  2,
  '1080',
  2,
  'Autohaus Hübel, Inh. Karl Hübel',
  'Zum Hasensprung',
  '1',
  'Öhringen',
  '74613',
  '07941/984100',
  '07941/984150',
  null,
  'autohaus.huebel@online.de',
  'www.autohaus-huebel.de',
  1,
  3,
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
  3,
  '1145',
  2,
  'Autohaus Honig GmbH',
  'Auf der Roese',
  '12',
  'Hilchenbach',
  '57271',
  '02733/2515',
  '02733/2255',
  null,
  'autohaus.honig@t-online.de',
  'www.autohaushonig.de',
  1,
  1,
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
  4,
  '1232',
  2,
  'Autohaus Hempel GmbH',
  'Im Kettelfeld',
  '4',
  'Rheinbreitbach',
  '53619',
  '02224/4745',
  '02224/942620',
  null,
  'autohaus.hempel@citroen-haendler.de',
  'www.kfz-hempel.de',
  1,
  2,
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
  5,
  '1195',
  2,
  'Autohaus Bohn GmbH',
  'Karlsruher Straße',
  '41',
  'Baden-Baden',
  '76532',
  '07221/63527',
  '07221/17006',
  null,
  'service-citroen@autohaus-bohn.de',
  'www.autohaus-bohn.de',
  1,
  4,
  1,
  0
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
  11,
  1,
  null,
  '11',
  1,
  'Thomas',
  'Natusch',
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
  12,
  1,
  null,
  '12',
  2,
  'Ute',
  'Kopal',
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
  13,
  1,
  null,
  '13',
  1,
  'Peter',
  'Hoffmann',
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
  21,
  2,
  null,
  '21',
  1,
  'Sven',
  'Ochs',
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
  31,
  3,
  null,
  '31',
  1,
  'Christian',
  'Hannig',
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
  32,
  3,
  null,
  '32',
  1,
  'Roland',
  'Hecker',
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
  41,
  4,
  null,
  '41',
  1,
  'Sebastian',
  'Marcy',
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
  42,
  4,
  null,
  '42',
  1,
  'Lukasz',
  'Otulak',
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
  51,
  5,
  null,
  '51',
  1,
  'Andreas',
  'Baer',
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
  52,
  5,
  null,
  '52',
  1,
  'Markus',
  'Mai',
  null,
  null,
  null,
  1
);


update dsy_dealer 
set create_date = current_timestamp,  change_date = current_timestamp;

update dsy_dealer_person 
set create_date = current_timestamp,  change_date = current_timestamp;

commit;

