/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dsy_dealer_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dsy_dealer_sales_area(
 dealer_sales_area_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 sales_area_id Integer NOT NULL,
 valid_until Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_dealer_sales_area_1 ON dsy_dealer_sales_area (dealer_id)
;

CREATE INDEX idx_dsy_dealer_sales_area_2 ON dsy_dealer_sales_area (sales_area_id)
;

ALTER TABLE dsy_dealer_sales_area ADD CONSTRAINT pk_dsy_dealer_sales_area PRIMARY KEY (dealer_sales_area_id)
;

ALTER TABLE dsy_dealer_sales_area ADD CONSTRAINT ak_dsy_dealer_sales_area_1 UNIQUE (dealer_id,sales_area_id)
;

CREATE TRIGGER ti_dsy_dealer_sales_area
  BEFORE INSERT
  ON dsy_dealer_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_dealer_sales_area
  BEFORE UPDATE
  ON dsy_dealer_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dsy_dealer_sales_area ADD CONSTRAINT rel_dsy_dealer_sales_area_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_dealer_sales_area ADD CONSTRAINT rel_dsy_dealer_sales_area_2 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
