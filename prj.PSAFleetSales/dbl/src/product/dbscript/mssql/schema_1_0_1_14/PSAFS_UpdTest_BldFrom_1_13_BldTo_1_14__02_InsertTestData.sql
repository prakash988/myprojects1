BEGIN TRANSACTION;

----- CONTRACT -----
-- Peugeot --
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
  create_date,
  change_date
)
VALUES (
  1,
  NULL,
  1,
  1001,
  NULL,
  CONVERT(Datetime, '2014-01-01 00:00:00', 20),
  CONVERT(Datetime, '2014-06-30 23:59:59', 20),
  0,
  0,
  0,
  NULL,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

update dcu_customer
set last_contract_id = 1
where customer_id = 1;

INSERT INTO dcu_contract_history (
  contract_history_id,
  contract_id,
  contract_type_id,
  contract_usage_type,
  contract_state,
  contract_state_changed_by,
  contract_state_changed_at,
  responsible_user_role_def_id,
  new_contract_not_required,
  create_date,
  change_date
)
VALUES (
  101,
  1,
  1, -- Farschulen (G)
  'G',
  'P',
  1,
  CURRENT_TIMESTAMP,
  4, -- KAM
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

UPDATE dcu_contract
SET last_contract_history_id = 101
WHERE contract_id = 1;

INSERT INTO dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until,
  create_date,
  change_date  
)
VALUES (
  101,
  1,
  1,
  CONVERT(Datetime, '2014-01-01 00:00:00', 20),
  CONVERT(Datetime, '2014-06-30 23:59:59', 20),
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);



-- Citroen --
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
  create_date,
  change_date
)
VALUES (
  1001,
  NULL,
  1001,
  1,
  NULL,
  CONVERT(Datetime, '2014-01-01 00:00:00', 20),
  CONVERT(Datetime, '2014-06-30 23:59:59', 20),
  0,
  0,
  0,
  NULL,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

update dcu_customer
set last_contract_id = 1001
where customer_id = 1001;

INSERT INTO dcu_contract_history (
  contract_history_id,
  contract_id,
  contract_type_id,
  contract_usage_type,
  contract_state,
  contract_state_changed_by,
  contract_state_changed_at,
  responsible_user_role_def_id,
  new_contract_not_required,
  create_date,
  change_date
)
VALUES (
  100101,
  1001,
  101, -- M (K)
  'K',
  'P',
  1,
  CURRENT_TIMESTAMP,
  4, -- KAM
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);
    
UPDATE dcu_contract
SET last_contract_history_id = 100101
WHERE contract_id = 1001;


-- Citroen --
INSERT INTO dcu_contract_period (
  contract_period_id,
  contract_id,
  contract_condition_id,
  valid_since,
  valid_until,
  create_date,
  change_date  
)
VALUES (
  100101,
  1001,
  1001,
  CONVERT(Datetime, '2014-01-01 00:00:00', 20),
  CONVERT(Datetime, '2014-06-30 23:59:59', 20),
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


COMMIT;