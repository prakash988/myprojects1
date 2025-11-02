/*
  Inserts "DS" mandant data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

/* Mandant */

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name)
values (
  3,
  'D',
  'DS'
);


/* Region */

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  201,
  3,
  '1',
  'Nord/Ost',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  202,
  3,
  '2',
  'Mitte/West',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  203,
  3,
  '3',
  'Süd',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region,
  create_date,
  change_date
)
values (
  210,
  3,
  '10',
  'Sonstige',
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


/* Sales area */

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2016,
  '16',
  '16',
  3,
  201,
  0
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2026,
  '26',
  '26',
  3,
  202,
  0
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2036,
  '36',
  '36',
  3,
  203,
  0
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2100,
  '100',
  '100',
  3,
  210,
  1
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2101,
  '101',
  '101',
  3,
  210,
  1
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2102,
  '102',
  '102',
  3,
  210,
  1
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2103,
  '103',
  '103',
  3,
  210,
  1
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2104,
  '104',
  '104',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2105,
  '105',
  '105',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2106,
  '106',
  '106',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2110,
  '110',
  '110',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2111,
  '111',
  '111',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2112,
  '112',
  '112',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2113,
  '113',
  '113',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2114,
  '114',
  '114',
  3,
  210,
  1
);


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2115,
  '115',
  '115',
  3,
  210,
  1
);


/* 100 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2001,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '36',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2002,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '63',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2003,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '8',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2004,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '87',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2005,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '88',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2006,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '89',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2007,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '9',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2008,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 3),
  '99',
  0
);


/* 101 */
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2009,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '55',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2010,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '6',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2011,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '63',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2012,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '7',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2013,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '87',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2014,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '88',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2015,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 3),
  '89',
  1
);


/* 103 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2016,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '2',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2017,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '3',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2018,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '33',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2019,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '35',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2020,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '36',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2021,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 3),
  '39',
  0
);


/* 111 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2022,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 3),
  '33',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2023,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 3),
  '35',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2024,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 3),
  '4',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2025,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 3),
  '5',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2026,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 3),
  '55',
  0
);

/* 112 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2027,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 3),
  '0',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2028,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 3),
  '1',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2029,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 3),
  '39',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2030,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 3),
  '99',
  1
);


/* Financing provider */

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, 
  mandant_id
) 
values (
  2001,
  'akf bank',
  current_timestamp,
  current_timestamp, 
  3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, 
  mandant_id
) 
values (
  2002,
  'ALD International SAS & Co. KG',
  current_timestamp,
  current_timestamp, 
  3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, 
  mandant_id
) 
values (
  2003,
  'Alphabet Fuhrparkmanagement GmbH',
  current_timestamp,
  current_timestamp, 
  3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2004,
  'ARVAL Deutschland GmbH',
  current_timestamp,
  current_timestamp, 
  3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2005,
  'Athlon Car Lease Germany',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2006,
  'CITROËN Bank',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2007,
  'Commerz Real Autoleasing GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2008,
  'Daimler Fleet Managment GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2009,
  'Deutsche Leasing Fleet GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2010,
  'Directlease.de',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2011,
  'GE Auto Service-Leasing GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2012,
  'Hannover Leasing Automotive GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2013,
  'LeasePlan Deutschland GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2014,
  'Mobility Concept GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2015,
  'Santander Consumer Leasing GmbH',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2016,
  'SIXT Leasing AG',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2017,
  'Sonstige',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  create_date,
  change_date, mandant_id
) 
values (
  2018,
  'VR-Leasing AG',
  current_timestamp,
  current_timestamp, 3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  mandant_id
)
values (
  2020,
  'VW Leasing',
  3
);


/* External system */

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  202,
  3,
  'BKOAD',
  'BKO (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  203,
  3,
  'OPVAD',
  'OPV (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  204,
  3,
  'ARCAD',
  'ARCAD (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  205,
  3,
  'SSOAD',
  'PSAFS SSO (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  206,
  3,
  'DIAAD',
  'DIALOG (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  207,
  3,
  'ESSAD',
  'ESSOR (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  208,
  3,
  'PFAD',
  'PROFLEETS (DS)'
);

insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)
values (
  209,
  3,
  'AOAD',
  'AO (DS)'
);


/* Customer origin group */

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  is_dealer_group)
values (
  201,
  '1',
  'Zentral importiert',
  3,
  0
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  is_dealer_group)
values (
  202,
  '2',
  'Zentral erfasst',
  3,
  0
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  is_dealer_group)
values (
  203,
  '3',
  'Lokal erfasst',
  3,
  1
);


/* customer origin */

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20101,
  201,
  '39',
  'Lieferantenaktion 2013',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20201,
  202,
  '33',
  'Innendienst',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20202,
  202,
  '36',
  'CC-Nachfassaktion',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20203,
  202,
  '37',
  'Akquise durch KAM',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20301,
  203,
  '2',
  'Bestehende Kunden',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20302,
  203,
  '3',
  'Kontakaufnahme durch Kunde',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20303,
  203,
  '4',
  'Kaltakquise per Außendienstbesuch',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20304,
  203,
  '5',
  'Kaltakquise per Telefon',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20305,
  203,
  '6',
  'Kaltakquise per Direct Mail',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20306,
  203,
  '7',
  'Messekontakt/Veranstaltung',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20307,
  203,
  '8',
  'Persönlicher Kontakt',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20308,
  203,
  '9',
  'Kontaktvermittlung durch Mitarbeiter',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20309,
  203,
  '10',
  'Vermittlung durch Kunden',
  1
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active)
values (
  20310,
  203,
  '11',
  'Sonstiges',
  1
);


/* Customer interest group */

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  customer_interest_type,
  create_date,
  change_date
)
values (
  201,
  'D1',
  'DÉPECHE',
  3,
  'P',
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  customer_interest_type,
  create_date,
  change_date
)
values (
  202,
  'M1',
  'MESSEN',
  3,
  'P',
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  customer_interest_type,
  create_date,
  change_date
)
values (
  203,
  'V1',
  'VERANSTALTUNGEN',
  3,
  'P',
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);  

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  mandant_id,
  customer_interest_group_code,
  customer_interest_group_name,
  customer_interest_type
)
values (
  251,
  3, 
  'F1',
  'Fuhrparkangaben',
  'C'
);



/* Customer interest */

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2011,
  'PRINT',
  'Print',
  201,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2012,
  'NEWSLETTER',
  'Newsletter',
  201,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2021,
  'PKW',
  'PKW-IAA',
  202,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2022,
  'NFZ',
  'NFZ-IAA',
  202,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2031,
  'NATIONAL',
  'national',
  203,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  active,
  create_date,
  change_date
)
values (
  2032,
  'INTERNATIONAL',
  'international',
  203,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);  


insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2511,
  251,
  'SMALL_CAR',
  'Kleinwagen',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2512,
  251,
  'COMPACT_CLASS',
  'Kompaktklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2513,
  251,
  'MIDDLE_CLASS',
  'Obere Mittelklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2514,
  251,
  'HIGH_CLASS',
  'Oberklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2515,
  251,
  'SUV',
  'SUV/VAN',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  2516,
  251,
  'E-MOBIL',
  'E-Mobilität',
  1
);


/* Customer classification */

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  201,
  'A',
  'A-Kunde',
  3,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  202,
  'B',
  'B-Kunde',
  3,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  203,
  'C',
  'C-Kunde',
  3,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  204,
  'D',
  'D-Kunde',
  3,
  'K'
); 


/* Customer branch group */

-- CITROEN --
insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  201,
  '201',
  'Autovermietung',
  3,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  202,
  '202',
  'Handwerk',
  3,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  203,
  '203',
  'Dienstleister',
  3,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  204,
  '204',
  'Behörden',
  3,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  205,
  '205',
  'Industrie',
  3,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  206,
  '206',
  'Sonstiges',
  3,
  current_timestamp,
  current_timestamp
);            


