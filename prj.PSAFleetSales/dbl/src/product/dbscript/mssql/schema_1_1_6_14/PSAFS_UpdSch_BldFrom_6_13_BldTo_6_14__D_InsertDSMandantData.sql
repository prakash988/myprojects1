/*
  Inserts "DS" mandant data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  2999,
  '-2000',
  '',
  3,
  210,
  1
);


insert into dsy_dealer (
  dealer_id,
  dealer_number,
  dealer_name,
  mandant_id,
  street,
  street_number,
  city,
  zip,
  sales_area_id,
  dealer_status_id,
  used_car_dealer_type_id,
  main_dealer_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  rrdi_number,
  sales_contract,
  service_contract,
  spare_parts_sales_contract,
  is_car_bonus_application_supported
)
values (
  2007,
  '6668',
  'DS Automobiles Deutschland',
  3,
  'Edmund-Rumpler-Str.',
  '4',
  'Köln-Gremberghoven',
  '51149',
  2999,
  1,
  1,
  null,
  1,
  0,
  '6668',
  1,
  0,
  0,
  1
);


insert into dsy_system_configuration (
  system_configuration_id,
  mandant_id,
  new_customer_contract_minimal_contract_total_vehicle_count,
  new_customer_contract_minimal_customer_total_vehicle_count,
  usage_of_expired_customer_contract_in_days,
  opt_in_email_response_in_days,
  max_diff_between_application_and_sales_contract_date_in_days,
  max_diff_between_application_and_sales_contract_date_warning,
  max_diff_between_new_application_and_missing_external_car_in_days,
  profleets_export_since,
  min_diff_between_external_car_first_registration_date_and_application_export_in_days
  
)
values (
  3,
  3,
  0,
  0,
  365,
  45,
  14,
  1,
  9999,
  '2018-10-01 00:00:00.000',
  3
);

commit
go
