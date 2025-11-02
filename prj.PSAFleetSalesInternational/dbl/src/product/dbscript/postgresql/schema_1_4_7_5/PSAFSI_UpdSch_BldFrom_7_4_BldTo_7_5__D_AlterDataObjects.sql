/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE epr_external_opportunity DROP CONSTRAINT rel_epr_external_opportunity_4
;

ALTER TABLE epr_external_opportunity DROP CONSTRAINT rel_epr_external_opportunity_3
;

ALTER TABLE epr_external_opportunity DROP CONSTRAINT rel_epr_external_opportunity_2
;

ALTER TABLE epr_external_opportunity DROP CONSTRAINT rel_epr_external_opportunity_1
;

DROP TRIGGER tu_epr_external_opportunity ON epr_external_opportunity
;

DROP TRIGGER ti_epr_external_opportunity ON epr_external_opportunity
;

DROP INDEX idx_epr_external_opportunity_4
;

DROP INDEX idx_epr_external_opportunity_3
;

DROP INDEX idx_epr_external_opportunity_2
;

DROP INDEX idx_epr_external_opportunity_1
;

DROP INDEX uidx_epr_external_opportunity_1
;

ALTER TABLE epr_external_opportunity DROP CONSTRAINT pk_epr_external_opportunity
;

DROP TABLE epr_external_opportunity
;



ALTER TABLE dpr_opportunity_protocol ADD confirmed_by Integer NOT NULL;
ALTER TABLE dpr_opportunity_protocol ADD confirmed_at Timestamp(3) NOT NULL;

CREATE INDEX idx_dpr_opportunity_protocol_4 ON dpr_opportunity_protocol (confirmed_by);


ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT rel_dpr_opportunity_protocol_4 FOREIGN KEY (confirmed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
