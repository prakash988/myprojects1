/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD is_profitability_study_mandatory_for_financial_approval Boolean;

begin transaction;

update dsy_system_configuration 
set is_profitability_study_mandatory_for_financial_approval = is_financial_approval_supported;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_profitability_study_mandatory_for_financial_approval SET NOT NULL;

ALTER TABLE dsy_system_configuration ADD
  CONSTRAINT check_dsy_system_configuration_1 CHECK (is_financial_approval_supported = true or is_profitability_study_mandatory_for_financial_approval = false);


ALTER TABLE dfa_financial_approval ADD protocol_id Integer;
ALTER TABLE dfa_financial_approval ADD protocol_request_id Integer;


ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_1;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_1 CHECK ((customer_id is not null and market_mandant_id is not null and protocol_id is null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and protocol_id is not null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and protocol_id is null and protocol_request_id is not null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and protocol_id is null and protocol_request_id is null and profitability_study_id is not null and profitability_study_code is null)
);

CREATE INDEX idx_dfa_financial_approval_7 ON dfa_financial_approval (protocol_id);
CREATE INDEX idx_dfa_financial_approval_8 ON dfa_financial_approval (protocol_request_id);

ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_7 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_8 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
