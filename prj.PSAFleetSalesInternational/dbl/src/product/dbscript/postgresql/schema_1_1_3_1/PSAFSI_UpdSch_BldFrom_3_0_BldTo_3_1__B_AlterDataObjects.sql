/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE FUNCTION resolveCarModelHistoryAttributeValues(aCarModelHistoryId Integer,
aAttributeType character(1))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE carModelAttributeValues Text;     

BEGIN
  select
    string_agg(cma.value, ', ') 
  into carModelAttributeValues    
  from lca_car_model_history_attribute cma
  where cma.car_model_history_id = aCarModelHistoryId and cma.attribute_type = aAttributeType;
         
  return carModelAttributeValues;
END
$$
;
CREATE FUNCTION resolveIsCarModelHistoryAttributeIncluded(aCarModelHistoryId Integer,
aAttributeType character(1))
RETURNS Boolean
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE locCount Int;     

BEGIN
  select count(*)
  into locCount
  from lca_car_model_attribute_history cma
  where cma.car_model_history_id = aCarModelHistoryId and cma.attribute_type = aAttributeType and cma.included = true;
         
  return (locCount > 0);
END
$$
;
CREATE SEQUENCE s_dsy_benefit
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_benefit
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dsy_benefit(
 benefit_id Integer NOT NULL,
 market_id Integer NOT NULL,
 benefit_code Character varying(30) NOT NULL,
 benefit_name Character varying(100) NOT NULL,
 default_description Text NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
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

CREATE INDEX idx_dsy_benefit_1 ON dsy_benefit (market_id)
;

CREATE INDEX idx_dsy_benefit_2 ON dsy_benefit (created_by)
;

CREATE INDEX idx_dsy_benefit_3 ON dsy_benefit (changed_by)
;

ALTER TABLE dsy_benefit ADD CONSTRAINT pk_dsy_benefit PRIMARY KEY (benefit_id)
;

ALTER TABLE dsy_benefit ADD CONSTRAINT ak_dsy_benefit_1 UNIQUE (market_id,benefit_code)
;

ALTER TABLE dsy_benefit ADD CONSTRAINT ak_dsy_benefit_2 UNIQUE (market_id,benefit_name)
;

CREATE TRIGGER ti_dsy_benefit
  BEFORE INSERT
  ON dsy_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_benefit
  BEFORE UPDATE
  ON dsy_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_benefit(
 protocol_benefit_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 benefit_id Integer,
 benefit_name Character varying(100),
 description Text NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_benefit_1 CHECK ((benefit_id is not null and benefit_name is null) or
(benefit_id is null and benefit_name is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_benefit_1 ON dpr_protocol_benefit (protocol_id,benefit_id)
WHERE benefit_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_benefit_2 ON dpr_protocol_benefit (protocol_id,benefit_name)
WHERE benefit_name is not null
;

CREATE INDEX idx_dpr_protocol_benefit_1 ON dpr_protocol_benefit (protocol_id)
;

CREATE INDEX idx_dpr_protocol_benefit_2 ON dpr_protocol_benefit (benefit_id)
;

ALTER TABLE dpr_protocol_benefit ADD CONSTRAINT pk_dpr_protocol_benefit PRIMARY KEY (protocol_benefit_id)
;

CREATE TRIGGER ti_dpr_protocol_benefit
  BEFORE INSERT
  ON dpr_protocol_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_benefit
  BEFORE UPDATE
  ON dpr_protocol_benefit
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_customer_person_for_grid
 AS
select
  cp.customer_person_id as  customer_person_id,
  cp.customer_id as customer_id,
  cp.is_main as is_main,
  cp.is_driver as is_driver,
  cp.active as active,
  resolveDisplayName(scp.first_name, scp.last_name) as secretary_name,
  cp.job_name as job_name,
  s.salutation_name as salutation_name,
  cp.first_name as first_name,
  cp.last_name as last_name,
  cp.street as street,
  cp.street_number as street_number, 
  cp.city as city,
  cp.zip as zip,
  cp.business_phone as business_phone,
  cp.private_phone as private_phone,
  cp.mobile as mobile,
  cp.email as email
  
from dcu_customer_person cp
     left outer join lsy_salutation s on (s.salutation_id = cp.salutation_id)
     left outer join dcu_customer_person scp on (scp.customer_person_id = cp.secretary_customer_person_id)
;

CREATE VIEW v_car_model_history_for_grid
 AS
select
  cmh.car_model_history_id as car_model_history_id,
  cmh.car_model_id as car_model_id,
  cmh.car_model_name as car_model_name,
  cmh.car_model_description as car_model_description,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.market_mandant_id = cm.market_mandant_id and ecl.car_line_code = resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'L')) as car_line_name,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'B') as body_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'B') as is_body_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'D') as design_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'D') as is_design_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'E') as engine_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'E') as is_engine_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'G') as gear_box_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'G') as is_gear_box_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'O') as country_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'O') as is_country_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'C') as customer_segment_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'C') as is_customer_segment_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'M') as model_year_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'M') as is_model_year_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'F') as fuel_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'F') as is_fuel_type_condition_included,
  resolveCarModelHistoryAttributeValues(cmh.car_model_history_id, 'U') as utilization_type_condition,
  resolveIsCarModelHistoryAttributeIncluded(cmh.car_model_history_id, 'U') as is_utilization_type_condition_included, 
  resolveDisplayName(cmhu.first_name, cmhu.last_name) as changed_by_user_name,
  cmh.changed_at as changed_at

