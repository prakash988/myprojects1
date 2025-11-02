/*
  Alter database objects

  (c) 2023 Baader Computer, Simon Kohout

*/
ALTER TABLE dpr_scoring_group_protocol_type_history DROP CONSTRAINT ak_dpr_scoring_group_protocol_type_history_2
;

ALTER TABLE dpr_scoring_group_protocol_type_history ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_history_2 UNIQUE (scoring_group_history_id,protocol_type_id)
;