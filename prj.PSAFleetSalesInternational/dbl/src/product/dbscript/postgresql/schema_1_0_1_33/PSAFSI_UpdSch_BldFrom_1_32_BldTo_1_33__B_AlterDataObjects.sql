/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_external_car_for_grid;


ALTER TABLE eca_external_car DROP CONSTRAINT rel_eca_external_car_1;

DROP TRIGGER tu_eca_external_car ON eca_external_car;
DROP TRIGGER ti_eca_external_car ON eca_external_car;

DROP INDEX idx_eca_external_car_1;
DROP INDEX uidx_eca_external_car_3;
DROP INDEX uidx_eca_external_car_2;
DROP INDEX uidx_eca_external_car_1;

ALTER TABLE eca_external_car DROP CONSTRAINT ak_eca_external_car_1;
ALTER TABLE eca_external_car DROP CONSTRAINT pk_eca_external_car;

DROP TABLE eca_external_car;

DROP SEQUENCE s_eca_external_car;


CREATE SEQUENCE s_dcu_customer_relation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_promo_code_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_base_condition_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE INDEX idx_esy_cronos_dt1x_3 ON esy_cronos_dt1x (market_mandant_id,dt_od_number,dt_dl_number);


CREATE TABLE dcu_customer_relation(
 customer_relation_id Integer NOT NULL,
 master_customer_id Integer NOT NULL,
 slave_customer_id Integer NOT NULL,
 customer_relation_kind Character(1) NOT NULL
        CONSTRAINT customer_relation_kind_check CHECK (customer_relation_kind in ('C', 'N')),
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_relation_1 CHECK (master_customer_id <> slave_customer_id)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_relation_1 ON dcu_customer_relation (master_customer_id);

CREATE INDEX idx_dcu_customer_relation_2 ON dcu_customer_relation (slave_customer_id);

ALTER TABLE dcu_customer_relation ADD CONSTRAINT pk_dcu_customer_relation PRIMARY KEY (customer_relation_id);

CREATE TRIGGER ti_dcu_customer_relation
  BEFORE INSERT
  ON dcu_customer_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_relation
  BEFORE UPDATE
  ON dcu_customer_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model_history(
 protocol_car_model_history_id Integer NOT NULL,
 protocol_car_model_id Integer NOT NULL,
 protocol_base_condition_car_model_id Integer NOT NULL,
 original_protocol_base_condition_car_model_id Integer,
 protocol_base_condition_reference_date Timestamp(3) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 car_count Integer,
 discount Numeric(4,2),
 car_model_comment Text,
 premium_comment Text,
 is_fleet_sales_inconsistency Boolean NOT NULL,
 is_profleets_inconsistency Boolean NOT NULL,
 is_deleted Boolean NOT NULL,
 deleted_in_protocol_request_id Integer,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_car_model_history_1 CHECK ((is_deleted = true and deleted_in_protocol_request_id is not null) or
(is_deleted = false and deleted_in_protocol_request_id is null)),
  CONSTRAINT check_dpr_protocol_car_model_history_2 CHECK ((protocol_base_condition_reference_date = valid_since) or (is_fleet_sales_inconsistency = true))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_car_model_history_1 ON dpr_protocol_car_model_history (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_history_2 ON dpr_protocol_car_model_history (protocol_base_condition_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_history_3 ON dpr_protocol_car_model_history (original_protocol_base_condition_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_history_4 ON dpr_protocol_car_model_history (deleted_in_protocol_request_id)
;

CREATE INDEX idx_dpr_protocol_car_model_history_5 ON dpr_protocol_car_model_history (changed_by)
;

ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT pk_dpr_protocol_car_model_history PRIMARY KEY (protocol_car_model_history_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_history
  BEFORE INSERT
  ON dpr_protocol_car_model_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_history
  BEFORE UPDATE
  ON dpr_protocol_car_model_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_promo_code_history(
 promo_code_history_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 promo_code_group_id Integer,
 promo_code Character varying(30) NOT NULL,
 promo_code_name Character varying(100) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_promo_code_history_1 ON dpr_promo_code_history (promo_code_id)
;

CREATE INDEX idx_dpr_promo_code_history_2 ON dpr_promo_code_history (promo_code_group_id)
;

CREATE INDEX idx_dpr_promo_code_history_3 ON dpr_promo_code_history (changed_by)
;

ALTER TABLE dpr_promo_code_history ADD CONSTRAINT pk_dpr_promo_code_history PRIMARY KEY (promo_code_history_id)
;

CREATE TRIGGER ti_dpr_promo_code_history
  BEFORE INSERT
  ON dpr_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_promo_code_history
  BEFORE UPDATE
  ON dpr_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_history(
 protocol_base_condition_history_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 protocol_type_id Integer NOT NULL,
 car_model_set_id Integer,
 document_id Integer,
 protocol_base_condition_name Character varying(100) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 is_prepared Boolean NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_history_1 ON dpr_protocol_base_condition_history (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_history_2 ON dpr_protocol_base_condition_history (protocol_type_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_history_3 ON dpr_protocol_base_condition_history (car_model_set_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_history_4 ON dpr_protocol_base_condition_history (document_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_history_5 ON dpr_protocol_base_condition_history (changed_by)
;

ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT pk_dpr_protocol_base_condition_history PRIMARY KEY (protocol_base_condition_history_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_history
  BEFORE INSERT
  ON dpr_protocol_base_condition_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_history
  BEFORE UPDATE
  ON dpr_protocol_base_condition_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE esy_cronos_dt1x ADD new_price Numeric(12,2);
ALTER TABLE esy_cronos_dt1x ADD new_discount Numeric(12,2);

begin transaction;

update esy_cronos_dt1x
set new_price = dt_price::numeric / 100, new_discount = dt_discount::numeric / 100;

commit;

ALTER TABLE esy_cronos_dt1x DROP COLUMN dt_price;
ALTER TABLE esy_cronos_dt1x DROP COLUMN dt_discount;

ALTER TABLE esy_cronos_dt1x RENAME COLUMN new_price TO dt_price;
ALTER TABLE esy_cronos_dt1x RENAME COLUMN new_discount TO dt_discount;


CREATE VIEW v_external_cronos_sale
 AS
select 
  cf1x.cronos_cf1x_id as cronos_cf1x_id,
  cf1x.market_mandant_id as market_mandant_id,
  case when cf1x.num_aff is null then 'Indirect' else 'Direct' end as sales_type,
  cf1x.ccf as order_number,
  case when cf1x.num_aff is null then cf1x.date_creation_bdc else af1x.date_bdc end as order_date,
  case when cf1x.num_aff is null then cf1x.co_cdc_proto_id_prt else af1x.code_proto end as protocol_code,
  case when cf1x.num_aff is null then ecdc.co_en_code else null end as dealer_number,
  case when cf1x.num_aff is null then cf1x.promo1 else af1x.ope_promo1 end as promo_code_1,
  case when cf1x.num_aff is null then cf1x.promo2 else af1x.ope_promo2 end as promo_code_2,
  case when cf1x.num_aff is null then cf1x.canal else af1x.canal end as channel,
  case when cf1x.num_aff is null then cf1x.ss_canal else af1x.ss_canal end as sub_channel,
  case when cf1x.num_aff is null then cf1x.ss_ss_canal else af1x.ss_ss_canal end as sub_sub_channel,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_b2b else dt1x.dt_discount end as b2b_discount,
  cf1x.num_aff as deal_number,
  case when cf1x.num_aff is null then null else af1x.pt_buyback_type end as buyback_type,
  ve1x.caf as caf,
  ve1x.vin as vin,
  ti1x.version as lcdv_code,
  ve1x.num_immat as registration_number,
  ve1x.date_immat as registration_date,
  case when cf1x.num_aff is null then ve1x.date_vente else lo1x.date_liv_lot end as sales_date,
  case when cf1x.num_aff is null then ve1x.date_annul_vente else af1x.date_annulation end as sales_cancellation_date,
  case when cf1x.num_aff is null then null else af1x.client end as direct_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.od_leaser_en_code end as direct_leaser_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.psv_souscrip_proto end as subscriber_direct_customer_rrdi,
  cf1x.last_external_system_log_id as cf1x_last_external_system_log_id,
  af1x.last_external_system_log_id as af1x_last_external_system_log_id,
  ecdc.last_external_system_log_id as ecdc_last_external_system_log_id,
  ve1x.last_external_system_log_id as ve1x_last_external_system_log_id,
  la1x.last_external_system_log_id as la1x_last_external_system_log_id,
  dt1x.last_external_system_log_id as dt1x_last_external_system_log_id,
  lo1x.last_external_system_log_id as lo1x_last_external_system_log_id

from esy_cronos_cf1x cf1x
     left outer join esy_cronos_af1x af1x on (af1x.market_mandant_id = cf1x.market_mandant_id and af1x.num_aff = cf1x.num_aff)
     left outer join esy_cronos_ecdc ecdc on (ecdc.market_mandant_id = cf1x.market_mandant_id and ecdc.co_number = cf1x.ccf)     
     left outer join esy_cronos_ve1x ve1x on (ve1x.market_mandant_id = cf1x.market_mandant_id and ve1x.car = cf1x.car)
     left outer join 
	  (select x.market_mandant_id, x.id, x.version 
       from esy_cronos_ti1x x
       group by x.market_mandant_id, x.id, x.version) ti1x on (ti1x.market_mandant_id = ve1x.market_mandant_id and ti1x.id = ve1x.titre)
     left outer join esy_cronos_la1x la1x on (la1x.market_mandant_id = cf1x.market_mandant_id and la1x.num_aff = cf1x.num_aff and la1x.num_lig_aff = cf1x.num_ligne_aff)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_od_number = la1x.num_aff and dt1x.dt_dl_number = la1x.num_lig_aff and dt1x.dt_code = ti1x.version)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)


;




DROP VIEW v_customer_for_grid
;
CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,  
  coalesce(
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total =true),
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total = false)
   ) as car_count,
   pcps.last_protocol_remaining_days as peugeot_protocol_remaining_days, 
   ccps.last_protocol_remaining_days as citroen_protocol_remaining_days, 
   dcps.last_protocol_remaining_days as ds_protocol_remaining_days, 
   ocps.last_protocol_remaining_days as opel_protocol_remaining_days, 
   vcps.last_protocol_remaining_days as vauxhall_protocol_remaining_days, 
   resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
   c.create_date as created_at, 
   resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
   c.change_date as changed_at 
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', current_date))
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (omm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)
;



DROP VIEW v_protocol_request_for_grid
;
CREATE VIEW v_protocol_request_for_grid
 AS
select
  pr.protocol_request_id as protocol_request_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pr.protocol_request_code as protocol_request_code,
  pr.protocol_request_type as protocol_request_type,  
  p.protocol_id as protocol_id, 
  pt.protocol_type_name as  protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names, 
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  d.dealer_id as dealer_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  (select count(*) from dpr_protocol_request_car_model prcm where prcm.protocol_request_id = pr.protocol_request_id and prcm.state in ('P', 'A')) as car_model_count,
  ccpp.total_annual_demand as total_annual_demand,
  pr.comment as comment,
  pr.protocol_request_state as protocol_request_state,
  (case when pr.protocol_request_state in ('A', 'R') then true else false end) as is_processed,
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  pr.created_at as created_at,                 
  pr.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', current_date))
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)                 
     join dsy_user cu on (cu.user_id = pr.created_by)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id) 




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
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,
  s.promo_code_2 as promo_code_2,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.b2b_discount as b2b_discount,
  s.deal_number as deal_number,
  s.buyback_type as buyback_type,
  s.caf as caf,
  s.vin as vin,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,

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

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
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
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and s.order_date between pc.valid_since and pc.valid_until)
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


ALTER TABLE dcu_customer_relation ADD CONSTRAINT rel_dcu_customer_relation_1 FOREIGN KEY (master_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_relation ADD CONSTRAINT rel_dcu_customer_relation_2 FOREIGN KEY (slave_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_1 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_2 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_3 FOREIGN KEY (original_protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_4 FOREIGN KEY (deleted_in_protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT rel_dpr_protocol_car_model_history_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_history ADD CONSTRAINT rel_dpr_promo_code_history_1 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_history ADD CONSTRAINT rel_dpr_promo_code_history_2 FOREIGN KEY (promo_code_group_id) REFERENCES dpr_promo_code_group (promo_code_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_history ADD CONSTRAINT rel_dpr_promo_code_history_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT rel_dpr_protocol_base_condition_history_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT rel_dpr_protocol_base_condition_history_2 FOREIGN KEY (protocol_type_id) REFERENCES dpr_protocol_type (protocol_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT rel_dpr_protocol_base_condition_history_3 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT rel_dpr_protocol_base_condition_history_4 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_history ADD CONSTRAINT rel_dpr_protocol_base_condition_history_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
