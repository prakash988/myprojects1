/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_mass_modification_car_model_discount_ref
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_mass_modification_car_model_discount_ref_trn
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;


ALTER TABLE lsy_market DROP CONSTRAINT check_lsy_market_1;
ALTER TABLE lsy_market RENAME COLUMN is_customer_protocol_mass_creation_supported TO is_multi_mandant_protocol_creation_supported;
ALTER TABLE lsy_market ADD CONSTRAINT check_lsy_market_1 CHECK (is_protocol_management_supported = true or (is_multi_mandant_protocol_creation_supported = false and is_default_discount_generated_in_protocol_solicitation = false));


ALTER TABLE dpr_protocol_solicitation ADD market_mandant_id Integer;
ALTER TABLE dpr_protocol_solicitation ALTER COLUMN dealer_id DROP NOT NULL;
ALTER TABLE dpr_protocol_solicitation ALTER COLUMN dealer_person_id DROP NOT NULL;
ALTER TABLE dpr_protocol_solicitation ADD is_generated_protocol_solicitation Boolean;
ALTER TABLE dpr_protocol_solicitation ADD original_protocol_solicitation_id Integer;

begin transaction;

update dpr_protocol_solicitation
set market_mandant_id = (select d.market_mandant_id from dsy_dealer d where d.dealer_id = dpr_protocol_solicitation.dealer_id),
    is_generated_protocol_solicitation = false,
	original_protocol_solicitation_id = null;

commit;

ALTER TABLE dpr_protocol_solicitation ALTER COLUMN market_mandant_id SET NOT NULL;
ALTER TABLE dpr_protocol_solicitation ALTER COLUMN is_generated_protocol_solicitation SET NOT NULL;

ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT check_dpr_protocol_solicitation_2 CHECK ((is_generated_protocol_solicitation = true and dealer_id is null and dealer_person_id is null and original_protocol_solicitation_id is not null) or
(is_generated_protocol_solicitation = false and dealer_id is not null and dealer_person_id is not null and original_protocol_solicitation_id is null));

CREATE INDEX idx_dpr_protocol_solicitation_8 ON dpr_protocol_solicitation (market_mandant_id);
CREATE INDEX idx_dpr_protocol_solicitation_9 ON dpr_protocol_solicitation (original_protocol_solicitation_id);



CREATE TABLE dpr_protocol_mass_modification_car_model_discount_ref
(
  protocol_mass_modification_car_model_discount_ref_id Integer NOT NULL,
  protocol_mass_modification_car_model_id Integer NOT NULL,
  car_model_id Integer,
  protocol_base_condition_car_model_id Integer,
  is_selected Boolean NOT NULL,
  protocol_base_condition_sort_order Integer NOT NULL,
  sort_order Integer,
  discount Numeric(5,2),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_mass_modification_car_model_discount_ref_1 CHECK ((car_model_id is not null and protocol_base_condition_car_model_id is null) or
(car_model_id is null and protocol_base_condition_car_model_id is not null)),
  CONSTRAINT check_dpr_protocol_mass_modification_car_model_discount_ref_2 CHECK ((is_selected = true and sort_order is not null and discount is not null) or
(is_selected = false and sort_order is null and discount is null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_1 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id,car_model_id)
  WHERE car_model_id is not null
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_2 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id,protocol_base_condition_car_model_id)
  WHERE protocol_base_condition_car_model_id is not null
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_3 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id,sort_order)
  WHERE is_selected = true
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modification_car_model_discount_ref_4 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id,car_model_id,protocol_base_condition_car_model_id,protocol_base_condition_sort_order)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_1 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_mass_modification_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_2 ON dpr_protocol_mass_modification_car_model_discount_ref (car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_3 ON dpr_protocol_mass_modification_car_model_discount_ref (protocol_base_condition_car_model_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model_discount_ref PRIMARY KEY (protocol_mass_modification_car_model_discount_ref_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model_discount_ref
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model_discount_ref
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model_discount_ref
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model_discount_ref
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
(
  protocol_mass_modification_car_model_discount_ref_trn_id Integer NOT NULL,
  protocol_mass_modification_car_model_id Integer NOT NULL,
  car_model_id Integer,
  protocol_base_condition_car_model_id Integer,
  transaction_id Integer NOT NULL,
  is_selected Boolean NOT NULL,
  protocol_base_condition_sort_order Integer NOT NULL,
  sort_order Integer,
  discount Numeric(5,2),
  original_change_date Timestamp(3),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_mass_modif_car_model_discount_ref_trn_1 CHECK ((car_model_id is not null and protocol_base_condition_car_model_id is null) or
(car_model_id is null and protocol_base_condition_car_model_id is not null)),
  CONSTRAINT check_dpr_protocol_mass_modif_car_model_discount_ref_trn_2 CHECK ((is_selected = true and sort_order is not null and discount is not null) or
(is_selected = false and sort_order is null and discount is null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_1 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id,car_model_id,transaction_id)
  WHERE car_model_id is not null
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_2 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id,protocol_base_condition_car_model_id,transaction_id)
  WHERE protocol_base_condition_car_model_id is not null
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_3 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id,transaction_id,sort_order)
  WHERE is_selected = true
;


CREATE UNIQUE INDEX uidx_dpr_protocol_mass_modif_car_model_discount_ref_trn_4 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id,car_model_id,protocol_base_condition_car_model_id,transaction_id,protocol_base_condition_sort_order)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_1 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_mass_modification_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_2 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_3 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (protocol_base_condition_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_discount_ref_trn_4 ON dpr_protocol_mass_modification_car_model_discount_ref_trn (transaction_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model_discount_ref_trn PRIMARY KEY (protocol_mass_modification_car_model_discount_ref_trn_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model_discount_ref_trn
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model_discount_ref_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model_discount_ref_trn
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model_discount_ref_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE ONLY dpr_protocol_request DROP CONSTRAINT check_dpr_protocol_request_1
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_1 CHECK ((protocol_request_type = 'S') or
(protocol_request_type <> 'S' and dealer_id is null))
;


ALTER TABLE dpr_protocol_solicitation
  ADD CONSTRAINT rel_dpr_protocol_solicitation_8
    FOREIGN KEY (market_mandant_id)
    REFERENCES lsy_market_mandant (market_mandant_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_solicitation
  ADD CONSTRAINT rel_dpr_protocol_solicitation_9
    FOREIGN KEY (original_protocol_solicitation_id)
    REFERENCES dpr_protocol_solicitation (protocol_solicitation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_1
    FOREIGN KEY (protocol_mass_modification_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_2
    FOREIGN KEY (car_model_id)
    REFERENCES lca_car_model (car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_3
    FOREIGN KEY (protocol_base_condition_car_model_id)
    REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_1
    FOREIGN KEY (protocol_mass_modification_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_2
    FOREIGN KEY (car_model_id)
    REFERENCES lca_car_model (car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_3
    FOREIGN KEY (protocol_base_condition_car_model_id)
    REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_discount_ref_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_discount_ref_trn_4
    FOREIGN KEY (transaction_id)
    REFERENCES dsy_transaction (transaction_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
