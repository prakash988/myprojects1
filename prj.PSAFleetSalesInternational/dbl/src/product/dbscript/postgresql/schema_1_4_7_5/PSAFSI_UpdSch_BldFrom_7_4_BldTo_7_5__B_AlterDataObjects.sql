/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dfa_financial_approval
  ALTER COLUMN envisaged_return_since DROP NOT NULL
;


ALTER TABLE dfa_financial_approval
  ALTER COLUMN envisaged_return_until DROP NOT NULL
;


ALTER TABLE dfa_financial_approval
  ALTER COLUMN average_monthly_holding_cost DROP NOT NULL
;


ALTER TABLE ONLY dpr_protocol_base_condition_option DROP CONSTRAINT check_dpr_protocol_base_condition_option_1
;
ALTER TABLE dpr_protocol_base_condition_option ADD CONSTRAINT check_dpr_protocol_base_condition_option_1 CHECK ((discount is null or discount_amount is null))
;
