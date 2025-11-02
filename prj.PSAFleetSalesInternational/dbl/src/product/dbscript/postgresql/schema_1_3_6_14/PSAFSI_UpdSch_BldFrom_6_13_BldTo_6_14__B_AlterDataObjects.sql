/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval DROP CONSTRAINT rel_dfa_financial_approval_4;

DROP TRIGGER tu_dfa_financial_approval_process_template ON dfa_financial_approval_process_template;
DROP TRIGGER ti_dfa_financial_approval_process_template ON dfa_financial_approval_process_template;

ALTER TABLE dfa_financial_approval_process_template DROP CONSTRAINT pk_dfa_financial_approval_process_template;

DROP TABLE dfa_financial_approval_process_template;

DROP INDEX idx_dfa_financial_approval_4;



CREATE SEQUENCE s_dfa_financial_approval_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lfa_financial_approval_customer_category
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lfa_financial_approval_deal_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lfa_financial_approval_car_segment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dfa_financial_approval RENAME COLUMN financial_approval_process_template_id TO financial_approval_type_id;

ALTER TABLE dfa_financial_approval 
 ADD COLUMN total_car_count Integer NOT NULL,
 ADD COLUMN ice_car_count Integer NOT NULL,
 ADD COLUMN bev_percentage Numeric(5,2) NOT NULL,
 ADD COLUMN bev_car_count Integer NOT NULL,
 ADD COLUMN phev_percentage Numeric(5,2) NOT NULL,
 ADD COLUMN phev_car_count Integer NOT NULL,
 ADD COLUMN gross_profit_per_car Numeric(10,2) NOT NULL,
 ADD COLUMN expected_gross_profit Numeric(10,2) NOT NULL,
 ADD COLUMN gross_profit_ratio Numeric(4,2) NOT NULL,
 ADD COLUMN exchange_rate Numeric(10,2) NOT NULL,
 ADD COLUMN co2_ice Numeric(6,2),
 ADD COLUMN financial_approval_customer_category_id Integer NOT NULL,
 ADD COLUMN sales_type Character(1) NOT NULL
        CONSTRAINT protocol_sales_type_check CHECK (sales_type in ('D', 'I', 'C')),
 ADD COLUMN is_f2m Boolean NOT NULL,
 ADD COLUMN additional_f2m_margin Numeric(10,2),
 ADD COLUMN is_central_validation Boolean NOT NULL,
 ADD COLUMN payment_terms_in_days Integer NOT NULL,
 ADD COLUMN price_guarantee_in_months Integer NOT NULL,
 ADD COLUMN discount_guarantee_in_months Integer NOT NULL,
 ADD COLUMN envisaged_return_since Timestamp(3) NOT NULL,
 ADD COLUMN envisaged_return_until Timestamp(3) NOT NULL,
 ADD COLUMN is_international_corporate_customer Boolean NOT NULL,
 ADD COLUMN is_international_long_term_leaser Boolean NOT NULL,
 ADD COLUMN is_financed_by_bpf Boolean NOT NULL,
 ADD COLUMN is_associated_with_service_contracts Boolean NOT NULL,
 ADD COLUMN financial_approval_deal_type_id Integer NOT NULL,
 ADD COLUMN financial_approval_car_segment_id Integer NOT NULL;
 

ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_1;

	
ALTER TABLE dfa_financial_approval ADD COLUMN profitability_study_code Character varying(30);	
	
ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_1 CHECK ((customer_id is not null and market_mandant_id is not null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and profitability_study_id is not null and profitability_study_code is null)
);

ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_2 CHECK ((is_f2m = false) or (additional_f2m_margin is not null));

CREATE INDEX idx_dfa_financial_approval_4 ON dfa_financial_approval (financial_approval_type_id)
;

CREATE INDEX idx_dfa_financial_approval_6 ON dfa_financial_approval (financial_approval_customer_category_id)
;

CREATE INDEX idx_dfa_financial_approval_7 ON dfa_financial_approval (financial_approval_deal_type_id)
;

CREATE INDEX idx_dfa_financial_approval_8 ON dfa_financial_approval (financial_approval_car_segment_id)
;




CREATE TABLE dfa_financial_approval_type(
 financial_approval_type_id Integer NOT NULL,
 financial_approval_type_name Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dfa_financial_approval_type ADD CONSTRAINT pk_dfa_financial_approval_type PRIMARY KEY (financial_approval_type_id)
;

CREATE TRIGGER ti_dfa_financial_approval_type
  BEFORE INSERT
  ON dfa_financial_approval_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type
  BEFORE UPDATE
  ON dfa_financial_approval_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lfa_financial_approval_customer_category(
 financial_approval_customer_category_id Integer NOT NULL,
 customer_category_code Character varying(30) NOT NULL,
 customer_category_name Character varying(50) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lfa_financial_approval_customer_category ADD CONSTRAINT pk_lfa_financial_approval_customer_category PRIMARY KEY (financial_approval_customer_category_id)
;

ALTER TABLE lfa_financial_approval_customer_category ADD CONSTRAINT ak_lfa_financial_approval_customer_category_1 UNIQUE (customer_category_code)
;

CREATE TRIGGER ti_lfa_financial_approval_customer_category
  BEFORE INSERT
  ON lfa_financial_approval_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lfa_financial_approval_customer_category
  BEFORE UPDATE
  ON lfa_financial_approval_customer_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lfa_financial_approval_deal_type(
 financial_approval_deal_type_id Integer NOT NULL,
 deal_type_code Character varying(30) NOT NULL,
 deal_type_name Character varying(50) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lfa_financial_approval_deal_type ADD CONSTRAINT pk_lfa_financial_approval_deal_type PRIMARY KEY (financial_approval_deal_type_id)
;

ALTER TABLE lfa_financial_approval_deal_type ADD CONSTRAINT ak_lfa_financial_approval_deal_type_1 UNIQUE (deal_type_code)
;

CREATE TRIGGER ti_lfa_financial_approval_deal_type
  BEFORE INSERT
  ON lfa_financial_approval_deal_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lfa_financial_approval_deal_type
  BEFORE UPDATE
  ON lfa_financial_approval_deal_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lfa_financial_approval_car_segment(
 financial_approval_car_segment_id Integer NOT NULL,
 car_segment_code Character varying(30) NOT NULL,
 car_segment_name Character varying(50) NOT NULL,
 is_default_passenger_car_segment Boolean NOT NULL,
 is_default_commercial_car_segment Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lfa_financial_approval_car_segment ADD CONSTRAINT pk_lfa_financial_approval_car_segment PRIMARY KEY (financial_approval_car_segment_id)
;

ALTER TABLE lfa_financial_approval_car_segment ADD CONSTRAINT ak_lfa_financial_approval_car_segment UNIQUE (car_segment_code)
;

CREATE TRIGGER ti_lfa_financial_approval_car_segment
  BEFORE INSERT
  ON lfa_financial_approval_car_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lfa_financial_approval_car_segment
  BEFORE UPDATE
  ON lfa_financial_approval_car_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_4 FOREIGN KEY (financial_approval_type_id) REFERENCES dfa_financial_approval_type (financial_approval_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_6 FOREIGN KEY (financial_approval_customer_category_id) REFERENCES lfa_financial_approval_customer_category (financial_approval_customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_7 FOREIGN KEY (financial_approval_deal_type_id) REFERENCES lfa_financial_approval_deal_type (financial_approval_deal_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_8 FOREIGN KEY (financial_approval_car_segment_id) REFERENCES lfa_financial_approval_car_segment (financial_approval_car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
