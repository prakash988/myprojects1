/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT check_dpr_protocol_solicitation_1;

ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT check_dpr_protocol_solicitation_1 CHECK ((protocol_solicitation_type = 'P' and scoring_group_id is null and is_forced_manual_solicitation = true and scoring_level is null) or
(protocol_solicitation_type = 'S' and (scoring_group_id is not null or (scoring_group_id is null and protocol_base_condition_id is null))));