/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE FUNCTION resolveProtocolProfitabilityStudyState(aProfitabilityStudyId Integer,
aProfitabilityStudyState Character(1))
RETURNS Character(1)
 LANGUAGE plpgsql
 STABLE
AS
$$
BEGIN
  if (aProfitabilityStudyId is null) then
    return 'N';
  elsif (aProfitabilityStudy in ('C', 'P')) then
    if (exists (select 1 from dpr_profitability_study_message where profitability_study_id = aProfitabilityStudyId)) then
      return 'E';
    else   
      return 'P';
    end if;
  elsif (aProfitabilityStudy = 'V') then
    return 'V';  
  elsif (aProfitabilityStudy = 'R') then
    return 'N';  
  else 
    return null;  
  end if;
END
$$
;

CREATE SEQUENCE s_esy_cronos_cf5x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_efft
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_coft
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE lca_car_model ADD default_car_model_version_id Integer;
CREATE INDEX idx_lca_car_model_4 ON lca_car_model (default_car_model_version_id);


ALTER TABLE lca_car_model_trn ADD default_car_model_version_id Integer;
CREATE INDEX idx_lca_car_model_trn_6 ON lca_car_model_trn (default_car_model_version_id);


ALTER TABLE dpr_protocol_base_condition_car_model ADD default_car_model_version_id Integer;
ALTER TABLE dpr_protocol_base_condition_car_model 
  ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_2 CHECK ((protocol_id is null and default_car_model_version_id is not null) or default_car_model_version_id is null );
CREATE INDEX idx_dpr_protocol_base_condition_car_model_4 ON dpr_protocol_base_condition_car_model (default_car_model_version_id);


ALTER TABLE dbo_bonus DROP CONSTRAINT bonus_recipient_type_check; 
ALTER TABLE dbo_bonus ADD CONSTRAINT bonus_recipient_type_check CHECK (bonus_recipient_type in ('C', 'D', 'L', 'B'));

ALTER TABLE dbo_bonus ADD
 tripartite_sales_inclusion_type Character(1)
        CONSTRAINT bonus_tripartite_sales_inclusion_type_check CHECK (tripartite_sales_inclusion_type in ('C', 'P'));

ALTER TABLE dbo_bonus ADD
  CONSTRAINT check_dbo_bonus_3 CHECK (bonus_recipient_type = 'L' or tripartite_sales_inclusion_type is null);
  


