/*
  Updates test data

  (c) 2014 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- users --------------------------------

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  active,
  contact_documentation_max_days,
  create_date,
  change_date
)
values (
  17,
  'WOLF',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Gerd',
  'Wolf',
  null,
  1,
  1,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  170,
  17,
  9,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


insert into esy_sso_user (
 sso_user_id,
 user_ident,
 mandant_id,
 user_id,
 first_name,
 last_name,
 rrdi_number,
 active,
 create_date,
 change_date
)
values (
  17,
  '17',
  1,
  17,
  'Gerd',
  'Wolf',
  '111510', /* dealer_id = 1003 */
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

update dsy_dealer_person
set sso_user_id = 17
where dealer_person_id = 10032
go


-- dealers --------------------------------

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
  create_date,
  change_date,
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
  spare_parts_sales_contract
)
values (
  1007,
  '499999',
  1,
  'PEUGEOT DEUTSCHLAND GMBH',
  'Armand-Peugeot-Straße',
  '1',
  'Saarbrücken',
  '66119',
  '01801/111999',
  NULL,
  NULL,
  105,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,
  NULL,
  NULL,
  1,
  1,
  NULL,
  1,
  0,
  '499999',
  1,
  0,
  0)
go  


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
  create_date,
  change_date,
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
  spare_parts_sales_contract
)
values (
  7,
  '9998',
  2,
  'CITROËN Deutschland',
  'André-Citroën-Straße',
  NULL,
  'Köln',
  '51149',
  '+49 (0) 2203 / 44 59',
  '+49 (0) 2203 / 44 59',
  NULL,
  5,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,  
  NULL,
  NULL,
  1,
  1,
  NULL,
  1,
  0,
  '9998',
  1,
  0,
  0)  
go

-- customers --------------------------------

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
  create_date,
  change_date,
  customer_type,
  customer_buy_phase_state,
  customer_origin_id,
  master_customer_id,
  external_customer_ident,
  customer_care_type,
  customer_classification_id,
  customer_branch_id,
  employee_count,
  private_vehicle_lifetime,
  annual_private_vehicle_mileage,
  commercial_vehicle_lifetime,
  annual_commercial_vehicle_mileage,
  vehicle_annual_demand,
  vehicle_annual_demand_for_mandant,
  financing_type_id,
  financing_provider_id,
  customer_address_changed_by,
  customer_address_changed_at,
  customer_profile_changed_by,
  customer_profile_changed_at,
  vehicle_profile_changed_by,
  vehicle_profile_changed_at,
  last_contract_id,
  customer_dealer_access_type
)
values (
  3,
  1007,
  NULL,
  105,
  NULL,
  'Mehringer Elektro GmbH',
  'Wamslerstraße',
  '4',
  'München',
  '81829',
  '45104410',
  NULL,
  NULL,
  NULL,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,
  'P',
  'C',
  301,
  NULL,
  NULL,
  'K',
  1,
  73,
  0,
  1,
  15000,
  2,
  20000,
  3,
  1,
  NULL,
  NULL,
  NULL,
  NULL,
  NULL,
  NULL,
  NULL,
  NULL,
  NULL,
  'A')
go  
  
insert dcu_customer_vehicle_segment (
  customer_vehicle_segment_id,
  customer_id,
  vehicle_segment_id,
  mandant_vehicle_count,
  total_vehicle_count,
  create_date,
  change_date
)
values (
  301,
  3,
  99,
  5,
  7,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dcu_customer_person (
  customer_person_id,
  customer_id,
  salutation_id,
  first_name,
  last_name,
  street,
  street_number,
  city,
  zip,
  business_phone,
  private_phone,
  mobile,
  email,
  is_main,
  create_date,
  change_date,
  title,
  birthday,
  comment,
  last_consent_to_personal_data_processing_id,
  job_name,
  is_driver,
  fax,
  active
)
values (
  301,
  3,
  1,
  'Karl-Heinz',
  'Saur',
  'Wamslerstraße',
  '4',
  'München',
  '81829',
  '45104410',
  NULL,
  NULL,
  NULL,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,
  NULL,
  NULL,
  NULL,
  NULL,
  'Geschäftsführer',
  0,
  NULL,
  1)
go    
  
  
commit;

