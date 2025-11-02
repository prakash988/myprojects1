/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lsy_market
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_market_mandant
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_language
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_country
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_market_country
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_currency
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE lsy_market(
 market_id Integer NOT NULL,
 market_code Character varying(30) NOT NULL,
 market_name Character varying(50) NOT NULL,
 is_international_market Boolean NOT NULL,
 preferred_language_id Integer NOT NULL,
 currency_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_market_1 ON lsy_market (preferred_language_id)
;

CREATE INDEX idx_lsy_market_2 ON lsy_market (currency_id)
;

ALTER TABLE lsy_market ADD CONSTRAINT pk_lsy_market PRIMARY KEY (market_id)
;

ALTER TABLE lsy_market ADD CONSTRAINT ak_lsy_market_1 UNIQUE (market_code)
;

CREATE TRIGGER ti_lsy_market
  BEFORE INSERT
  ON lsy_market
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_market
  BEFORE UPDATE
  ON lsy_market
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_market_mandant(
 market_mandant_id Integer NOT NULL,
 market_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_market_mandant_1 ON lsy_market_mandant (market_id)
;

CREATE INDEX idx_lsy_market_mandant_2 ON lsy_market_mandant (mandant_id)
;

ALTER TABLE lsy_market_mandant ADD CONSTRAINT pk_lsy_market_mandant PRIMARY KEY (market_mandant_id)
;

ALTER TABLE lsy_market_mandant ADD CONSTRAINT ak_lsy_market_mandant_1 UNIQUE (market_id,mandant_id)
;

CREATE TRIGGER ti_lsy_market_mandant
  BEFORE INSERT
  ON lsy_market_mandant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_market_mandant
  BEFORE UPDATE
  ON lsy_market_mandant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_language(
 language_id Integer NOT NULL,
 language_code Character varying(30) NOT NULL,
 language_name Character varying(50) NOT NULL,
 iso2_code Character varying(2),
 iso3_code Character varying(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lsy_language ADD CONSTRAINT pk_lsy_language PRIMARY KEY (language_id)
;

ALTER TABLE lsy_language ADD CONSTRAINT ak_lsy_language_1 UNIQUE (language_code)
;

CREATE TRIGGER ti_lsy_language
  BEFORE INSERT
  ON lsy_language
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_language
  BEFORE UPDATE
  ON lsy_language
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_country(
 country_id Integer NOT NULL,
 country_code Character varying(30) NOT NULL,
 country_name Character varying(50) NOT NULL,
 iso2_code Character varying(2),
 iso3_code Character varying(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lsy_country ADD CONSTRAINT PK_lsy_country PRIMARY KEY (country_id)
;

ALTER TABLE lsy_country ADD CONSTRAINT ak_lsy_country_1 UNIQUE (country_code)
;

CREATE TRIGGER ti_lsy_country
  BEFORE INSERT
  ON lsy_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_country
  BEFORE UPDATE
  ON lsy_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_market_country(
 market_country_id Integer NOT NULL,
 market_id Integer NOT NULL,
 country_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_market_country_1 ON lsy_market_country (market_id)
;

CREATE INDEX idx_lsy_market_country_2 ON lsy_market_country (country_id)
;

ALTER TABLE lsy_market_country ADD CONSTRAINT pk_lsy_market_country PRIMARY KEY (market_country_id)
;

CREATE TRIGGER ti_lsy_market_country
  BEFORE INSERT
  ON lsy_market_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_market_country
  BEFORE UPDATE
  ON lsy_market_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_currency(
 currency_id Integer NOT NULL,
 currency_code Character varying(30) NOT NULL,
 currency_name Character varying(50) NOT NULL,
 currency_symbol Character varying(3) NOT NULL,
 iso2_code Character varying(2),
 iso3_code Character varying(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lsy_currency ADD CONSTRAINT pk_lsy_currency PRIMARY KEY (currency_id)
;

ALTER TABLE lsy_currency ADD CONSTRAINT ak_lsy_currency_1 UNIQUE (currency_code)
;

CREATE TRIGGER ti_lsy_currency
  BEFORE INSERT
  ON lsy_currency
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_currency
  BEFORE UPDATE
  ON lsy_currency
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE lsy_market_mandant ADD CONSTRAINT rel_lsy_market_mandant_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_market_mandant ADD CONSTRAINT rel_lsy_market_mandant_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_market ADD CONSTRAINT rel_lsy_market_1 FOREIGN KEY (preferred_language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_market_country ADD CONSTRAINT rel_lsy_market_country_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_market_country ADD CONSTRAINT rel_lsy_market_country_2 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_market ADD CONSTRAINT rel_lsy_market_2 FOREIGN KEY (currency_id) REFERENCES lsy_currency (currency_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
