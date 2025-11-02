/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_22;
DROP INDEX idx_dcu_customer_22;
ALTER TABLE dcu_customer DROP COLUMN customer_branch_experience_id;

DROP TABLE lcu_customer_branch_experience;

DROP SEQUENCE s_lcu_customer_branch_experience;

CREATE FUNCTION resolveProtocolOwnerUserName(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  userName Text;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select string_agg(resolveDisplayName(u.first_name, u.last_name), ', ' order by csa.market_mandant_id)
    into userName
    from lsy_sales_area sa
         join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id) 
         join dsy_user u on (u.user_id = usa.user_id)   
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from lsy_kam_district kamd
         join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
         join dsy_user kamu on (kamu.user_id = kamud.user_id)   
    where kamd.kam_district_id = aKamDistrictId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return userName;
END
$$
;

ALTER TABLE dcu_customer
  ADD COLUMN customer_branch_experience Character varying(100)
;



ALTER TABLE lcu_customer_origin ADD external_customer_origin_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_origin_1 ON lcu_customer_origin (customer_origin_group_id,external_customer_origin_code)
WHERE external_customer_origin_code is not null;


ALTER TABLE lcu_customer_interest ADD external_customer_interest_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_interest_1 ON lcu_customer_interest (customer_interest_group_id,external_customer_interest_code)
WHERE external_customer_interest_code is not null;


ALTER TABLE lcu_customer_classification ADD external_customer_classification_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_classification_1 ON lcu_customer_classification (market_id,external_customer_classification_code)
WHERE external_customer_classification_code is not null;


ALTER TABLE lcu_customer_branch ADD external_customer_branch_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_branch_1 ON lcu_customer_branch (customer_branch_group_id,external_customer_branch_code)
WHERE external_customer_branch_code is not null;


ALTER TABLE lsy_language ADD external_language_code Character varying(30);

CREATE UNIQUE INDEX uidx_lsy_language_1 ON lsy_language (external_language_code)
WHERE external_language_code is not null;


ALTER TABLE lsy_country ADD external_country_code Character varying(30);

CREATE UNIQUE INDEX uidx_lsy_country_1 ON lsy_country (external_country_code)
WHERE external_country_code is not null;


ALTER TABLE lsy_currency ADD external_currency_code Character varying(30);

CREATE UNIQUE INDEX uidx_lsy_currency_1 ON lsy_currency (external_currency_code)
WHERE external_currency_code is not null;


ALTER TABLE dpr_protocol ADD kam_district_id Integer;
ALTER TABLE dpr_protocol ADD sales_area_id Integer;

ALTER TABLE dpr_protocol ADD
  CONSTRAINT check_dpr_protocol_1 CHECK ((kam_district_id is null or sales_area_id is null) );

CREATE INDEX idx_dpr_protocol_7 ON dpr_protocol (kam_district_id);
CREATE INDEX idx_dpr_protocol_8 ON dpr_protocol (sales_area_id);


ALTER TABLE lcu_customer_business_classification ADD external_customer_business_classification_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_business_classification_1 ON lcu_customer_business_classification (market_id,external_customer_business_classification_code)
WHERE external_customer_business_classification_code is not null;


ALTER TABLE lcu_customer_business_type ADD external_customer_business_type_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_business_type_1 ON lcu_customer_business_type (external_customer_business_type_code,customer_care_type,is_international)
WHERE external_customer_business_type_code is not null;



ALTER TABLE lcu_customer_category ADD external_customer_category_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_category_1 ON lcu_customer_category (external_customer_category_code)
WHERE external_customer_category_code is not null;



ALTER TABLE lcu_customer_traffic_light ADD external_customer_traffic_light_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_traffic_light_1 ON lcu_customer_traffic_light (external_customer_traffic_light_code,is_international)
WHERE external_customer_traffic_light_code is not null;


ALTER TABLE lcu_customer_perimeter ADD external_customer_perimeter_code Character varying(30);

CREATE UNIQUE INDEX uidx_lcu_customer_perimeter_1 ON lcu_customer_perimeter (external_customer_perimeter_code,is_international)
WHERE external_customer_perimeter_code is not null;


DROP VIEW v_protocol_for_grid;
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
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,   
  p.responsible_user_group as responsible_user_group, 
  resolveProtocolProlongationType(p.follow_up_protocol_id, p.protocol_state, p.new_protocol_not_required) as protocol_prolongation_type,
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,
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



ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_7 FOREIGN KEY (kam_district_id) REFERENCES lsy_kam_district (kam_district_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_8 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
