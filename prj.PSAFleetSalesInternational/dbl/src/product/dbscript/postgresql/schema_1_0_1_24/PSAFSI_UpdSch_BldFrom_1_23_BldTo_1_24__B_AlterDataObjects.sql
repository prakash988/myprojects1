/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_leaser DROP CONSTRAINT rel_dpr_protocol_leaser_2;
DROP INDEX idx_dpr_protocol_leaser_2;
ALTER TABLE dpr_protocol_leaser DROP CONSTRAINT ak_dpr_protocol_leaser_1;


CREATE SEQUENCE s_dcu_customer_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ecu_external_customer_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ecu_external_customer_leaser_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

begin transaction;

delete from dcu_customer_sales_area
where sales_area_id is null and preferred_sales_area_id is null;

commit;


ALTER TABLE dcu_customer_sales_area ADD CONSTRAINT check_dcu_customer_sales_area_1 CHECK (sales_area_id is not null or preferred_sales_area_id is not null);




CREATE TABLE dcu_customer_leaser(
 customer_leaser_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 leaser_customer_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_leaser_1 ON dcu_customer_leaser (customer_id)
;

CREATE INDEX idx_dcu_customer_leaser_2 ON dcu_customer_leaser (leaser_customer_id)
;

CREATE INDEX idx_dcu_customer_leaser_3 ON dcu_customer_leaser (market_mandant_id)
;

ALTER TABLE dcu_customer_leaser ADD CONSTRAINT pk_dcu_customer_leaser PRIMARY KEY (customer_leaser_id)
;

ALTER TABLE dcu_customer_leaser ADD CONSTRAINT ak_dcu_customer_leaser_1 UNIQUE (customer_id,leaser_customer_id,market_mandant_id)
;

CREATE TRIGGER ti_dcu_customer_leaser
  BEFORE INSERT
  ON dcu_customer_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_leaser
  BEFORE UPDATE
  ON dcu_customer_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ecu_external_customer_leaser(
 external_customer_leaser_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 customer_leaser_id Integer NOT NULL,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_ecu_external_customer_leaser_1 ON ecu_external_customer_leaser (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ecu_external_customer_leaser_1 ON ecu_external_customer_leaser (external_system_id)
;

CREATE INDEX idx_ecu_external_customer_leaser_2 ON ecu_external_customer_leaser (customer_leaser_id)
;

CREATE INDEX idx_ecu_external_customer_leaser_3 ON ecu_external_customer_leaser (last_external_export_log_id)
;

ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT pk_ecu_external_customer_leaser PRIMARY KEY (external_customer_leaser_id)
;

ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT ak_ecu_external_customer_leaser_1 UNIQUE (external_system_id,customer_leaser_id)
;

CREATE TRIGGER ti_ecu_external_customer_leaser
  BEFORE INSERT
  ON ecu_external_customer_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer_leaser
  BEFORE UPDATE
  ON ecu_external_customer_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ecu_external_customer_leaser_log(
 external_customer_leaser_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_customer_leaser_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ecu_external_customer_leaser_log_1 ON ecu_external_customer_leaser_log (external_system_log_id)
;

CREATE INDEX idx_ecu_external_customer_leaser_log_2 ON ecu_external_customer_leaser_log (external_customer_leaser_id)
;

ALTER TABLE ecu_external_customer_leaser_log ADD CONSTRAINT pk_ecu_external_customer_leaser_log PRIMARY KEY (external_customer_leaser_log_id)
;

ALTER TABLE ecu_external_customer_leaser_log ADD CONSTRAINT ak_ecu_external_customer_leaser_log_1 UNIQUE (external_system_log_id,external_customer_leaser_id)
;

CREATE TRIGGER ti_epr_external_protocol_car_model_log
  BEFORE INSERT
  ON ecu_external_customer_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_car_model_log
  BEFORE UPDATE
  ON ecu_external_customer_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE TRIGGER ti_ecu_external_customer_leaser_log
  BEFORE INSERT
  ON ecu_external_customer_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer_leaser_log
  BEFORE UPDATE
  ON ecu_external_customer_leaser_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_leaser ADD customer_leaser_id Integer;

begin transaction;

insert into dcu_customer_leaser (
 customer_leaser_id,
 customer_id,
 leaser_customer_id,
 market_mandant_id,
 valid_since,
 valid_until)
select 
  max(pl.protocol_leaser_id),
  p.customer_id,
  pl.customer_id,
  pt.market_mandant_id,
  min(pl.valid_since),
  max(pl.valid_until)

from dpr_protocol_leaser pl
     join dpr_protocol p on (p.protocol_id = pl.protocol_id)
	 join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
	 join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
group by p.customer_id, pl.customer_id, pt.market_mandant_id;	

update dpr_protocol_leaser
set customer_leaser_id = (
  select cl.customer_leaser_id
  from dcu_customer_leaser cl
  where cl.customer_id = (select p.customer_id from dpr_protocol p where p.protocol_id =  dpr_protocol_leaser.protocol_id) and cl.leaser_customer_id = dpr_protocol_leaser.customer_id and
	    cl.market_mandant_id = (
			select pt.market_mandant_id
			from dpr_protocol p 
	             join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
	             join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
		    where p.protocol_id = dpr_protocol_leaser.protocol_id)
	
);

commit;

ALTER TABLE dpr_protocol_leaser ALTER COLUMN customer_leaser_id SET NOT NULL;
ALTER TABLE dpr_protocol_leaser DROP COLUMN customer_id;

CREATE INDEX idx_dpr_protocol_leaser_2 ON dpr_protocol_leaser (customer_leaser_id);
ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT ak_dpr_protocol_leaser_1 UNIQUE (protocol_id,customer_leaser_id);

SELECT setval('s_dcu_customer_leaser', max(customer_leaser_id) + 1) FROM dcu_customer_leaser;


ALTER TABLE ONLY dpr_protocol_type DROP CONSTRAINT check_dpr_protocol_type_2;

begin transaction;

update dpr_protocol_type
set protocol_sales_type = 'I'
where protocol_level = 'D'; 

commit;

ALTER TABLE dpr_protocol_type ADD CONSTRAINT check_dpr_protocol_type_2 CHECK ((protocol_level = 'N') or
((protocol_level = 'L') and (protocol_sales_type = 'I')) or
((protocol_level = 'D') and (protocol_sales_type = 'I')))
;


ALTER TABLE dcu_customer_leaser ADD CONSTRAINT rel_dcu_customer_leaser_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_leaser ADD CONSTRAINT rel_dcu_customer_leaser_2 FOREIGN KEY (leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_leaser ADD CONSTRAINT rel_dcu_customer_leaser_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT rel_ecu_external_customer_leaser_3 FOREIGN KEY (last_external_export_log_id) REFERENCES ecu_external_customer_leaser_log (external_customer_leaser_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser_log ADD CONSTRAINT rel_ecu_external_customer_leaser_log_2 FOREIGN KEY (external_customer_leaser_id) REFERENCES ecu_external_customer_leaser (external_customer_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT rel_ecu_external_customer_leaser_2 FOREIGN KEY (customer_leaser_id) REFERENCES dcu_customer_leaser (customer_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT rel_ecu_external_customer_leaser_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser_log ADD CONSTRAINT rel_ecu_external_customer_leaser_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT rel_dpr_protocol_leaser_2 FOREIGN KEY (customer_leaser_id) REFERENCES dcu_customer_leaser (customer_leaser_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
