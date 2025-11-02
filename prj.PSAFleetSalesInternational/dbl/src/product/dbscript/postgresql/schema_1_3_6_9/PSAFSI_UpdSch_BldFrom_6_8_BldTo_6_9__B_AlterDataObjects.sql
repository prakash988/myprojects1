/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_cronos_coft DROP CONSTRAINT rel_esy_cronos_coft_2;
ALTER TABLE esy_cronos_efft DROP CONSTRAINT rel_esy_cronos_efft_2;
ALTER TABLE esy_cronos_coft DROP CONSTRAINT rel_esy_cronos_coft_1;
ALTER TABLE esy_cronos_efft DROP CONSTRAINT rel_esy_cronos_efft_1;

DROP TRIGGER tu_esy_cronos_coft ON esy_cronos_coft;
DROP TRIGGER ti_esy_cronos_coft ON esy_cronos_coft;

DROP INDEX idx_esy_cronos_coft_2;
DROP INDEX idx_esy_cronos_coft_1;

ALTER TABLE esy_cronos_coft DROP CONSTRAINT ak_esy_cronos_coft_1;
ALTER TABLE esy_cronos_coft DROP CONSTRAINT pk_esy_cronos_coft;

DROP TABLE esy_cronos_coft;

DROP TRIGGER tu_esy_cronos_efft ON esy_cronos_efft;
DROP TRIGGER ti_esy_cronos_efft ON esy_cronos_efft;

DROP INDEX idx_esy_cronos_efft_2;
DROP INDEX idx_esy_cronos_efft_1;

ALTER TABLE esy_cronos_efft DROP CONSTRAINT ak_esy_cronos_efft_1;
ALTER TABLE esy_cronos_efft DROP CONSTRAINT pk_esy_cronos_efft;

DROP TABLE esy_cronos_efft;

DROP SEQUENCE s_esy_cronos_coft;
DROP SEQUENCE s_esy_cronos_efft;

CREATE SEQUENCE s_esy_isis_efft
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_isis_coft
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_sale_evaluation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_payment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsa_sale_car_model_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsa_sale ADD car_discount Numeric(5,2);
ALTER TABLE dsa_sale ADD catalogue_price Numeric(10,2);
ALTER TABLE dsa_sale ADD catalogue_price_including_vat Numeric(10,2);
ALTER TABLE dsa_sale ADD invoice_amount Numeric(10,2);
ALTER TABLE dsa_sale ADD invoice_amount_including_vat Numeric(10,2);
ALTER TABLE dsa_sale ADD effective_protocol_id Integer;
ALTER TABLE dsa_sale ADD effective_protocol_car_model_id Integer;

CREATE INDEX idx_dsa_sale_22 ON dsa_sale (effective_protocol_id);
CREATE INDEX idx_dsa_sale_23 ON dsa_sale (effective_protocol_car_model_id);


ALTER TABLE dbo_bonus ADD is_bonus_sale_evaluation_update_required Boolean;
ALTER TABLE dbo_bonus ADD is_bonus_payment_update_required Boolean;

begin transaction;

update dbo_bonus
set is_bonus_sale_evaluation_update_required = false,
is_bonus_payment_update_required = false;

commit;

ALTER TABLE dbo_bonus ALTER COLUMN is_bonus_sale_evaluation_update_required SET NOT NULL;
ALTER TABLE dbo_bonus ALTER COLUMN is_bonus_payment_update_required SET NOT NULL;
	

