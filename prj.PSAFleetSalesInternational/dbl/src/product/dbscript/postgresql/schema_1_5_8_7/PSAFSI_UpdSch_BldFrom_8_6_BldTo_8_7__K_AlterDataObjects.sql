/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT financial_approval_email_type_check;
ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT financial_approval_email_type_check CHECK (financial_approval_email_type in ('FANV', 'FAIV', 'FAVA', 'FAC', 'FAA', 'FAR', 'FARC', 'FAPA'));



ALTER TABLE dfa_financial_approval_authorization_ranking_group ADD notification_sent_at Timestamp(3);

ALTER TABLE dfa_financial_approval_authorization_ranking_group DROP CONSTRAINT check_dfa_financial_approval_authorization_ranking_group_1;
ALTER TABLE dfa_financial_approval_authorization_ranking_group ADD CONSTRAINT check_dfa_financial_approval_authorization_ranking_group_1 CHECK ((authorization_state = 'N' and validation_started_at is null and validation_finished_at is null and notification_sent_at is null) or
(authorization_state = 'P' and validation_started_at is not null and validation_finished_at is null) or
(authorization_state in ('A', 'R') and validation_started_at is not null and validation_finished_at is not null) );