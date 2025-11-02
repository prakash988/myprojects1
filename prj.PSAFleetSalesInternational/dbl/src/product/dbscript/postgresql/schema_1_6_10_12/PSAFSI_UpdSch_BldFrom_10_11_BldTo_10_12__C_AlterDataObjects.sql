/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE INDEX idx_dfa_financial_approval_12 ON dfa_financial_approval (payment_term_lead_time_type_id)
;

CREATE INDEX idx_dfa_financial_approval_13 ON dfa_financial_approval (payment_term_lead_time_id)
;