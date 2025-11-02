/*
  Updates test data

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dcu_customer
set max_customer_users = null
where customer_id = 1; 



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
  no_email_reason,
  email_support_type,
  www,
  create_date,
  change_date,
  customer_type,
  customer_buy_phase_state,
  customer_origin_id,
  master_customer_id,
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
  customer_dealer_access_type,
  max_customer_users
)
values (
  4,
  1007,
  NULL,
  105,
  '111111',
  'Auto Weissmann GmbH',
  'Wamslerstraße',
  '4',
  'München',
  '81829',
  '45104410',
  NULL,
  NULL,
  'N',
  null,
  NULL,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,
  'C',
  'F',
  301,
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
  'A',
  5)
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
  401,
  4,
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
  no_email_reason,
  email_support_type,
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
  401,
  4,
  1,
  'Franz',
  'Weissmann',
  'Wamslerstraße',
  '4',
  'München',
  '81829',
  '45104410',
  NULL,
  NULL,
  NULL,
  'N',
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

update dcu_customer_user
set customer_id = 4
where customer_id = 1;
  
update dcu_customer_user
set customer_user_id = 41
where customer_user_id = 11;
  
update dcu_customer_user
set customer_user_id = 42
where customer_user_id = 12;
  
update dsy_user
set login_name = '111111_BERGMANN'
where user_id = 18;  
  
update dsy_user
set login_name = '111111_WERNER'
where user_id = 19;  


  
commit;

