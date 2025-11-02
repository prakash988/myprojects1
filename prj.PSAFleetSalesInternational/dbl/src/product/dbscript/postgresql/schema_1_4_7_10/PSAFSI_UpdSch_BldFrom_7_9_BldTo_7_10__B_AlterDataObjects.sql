/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_request_benefit
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_request ADD responsible_user_group Character(1)
        CONSTRAINT protocol_request_responsible_user_group_check CHECK (responsible_user_group in ('O', 'M', 'B'));
		
ALTER TABLE dpr_protocol_request ADD is_protocol_data_supported Boolean;
ALTER TABLE dpr_protocol_request ADD current_protocol_kam_district_id Integer;
ALTER TABLE dpr_protocol_request ADD current_protocol_sales_area_id Integer;
ALTER TABLE dpr_protocol_request ADD current_protocol_valid_since Timestamp(3);
ALTER TABLE dpr_protocol_request ADD current_protocol_valid_until Timestamp(3);
ALTER TABLE dpr_protocol_request ADD current_protocol_state Character(1)
        CONSTRAINT current_protocol_state_check CHECK (current_protocol_state in ('P', 'R', 'B', 'W', 'K', 'U', 'L', 'A', 'E', 'F', 'C'));
ALTER TABLE dpr_protocol_request ADD current_protocol_comment Text;
ALTER TABLE dpr_protocol_request ADD current_protocol_changed_by Integer;
ALTER TABLE dpr_protocol_request ADD current_protocol_changed_at Timestamp(3);
ALTER TABLE dpr_protocol_request ADD protocol_kam_district_id Integer;
ALTER TABLE dpr_protocol_request ADD protocol_sales_area_id Integer;
ALTER TABLE dpr_protocol_request ADD protocol_valid_since Timestamp(3);
ALTER TABLE dpr_protocol_request ADD protocol_valid_until Timestamp(3);
ALTER TABLE dpr_protocol_request ADD protocol_state Character(1)
        CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'R', 'B', 'W', 'K', 'U', 'L', 'A', 'E', 'F', 'C'));
ALTER TABLE dpr_protocol_request ADD protocol_comment Text;
ALTER TABLE dpr_protocol_request ADD protocol_changed_by Integer;
ALTER TABLE dpr_protocol_request ADD protocol_changed_at Timestamp(3);

ALTER TABLE dpr_protocol_request ADD is_protocol_data_changed Boolean;
ALTER TABLE dpr_protocol_request ADD is_protocol_car_model_data_changed Boolean;

begin transaction;

update dpr_protocol_request
set is_protocol_data_supported = false, is_protocol_data_changed = false,
    is_protocol_car_model_data_changed = exists (select 1 from dpr_protocol_request_car_model prcm 
												 where prcm.protocol_request_id = dpr_protocol_request.protocol_request_id and
												       prcm.state in ('P', 'A'));

commit;

ALTER TABLE dpr_protocol_request ALTER COLUMN is_protocol_data_supported SET NOT NULL;
ALTER TABLE dpr_protocol_request ALTER COLUMN is_protocol_data_changed SET NOT NULL;
ALTER TABLE dpr_protocol_request ALTER COLUMN is_protocol_car_model_data_changed SET NOT NULL;


ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_3 CHECK (responsible_user_id is null or responsible_user_group is null);

ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_4 CHECK ((is_protocol_data_supported = false and 
 current_protocol_kam_district_id is null and current_protocol_sales_area_id is null and 
 current_protocol_valid_since is null and current_protocol_valid_until is null and
 current_protocol_state is null and current_protocol_comment is null and
 current_protocol_changed_by is null and current_protocol_changed_at is null and
 protocol_kam_district_id is null and protocol_sales_area_id is null and 
 protocol_valid_since is null and protocol_valid_until is null and
 protocol_state is null and protocol_comment is null and 
 protocol_changed_by is null and protocol_changed_at is null and
 is_protocol_data_changed = false) or
(is_protocol_data_supported = true and 
 current_protocol_valid_since is not null and current_protocol_valid_until is not null and
 current_protocol_state is not null and
 current_protocol_changed_by is not null and current_protocol_changed_at is not null and
 protocol_valid_since is not null and protocol_valid_until is not null and
 protocol_state is not null and
 protocol_changed_by is not null and protocol_changed_at is not null)
 );
ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_5 CHECK ((current_protocol_kam_district_id is null or current_protocol_sales_area_id is null) and
(protocol_kam_district_id is null or protocol_sales_area_id is null));

