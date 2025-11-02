/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_scoring_group ADD is_automatic_protocol_approval_for_default_level_allowed Boolean;

begin transaction;

update dpr_scoring_group
set is_automatic_protocol_approval_for_default_level_allowed = is_automatic_scoring_allowed;

commit;


ALTER TABLE dpr_scoring_group ALTER COLUMN is_automatic_protocol_approval_for_default_level_allowed SET NOT NULL;

ALTER TABLE dpr_scoring_group ADD CONSTRAINT check_dpr_scoring_group_1 CHECK ( (is_automatic_scoring_allowed = true and promo_code_selection_type = 'A') or
 (is_automatic_scoring_allowed = false and is_automatic_protocol_approval_for_default_level_allowed = false));

