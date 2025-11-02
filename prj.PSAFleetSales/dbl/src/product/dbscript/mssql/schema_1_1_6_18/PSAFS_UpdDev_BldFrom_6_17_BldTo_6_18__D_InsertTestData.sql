/*
  Inserts test data

  (c) 2019 Baader Computer, Roman Kunovsky
*/

begin transaction;


insert into dcu_customer (
  customer_id,
  dealer_id,
  responsible_dealer_person_id,
  preferred_kam_sales_area_id,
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
  max_customer_users,
  is_new_customer
)
values (
  5,
  1007,
  NULL,
  105,
  '111122',
  'IBM',
  'Wasserstraﬂe',
  '15',
  'Berlin',
  '41547',
  '321852478',
  NULL,
  NULL,
  'N',
  null,
  'http://www.ibm.de',
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP,
  'C',
  'F',
  301,
  NULL,
  'K',
  1,
  73,
  5,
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
  5,
  1)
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
  501,
  5,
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
  501,
  5,
  1,
  'Marc',
  'Schwartz',
  'Wasserstraﬂe',
  '15',
  'Berlin',
  '41547',
  '321852478',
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
  'Gesch‰ftsf¸hrer',
  0,
  NULL,
  1)
go     


insert into lcu_contract_condition (
  contract_condition_id,
  contract_type_id,
  car_model_set_id,
  valid_since,
  valid_until,
  is_car_count_required,
  is_default_bonus_shown,
  is_default_discount_recommended,
  is_not_used_car_models_allowed,
  recommended_maximal_car_count
)
values (
  137,
  45,
  1,
  '2019-01-01 00:00:00.000',
  '2019-12-31 23:59:59.999',
  0,
  0,
  0,
  0,
  null
 );

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  1441,
  137,
  10101,
  1,
  null,
  0
);

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  1442,
  137,
  10102,
  1,
  null,
  5
);

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  1443,
  137,
  10103,
  1,
  null,
  10
);


-- customer contract --------------------------------

INSERT INTO dcu_contract (
  contract_id,
  last_contract_history_id,
  customer_id,
  dealer_id,
  follow_up_contract_id,
  valid_since,
  valid_until,
  certificate_subsidiaries,
  certificate_employee,
  appendix_a,
  comment,
  advertising_subsidy,
  max_employee_certificates
)
VALUES (
  5,
  NULL,
  5,
  1007,
  null,
  '2019-01-01 00:00:00.000',
  '2019-12-31 23:59:59.999',
  1,
  1,
  0,
  NULL,
  0,
  10
);

INSERT INTO dcu_contract_history (
  contract_history_id,
  contract_id,
  contract_type_id,
  contract_usage_type,
  contract_state,
  contract_state_changed_by,
  contract_state_changed_at,
  responsible_user_role_def_id,
  new_contract_not_required
)
VALUES (
  501,
  5,
  45, -- Sonderzusage "C" (Groﬂflotte)
  'C',
  'A',
  1,
  CURRENT_TIMESTAMP,
  null, 
  0
);

UPDATE dcu_contract
SET last_contract_history_id = 501
WHERE contract_id = 5;

INSERT INTO dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until  
)
VALUES (
  501,
  5,
  137,
  '2019-01-01 00:00:00.000',
  '2019-12-31 23:59:59.999'
);

insert into dcu_contract_car_model_bonus (
  contract_car_model_bonus_id,
  contract_period_id,
  contract_condition_car_model_id,
  car_count,
  discount,
  bonus
)
values (
  5011,
  501,
  1441,
  5,
  25.00,
  12.50
)
go

update dcu_customer
set last_contract_id = 5
where customer_id = 5;



commit;
go