CREATE INDEX idx_dpr_protocol_request_9 ON dpr_protocol_request (current_protocol_kam_district_id);
CREATE INDEX idx_dpr_protocol_request_10 ON dpr_protocol_request (current_protocol_sales_area_id);
CREATE INDEX idx_dpr_protocol_request_11 ON dpr_protocol_request (protocol_kam_district_id);
CREATE INDEX idx_dpr_protocol_request_12 ON dpr_protocol_request (protocol_sales_area_id);
CREATE INDEX idx_dpr_protocol_request_13 ON dpr_protocol_request (current_protocol_changed_by);
CREATE INDEX idx_dpr_protocol_request_14 ON dpr_protocol_request (protocol_changed_by);


CREATE TABLE dpr_protocol_request_benefit(
 protocol_request_benefit_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 benefit_id Integer,
 benefit_name Character varying(100),
 is_current_selected Boolean,
 current_description Text,
 is_selected Boolean,
 description Text,
 is_deleted Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_benefit_1 CHECK ((benefit_id is not null and benefit_name is null) or
(benefit_id is null and benefit_name is not null)),
  CONSTRAINT check_dpr_protocol_request_benefit_2 CHECK ((is_current_selected is not null) or 
(is_current_selected is null and current_description is null)
),
  CONSTRAINT check_dpr_protocol_request_benefit_3 CHECK ((is_deleted = true and is_selected is null and description is null) or
(is_deleted = false and is_selected is not null)
)
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_benefit_1 ON dpr_protocol_request_benefit (protocol_request_id,benefit_id)
WHERE benefit_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_benefit_2 ON dpr_protocol_request_benefit (protocol_request_id,benefit_name)
WHERE benefit_name is not null
;

CREATE INDEX idx_dpr_protocol_request_benefit_1 ON dpr_protocol_request_benefit (protocol_request_id)
;

CREATE INDEX idx_dpr_protocol_request_benefit_2 ON dpr_protocol_request_benefit (benefit_id)
;

ALTER TABLE dpr_protocol_request_benefit ADD CONSTRAINT pk_dpr_protocol_request_benefit PRIMARY KEY (protocol_request_benefit_id)
;

CREATE TRIGGER ti_dpr_protocol_request_benefit
  BEFORE INSERT
  ON dpr_protocol_request_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_benefit
  BEFORE UPDATE
  ON dpr_protocol_request_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_request_promo_code(
 protocol_request_promo_code_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 is_current_selected Boolean,
 is_selected Boolean,
 is_deleted Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_promo_code_1 CHECK ((is_deleted = true and is_selected is null) or
(is_deleted = false and is_selected is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_protocol_request_promo_code_1 ON dpr_protocol_request_promo_code (protocol_request_id)
;

CREATE INDEX idx_protocol_request_promo_code_2 ON dpr_protocol_request_promo_code (promo_code_id)
;

ALTER TABLE dpr_protocol_request_promo_code ADD CONSTRAINT pk_dpr_protocol_request_promo_code PRIMARY KEY (protocol_request_promo_code_id)
;

ALTER TABLE dpr_protocol_request_promo_code ADD CONSTRAINT ak_dpr_protocol_request_promo_code_1 UNIQUE (protocol_request_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_protocol_request_promo_code
  BEFORE INSERT
  ON dpr_protocol_request_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_promo_code
  BEFORE UPDATE
  ON dpr_protocol_request_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_request_benefit ADD CONSTRAINT rel_dpr_protocol_request_benefit_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_benefit ADD CONSTRAINT rel_dpr_protocol_request_benefit_2 FOREIGN KEY (benefit_id) REFERENCES dsy_benefit (benefit_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_promo_code ADD CONSTRAINT rel_protocol_request_promo_code_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_promo_code ADD CONSTRAINT rel_protocol_request_promo_code_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_9 FOREIGN KEY (current_protocol_kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_10 FOREIGN KEY (current_protocol_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_11 FOREIGN KEY (protocol_kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_12 FOREIGN KEY (protocol_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_13 FOREIGN KEY (current_protocol_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT rel_dpr_protocol_request_14 FOREIGN KEY (protocol_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
