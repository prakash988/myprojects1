/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_solicitation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_solicitation_car_pool
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_request_solicitation ADD protocol_solicitation_id Integer;
CREATE INDEX idx_dpr_protocol_request_solicitation_1 ON dpr_protocol_request_solicitation (protocol_solicitation_id);

ALTER TABLE lca_car_segment ADD car_utilization_type Character(1)
        CONSTRAINT car_utilization_type_check CHECK (car_utilization_type in ('P', 'C'));


CREATE TABLE dpr_protocol_solicitation(
 protocol_solicitation_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 protocol_type_id Integer,
 promo_code_id Integer,
 protocol_base_condition_id Integer,
 protocol_id Integer,
 is_stellantis_financing Boolean NOT NULL,
 financing_type Character(1)
        CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F')),
 comment Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_solicitation_1 CHECK ((protocol_type_id is null and protocol_base_condition_id is null and protocol_id is null) or
(protocol_type_id is not null and protocol_base_condition_id is null and protocol_id is null) or
(protocol_type_id is null and protocol_base_condition_id is not null and protocol_id is null) or
(protocol_type_id is null and protocol_base_condition_id is null and protocol_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_1 ON dpr_protocol_solicitation (dealer_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_2 ON dpr_protocol_solicitation (protocol_type_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_3 ON dpr_protocol_solicitation (promo_code_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_4 ON dpr_protocol_solicitation (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_5 ON dpr_protocol_solicitation (protocol_id)
;

ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT pk_dpr_protocol_solicitation PRIMARY KEY (protocol_solicitation_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation
  BEFORE INSERT
  ON dpr_protocol_solicitation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation
  BEFORE UPDATE
  ON dpr_protocol_solicitation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_trn(
 protocol_solicitation_trn_id Integer NOT NULL,
 protocol_solicitation_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 transaction_id Integer NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_trn_1 ON dpr_protocol_solicitation_trn (protocol_solicitation_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_trn_2 ON dpr_protocol_solicitation_trn (customer_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_trn_3 ON dpr_protocol_solicitation_trn (transaction_id)
;

ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT pk_dpr_protocol_solicitation_trn PRIMARY KEY (protocol_solicitation_trn_id)
;

ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT ak_dpr_protocol_solicitation_trn_2 UNIQUE (protocol_solicitation_id,customer_id,transaction_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_trn
  BEFORE INSERT
  ON dpr_protocol_solicitation_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_trn
  BEFORE UPDATE
  ON dpr_protocol_solicitation_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_document(
 protocol_solicitation_document_id Integer NOT NULL,
 protocol_solicitation_id Integer NOT NULL,
 document_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_document_1 ON dpr_protocol_solicitation_document (protocol_solicitation_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_document_2 ON dpr_protocol_solicitation_document (document_id)
;

ALTER TABLE dpr_protocol_solicitation_document ADD CONSTRAINT pk_dpr_protocol_solicitation_document PRIMARY KEY (protocol_solicitation_document_id)
;

ALTER TABLE dpr_protocol_solicitation_document ADD CONSTRAINT ak_dpr_protocol_solicitation_document_1 UNIQUE (protocol_solicitation_id,document_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_document
  BEFORE INSERT
  ON dpr_protocol_solicitation_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_document
  BEFORE UPDATE
  ON dpr_protocol_solicitation_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_car_model(
 protocol_solicitation_car_model_id Integer NOT NULL,
 protocol_solicitation_id Integer NOT NULL,
 protocol_base_condition_car_model_id Integer NOT NULL,
 protocol_car_model_id Integer,
 current_car_count Integer,
 current_discount Numeric(4,2),
 requested_car_count Integer,
 requested_discount Numeric(4,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_model_1 ON dpr_protocol_solicitation_car_model (protocol_solicitation_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_model_3 ON dpr_protocol_solicitation_car_model (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_model_2 ON dpr_protocol_solicitation_car_model (protocol_base_condition_car_model_id)
;

ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT pk_dpr_protocol_solicitation_car_model PRIMARY KEY (protocol_solicitation_car_model_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_car_model
  BEFORE INSERT
  ON dpr_protocol_solicitation_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_car_model
  BEFORE UPDATE
  ON dpr_protocol_solicitation_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_solicitation_car_pool(
 protocol_solicitation_car_pool_id Integer NOT NULL,
 protocol_solicitation_id Integer NOT NULL,
 car_brand_id Integer,
 is_total Boolean NOT NULL,
 is_other_car_brands Boolean NOT NULL,
 car_segment_id Integer NOT NULL,
 car_count Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_car_pool_1 CHECK ((is_total = true and is_other_car_brands = false and car_brand_id is null) or
(is_total = false and is_other_car_brands = true and car_brand_id is null) or
(is_total = false and is_other_car_brands = false and car_brand_id is not null)
 )
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_pool_1 ON dpr_protocol_solicitation_car_pool (protocol_solicitation_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_pool_2 ON dpr_protocol_solicitation_car_pool (car_brand_id)
;

CREATE INDEX idx_dpr_protocol_solicitation_car_pool_3 ON dpr_protocol_solicitation_car_pool (car_segment_id)
;

ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT pk_dpr_protocol_solicitation_car_pool PRIMARY KEY (protocol_solicitation_car_pool_id)
;

CREATE TRIGGER ti_dpr_protocol_solicitation_car_pool
  BEFORE INSERT
  ON dpr_protocol_solicitation_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_solicitation_car_pool
  BEFORE UPDATE
  ON dpr_protocol_solicitation_car_pool
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE efa_external_financial_approval_document
  ALTER COLUMN external_data_ident TYPE Character varying(50)
;


ALTER TABLE dsy_external_system_log DROP CONSTRAINT external_system_data_export_type_check;
ALTER TABLE dsy_external_system_log ADD CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS', 'EASAP', 'ESB', 'PF', 'RE', 'IFDB', 'SDH', 'BD', 'FT', 'FA', 'DIALOG'));


DROP VIEW v_external_cronos_sale
;
CREATE VIEW v_external_cronos_sale
 AS
select 
  cf1x.cronos_cf1x_id as cronos_cf1x_id,
  cf1x.market_mandant_id as market_mandant_id,
  case when cf1x.num_aff is null then 'Indirect' else 'Direct' end as sales_type,
  cf1x.ccf as order_number,
  case when cf1x.num_aff is null then cf1x.co_cdc_commde_leaser else af1x.ref_cli end as leaser_order_number,
  case when cf1x.num_aff is null then cf1x.date_creation_bdc else af1x.date_bdc end as order_date,  
  cr1x.date_creation as order_create_date,
  case when cf1x.num_aff is null then cf1x.co_cdc_proto_id_prt else af1x.code_proto end as protocol_code,
  case when cf1x.num_aff is null then ecdc.co_en_code else null end as dealer_number,     
  cf1x.psv as dealer_rrdi,
  case when cf1x.num_aff is null then cf1x.promo1 else af1x.ope_promo1 end as promo_code_1,
  case when cf1x.num_aff is null then cf1x.promo2 else af1x.ope_promo2 end as promo_code_2,
  case when cf1x.num_aff is null then cf1x.co_trn_codigo_out else null end as c1st_channel,
  case when cf1x.num_aff is null then cf1x.canal else af1x.canal end as channel,
  case when cf1x.num_aff is null then cf1x.ss_canal else af1x.ss_canal end as sub_channel,
  case when cf1x.num_aff is null then cf1x.ss_ss_canal else af1x.ss_ss_canal end as sub_sub_channel,
  cf1x.num_aff as deal_number,
  cf1x.num_ligne_aff as deal_line_number,
  la1x.num_lig_aff as deal_line_ident,
  case when cf1x.num_aff is null then null else af1x.pt_buyback_type end as buyback_type,
  case when cf1x.num_aff is null then null else af1x.rd_label end as buyback_type_name,
  case when cf1x.num_aff is null then cf1x.flotte else af1x.code_flotte end as fleet_code,
  case when cf1x.num_aff is null then cf1x.mode_paiement else null end as payment_method_code,
  case when cf1x.num_aff is null then ecdc.fecc_codop1 else null end as promotional_operation_1,
  case when cf1x.num_aff is null then ecdc.fecc_codop2 else null end as promotional_operation_2,
  case when cf1x.num_aff is null then ecdc.fecc_codop3 else null end as promotional_operation_3,
  case when cf1x.num_aff is null then ecdc.fecc_codop4 else null end as promotional_operation_4,
  case when cf1x.num_aff is null then ecdc.fecc_codop5 else null end as promotional_operation_5,
  case when cf1x.num_aff is null then cf1x.co_sfi_codsocfinan else null end as financing_company_code,
  case when cf1x.num_aff is null then cf1x.co_pai_prixnetht else dt1x.dt_price end as net_price_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixnetttc else null end as net_price_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixcataloht else null end as price_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixcatalottc else null end as price_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_b2b else dt1x.dt_discount end as b2b_discount,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ht_b2b else null end as b2b_discount_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ttc_b2b else null end as b2b_discount_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_glob else null end as global_discount,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ht_glob else null end as global_discount_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ttc_glob else null end as global_discount_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_oxc_avantage else null end as benefits,
  ve1x.car as car,
  ve1x.caf as caf,
  ve1x.vin as vin,
  ve1x.statut_vin as vehicle_status,
  ti1x.version as lcdv_code,
  ve1x.num_immat as registration_number,
  ve1x.date_immat as registration_date,   
  ve1x.date_ecom as production_date,
  case when cf1x.num_aff is null then ve1x.date_vente else lo1x.date_liv_lot end as sales_date,
  case when cf1x.num_aff is null then cf1x.date_annul else af1x.date_annulation end as sales_cancellation_date,
  case when cf1x.num_aff is null then cf1x.date_liv_annoncee else af1x.date_liv_ann end as announced_delivery_date,
  case when cf1x.num_aff is null then cr1x.date_liv_prevue else lo1x.date_liv_lot end as expected_delivery_date,
  case when cf1x.num_aff is null then null else af1x.date_creation end as deal_create_date,
  case when cf1x.num_aff is null then null else ve1x.ddg end as warranty_valid_since,
  cf1x.titre as ti1x_id, 
  case when cf1x.num_aff is null then null else la1x.psv_demandeur end as arcad_actor_code,
  case when cf1x.num_aff is null then cf1x.co_cli_c1st_id else null end as c1st_customer_ident,
  case when cf1x.num_aff is null then cf1x.co_cli_numero_ra else null end as business_customer_number,
  case when cf1x.num_aff is null then cf1x.code_vendeur else null end as salesman_ident,
  case when cf1x.num_aff is null then cf1x.co_cdc_contremarque else null end as countermark,
  case when cf1x.num_aff is null then cf1x.co_renter_cust_type else null end as tenant_type,
  c_cf2x.entreprise as contact_company_name,
  c_cf2x.tva as contact_tva,
  rc_cf2x.entreprise as r_contact_company_name,
  rc_cf2x.tva as r_contact_tva,
  case when cf1x.num_aff is null then null else af1x.client end as direct_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.od_leaser_en_code end as direct_leaser_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.psv_souscrip_proto end as subscriber_direct_customer_rrdi,
  cf1x.last_external_system_log_id as cf1x_last_external_system_log_id,
  c_cf2x.last_external_system_log_id as contact_cf2x_last_external_system_log_id,
  rc_cf2x.last_external_system_log_id as r_contact_cf2x_last_external_system_log_id,
  af1x.last_external_system_log_id as af1x_last_external_system_log_id,
  ecdc.last_external_system_log_id as ecdc_last_external_system_log_id,
  ve1x.last_external_system_log_id as ve1x_last_external_system_log_id,
  cr1x.last_external_system_log_id as cr1x_last_external_system_log_id,
  la1x.last_external_system_log_id as la1x_last_external_system_log_id,
  dt1x.last_external_system_log_id as dt1x_last_external_system_log_id,
  lo1x.last_external_system_log_id as lo1x_last_external_system_log_id

from esy_cronos_cf1x cf1x
     left outer join esy_cronos_cf2x c_cf2x on (c_cf2x.market_mandant_id = cf1x.market_mandant_id and c_cf2x.ccf = cf1x.ccf and c_cf2x.type = 'CONTACT')
     left outer join esy_cronos_cf2x rc_cf2x on (rc_cf2x.market_mandant_id = cf1x.market_mandant_id and rc_cf2x.ccf = cf1x.ccf and rc_cf2x.type = 'R_CONTACT')
     left outer join esy_cronos_af1x af1x on (af1x.market_mandant_id = cf1x.market_mandant_id and af1x.num_aff = cf1x.num_aff)
     left outer join esy_cronos_ecdc ecdc on (ecdc.market_mandant_id = cf1x.market_mandant_id and ecdc.co_number = cf1x.ccf)     
     left outer join esy_cronos_ve1x ve1x on (ve1x.market_mandant_id = cf1x.market_mandant_id and ve1x.car = cf1x.car)
     left outer join esy_cronos_cr1x cr1x on (cr1x.market_mandant_id = cf1x.market_mandant_id and cr1x.numcar = cf1x.car)
     left outer join 
      (select x.market_mandant_id, x.id, x.version 
       from esy_cronos_ti1x x
       group by x.market_mandant_id, x.id, x.version) ti1x on (ti1x.market_mandant_id = cf1x.market_mandant_id and ti1x.id = cf1x.titre)
     left outer join esy_cronos_la1x la1x on (la1x.market_mandant_id = cf1x.market_mandant_id and la1x.num_aff = cf1x.num_aff and la1x.num_lig_aff = cf1x.num_ligne_aff)
     left outer join ( 
       select x.market_mandant_id, x.dt_od_number, x.dt_dl_number, x.dt_code, max(x.dt_id) as dt_id 
       from esy_cronos_dt1x x
       group by x.market_mandant_id, x.dt_od_number, x.dt_dl_number, x.dt_code
     ) dtxx on (dtxx.market_mandant_id = la1x.market_mandant_id and dtxx.dt_od_number = la1x.num_aff and dtxx.dt_dl_number = la1x.num_lig_aff and dtxx.dt_code = ti1x.version)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_id = dtxx.dt_id)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)
;


ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT rel_dpr_protocol_request_solicitation_2 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_2 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_3 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_4 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_5 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT rel_dpr_protocol_solicitation_trn_1 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT rel_dpr_protocol_solicitation_trn_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT rel_dpr_protocol_solicitation_trn_3 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_document ADD CONSTRAINT rel_dpr_protocol_solicitation_document_1 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_document ADD CONSTRAINT rel_dpr_protocol_solicitation_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_car_model_1 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_car_model_3 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_model ADD CONSTRAINT rel_dpr_protocol_solicitation_car_model_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT rel_dpr_protocol_solicitation_car_pool_1 FOREIGN KEY (protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT rel_dpr_protocol_solicitation_car_pool_2 FOREIGN KEY (car_brand_id) REFERENCES lca_car_brand (car_brand_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT rel_dpr_protocol_solicitation_car_pool_3 FOREIGN KEY (car_segment_id) REFERENCES lca_car_segment (car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
