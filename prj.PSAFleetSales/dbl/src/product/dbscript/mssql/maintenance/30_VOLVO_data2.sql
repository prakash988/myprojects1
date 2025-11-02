
begin transaction
go

/* Car */

UPDATE lca_car_model SET car_model_name='Volvo V40 MOMENTUM'
WHERE car_model_id=999002;

UPDATE lca_car_model SET car_model_name='Volvo V40 INSCRIPTION'
WHERE car_model_id=999003;

UPDATE lca_car_model SET car_model_name='Volvo XC60 BASIS (Baujahr 2015)'
WHERE car_model_id=999004;

UPDATE lca_car_model SET car_model_name='Volvo V60 BASIS '
WHERE car_model_id=999005;

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999006,
  3,
  null,  
  'Volvo V60 LINJE BUSINESS'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999007,
  3,
  null,  
  'Volvo V60 MOMENTUM'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999008,
  3,
  null,  
  'Volvo XC60  KINETIC'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999009,
  3,
  null,  
  'Volvo XC60 MOMENTUM'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999010,
  3,
  null,  
  'Volvo XC60 LINJE INSCRIPTION'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999011,
  3,
  null,  
  'Volvo XC90 (5-Sitzer, Baujahr 2015)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999012,
  3,
  null,  
  'Volvo XC90 KINETIC (7-Sitzer)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999013,
  3,
  null,  
  'Volvo XC90  INSCRIPTION (7-Sitzer)'
);

/* Sales area */
UPDATE lsy_sales_area SET sales_area_code='13',sales_area_name='13'
WHERE sales_area_id=2102;

UPDATE lsy_sales_area SET sales_area_code='14',sales_area_name='14'
WHERE sales_area_id=2103;

UPDATE lsy_sales_area SET sales_area_code='15',sales_area_name='15'
WHERE sales_area_id=2104;

UPDATE lsy_sales_area SET sales_area_code='16',sales_area_name='16'
WHERE sales_area_id=2105;

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area
)
values (
  2106,
  '17',
  '17',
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
  is_kam_sales_area
)
values (
  2107,
  '18',
  '18',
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
  is_kam_sales_area
)
values (
  2108,
  '19',
  '19',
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
  is_kam_sales_area
)
values (
  2109,
  '20',
  '20',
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
  is_kam_sales_area
)
values (
  2110,
  '21',
  '21',
  3,
  203,
  0  
);


UPDATE lsy_sales_area SET sales_area_code='102',sales_area_name='102'
WHERE sales_area_id=2404;

UPDATE lsy_sales_area SET sales_area_code='104',sales_area_name='104'
WHERE sales_area_id=2403;

UPDATE lsy_sales_area SET sales_area_code='107',sales_area_name='107'
WHERE sales_area_id=2402;

UPDATE lsy_sales_area SET sales_area_code='108',sales_area_name='108'
WHERE sales_area_id=2401;

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area
)
values (
  2411,
  '109',
  '109',
  3,
  210,
  1  
);


/* Dealer */

/*area */
UPDATE dsy_dealer SET dealer_number='111111', sales_area_id=2106, rrdi_number='11111A'
WHERE dealer_id=2001;

UPDATE dsy_dealer SET dealer_number='111112', sales_area_id=2105, rrdi_number='11111B'
WHERE dealer_id=2002;

UPDATE dsy_dealer SET dealer_number='111113', sales_area_id=2104, rrdi_number='11111C'
WHERE dealer_id=2003;

UPDATE dsy_dealer SET dealer_number='111114', sales_area_id=2106, rrdi_number='11111D'
WHERE dealer_id=2004;

UPDATE dsy_dealer SET dealer_number='111115', sales_area_id=2105, rrdi_number='11111E'
WHERE dealer_id=2005;

UPDATE dsy_dealer SET dealer_number='111116', sales_area_id=2105, rrdi_number='11111F'
WHERE dealer_id=2006;

