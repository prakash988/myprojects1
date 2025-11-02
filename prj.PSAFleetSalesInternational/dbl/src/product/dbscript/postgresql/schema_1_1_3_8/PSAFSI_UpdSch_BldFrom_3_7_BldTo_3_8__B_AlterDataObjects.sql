/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_cronos_ti1x DROP CONSTRAINT ak_esy_cronos_ti1x_1
;

DROP INDEX uidx_esy_external_region_1;
DROP INDEX uidx_esy_external_sales_area_1;
DROP INDEX uidx_esy_external_dealer_1;
DROP INDEX uidx_esy_external_dealer_person_1;
DROP INDEX uidx_ecu_external_customer_leaser_1;
DROP INDEX uidx_eca_external_car_model_1;
DROP INDEX uidx_epr_external_protocol_car_model_1;
DROP INDEX uidx_epr_external_protocol_dealer_access_1;
DROP INDEX uidx_epr_external_protocol_promo_code_1;
DROP INDEX uidx_epr_external_protocol_leaser_1;
DROP INDEX uidx_epr_external_protocol_1;


ALTER TABLE epr_external_protocol ADD market_mandant_id Integer;

CREATE INDEX idx_epr_external_protocol_4 ON epr_external_protocol (market_mandant_id);

begin transaction;

update epr_external_protocol
set market_mandant_id = (select pt.market_mandant_id 
						 from dpr_protocol p
						      join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
						      join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
						 where p.protocol_id = epr_external_protocol.protocol_id
						);

commit;

