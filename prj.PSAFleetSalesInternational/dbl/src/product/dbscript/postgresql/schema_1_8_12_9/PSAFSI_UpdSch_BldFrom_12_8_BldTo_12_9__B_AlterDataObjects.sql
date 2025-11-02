/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_scoring_group ADD min_forced_manual_solicitation_scoring_point_threshold Numeric(6,2);

ALTER TABLE dpr_scoring_group DROP CONSTRAINT check_dpr_scoring_group_1;
ALTER TABLE dpr_scoring_group ADD CONSTRAINT check_dpr_scoring_group_1 CHECK ( (is_automatic_scoring_allowed = true and promo_code_selection_type = 'A') or
 (is_automatic_scoring_allowed = false and is_automatic_protocol_approval_for_default_level_allowed = false and min_forced_manual_solicitation_scoring_point_threshold is null)
 );


ALTER TABLE dpr_scoring_group_history ADD min_forced_manual_solicitation_scoring_point_threshold Numeric(6,2);

ALTER TABLE dpr_scoring_group_history ADD CONSTRAINT check_dpr_scoring_group_history_1 CHECK ( (is_automatic_scoring_allowed = true and promo_code_selection_type = 'A') or
 (is_automatic_scoring_allowed = false and is_automatic_protocol_approval_for_default_level_allowed = false and min_forced_manual_solicitation_scoring_point_threshold is null)
 );
