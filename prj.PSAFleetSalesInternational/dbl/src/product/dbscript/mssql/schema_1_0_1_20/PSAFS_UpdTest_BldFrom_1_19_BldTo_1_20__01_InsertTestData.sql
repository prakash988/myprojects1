/*
  Inserts test data

  (c) 2014 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- external cars --------------------------------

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
  customer_care_type,
  customer_salutation_type,
  customer_name_1,
  customer_name_2,
  street_and_number,
  street_and_number_2,
  city,
  zip,
  region,
  country,
  phone,
  birthday,
  dealer_number,
  dealer_subsidiary_number,
  salesman_number,
  export_date 
)
values (
  1,
  1,
  '462173x',
  NULL,
  '02330756x',
  '2013-01-20 00:00:00.000',
  '2013-02-01 00:00:00.000',
  'VF30U5FVACS274828',
  '1PTB',
  '3008',
  'SY',
  'H',
  'CC',
  'M',
  '04',
  'A0',
  'E',
  '0',
  '3008 ACT 155 THP AUT',
  'P0',
  'WP',
  'SCHNEEWEISS',
  '9Z',
  'FX',
  'KS-HU818',
  '7',
  1,
  4,
  'GLINICKE AUTOMOBILES GMBH&CO.KG',
  'NULL',
  'LEIPZIGER STR. 156',
  NULL,
  'KASSEL',
  34123,
  NULL,
  'DEUTSCHLAND',
  NULL,
  NULL,
  '196601',
  NULL,
  '***',
  NULL
)
go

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
  customer_care_type,
  customer_salutation_type,
  customer_name_1,
  customer_name_2,
  street_and_number,
  street_and_number_2,
  city,
  zip,
  region,
  country,
  phone,
  birthday,
  dealer_number,
  dealer_subsidiary_number,
  salesman_number,
  export_date 
)
values (
  2,
  1,
  '462173y',
  NULL,
  '02330756y',
  '2014-02-01 00:00:00.000',
  '2014-02-07 00:00:00.000',
  'VF30U5FVACS274829',
  '1PTB',
  '3008',
  'SY',
  'H',
  'CC',
  'M',
  '04',
  'A0',
  'E',
  '0',
  '3008 ACT 155 THP AUT',
  'P0',
  'WP',
  'SCHNEEWEISS',
  '9Z',
  'FX',
  'KS-HU818',
  '7',
  1,
  4,
  'GLINICKE AUTOMOBILES GMBH&CO.KG',
  'NULL',
  'LEIPZIGER STR. 156',
  NULL,
  'KASSEL',
  34123,
  NULL,
  'DEUTSCHLAND',
  NULL,
  NULL,
  '196601',
  NULL,
  '***',
  NULL
)
go

-- contract conditions --------------------------------

insert into lcu_contract_condition (
  contract_condition_id,
  contract_type_id,
  valid_since,
  valid_until
)
values (
  14, 
  1, 
  '2013-01-01 00:00:00.000',
  '2013-12-31 23:59:59.999'
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  141,
  14,
  1,
  1,
  null,
  1
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  142,
  14,
  2,
  1,
  null,
  2
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  143,
  14,
  3,
  1,
  null,
  3
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  144,
  14,
  4,
  1,
  null,
  4
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  145,
  14,
  5,
  1,
  null,
  5
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  146,
  14,
  6,
  1,
  null,
  6
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  147,
  14,
  7,
  1,
  null,
  7
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  148,
  14,
  8,
  1,
  null,
  8
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  149,
  14,
  9,
  1,
  null,
  9
)
go

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  150,
  14,
  10,
  1,
  null,
  10
)
go

insert into lcu_contract_condition_car_model_bonus (
  contract_condition_car_model_bonus_id,
  contract_condition_car_model_id,
  discount_from,
  discount_to,
  bonus,
  is_default
)
values (
  651,
  141,
  10.00,
  10.99,
  8.00,
  0
)
go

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
  advertising_subsidy
)
VALUES (
  2,
  NULL,
  1,
  1001,
  1,
  CONVERT(Datetime, '2013-01-01 00:00:00', 20),
  CONVERT(Datetime, '2013-12-31 23:59:59', 20),
  0,
  0,
  0,
  NULL,
  0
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
  201,
  2,
  1, -- Farschulen (G)
  'G',
  'E',
  1,
  CURRENT_TIMESTAMP,
  null, 
  0
);

UPDATE dcu_contract
SET last_contract_history_id = 201
WHERE contract_id = 2;

INSERT INTO dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until  
)
VALUES (
  201,
  2,
  14,
  CONVERT(Datetime, '2013-01-01 00:00:00', 20),
  CONVERT(Datetime, '2013-12-31 23:59:59', 20)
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
  2011,
  201,
  141,
  1,
  11.00,
  8.00
)
go

-- car bonus application --------------------------------

insert into dca_car_bonus_application (
  car_bonus_application_id,
  customer_id,
  dealer_id,
  sales_contract_date,
  short_vin,
  order_number,
  external_car_id,
  contract_car_model_bonus_id,
  discount,
  bonus,
  employee_certificate_number,
  financing_type_id,
  financing_contract_end_date,
  buy_back_type,
  other_buy_back_party,
  document_id,
  sent_to_external_system_at
)
values (
  1,
  1,
  1001,
  '2013-01-20 00:00:00.000',  
  NULL,
  '462173x',
  1,
  2011,
  11.00,
  8.00,
  null,
  3,
  null,
  null,
  null,
  null,
  '2013-01-21 00:00:00.000'
)
go

insert into dca_car_bonus_application_payment (
  car_bonus_application_payment_id,
  car_bonus_application_id,
  payment_number,
  payment_date,
  amount
)
values (
  11,
  1,
  '1000001',
  '2013-02-01 00:00:00.000',
  800
)
go

insert into dca_car_bonus_application_payment (
  car_bonus_application_payment_id,
  car_bonus_application_id,
  payment_number,
  payment_date,
  amount
)
values (
  12,
  1,
  '1000002',
  '2013-02-02 00:00:00.000',
  -100
)
go

insert into dca_car_bonus_application (
  car_bonus_application_id,
  customer_id,
  dealer_id,
  sales_contract_date,
  short_vin,
  order_number,
  external_car_id,
  contract_car_model_bonus_id,
  discount,
  bonus,
  employee_certificate_number,
  financing_type_id,
  financing_contract_end_date,
  buy_back_type,
  other_buy_back_party,
  document_id,
  sent_to_external_system_at
)
values (
  2,
  1,
  1001,
  '2013-03-20 00:00:00.000',  
  NULL,
  '123456',
  null,
  2011,
  11.00,
  8.00,
  null,
  3,
  null,
  null,
  null,
  null,
  null
)
go


commit
go

