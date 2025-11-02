/*
  Inserts "library" & "test" data for the VOLVO mandant

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

/* System */

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name
)
values (
  3,
  'V',
  'Volvo'
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
select task_category_id + 200, task_category_name, 3
from lta_task_category
where mandant_id = 1;


insert into lsy_external_system (
  external_system_id,
  mandant_id,
  external_system_code,
  external_system_name)  
select external_system_id + 200, 3, SUBSTRING (external_system_code, 0, len(external_system_code) - 1) + 'V', REPLACE(external_system_name, 'PEUGEOT', 'VOLVO')
from lsy_external_system
where mandant_id = 1;


insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  mandant_id
)
values (
  2001,
  'Volvo',  
  3
);


insert into lsy_region (
  region_id,
  mandant_id,
  region_code,
  region_name,
  is_dealer_region)  
select region_id + 200, 3, region_code, region_name, is_dealer_region
from lsy_region
where mandant_id = 1;


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area
)
select sales_area_id + 2000, sales_area_code, sales_area_name, 3, region_id + 200, is_kam_sales_area
from lsy_sales_area
where mandant_id = 1 and sales_area_id < 1000000;


insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
select zip_sales_area_id + 2000, sales_area_id + 2000, zip_rule, included
from lsy_zip_sales_area 
where sales_area_id < 1000; 


insert into dsy_system_configuration (
  system_configuration_id,
  mandant_id,
  new_customer_contract_minimal_customer_total_vehicle_count,
  new_customer_contract_minimal_contract_total_vehicle_count,
  usage_of_expired_customer_contract_in_days,
  opt_in_email_response_in_days,
  max_diff_between_application_and_sales_contract_date_in_days,
  max_diff_between_application_and_sales_contract_date_warning,
  max_diff_between_new_application_and_missing_external_car_in_days
)
select
  3,
  3,
  new_customer_contract_minimal_customer_total_vehicle_count,
  new_customer_contract_minimal_contract_total_vehicle_count,
  usage_of_expired_customer_contract_in_days,
  opt_in_email_response_in_days,
  max_diff_between_application_and_sales_contract_date_in_days,
  max_diff_between_application_and_sales_contract_date_warning,
  max_diff_between_new_application_and_missing_external_car_in_days
from dsy_system_configuration
where mandant_id = 1;  


/* Car */

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999001,
  3,
  null,  
  'Volvo XC90 KINETIC (5-Sitzer)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999002,
  3,
  null,  
  'Der neue Volvo V90 MOMENTUM  D4 8-Gang Geartronic'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999003,
  3,
  null,  
  'Volvo S90 Alle Modelle (außer R-Design)'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999004,
  3,
  null,  
  'Volvo XC60 SUMMUM  D3 6-Gang Schaltgetriebe'
);

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  999005,
  3,
  null,  
  'Volvo V40 INSCRIPTION  T2 6-Gang Schaltgetriebe'
);




insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order)
values (
  201,
  3,
  'B',
  'B',
  'Kleinwagen',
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
  sort_order)
values (
  202,
  3,
  'M1',
  'M1',
  'Mittelklasse',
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
  sort_order)
values (
  203,
  3,
  'M2',
  'M2',
  'Obere Mittelklasse',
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
  sort_order)
values (
  204,
  3,
  'D',
  'D',
  'Oberklasse',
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
  sort_order)
values (
  205,
  3,
  'F',
  'F',
  'Luxusklasse',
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
  sort_order)
values (
  206,
  3,
  'S',
  'S',
  'Sportwagen',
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
  sort_order)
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

/* Contract condition */

insert into lcu_contract_type_group (
  contract_type_group_id,
  mandant_id,
  contract_type_group_code,
  contract_type_group_name,
  visible
)
values (
  201,
  3,
  '201',
  'VOLVO contract type group',
  0
);

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  201,
  201,
  '201',
  'Leasinggesellschaften',
  'L',
  1,
  1,
  1,
  0,
  0,
  'D'
);

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  202,
  201,
  '202',
  'Lieferabkommen',
  'G',
  1,
  1,
  1,
  0,
  0,
  'D'
);

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  203,
  201,
  '203',
  'Rahmenabkommen',
  'G',
  1,
  0,
  1,
  0,
  0,
  'D'
);

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  204,
  201,
  '204',
  'Fahrschulen ',
  'F',
  1,
  1,
  1,
  0,
  0,
  'D'
);


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999001,
  201,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999002,
  201,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999003,
  201,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999004,
  201,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999005,
  201,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999006,
  201,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999007,
  201,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999008,
  201,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999009,
  201,
  12
);



insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999010,
  202,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999011,
  202,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999012,
  202,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999013,
  202,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999014,
  202,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999015,
  202,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999016,
  202,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999017,
  202,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999018,
  202,
  12
);



insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999019,
  203,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999020,
  203,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999021,
  203,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999022,
  203,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999023,
  203,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999024,
  203,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999025,
  203,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999026,
  203,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999027,
  203,
  12
);



insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999028,
  204,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999029,
  204,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999030,
  204,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999031,
  204,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999032,
  204,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999033,
  204,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999034,
  204,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999035,
  204,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
values (
  999036,
  204,
  12
);


/* Customer */ 

insert into lcu_customer_branch_group (
  customer_branch_group_id,  
  mandant_id,
  customer_branch_group_code,
  customer_branch_group_name
)
values (
  201,
  3,
  '201',
  'VOLVO TEMPORARY AGGREGATOR GROUP'
);


insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active
)
select 
  customer_branch_id + 2000,
  201,
  customer_branch_code + 2000,
  customer_branch_name,
  active
from lcu_customer_branch
where customer_branch_group_id = 1  


insert into lcu_customer_classification (
  customer_classification_id,
  mandant_id,
  customer_classification_code,
  customer_classification_name,
  customer_care_type
)
select
  customer_classification_id + 200,
  3,
  customer_classification_code,
  customer_classification_name,
  customer_care_type
from lcu_customer_classification
where mandant_id = 1;


insert into lcu_customer_interest_group (
  customer_interest_group_id,
  mandant_id,
  customer_interest_group_code,
  customer_interest_group_name,
  customer_interest_type
)
select
  customer_interest_group_id + 200,
  3,
  customer_interest_group_code,
  customer_interest_group_name,
  customer_interest_type
from lcu_customer_interest_group
where mandant_id = 1;


insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
select
  customer_interest_id + 2000,
  customer_interest_group_id + 200,
  customer_interest_code,
  customer_interest_name,
  active
from lcu_customer_interest
where customer_interest_group_id < 100;


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  is_dealer_group
)
select   
  customer_origin_group_id + 200,
  customer_origin_group_code,
  customer_origin_group_name,
  3,
  is_dealer_group
from lcu_customer_origin_group
where mandant_id = 1;


insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active
)
select
  customer_origin_id + 20000,
  customer_origin_group_id + 200,
  customer_origin_code,
  customer_origin_name,
  active
from lcu_customer_origin
where customer_origin_group_id < 100


/* Dealer */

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
  2001,
  '111001',
  3,
  'Autohaus Bleuel GmbH',
  'Dieselstrasse',
  '22-24',
  'Kerpen-Sindorf',
  '50170',
  '02273 95950',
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
  '11100A',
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
  2002,
  '111002',
  3,
  'Volvo Heinz Autocenter GmbH & Co. KG',
  'Am Mombacher Kreisel',
  '3',
  'Mainz',
  '55120',
  '06131 9962-200',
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
  '11100B',
  1,
  0,
  0,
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
  2003,
  '111003',
  3,
  'Auto Reichold GmbH & Co KG',
  'Homburger Str.',
  '65',
  'Bad Vilbel',
  '61118',
  '06101 544400',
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
  '11100C',
  1,
  1,
  0,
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
  2004,
  '111004',
  3,
  'Moll GmbH & Co. KG',
  'Schirmerstr.',
  '41-43',
  'Düsseldorf',
  '40211',
  '0211 173650',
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
  '11100D',
  1,
  1,
  0,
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
  2005,
  '222001',
  3,
  'Autohaus Hessengarage GmbH - VC Automobile',
  'Hanauer Landstraße',
  '119a',
  'Frankfurt-Ostend',
  '60314',
  '069 39 00 05 - 300',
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
  '22200A',
  1,
  1,
  0,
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
  2006,
  '222002',
  3,
  'Autohaus Hessengarage GmbH - VC Automobile',
  'Nieder Kirchweg',
  '121',
  'Frankfurt-Nied',
  '65934',
  '069 39 000 50',
  null,
  null,
  2102,
  null,
  null,
  1,
  null,
  2005,
  0,
  0,
  '22200H',
  1,
  1,
  0,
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
  2007,
  '999000',
  3,
  'Volvo Car Germany',
  'Nieder Kirchweg',
  '222',
  'Frankfurt-Nied',
  '65934',
  '069 41 111 51',
  null,
  null,
  2102,
  null,
  null,
  1,
  null,
  null,
  1,
  0,
  '99900U',
  1,
  1,
  0,
  null,
  null,
  null
);  

/* Users */

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  12,
  1,
  1,
  3
);


commit
go