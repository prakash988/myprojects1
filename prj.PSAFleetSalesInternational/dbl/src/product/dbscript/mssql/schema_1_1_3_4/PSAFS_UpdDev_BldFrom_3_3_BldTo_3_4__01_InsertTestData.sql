/*
  Inserts test data

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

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
  4,
  NULL,
  4,
  1007,
  null,
  CONVERT(Datetime, '2015-01-01 00:00:00', 20),
  CONVERT(Datetime, '2015-12-31 23:59:59', 20),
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
  401,
  4,
  6, -- Verband (G)
  'G',
  'A',
  1,
  CURRENT_TIMESTAMP,
  null, 
  0
);

UPDATE dcu_contract
SET last_contract_history_id = 401
WHERE contract_id = 4;

INSERT INTO dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until  
)
VALUES (
  401,
  4,
  46,
  CONVERT(Datetime, '2015-01-01 00:00:00', 20),
  CONVERT(Datetime, '2015-12-31 23:59:59', 20)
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
  4011,
  401,
  334,
  10,
  25.00,
  12.50
)
go

update dcu_customer
set last_contract_id = 4
where customer_id = 4;

insert into dcu_contract_employee_certificate(
  contract_employee_certificate_id,
  contract_id,
  certificate_number,
  valid_until,
  first_name,
  last_name,
  street,
  street_number,
  city,
  zip,
  generated_by,
  generated_at,
  is_used
)
values (
  401,
  4,
  '111111-0001',
  '2016-02-28 23:59:59.999',
  'Heinz',
  'Neumann',
  'Wachtelstraﬂe',
  '17',
  'Berlin',
  '14195',
  18,
  '2015-11-28 12:53:41',
  1
);

insert into dcu_contract_employee_certificate(
  contract_employee_certificate_id,
  contract_id,
  certificate_number,
  valid_until,
  first_name,
  last_name,
  street,
  street_number,
  city,
  zip,
  generated_by,
  generated_at,
  is_used
)
values (
  402,
  4,
  '111111-0002',
  '2016-03-01 23:59:59.999',
  'Frederik',
  'Schwarz',
  'Pionierstraﬂe',
  '36',
  'Berlin',
  '13583',
  18,
  '2015-12-01 14:05:23',
  0
);

update dcu_customer
set next_employee_certificate_number = 3
where customer_id = 4;


commit;
go

