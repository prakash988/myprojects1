/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol ADD current_financial_approval_id Integer;

ALTER TABLE dpr_protocol ADD CONSTRAINT check_dpr_protocol_2 CHECK (current_profitability_study_id is null or current_financial_approval_id is null);
CREATE INDEX idx_dpr_protocol_11 ON dpr_protocol (current_financial_approval_id);


ALTER TABLE dpr_protocol_request ADD current_financial_approval_id Integer;
  
ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_2 CHECK (current_profitability_study_id is null or current_financial_approval_id is null);
CREATE INDEX idx_dpr_protocol_request_8 ON dpr_protocol_request (current_financial_approval_id);


ALTER TABLE dpr_opportunity ADD dealer_id Integer;

CREATE INDEX idx_dpr_opportunity_3 ON dpr_opportunity (dealer_id);


ALTER TABLE dpr_opportunity ADD CONSTRAINT rel_dpr_opportunity_3 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_11 FOREIGN KEY (current_financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_8 FOREIGN KEY (current_financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
