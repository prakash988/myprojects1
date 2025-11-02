/*
  Inserts test data

  (c) 2019 Baader Computer, Roman Kunovsky
*/


SET QUOTED_IDENTIFIER ON
go 

begin transaction;

insert into eca_external_car (
  external_car_id,
  mandant_id,
  order_number,
  order_date,
  sales_contract_number,
  sales_contract_date,
  registration_date,
  vin,
  car_line_code,
  car_line_name,
  car_body_code,
  car_design_code,
  car_engine_type,
  car_gear_type,
  car_country_code,
  car_customer_segment,
  car_model_year,
  car_model_year_version,
  car_model_version,
  car_external_equipment,
  car_external_colour_code,
  car_external_colour_name,
  car_internal_equipment,
  car_internal_colour_code,
  car_licence_plate,
  customer_contract_usage_type,
  dealer_number,
  export_date,
  ignore_dealer,
  production_order_number
)
values (
  4,
  1,
  '999929',
  '2019-01-10 00:00:00.000',
  '02719475',
  '2019-01-10 00:00:00.000',
  '2019-01-10 00:00:00.000',
  'VF3CU9HD8DY054487',
  '1PI4',
  '2008',
  'SY',
  'H',
  'BM',
  'K',
  'B0',
  'A0',
  'C',
  '0',
  '2008 ALL H115 S&S B0',
  'M0',
  'TV',
  '0NTV',
  '9D',
  'FX',
  null,
  'C',
  '137703',
  '2018-12-20 00:00:00.000',
  0,
  'DE554945'
);


insert into dca_car_bonus_application (
  car_bonus_application_id,
  car_bonus_application_number,
  mandant_id,
  customer_id,
  dealer_id,
  sales_contract_date,
  order_number,
  order_number_index,
  lcdv_code,
  customer_contract_usage_type,
  external_car_id,
  contract_car_model_bonus_id,
  discount,
  bonus,
  employee_certificate_number,
  advertising_subsidy_export_required,
  deleted,
  deleted_at,
  deleted_by,
  financing_type,
  bank_product_number,
  financing_provider_id,
  application_state
)
values (
  3,
  '3',
  1,
  5,
  1002,
  '2019-01-10 00:00:00.000',
  '999929',
  0,
  null,
  null,
  4,
  5011,
  25,
  12.5,
  null,
  0,
  0,
  null,
  null,
  'O',
  null,
  null,
  'F'
);

insert into dca_car_bonus_application (
  car_bonus_application_id,
  car_bonus_application_number,
  mandant_id,
  customer_id,
  dealer_id,
  sales_contract_date,
  order_number,
  order_number_index,
  lcdv_code,
  customer_contract_usage_type,
  external_car_id,
  contract_car_model_bonus_id,
  discount,
  bonus,
  employee_certificate_number,
  advertising_subsidy_export_required,
  deleted,
  deleted_at,
  deleted_by,
  financing_type,
  bank_product_number,
  financing_provider_id,
  application_state
)
values (
  4,
  '4',
  1,
  5,
  1002,
  '2019-01-10 00:00:00.000',
  '999928',
  0,
  '1PI4SYHBMKB0A0C0',
  'C',
  null,
  5011,
  26,
  12.5,
  null,
  0,
  0,
  null,
  null,
  'O',
  null,
  null,
  'A'
);


commit;
go