CREATE TABLE esy_isis_efft(
 isis_efft_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 ind_appli Character varying(40),
 do_type Character varying(1),
 do_number Character varying(50) NOT NULL,
 vin Character varying(17) NOT NULL,
 ce_element_code Character varying(16) NOT NULL,
 ce_element_type Character varying(1),
 ce_element_type_det Character varying(1),
 ce_bt_catalog_amount Numeric(12,2),
 ce_bt_amount Numeric(12,2),
 ce_discount_percentage Numeric(12,2),
 ce_discount_amount Numeric(12,2),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_isis_efft_1 ON esy_isis_efft (market_mandant_id)
;

CREATE INDEX idx_esy_isis_efft_2 ON esy_isis_efft (last_external_system_log_id)
;

ALTER TABLE esy_isis_efft ADD CONSTRAINT pk_esy_isis_efft PRIMARY KEY (isis_efft_id)
;

ALTER TABLE esy_isis_efft ADD CONSTRAINT ak_esy_isis_efft_1 UNIQUE (market_mandant_id,do_number,vin,ce_element_code)
;

CREATE TRIGGER ti_esy_isis_efft
  BEFORE INSERT
  ON esy_isis_efft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_isis_efft
  BEFORE UPDATE
  ON esy_isis_efft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_isis_coft(
 isis_coft_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 indi_appli Character varying(40),
 do_type Character varying(1),
 do_number Character varying(50) NOT NULL,
 vin Character varying(17) NOT NULL,
 or_number Character varying(15),
 or_customer_code Character varying(10),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_isis_coft_1 ON esy_isis_coft (market_mandant_id)
;

CREATE INDEX idx_esy_isis_coft_2 ON esy_isis_coft (last_external_system_log_id)
;

ALTER TABLE esy_isis_coft ADD CONSTRAINT pk_esy_isis_coft PRIMARY KEY (isis_coft_id)
;

ALTER TABLE esy_isis_coft ADD CONSTRAINT ak_esy_isis_coft_1 UNIQUE (market_mandant_id,do_number,vin)
;

CREATE TRIGGER ti_esy_isis_coft
  BEFORE INSERT
  ON esy_isis_coft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_isis_coft
  BEFORE UPDATE
  ON esy_isis_coft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_sale_evaluation(
 bonus_sale_evaluation_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 sale_id Integer NOT NULL,
 evaluation_type Character(1) NOT NULL
        CONSTRAINT bonus_sale_evaluation_type_check CHECK (evaluation_type in ('C', 'P')),
 evaluated_at Timestamp(3) NOT NULL,
 is_deleted Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_sale_evaluation_1 ON dbo_bonus_sale_evaluation (bonus_id)
;

CREATE INDEX idx_dbo_bonus_sale_evaluation_2 ON dbo_bonus_sale_evaluation (sale_id)
;

ALTER TABLE dbo_bonus_sale_evaluation ADD CONSTRAINT pk_dbo_bonus_sale_evaluation PRIMARY KEY (bonus_sale_evaluation_id)
;

ALTER TABLE dbo_bonus_sale_evaluation ADD CONSTRAINT ak_dbo_bonus_sale_evaluation_1 UNIQUE (bonus_id,sale_id)
;

CREATE TRIGGER ti_dbo_bonus_sale_evaluation
  BEFORE INSERT
  ON dbo_bonus_sale_evaluation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_sale_evaluation
  BEFORE UPDATE
  ON dbo_bonus_sale_evaluation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_payment(
 bonus_payment_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 bonus_sale_evaluation_id Integer NOT NULL,
 bonus_level_id Integer NOT NULL,
 evaluated_sale_count Integer NOT NULL,
 payment_type Character(1)
        CONSTRAINT bonus_payment_type_check CHECK (payment_type in ('O', 'D')),
 amount Numeric(10,2),
 is_paid Boolean,
 paid_by Integer,
 paid_at Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dbo_bonus_payment_1 CHECK ((is_paid = false and paid_by is null and paid_at is null) or
(is_paid = true and paid_by is not null and paid_at is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_payment_1 ON dbo_bonus_payment (bonus_id)
;

CREATE INDEX idx_dbo_bonus_payment_2 ON dbo_bonus_payment (bonus_sale_evaluation_id)
;

CREATE INDEX idx_dbo_bonus_payment_3 ON dbo_bonus_payment (bonus_level_id)
;

CREATE INDEX idx_dbo_bonus_payment_4 ON dbo_bonus_payment (paid_by)
;

ALTER TABLE dbo_bonus_payment ADD CONSTRAINT pk_dbo_bonus_payment PRIMARY KEY (bonus_payment_id)
;

CREATE TRIGGER ti_dbo_bonus_payment
  BEFORE INSERT
  ON dbo_bonus_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_payment
  BEFORE UPDATE
  ON dbo_bonus_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsa_sale_car_model_option(
 sale_car_model_option_id Integer NOT NULL,
 sale_id Integer NOT NULL,
 external_car_model_option_id Integer,
 car_model_option_code Character varying(4),
 catalogue_price Numeric(10,2),
 catalogue_price_including_vat Numeric(10,2),
 invoice_amount Numeric(10,2),
 invoice_amount_including_vat Numeric(10,2),
 discount Numeric(5,2),
 discount_amount Numeric(10,2),
 discount_amount_including_vat Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dsa_sale_car_model_option_1 CHECK ((external_car_model_option_id is not null and car_model_option_code is null) or
(external_car_model_option_id is null and car_model_option_code is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dsa_sale_car_model_option_1 ON dsa_sale_car_model_option (sale_id,external_car_model_option_id,car_model_option_code)
;

CREATE INDEX idx_dsa_sale_car_model_option_1 ON dsa_sale_car_model_option (sale_id)
;

CREATE INDEX idx_dsa_sale_car_model_option_2 ON dsa_sale_car_model_option (external_car_model_option_id)
;

ALTER TABLE dsa_sale_car_model_option ADD CONSTRAINT pk_dsa_sale_car_model_option PRIMARY KEY (sale_car_model_option_id)
;

CREATE TRIGGER ti_dsa_sale_car_model_option
  BEFORE INSERT
  ON dsa_sale_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsa_sale_car_model_option
  BEFORE UPDATE
  ON dsa_sale_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_sales_analysis_for_grid
;
CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.leaser_order_number as leaser_order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,  
  case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
  end as is_promo_code_1_matching,
  s.promo_code_2 as promo_code_2,    
  s.c1st_channel as c1st_channel,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.deal_number as deal_number,     
  s.deal_line_number as deal_line_number,
  s.deal_line_ident as deal_line_ident,
  s.buyback_type as buyback_type,
  s.buyback_type_name as buyback_type_name,     
  s.fleet_code as fleet_code,
  s.payment_method_code as payment_method_code,
  s.promotional_operation_1 as promotional_operation_1,
  s.promotional_operation_2 as promotional_operation_2,
  s.promotional_operation_3 as promotional_operation_3,
  s.promotional_operation_4 as promotional_operation_4,
  s.promotional_operation_5 as promotional_operation_5,
  s.financing_company_code as financing_company_code,
  s.net_price_without_taxes as net_price_without_taxes,
  s.net_price_including_taxes as net_price_including_taxes,
  s.price_without_taxes as price_without_taxes,
  s.price_including_taxes as price_including_taxes,
  s.b2b_discount as b2b_discount,
  s.b2b_discount_without_taxes as b2b_discount_without_taxes,
  s.b2b_discount_including_taxes as b2b_discount_including_taxes,
  s.global_discount as global_discount,
  s.global_discount_without_taxes as global_discount_without_taxes,
  s.global_discount_including_taxes as global_discount_including_taxes,
  s.benefits as benefits, 
  s.car_discount as car_discount,
  s.catalogue_price as catalogue_price,  
  s.catalogue_price_including_vat as catalogue_price_including_vat,
  s.invoice_amount as invoice_amount,  
  s.invoice_amount_including_vat as invoice_amount_including_vat,   
  (select sum(scmo.catalogue_price) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_catalogue_price,
  (select sum(scmo.invoice_amount) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_invoice_amount,
  (select count(*) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_count,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,
  s.announced_delivery_date as announced_delivery_date,
  s.expected_delivery_date as expected_delivery_date,
  s.deal_create_date as deal_create_date,
  s.warranty_valid_since as warranty_valid_since,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
                
  s.arcad_actor_code as arcad_actor_code,
  s.c1st_customer_ident as c1st_customer_ident,
  s.business_customer_number as business_customer_number,
  s.salesman_ident as salesman_ident,
  s.countermark as countermark,
  s.tenant_type as tenant_type,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.lcdv_code = s.lcdv_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;



DROP VIEW v_protocol_base_condition_car_model_for_grid
;
CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pbccmb.dependent_value_from as default_discount,
  pbccmb.dealer_rest_margin as default_dealer_rest_margin,
  pbccmb.dealer_rest_margin_amount as default_dealer_rest_margin_amount,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.lcdv_code as default_lcdv_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default = true)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = pbccm.default_car_model_version_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null     
;


ALTER TABLE esy_isis_efft ADD CONSTRAINT rel_esy_isis_efft_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_isis_coft ADD CONSTRAINT rel_esy_isis_coft_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_isis_efft ADD CONSTRAINT rel_esy_isis_efft_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_isis_coft ADD CONSTRAINT rel_esy_isis_coft_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_sale_evaluation ADD CONSTRAINT rel_dbo_bonus_sale_evaluation_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_sale_evaluation ADD CONSTRAINT rel_dbo_bonus_sale_evaluation_2 FOREIGN KEY (sale_id) REFERENCES dsa_sale (sale_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment ADD CONSTRAINT rel_dbo_bonus_payment_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment ADD CONSTRAINT rel_dbo_bonus_payment_2 FOREIGN KEY (bonus_sale_evaluation_id) REFERENCES dbo_bonus_sale_evaluation (bonus_sale_evaluation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment ADD CONSTRAINT rel_dbo_bonus_payment_3 FOREIGN KEY (bonus_level_id) REFERENCES dbo_bonus_level (bonus_level_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment ADD CONSTRAINT rel_dbo_bonus_payment_4 FOREIGN KEY (paid_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale_car_model_option ADD CONSTRAINT rel_dsa_sale_car_model_option_1 FOREIGN KEY (sale_id) REFERENCES dsa_sale (sale_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale_car_model_option ADD CONSTRAINT rel_dsa_sale_car_model_option_2 FOREIGN KEY (external_car_model_option_id) REFERENCES eca_external_car_model_option (external_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_22 FOREIGN KEY (effective_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_23 FOREIGN KEY (effective_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