CREATE UNIQUE INDEX uidx_epr_external_protocol_1 ON epr_external_protocol (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null;



ALTER TABLE epr_external_protocol_leaser ADD market_mandant_id Integer;

CREATE INDEX idx_epr_external_protocol_leaser_4 ON epr_external_protocol_leaser (market_mandant_id);


begin transaction;

update epr_external_protocol_leaser
set market_mandant_id = (select pt.market_mandant_id 
						 from dpr_protocol_leaser pl
						      join dpr_protocol p on (p.protocol_id = pl.protocol_id)
						      join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
						      join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
						 where pl.protocol_leaser_id = epr_external_protocol_leaser.protocol_leaser_id
						);

commit;

CREATE UNIQUE INDEX uidx_epr_external_protocol_leaser_1 ON epr_external_protocol_leaser (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null;



ALTER TABLE epr_external_protocol_promo_code ADD market_mandant_id Integer;

begin transaction;

update epr_external_protocol_promo_code
set market_mandant_id = (select pt.market_mandant_id 
						 from dpr_protocol_promo_code px
						      join dpr_protocol p on (p.protocol_id = px.protocol_id)
						      join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
						      join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
						 where px.protocol_promo_code_id = epr_external_protocol_promo_code.protocol_promo_code_id
						);

commit;

CREATE UNIQUE INDEX uidx_epr_external_protocol_promo_code_1 ON epr_external_protocol_promo_code (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_promo_code_4 ON epr_external_protocol_promo_code (market_mandant_id)
;



ALTER TABLE epr_external_protocol_dealer_access ADD market_mandant_id Integer;

begin transaction;

update epr_external_protocol_dealer_access
set market_mandant_id = (select pt.market_mandant_id 
						 from dpr_protocol_dealer_access px
						      join dpr_protocol p on (p.protocol_id = px.protocol_id)
						      join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
						      join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
						 where px.protocol_dealer_access_id = epr_external_protocol_dealer_access.protocol_dealer_access_id
						);

commit;

CREATE UNIQUE INDEX uidx_epr_external_protocol_dealer_access_1 ON epr_external_protocol_dealer_access (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_dealer_access_4 ON epr_external_protocol_dealer_access (market_mandant_id)
;


ALTER TABLE epr_external_protocol_car_model ADD market_mandant_id Integer;

begin transaction;

update epr_external_protocol_car_model
set market_mandant_id = (select pt.market_mandant_id 
						 from dpr_protocol_car_model px
						      join dpr_protocol p on (p.protocol_id = px.protocol_id)
						      join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
						      join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
						 where px.protocol_car_model_id = epr_external_protocol_car_model.protocol_car_model_id
						);

commit;

CREATE UNIQUE INDEX uidx_epr_external_protocol_car_model_1 ON epr_external_protocol_car_model (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_car_model_4 ON epr_external_protocol_car_model (market_mandant_id)
;


ALTER TABLE eca_external_car_model ADD market_mandant_id Integer;

begin transaction;

update eca_external_car_model
set market_mandant_id = (select cm.market_mandant_id 
						 from lca_car_model cm
						 where cm.car_model_id = eca_external_car_model.car_model_id
						);

commit;


CREATE UNIQUE INDEX uidx_eca_external_car_model_1 ON eca_external_car_model (external_system_id,market_mandant_id,external_car_model_type,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_eca_external_car_model_4 ON eca_external_car_model (market_mandant_id)
;



ALTER TABLE ecu_external_customer_leaser ADD market_mandant_id Integer;

begin transaction;

update ecu_external_customer_leaser
set market_mandant_id = (select cl.market_mandant_id 
						 from dcu_customer_leaser cl
						 where cl.customer_leaser_id = ecu_external_customer_leaser.customer_leaser_id
						);

commit;


CREATE UNIQUE INDEX uidx_ecu_external_customer_leaser_1 ON ecu_external_customer_leaser (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ecu_external_customer_leaser_4 ON ecu_external_customer_leaser (market_mandant_id)
;



ALTER TABLE esy_external_dealer_person ADD market_mandant_id Integer;

begin transaction;

update esy_external_dealer_person
set market_mandant_id = (select d.market_mandant_id 
						 from dsy_dealer d
						      join dsy_dealer_person dp on (dp.dealer_id = d.dealer_id)
						 where dp.dealer_person_id = esy_external_dealer_person.dealer_person_id
						);

commit;

CREATE UNIQUE INDEX uidx_esy_external_dealer_person_1 ON esy_external_dealer_person (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_dealer_person_4 ON esy_external_dealer_person (market_mandant_id)
;




ALTER TABLE esy_external_dealer ADD market_mandant_id Integer;

begin transaction;

update esy_external_dealer
set market_mandant_id = (select d.market_mandant_id 
						 from dsy_dealer d
						 where d.dealer_id = esy_external_dealer.dealer_id
						);

commit;

CREATE UNIQUE INDEX uidx_esy_external_dealer_1 ON esy_external_dealer (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_dealer_4 ON esy_external_dealer (market_mandant_id)
;



ALTER TABLE esy_external_sales_area ADD market_mandant_id Integer;

begin transaction;

update esy_external_sales_area
set market_mandant_id = (select sa.market_mandant_id 
						 from lsy_sales_area sa
						 where sa.sales_area_id = esy_external_sales_area.sales_area_id
						);

commit;

CREATE UNIQUE INDEX uidx_esy_external_sales_area_1 ON esy_external_sales_area (external_system_id, market_mandant_id, external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_sales_area_4 ON esy_external_sales_area (market_mandant_id)
;


ALTER TABLE esy_external_region ADD market_mandant_id Integer;

begin transaction;

update esy_external_region
set market_mandant_id = (select r.market_mandant_id 
						 from lsy_region r
						 where r.region_id = esy_external_region.region_id
						);

commit;

CREATE UNIQUE INDEX uidx_esy_external_region_1 ON esy_external_region (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_esy_external_region_4 ON esy_external_region (market_mandant_id)
;



ALTER TABLE esy_cronos_ti1x
  ALTER COLUMN option DROP NOT NULL
;

CREATE UNIQUE INDEX uidx_esy_cronos_ti1x_1 ON esy_cronos_ti1x (market_mandant_id,id,option)
;




ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_esy_external_dealer_person_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_dealer ADD CONSTRAINT rel_esy_external_dealer_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_sales_area ADD CONSTRAINT rel_esy_external_sales_area_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_region ADD CONSTRAINT rel_esy_external_region_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol ADD CONSTRAINT rel_epr_external_protocol_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_leaser ADD CONSTRAINT rel_epr_external_protocol_leaser_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_promo_code ADD CONSTRAINT rel_epr_external_protocol_promo_code_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_dealer_access ADD CONSTRAINT rel_epr_external_protocol_dealer_access_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT rel_epr_external_protocol_car_model_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model ADD CONSTRAINT rel_eca_external_car_model_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ecu_external_customer_leaser ADD CONSTRAINT rel_ecu_external_customer_leaser_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
