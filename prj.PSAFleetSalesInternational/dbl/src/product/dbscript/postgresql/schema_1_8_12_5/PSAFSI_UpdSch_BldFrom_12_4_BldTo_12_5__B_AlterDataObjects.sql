/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request ADD protocol_request_state_changed_by Integer;
ALTER TABLE dpr_protocol_request ADD protocol_request_state_changed_at Timestamp(3);

begin transaction;

update dpr_protocol_request
set protocol_request_state_changed_by = changed_by,
    protocol_request_state_changed_at = changed_at;

commit;

ALTER TABLE dpr_protocol_request ALTER COLUMN protocol_request_state_changed_by SET NOT NULL;
ALTER TABLE dpr_protocol_request ALTER COLUMN protocol_request_state_changed_at SET NOT NULL;


CREATE INDEX idx_dpr_protocol_request_9 ON dpr_protocol_request (protocol_request_state_changed_by);



ALTER TABLE dpr_protocol_solicitation ADD dealer_person_id Integer;
ALTER TABLE dpr_protocol_solicitation ADD is_manual_solicitation Boolean;
ALTER TABLE dpr_protocol_solicitation ADD is_excluded_from_analysis Boolean;

begin transaction;

update dpr_protocol_solicitation
set dealer_person_id = coalesce((select dp.dealer_person_id from dsy_dealer_person dp where dp.dealer_id = dpr_protocol_solicitation.dealer_id and dp.user_id = dpr_protocol_solicitation.create_user_id),
							    (select max(dp.dealer_person_id) from dsy_dealer_person dp where dp.dealer_id = dpr_protocol_solicitation.dealer_id)),
    is_manual_solicitation = is_forced_manual_solicitation,
	is_excluded_from_analysis = false;

commit;

ALTER TABLE dpr_protocol_solicitation ALTER COLUMN dealer_person_id SET NOT NULL;
ALTER TABLE dpr_protocol_solicitation ALTER COLUMN is_manual_solicitation SET NOT NULL;
ALTER TABLE dpr_protocol_solicitation ALTER COLUMN is_excluded_from_analysis SET NOT NULL;

CREATE INDEX idx_dpr_protocol_solicitation_7 ON dpr_protocol_solicitation (dealer_person_id);


ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_7 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_9 FOREIGN KEY (protocol_request_state_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