/* Customer branch */

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2001,
  201,
  '2001',
  'Autovermietung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2002,
  201,
  '2002',
  'lokale Autovermietung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2003,
  201,
  '2003',
  'nationale/internationale Autovermietung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2004,
  201,
  '2004',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2005,
  202,
  '2005',
  'Handwerk',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2006,
  202,
  '2006',
  'Bäcker und Konditor',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2007,
  202,
  '2007',
  'Baugewerbe',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2008,
  202,
  '2008',
  'Bekleidung und Leder u. Textilhandw, Reinigung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2009,
  202,
  '2009',
  'Dachdecker',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2010,
  202,
  '2010',
  'Druck -und Papiergewerbe',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2011,
  202,
  '2011',
  'Einzelhandels- u. Fillialunternehmen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2012,
  202,
  '2012',
  'Eisen- u. Metallhandwerk',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2013,
  202,
  '2013',
  'Elektriker',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2014,
  202,
  '2014',
  'Floristen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2015,
  202,
  '2015',
  'Holzverarbeitung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2016,
  202,
  '2016',
  'Gebäude- u. Reinigungsunternehmen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2017,
  202,
  '2017',
  'Installateure',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2018,
  202,
  '2018',
  'Kundendienst, Services, Technischer Notfallservice',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2019,
  202,
  '2019',
  'Maler u. Lackierer',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2020,
  202,
  '2020',
  'Metzger, Fleischer',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2021,
  202,
  '2021',
  'Moebelhandwerk',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2022,
  202,
  '2022',
  'Nahrungs- u. Genussmittel, Getränke',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2023,
  202,
  '2023',
  'Garten/Landschaftsbau, Baumschulen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2024,
  202,
  '2024',
  'Glas, Keramik, Steine u. Erde',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2025,
  202,
  '2025',
  'Raumausstatter',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2026,
  202,
  '2026',
  'Schlossereien',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2027,
  202,
  '2027',
  'Schornsteinfeger',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2028,
  202,
  '2028',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2029,
  203,
  '2029',
  'Dienstleister',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2030,
  203,
  '2030',
  'Fahrschule',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2031,
  203,
  '2031',
  'Grosshandel u. Vertrieb',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2032,
  203,
  '2032',
  'Horte, Heime und Tagesstätten',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2033,
  203,
  '2033',
  'Packer u. Kurierdienst',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2034,
  203,
  '2034',
  'Party-, Catering- und Frischdienste',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2035,
  203,
  '2035',
  'Sozialdienste, Altenpflege etc.',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2036,
  203,
  '2036',
  'Transport- u. Fuhrunternehmen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2037,
  203,
  '2037',
  'Verlagwesen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2038,
  203,
  '2038',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2039,
  204,
  '2039',
  'Behörden',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2040,
  204,
  '2040',
  'Kommunale Einrichtungen',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2041,
  204,
  '2041',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2042,
  205,
  '2042',
  'Industrie',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2043,
  205,
  '2043',
  'Versorger',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2044,
  205,
  '2044',
  'Produktion & Verarbeitung',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2045,
  205,
  '2045',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,
  create_date,
  change_date
)
values (
  2046,
  206,
  '2046',
  'Sonstiges',
  1,
  current_timestamp,
  current_timestamp
);


/* Vehicle segment */

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  201,
  3,
  'B',
  'B',
  'C1,C3,DS3,C3 Picasso,C-Zero',
  1,
  0,
  1
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  202,
  3,
  'M1',
  'M1',
  'C4,C4 Picasso,DS4',
  1,
  0,
  2
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  203,
  3,
  'M2',
  'M2',
  'C5,DS5,C8',
  1,
  0,
  3
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  204,
  3,
  'H1',
  'H1',
  'C6',
  1,
  0,
  4
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  205,
  3,
  'VU1',
  'VU1',
  'Berlingo,Nemo',
  1,
  0,
  5
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  206,
  3,
  'GEL',
  'GEL',
  'C4 Aircross,C-Crosser',
  1,
  0,
  6
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  207,
  3,
  'K1',
  'K1',
  'Jumpy',
  1,
  0,
  7
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  208,
  3,
  'K234',
  'K2+K3+K4',
  'Jumper',
  1,
  0,
  8
);



insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  209,
  3,
  'LKW',
  'LKW größer 3,5 t',  
  null,
  1,
  0,   
  9
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  299,
  3,
  'TOTAL',
  'Gesamtzahl (geschätzt)',
  null,
  1,
  1,
  99
);





commit
go
