/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW IF EXISTS v_external_snowflake_customer;
DROP VIEW IF EXISTS v_external_showflake_protocol;
DROP VIEW IF EXISTS v_external_snowflake_protocol_leaser;
DROP VIEW IF EXISTS v_external_snowflake_protocol_dealer_access;
DROP VIEW IF EXISTS v_external_snowflake_protocol_discount_line;
DROP VIEW IF EXISTS v_external_snowflake_car_model_version;
DROP VIEW IF EXISTS v_external_snowflake_customer_relation;


CREATE VIEW v_external_snowflake_customer
 AS
select 
  c.customer_id,
  c.market_id,
  mk.market_code,
  c.customer_code,
  c.customer_national_ident,
  c.customer_legal_name,
  c.city,
  c.street || ' ' || c.street_number as street,
  c.zip,
  c.customer_care_type as customer_management_level,
  c.is_leaser
from dcu_customer c
     join lsy_market mk on mk.market_id = c.market_id

;

CREATE VIEW v_external_showflake_protocol
 AS
select
  p.protocol_id,
  p.customer_id,
  mk.market_code,
  mm.external_mandant_code as brand_code,
  p.protocol_code,  
  p.valid_since as protocol_valid_since,
  p.valid_until as protocol_valid_until,
  p.protocol_state,
  p.dealer_access_type,
  pt.protocol_type_name,
  pt.protocol_level,
  pt.protocol_sales_type,
  cms.car_model_set_code,
  cms.car_model_set_name,
  (select string_agg(pc.promo_code, ', ' order by (pc.promo_code))
   from dpr_protocol_promo_code ppc
        join dpr_promo_code pc on pc.promo_code_id = ppc.promo_code_id
   where ppc.protocol_id = p.protocol_id) as promo_codes
from dpr_protocol p
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)

;

CREATE VIEW v_external_snowflake_protocol_leaser
 AS
select 
  pl.protocol_leaser_id,
  pl.protocol_id,
  cl.leaser_customer_id, 
  c.customer_legal_name,
  c.customer_national_ident,        
  c.city,
  coalesce(pl.valid_since, p.valid_since) as valid_since,
  coalesce(pl.valid_until, p.valid_until) as valid_until
from dpr_protocol p
     join dpr_protocol_leaser pl on (pl.protocol_id = p.protocol_id)
     join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
     join dcu_customer c on c.customer_id = cl.leaser_customer_id
where not pl.is_deleted
;

CREATE VIEW v_external_snowflake_protocol_dealer_access
 AS
select 
  pda.protocol_dealer_access_id,
  p.protocol_id,
  p.customer_id,
  d.dealer_id,
  d.dealer_name,
  d.city,
  d.rrdi_number,
  d.webdac_number,
  coalesce(pda.valid_since, p.valid_since) as valid_since,
  coalesce(pda.valid_until, p.valid_until) as valid_until
from dpr_protocol p
     join dpr_protocol_dealer_access pda on (pda.protocol_id = p.protocol_id)
     join dsy_dealer d on (d.dealer_id = pda.dealer_id)
     join dcu_customer c on (c.customer_id = p.customer_id)
where not pda.is_deleted and pda.is_particular_dealer
;

CREATE VIEW v_external_snowflake_protocol_discount_line
 AS
select 
  pcm.protocol_car_model_id as protocol_discount_line_id,
  pcm.protocol_id,
  pcm.discount,
  pcm.car_count as volume,
  cm.car_model_name,
  cm.car_model_code,
  pcm.valid_since,
  pcm.valid_until
from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
where not pcm.is_deleted
;

CREATE VIEW v_external_snowflake_car_model_version
 AS
select 
  pcmv.protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_discount_line,
  pcm.protocol_id,
  ecmv.car_model_version_code ,
  ecmv.car_line_code as car_family_code
from dpr_protocol_car_model_version pcmv
     join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = pcmv.protocol_car_model_id)  
     join lca_car_model_version cmv on (cmv.car_model_version_id = pcmv.car_model_version_id) 
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = cmv.external_car_model_version_id)
where not pcm.is_deleted and not cmv.is_deleted
;

CREATE VIEW v_external_snowflake_customer_relation
 AS
select
  cr.customer_relation_id,
  cr.master_customer_id as parent_customer_id,
  cm.customer_national_ident as parent_national_ident,
  cr.slave_customer_id as subsidiary_customer_id,
  cs.customer_national_ident as subsidiary_national_ident,
  cr.valid_since,
  cr.valid_until
from dcu_customer_relation cr
     join dcu_customer cm on cm.customer_id = cr.master_customer_id
     join dcu_customer cs on cs.customer_id = cr.slave_customer_id
where cr.customer_relation_kind = 'C';
;

