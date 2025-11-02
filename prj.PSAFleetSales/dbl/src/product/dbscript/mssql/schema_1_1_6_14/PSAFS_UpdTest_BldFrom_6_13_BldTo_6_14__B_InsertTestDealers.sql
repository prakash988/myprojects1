/*
  Inserts test dealer data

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
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported
)
values (
  2001,
  '6666',
  3,
  'DS Commerce GmbH',
  'Widdersdorfer Str.',
  '345',
  'Köln',
  '50933',
  '0221/498770',
  '0221/4987766',
  null,
  'niederlassung.koeln@ds-koeln.de',
  'www.ds-in-koeln.de',
  1,
  2,
  1,
  1,
  0,
  '6666',
  0,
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
  service_contract,
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported
)
values (
  2002,
  '6080',
  3,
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
  0,
  0,
  '6080',
  0,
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
  service_contract,
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported
)
values (
  2003,
  '6145',
  3,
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
  0,
  1,
  '6145',
  0,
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
  service_contract,
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported
)
values (
  2004,
  '6232',
  3,
  'Autohaus Hempel GmbH',
  'Im Kettelfeld',
  '4',
  'Rheinbreitbach',
  '53619',
  '02224/4745',
  '02224/942620',
  null,
  'autohaus.hempel@ds-haendler.de',
  'www.kfz-hempel.de',
  1,
  2,
  1,
  0,
  1,
  '6232',
  0,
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
  service_contract,
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported
)
values (
  2005,
  '6195',
  3,
  'Autohaus Bohn GmbH',
  'Karlsruher Straße',
  '41',
  'Baden-Baden',
  '76532',
  '07221/63527',
  '07221/17006',
  null,
  'service-ds@autohaus-bohn.de',
  'www.autohaus-bohn.de',
  1,
  4,
  1,
  0,
  1,
  '6195',
  0,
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
  service_contract,
  spare_parts_sales_contract,
  rrdi_number,
  is_mandant_dealer,
  is_owned_by_mandant,
  is_car_bonus_application_supported,
  create_date,
  change_date
)
values (
  2006,
  '6555',
  3,
  'Autogalerie Köhler GmbH',
  'Heeser Straße',
  '56',
  'Siegen',
  '57072',
  '0271/230950',
  '0271/2309516',
  null,
  'julia.ottersbach@dspartner-koehler.de',
  null,
  1,
  2,
  1,
  1,
  1,
  '6555',
  0,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

update dsy_dealer_mandant_group 
set ds_dealer_id = 2006
where dealer_mandant_group_id = 1;


-- Dealer persons ----------------------------

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20011,
  2001,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20012,
  2001,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20013,
  2001,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20021,
  2,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20031,
  2003,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20032,
  2003,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20041,
  2004,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20042,
  2004,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20051,
  2005,
  null,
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
  sso_user_id,
  salutation_id,
  first_name,
  last_name,
  email,
  phone,
  mobile,
  active
)
values (
  20052,
  2005,
  null,
  1,
  'Markus',
  'Mai',
  null,
  null,
  null,
  1
);

commit
go


