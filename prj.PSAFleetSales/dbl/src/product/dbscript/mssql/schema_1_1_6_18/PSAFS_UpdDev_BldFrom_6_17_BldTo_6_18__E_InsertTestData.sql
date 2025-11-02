/*
  Inserts test data

  (c) 2019 Baader Computer, Roman Kunovsky
*/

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
  3,
  1,
  '999919',
  '2019-01-10 00:00:00.000',
  '02719474',
  '2019-01-10 00:00:00.000',
  '2019-01-10 00:00:00.000',
  'VF3CU9HD8DY054488',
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
  'DE554944'
);



commit;
go