UPDATE dsy_dealer SET dealer_number='999999', dealer_name='VOLVO CAR GERMANY GMBH', street='Siegburger Str', street_number='229', city='Köln ', zip='50679', rrdi_number='99999A'
WHERE dealer_id=2007;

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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2008,
  '111117',
  3,
  'B & E Vertriebsgesellschaft mbH',
  'Niendorfer Str.',
  '27',
  'Norderstedt',
  '22848',
  '040 5236076',
  null,
  null,
  2102,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11111G',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2009,
  '111118',
  3,
  'Autohaus Werner Bröhan GmbH ',
  'Königreicher Straße',
  '15',
  'Jork-Königreich',
  '21635',
  '04162 9430-0',
  null,
  null,
  2103,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '111H',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2010,
  '111119',
  3,
  'Autocenter König & Platen GmbH',
  'Flottenstr. ',
  '24a',
  'Berlin',
  '13407',
  '030 4089920',
  null,
  null,
  2103,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11111I',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2011,
  '111120',
  3,
  'Schachtschneider Automobile e.K. ',
  'Ulmenstr.',
  '4',
  'Potsdam',
  '14482',
  '0331 55044-0',
  null,
  null,
  2109,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11111J',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2012,
  '111121',
  3,
  'Schwabengarage GmbH',
  'Cannstatter Str.',
  '46',
  'Stuttgart',
  '70190',
  '0711 2803-01',
  null,
  null,
  2110,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11112A',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2013,
  '111122',
  3,
  'Autohaus Biegel GmbH',
  'Hans-Vogel-Straße ',
  '1-5',
  'Fürth-Poppenreuth',
  '90765',
  '0911 7566590',
  null,
  null,
  2101,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11112B',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2014,
  '111123',
  3,
  'E.R.B. Auto Zentrum GmbH',
  'Walter-Bruch-Str.',
  '1/Industrieweg',
  'Hannover',
  '30179',
  '0511 388109-0',
  null,
  null,
  2107,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11112C',
  1,
  1,
  1,
  null,
  null,
  null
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
  email,
  sales_area_id,
  mobile,
  www,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  broker_for_dealer_id,
  kam_sales_area_id,
  preferred_kam_sales_area_id
)
values (
  2015,
  '111124',
  3,
  'Autohaus Wolf Ziegenhagen GmbH',
  'Carnotstraße',
  '14',
  'Magdeburg',
  '39120',
  '0391 6230413',
  null,
  null,
  2108,
  null,
  null,
  1,
  null,
  null,
  0,
  0,
  '11112D',
  1,
  1,
  1,
  null,
  null,
  null
); 

/* Users */

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  20,
  'h.roth',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Herald',
  'Roth',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  21,
  'm.mause',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Markus',
  'Mause',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  22,
  's.menz',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Sebastian',
  'Menz',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  23,
  'a.kraus',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Anja',
  'Kraus',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  24,
  'm.weiss',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Marcel',
  'Weiss',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  25,
  's.schwarz',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Sandra',
  'Schwarz',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  26,
  'p.schmidt',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Peter',
  'Schmidt',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  27,
  'a.buchmann',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Andreas',
  'Buchmann',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  28,
  'k.engelhardt',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Kerstin',
  'Engelhardt',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  29,
  'l.appel',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Lars',
  'Appel',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  30,
  'e.sub',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Emil',
  'Süß',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  31,
  'v.meyer',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Vanessa',
  'Meyer',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  32,
  'n.heer',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Nils',
  'Heer',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  33,
  'n.kleinen',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Nicklas',
  'Kleinen',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  34,
  't.fritsche',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Timo',
  'Fritsche',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  35,
  'l.vogt',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Leonie',
  'Vogt',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  36,
  'a.Ihl',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Alexander',
  'Ihl',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  37,
  's.scholz',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Sonja',
  'Scholz',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  38,
  'b.frisch',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Boris',
  'Frisch',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  39,
  'p.bender',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Philipp',
  'Bender',
  1,
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  200,
  20,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  201,
  21,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  202,
  22,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  203,
  23,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  204,
  24,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  205,
  25,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  206,
  26,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  207,
  27,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  208,
  28,
  4,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  209,
  29,
  4,
  3
);


insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  210,
  30,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  211,
  31,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  212,
  32,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  213,
  33,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  214,
  34,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  215,
  35,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  216,
  36,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  217,
  37,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  218,
  38,
  5,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  219,
  39,
  5,
  3
);


/* USER SALES AREA */

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  200,
  20,
  2409,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  201,
  21,
  2404,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  202,
  22,
  2408,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  203,
  23,
  2403,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  204,
  24,
  2407,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  205,
  25,
  2406,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  206,
  26,
  2402,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  207,
  27,
  2401,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  208,
  28,
  2411,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  209,
  29,
  2400,
  3,
  'K'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  210,
  30,
  2102,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  211,
  31,
  2103,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  212,
  32,
  2104,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  213,
  33,
  2105,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  214,
  34,
  2106,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  215,
  35,
  2107,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  216,
  36,
  2108,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  217,
  37,
  2109,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  218,
  38,
  2110,
  3,
  'B'
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  219,
  39,
  2101,
  3,
  'B'
);



commit
go