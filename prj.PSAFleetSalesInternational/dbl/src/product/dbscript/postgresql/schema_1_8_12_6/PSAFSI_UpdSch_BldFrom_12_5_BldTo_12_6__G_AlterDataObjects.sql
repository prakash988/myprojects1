/*
  Alter database objects

  (c) 2023 Baader Computer, Simon Kohout

*/

CREATE SEQUENCE s_dpr_scoring_group_history
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_scoring_group_protocol_type_history
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;



CREATE TABLE dpr_scoring_group_history
(
  scoring_group_history_id Integer NOT NULL,
  scoring_group_id Integer NOT NULL,
  scoring_group_name Character varying(100) NOT NULL,
  car_model_set_id Integer NOT NULL,
  valid_since Timestamp(3) NOT NULL,
  valid_until Timestamp(3) NOT NULL,
  state Character(1) NOT NULL
    CONSTRAINT scoring_group_state_check CHECK (state in ('P', 'R', 'A', 'E')),
  solicitation_order Integer NOT NULL,
  is_automatic_scoring_allowed Boolean NOT NULL,
  is_automatic_protocol_approval_for_default_level_allowed Boolean NOT NULL,
  promo_code_selection_type Character(1) NOT NULL
    CONSTRAINT scoring_group_promo_code_selection_type_check CHECK (promo_code_selection_type in ('A', 'M')),
  default_protocol_validity_type Character varying(3) NOT NULL
    CONSTRAINT protocol_validity_type_check CHECK (default_protocol_validity_type in ('EM', 'EQ', 'EY', 'EBC', '30', '90')),
  changed_by Integer NOT NULL,
  changed_at Timestamp(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_scoring_group_history_2 ON dpr_scoring_group_history (car_model_set_id)
;


CREATE INDEX idx_dpr_scoring_group_history_3 ON dpr_scoring_group_history (changed_by)
;


CREATE INDEX idx_dpr_scoring_group_history_1 ON dpr_scoring_group_history (scoring_group_id)
;


ALTER TABLE dpr_scoring_group_history ADD CONSTRAINT pk_dpr_scoring_group_history PRIMARY KEY (scoring_group_history_id)
;


CREATE TRIGGER ti_dpr_scoring_group_history
  BEFORE INSERT
  ON dpr_scoring_group_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_scoring_group_history
  BEFORE UPDATE
  ON dpr_scoring_group_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE dpr_scoring_group_protocol_type_history
(
  scoring_group_protocol_type_history_id Integer NOT NULL,
  scoring_group_history_id Integer NOT NULL,
  protocol_type_id Integer NOT NULL,
  scoring_level Integer NOT NULL,
  points_from Numeric(6,2) NOT NULL,
  points_to Numeric(6,2) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_scoring_group_protocol_type_history_1 ON dpr_scoring_group_protocol_type_history (scoring_group_history_id)
;


CREATE INDEX idx_dpr_scoring_group_protocol_type_history_2 ON dpr_scoring_group_protocol_type_history (protocol_type_id)
;


ALTER TABLE dpr_scoring_group_protocol_type_history ADD CONSTRAINT pk_dpr_scoring_group_protocol_type_history PRIMARY KEY (scoring_group_protocol_type_history_id)
;


ALTER TABLE dpr_scoring_group_protocol_type_history ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_history_1 UNIQUE (scoring_group_history_id,scoring_level)
;


ALTER TABLE dpr_scoring_group_protocol_type_history ADD CONSTRAINT ak_dpr_scoring_group_protocol_type_history_2 UNIQUE (scoring_group_history_id)
;


CREATE TRIGGER ti_dpr_scoring_group_protocol_type
  BEFORE INSERT
  ON dpr_scoring_group_protocol_type_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_scoring_group_protocol_type
  BEFORE UPDATE
  ON dpr_scoring_group_protocol_type_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


CREATE TRIGGER ti_dpr_scoring_group_protocol_type_history
  BEFORE INSERT
  ON dpr_scoring_group_protocol_type_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_scoring_group_protocol_type_history
  BEFORE UPDATE
  ON dpr_scoring_group_protocol_type_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_scoring_group_history
  ADD CONSTRAINT rel_dpr_scoring_group_history_1
    FOREIGN KEY (scoring_group_id)
    REFERENCES dpr_scoring_group (scoring_group_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_scoring_group_protocol_type_history
  ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_history_1
    FOREIGN KEY (scoring_group_history_id)
    REFERENCES dpr_scoring_group_history (scoring_group_history_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_scoring_group_protocol_type_history
  ADD CONSTRAINT rel_dpr_scoring_group_protocol_type_history_2
    FOREIGN KEY (protocol_type_id)
    REFERENCES dpr_protocol_type (protocol_type_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_scoring_group_history
  ADD CONSTRAINT rel_dpr_scoring_group_history_2
    FOREIGN KEY (car_model_set_id)
    REFERENCES lca_car_model_set (car_model_set_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_scoring_group_history
  ADD CONSTRAINT rel_dpr_scoring_group_history_3
    FOREIGN KEY (changed_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;