CREATE TABLE esy_cronos_cf5x(
 cronos_cf5x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 mode Character varying(1),
 action Character varying(1),
 ccf Character varying(8) NOT NULL,
 lcdv_code Character varying(30) NOT NULL,
 discount_percentage Numeric(12,2),
 discount_amount_with_vat Numeric(12,2),
 discount_amount_without_vat Numeric(12,2),
 original_price_with_vat Numeric(12,2),
 original_price_without_vat Numeric(12,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_cf5x_1 ON esy_cronos_cf5x (market_mandant_id)
;

ALTER TABLE esy_cronos_cf5x ADD CONSTRAINT pk_esy_cronos_cf5x PRIMARY KEY (cronos_cf5x_id)
;

ALTER TABLE esy_cronos_cf5x ADD CONSTRAINT ak_esy_cronos_cf5x_1 UNIQUE (market_mandant_id,ccf,lcdv_code)
;

CREATE TRIGGER ti_esy_cronos_cf5x
  BEFORE INSERT
  ON esy_cronos_cf5x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_cf5x
  BEFORE UPDATE
  ON esy_cronos_cf5x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_efft(
 cronos_efft_id Integer NOT NULL,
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
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_efft_1 ON esy_cronos_efft (market_mandant_id)
;

ALTER TABLE esy_cronos_efft ADD CONSTRAINT pk_esy_cronos_efft PRIMARY KEY (cronos_efft_id)
;

ALTER TABLE esy_cronos_efft ADD CONSTRAINT ak_esy_cronos_efft_1 UNIQUE (market_mandant_id,do_number,vin,ce_element_code)
;

CREATE TRIGGER ti_esy_cronos_efft
  BEFORE INSERT
  ON esy_cronos_efft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_efft
  BEFORE UPDATE
  ON esy_cronos_efft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_coft(
 cronos_coft_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 indi_appli Character varying(40),
 do_type Character varying(1),
 do_number Character varying(50) NOT NULL,
 vin Character varying(17) NOT NULL,
 or_number Character varying(15),
 or_customer_code Character varying(10),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_coft_1 ON esy_cronos_coft (market_mandant_id)
;

ALTER TABLE esy_cronos_coft ADD CONSTRAINT pk_esy_cronos_coft PRIMARY KEY (cronos_coft_id)
;

ALTER TABLE esy_cronos_coft ADD CONSTRAINT ak_esy_cronos_coft_1 UNIQUE (market_mandant_id,do_number,vin)
;

CREATE TRIGGER ti_esy_cronos_coft
  BEFORE INSERT
  ON esy_cronos_coft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_coft
  BEFORE UPDATE
  ON esy_cronos_coft
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_car_model_version_for_grid
;
CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,  
  ecmv.external_car_model_version_id as external_car_model_version_id,   
  ecmv.lcdv_code as lcdv_code,
  ecmv.car_model_version_name as car_model_version_name,
  ecmv.state as state,  
  ecmv.is_significant as is_significant,
  ecmv.car_line_code as car_line_code,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_model_year_version_code as car_model_year_version_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order
  
from lca_car_model_version cmv
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = cmv.external_car_model_version_id)
;


CREATE VIEW v_protocol_car_model_version_for_grid
 AS
select
  pcmv.protocol_car_model_version_id as protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  pcmv.is_selected as is_selected,
  pcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
			 from dpr_profitability_study_car_model_version_option pscmvo
			      join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
			 where pscmvo.profitability_study_car_model_version_id = pscmv.external_car_model_version_id) 
  end as profitability_study_option_codes,
  pcmv.change_date as protocol_car_model_version_change_date    
  
from dpr_protocol_car_model_version pcmv
     join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = pcmv.protocol_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = pcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = pcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;

CREATE VIEW v_protocol_request_car_model_version_for_grid
 AS
select
  prcmv.protocol_request_car_model_version_id as protocol_request_car_model_version_id,
  prcmv.protocol_request_car_model_id as protocol_request_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  prcmv.is_selected as is_selected,
  prcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
             from dpr_profitability_study_car_model_version_option pscmvo
                  join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
             where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_codes,
  prcmv.change_date as protocol_request_car_model_version_change_date    
  
from dpr_protocol_request_car_model_version prcmv
     join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = prcmv.protocol_request_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = prcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = prcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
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
  pbccm.sort_order as sort_order
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default = true)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = pbccm.default_car_model_version_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null     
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
  p.origin_type as origin_type, 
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
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,   
  p.kam_district_id as kam_district_id,  
  p.sales_area_id as sales_area_id,
  sa.sales_area_type as sales_area_type,
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group,  
  p.financing_type as financing_type, 
  resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state,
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
     left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dpr_profitability_study cps on (cps.profitability_study_id = p.current_profitability_study_id)   
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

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
  p.kam_district_id as kam_district_id,  
  p.sales_area_id as sales_area_id,
  sa.sales_area_type as sales_area_type,
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,  
  resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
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
  coalesce(prs.financing_type, p.financing_type) as financing_type,       
  resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state, 
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  pr.created_at as created_at,                 
  pr.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
	 left outer join dpr_protocol_request_solicitation prs on (prs.protocol_request_id = pr.protocol_request_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)  
     left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)         
     left outer join dpr_profitability_study cps on (cps.profitability_study_id = pr.current_profitability_study_id)        
     join dsy_user cu on (cu.user_id = pr.created_by)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id) 

;



ALTER TABLE esy_cronos_cf5x ADD CONSTRAINT rel_esy_cronos_cf5x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_efft ADD CONSTRAINT rel_esy_cronos_efft_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_coft ADD CONSTRAINT rel_esy_cronos_coft_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_4 FOREIGN KEY (default_car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_trn ADD CONSTRAINT rel_lca_car_model_trn_6 FOREIGN KEY (default_car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_4 FOREIGN KEY (default_car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;



