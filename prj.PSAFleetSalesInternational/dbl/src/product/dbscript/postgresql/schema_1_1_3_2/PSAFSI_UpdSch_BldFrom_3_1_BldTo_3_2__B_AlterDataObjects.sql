/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lcu_customer_business_type_conversion
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lca_car_segment_description
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_car_pool_profile_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dcu_customer_car_pool_profile ADD leaser_passenger_car_lifetime Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_annual_passenger_car_mileage Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_commercial_car_lifetime Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_annual_commercial_car_mileage Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_total_annual_demand Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_peugeot_annual_demand Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_citroen_annual_demand Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_ds_annual_demand Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_opel_annual_demand Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_electric_thermic_share Numeric(5,2);
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_financing_type_id Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD leaser_financing_provider_id Integer;
ALTER TABLE dcu_customer_car_pool_profile ADD converters Text;
 
CREATE INDEX idx_dcu_customer_car_pool_profile_5 ON dcu_customer_car_pool_profile (leaser_financing_type_id);
CREATE INDEX idx_dcu_customer_car_pool_profile_6 ON dcu_customer_car_pool_profile (leaser_financing_provider_id);


CREATE TABLE lcu_customer_business_type_conversion(
 customer_business_type_conversion_id Integer NOT NULL,
 source_customer_business_type_id Integer NOT NULL,
 source_customer_care_type Character(1) NOT NULL
        CONSTRAINT source_customer_care_type_check CHECK (source_customer_care_type in ('D', 'K')),
 target_customer_business_type_id Integer NOT NULL,
 target_customer_care_type Character(1) NOT NULL
        CONSTRAINT target_customer_care_type_check CHECK (target_customer_care_type in ('D', 'K')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lcu_customer_business_type_conversion_1 CHECK ((source_customer_business_type_id <> target_customer_business_type_id) and
(source_customer_care_type <> target_customer_care_type))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lcu_customer_business_type_conversion_1 ON lcu_customer_business_type_conversion (source_customer_business_type_id)
;

CREATE INDEX idx_lcu_customer_business_type_conversion_2 ON lcu_customer_business_type_conversion (target_customer_business_type_id)
;

ALTER TABLE lcu_customer_business_type_conversion ADD CONSTRAINT pk_lcu_customer_business_type_conversion PRIMARY KEY (customer_business_type_conversion_id)
;

CREATE TRIGGER ti_lcu_customer_business_type_conversion
  BEFORE INSERT
  ON lcu_customer_business_type_conversion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_business_type_conversion
  BEFORE UPDATE
  ON lcu_customer_business_type_conversion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_car_segment_description(
 car_segment_description_id Integer NOT NULL,
 market_id Integer NOT NULL,
 car_segment_id Integer NOT NULL,
 car_segment_description Character varying(100),
 car_models Character varying(500),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lca_car_segment_description_1 ON lca_car_segment_description (market_id)
;

CREATE INDEX idx_lca_car_segment_description_2 ON lca_car_segment_description (car_segment_id)
;

ALTER TABLE lca_car_segment_description ADD CONSTRAINT pk_lca_car_segment_description PRIMARY KEY (car_segment_description_id)
;

ALTER TABLE lca_car_segment_description ADD CONSTRAINT ak_lca_car_segment_description_1 UNIQUE (market_id,car_segment_id)
;

CREATE TRIGGER ti_lca_car_segment_description
  BEFORE INSERT
  ON lca_car_segment_description
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_segment_description
  BEFORE UPDATE
  ON lca_car_segment_description
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_car_pool_profile_leaser(
 customer_car_pool_profile_leaser_id Integer NOT NULL,
 customer_car_pool_profile_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 customer_person_id Integer,
 car_count Interval  NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_leaser_1 ON dcu_customer_car_pool_profile_leaser (customer_car_pool_profile_id)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_leaser_2 ON dcu_customer_car_pool_profile_leaser (customer_id)
;

CREATE INDEX idx_dcu_customer_car_pool_profile_leaser_3 ON dcu_customer_car_pool_profile_leaser (customer_person_id)
;

ALTER TABLE dcu_customer_car_pool_profile_leaser ADD CONSTRAINT pk_dcu_customer_car_pool_profile_leaser PRIMARY KEY (customer_car_pool_profile_leaser_id)
;

ALTER TABLE dcu_customer_car_pool_profile_leaser ADD CONSTRAINT ak_dcu_customer_car_pool_profile_leaser_1 UNIQUE (customer_car_pool_profile_id,customer_id)
;

CREATE TRIGGER ti_dcu_customer_car_pool_profile_leaser
  BEFORE INSERT
  ON dcu_customer_car_pool_profile_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_car_pool_profile_leaser
  BEFORE UPDATE
  ON dcu_customer_car_pool_profile_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE lcu_customer_business_type_conversion ADD CONSTRAINT rel_lcu_customer_business_type_conversion_1 FOREIGN KEY (source_customer_business_type_id) REFERENCES lcu_customer_business_type (customer_business_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lcu_customer_business_type_conversion ADD CONSTRAINT rel_lcu_customer_business_type_conversion_2 FOREIGN KEY (target_customer_business_type_id) REFERENCES lcu_customer_business_type (customer_business_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_segment_description ADD CONSTRAINT rel_lca_car_segment_description_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_segment_description ADD CONSTRAINT rel_lca_car_segment_description_2 FOREIGN KEY (car_segment_id) REFERENCES lca_car_segment (car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_5 FOREIGN KEY (leaser_financing_type_id) REFERENCES lsy_financing_type (financing_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile ADD CONSTRAINT rel_dcu_customer_car_pool_profile_6 FOREIGN KEY (leaser_financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile_leaser ADD CONSTRAINT rel_dcu_customer_car_pool_profile_leaser_1 FOREIGN KEY (customer_car_pool_profile_id) REFERENCES dcu_customer_car_pool_profile (customer_car_pool_profile_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile_leaser ADD CONSTRAINT rel_dcu_customer_car_pool_profile_leaser_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_car_pool_profile_leaser ADD CONSTRAINT rel_dcu_customer_car_pool_profile_leaser_3 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

