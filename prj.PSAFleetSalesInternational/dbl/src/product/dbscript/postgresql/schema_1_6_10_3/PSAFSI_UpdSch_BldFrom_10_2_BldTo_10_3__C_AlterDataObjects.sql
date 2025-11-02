/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_base_condition ADD next_protocol_base_condition_id Integer;
ALTER TABLE dpr_protocol_base_condition DROP COLUMN is_prepared;

CREATE INDEX idx_dpr_protocol_base_condition_6 ON dpr_protocol_base_condition (next_protocol_base_condition_id);



ALTER TABLE dpr_protocol_base_condition_history ADD state Character(1) 
        CONSTRAINT protocol_base_condition_state_check CHECK (state in ('P', 'R', 'A', 'E'));

begin transaction;

update dpr_protocol_base_condition_history
set state = case when is_prepared then 
                   case
				     when valid_since > current_timestamp then 'R' 
				     when valid_until < current_timestamp then 'E' 
					 else 'A'
				   end
                 else 'P'
            end;

commit;

ALTER TABLE dpr_protocol_base_condition_history ALTER COLUMN state SET NOT NULL;
ALTER TABLE dpr_protocol_base_condition_history DROP COLUMN is_prepared;



ALTER TABLE dpr_profitability_study ADD deal_sheet_document_id Integer;

CREATE INDEX idx_dpr_profitability_study_6 ON dpr_profitability_study (deal_sheet_document_id);



ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT rel_dpr_protocol_base_condition_6 FOREIGN KEY (next_protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study ADD CONSTRAINT rel_dpr_profitability_study_6 FOREIGN KEY (deal_sheet_document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
