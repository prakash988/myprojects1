/*
  Inserts new car model / car model set test data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into eca_external_car_model_version (
  external_car_model_version_id,
  mandant_id,
  lcdv_code,
  car_line_code,
  car_body_code,
  car_design_code,
  car_engine_code,
  car_gear_box_code,
  car_country_code,
  car_customer_segment_code,
  car_model_year_code,
  car_model_year_version_code,
  car_model_year_name,
  car_utilization_code,
  car_fuel_code,
  car_tax_code,
  car_model_version_name,
  state,
  sort_order,
  import_date,
  is_significant
)
values (
  494,
  1,
  '1PI4SYHBMKB0A0C0',
  '1PI4',
  'SY',
  'H',
  'BM',
  'K',
  'B0',
  'A0',
  'C',
  '0',
  'C',
  'VP',
  '03',
  '6',
  '2008 Allure e-HDi 115 STOP&START',
  '2',
  494,
  '2019-06-10 23:45:03.000',
  0);

commit
go