from lca_car_model_history cmh
     join lca_car_model cm on (cm.car_model_id = cmh.car_model_id)
     join dsy_user cmhu on (cmhu.user_id = cmh.changed_by)     

;

CREATE VIEW v_benefit_for_grid
 AS
select 
  b.benefit_id as benefit_id,
  mk.market_id as market_id,
  mk.market_name as market_name,
  b.benefit_code as benefit_code,
  b.benefit_name as benefit_name,
  b.default_description as default_description,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  b.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  b.changed_at as changed_at 
    
from dsy_benefit b
     join lsy_market mk on (mk.market_id = b.market_id)  
     join dsy_user cru on (cru.user_id = b.created_by)
     join dsy_user chu on (chu.user_id = b.changed_by)
     
;


DROP VIEW v_protocol_for_grid
;
CREATE VIEW v_protocol_for_grid
 AS
select
  p.protocol_id as protocol_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  null as parent_customer_id,
  null as parent_customer_name,  
  p.protocol_code as protocol_code,  
  pt.protocol_type_name as protocol_type_name,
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
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group, 
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,     
  p.dealer_access_type as dealer_access_type, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  p.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  p.changed_at as changed_at 
  
from dpr_protocol p
     join dcu_customer c on (c.customer_id = p.customer_id)   
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

;



DROP VIEW v_external_cronos_sale
;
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
  cf1x.titre as ti1x_id, 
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
  la1x.last_external_system_log_id as la1x_last_external_system_log_id,
  dt1x.last_external_system_log_id as dt1x_last_external_system_log_id,
  lo1x.last_external_system_log_id as lo1x_last_external_system_log_id

from esy_cronos_cf1x cf1x
     left outer join esy_cronos_cf2x c_cf2x on (c_cf2x.market_mandant_id = cf1x.market_mandant_id and c_cf2x.ccf = cf1x.ccf and c_cf2x.type = 'CONTACT')
     left outer join esy_cronos_cf2x rc_cf2x on (rc_cf2x.market_mandant_id = cf1x.market_mandant_id and rc_cf2x.ccf = cf1x.ccf and rc_cf2x.type = 'R_CONTACT')
     left outer join esy_cronos_af1x af1x on (af1x.market_mandant_id = cf1x.market_mandant_id and af1x.num_aff = cf1x.num_aff)
     left outer join esy_cronos_ecdc ecdc on (ecdc.market_mandant_id = cf1x.market_mandant_id and ecdc.co_number = cf1x.ccf)     
     left outer join esy_cronos_ve1x ve1x on (ve1x.market_mandant_id = cf1x.market_mandant_id and ve1x.car = cf1x.car)
     left outer join 
      (select x.market_mandant_id, x.id, x.version 
       from esy_cronos_ti1x x
       group by x.market_mandant_id, x.id, x.version) ti1x on (ti1x.market_mandant_id = cf1x.market_mandant_id and ti1x.id = cf1x.titre)
     left outer join esy_cronos_la1x la1x on (la1x.market_mandant_id = cf1x.market_mandant_id and la1x.num_aff = cf1x.num_aff and la1x.num_lig_aff = cf1x.num_ligne_aff)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_od_number = la1x.num_aff and dt1x.dt_dl_number = la1x.num_lig_aff and dt1x.dt_code = ti1x.version)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)


;


ALTER TABLE dsy_benefit ADD CONSTRAINT rel_dsy_benefit_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_benefit ADD CONSTRAINT rel_dpr_protocol_benefit_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_benefit ADD CONSTRAINT rel_dpr_protocol_benefit_2 FOREIGN KEY (benefit_id) REFERENCES dsy_benefit (benefit_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_benefit ADD CONSTRAINT rel_dsy_benefit_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_benefit ADD CONSTRAINT rel_dsy_benefit_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


