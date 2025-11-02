/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_sales_analysis_for_grid;
DROP VIEW v_protocol_history_for_grid;
DROP VIEW v_protocol_request_for_grid;
DROP VIEW v_protocol_for_grid;
DROP VIEW v_protocol_authorization_inconsistency_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;
DROP VIEW v_promo_code_for_grid;
DROP VIEW v_protocol_accounting_definition_for_grid;
DROP VIEW v_protocol_creation_descriptor_for_grid;

CREATE SEQUENCE s_dpr_protocol_base_condition_ccb
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_base_condition ADD ccb_usage_type Character(1) 
        CONSTRAINT protocol_base_condition_ccb_usage_type_check CHECK (ccb_usage_type in ('E', 'H'));

begin transaction;

update dpr_protocol_base_condition 
set ccb_usage_type = 'H';

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN ccb_usage_type SET NOT NULL;


ALTER TABLE dpr_protocol RENAME COLUMN ccb_code TO cash_ccb_code;
ALTER TABLE dpr_protocol ADD leaser_ccb_code Character varying(7);

ALTER TABLE dpr_protocol_history RENAME COLUMN ccb_code TO cash_ccb_code;
ALTER TABLE dpr_protocol_history ADD leaser_ccb_code Character varying(7);



ALTER TABLE dpr_protocol_operation_descriptor ADD tco_code Character varying(2);
ALTER TABLE dpr_protocol_operation_descriptor ADD cash_ccb_code Character varying(7);
ALTER TABLE dpr_protocol_operation_descriptor ADD leaser_ccb_code Character varying(7);

ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT protocol_operation_type_check;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT protocol_operation_type_check CHECK (operation_type in ('N', 'I', 'T', 'C'));

ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT protocol_operation_data_consistency_state_check;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT protocol_operation_data_consistency_state_check CHECK (data_consistency_state in ('O', 'I', 'W', 'E'));



CREATE TABLE dpr_protocol_base_condition_ccb(
 protocol_base_condition_ccb_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 ccb_type Character(1) NOT NULL
        CONSTRAINT protocol_base_condition_ccb_type_check CHECK (ccb_type in ('C', 'L')),
 ccb_code Character varying(7) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_ccb_1 ON dpr_protocol_base_condition_ccb (protocol_base_condition_id)
;

ALTER TABLE dpr_protocol_base_condition_ccb ADD CONSTRAINT pk_dpr_protocol_base_condition_ccb PRIMARY KEY (protocol_base_condition_ccb_id)
;

ALTER TABLE dpr_protocol_base_condition_ccb ADD CONSTRAINT ak_dpr_protocol_base_condition_ccb_1 UNIQUE (protocol_base_condition_id,ccb_type)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_ccb
  BEFORE INSERT
  ON dpr_protocol_base_condition_ccb
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_ccb
  BEFORE UPDATE
  ON dpr_protocol_base_condition_ccb
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


begin transaction;

update dpr_promo_code
set promo_code = 'UN'
where promo_code = 'Unspecified';

update dpr_promo_code_history
set promo_code = 'UN'
where promo_code = 'Unspecified';

ALTER TABLE dpr_promo_code ADD promo_code_tmp Character varying(30);
ALTER TABLE dpr_promo_code_history ADD promo_code_tmp Character varying(30);

update dpr_promo_code
set promo_code_tmp = promo_code_name
where length(promo_code_name) <= 2 and length(promo_code) > 2;

update dpr_promo_code
set promo_code_name = promo_code, promo_code = promo_code_tmp
where length(promo_code_name) <= 2 and length(promo_code) > 2;

update dpr_promo_code_history
set promo_code_tmp = promo_code_name
where length(promo_code_name) <= 2 and length(promo_code) > 2;

update dpr_promo_code_history
set promo_code_name = promo_code, promo_code = promo_code_tmp
where length(promo_code_name) <= 2 and length(promo_code) > 2;


update dpr_promo_code
set promo_code = mod(nextval('s_dpr_promo_code'), 100)::text
where promo_code_id in
(select pc.promo_code_id
from dpr_promo_code pc
where length(pc.promo_code) > 2 and exists (select 1
  from (
select market_mandant_id, substring(promo_code, 1, 2) as grouped_promo_code, count(*)
from dpr_promo_code
where length(promo_code) > 2
group by market_mandant_id, substring(promo_code, 1, 2)
having count(*) > 1) x
  where pc.market_mandant_id = x.market_mandant_id and substring(pc.promo_code, 1, 2) = x.grouped_promo_code));

update dpr_promo_code
set promo_code = upper(substring(promo_code, 1, 2))
where length(promo_code) > 2;

update dpr_promo_code_history
set promo_code = upper(substring(promo_code, 1, 2))
where length(promo_code) > 2;

ALTER TABLE dpr_promo_code DROP COLUMN promo_code_tmp;
ALTER TABLE dpr_promo_code_history DROP COLUMN promo_code_tmp;

ALTER TABLE dpr_promo_code
  ALTER COLUMN promo_code TYPE Character varying(2)
;

ALTER TABLE dpr_promo_code_history
  ALTER COLUMN promo_code TYPE Character varying(2)
;

commit;


CREATE VIEW v_protocol_creation_descriptor_for_grid
 AS
select 
  pod.protocol_operation_descriptor_id as protocol_operation_descriptor_id,
  pod.protocol_mass_operation_id as protocol_mass_operation_id,
  pod.operation_type as operation_type, 
  pod.data_consistency_state as data_consistency_state, 
  pod.customer_id as customer_id,
  case when c.customer_id is not null then c.customer_national_ident else pod.customer_national_ident end as customer_national_ident,  
  case when c.customer_id is not null then c.customer_legal_name else pod.customer_name end as customer_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  coalesce(pod.protocol_valid_since, p.valid_since) as protocol_valid_since,
  coalesce(pod.protocol_valid_until, p.valid_until) as protocol_valid_until,
  coalesce(pod.protocol_state, p.protocol_state) as protocol_state,
  case when pod.kam_district_id is not null or pod.sales_area_id is not null then resolveProtocolOwnerAreaName(pod.kam_district_id, pod.sales_area_id)
       when pod.owner_area_name is not null then pod.owner_area_name
       when p.kam_district_id is not null or p.sales_area_id is not null then resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id)
       else null 
  end as protocol_owner_area_name,      
  coalesce(pod.tco_code, p.tco_code) as tco_code,     
  coalesce(pod.cash_ccb_code, p.cash_ccb_code) as cash_ccb_code,     
  coalesce(pod.leaser_ccb_code, p.leaser_ccb_code) as leaser_ccb_code,  
  coalesce(
   (select string_agg(podpc.promo_code, ', ' order by podpc.promo_code)
    from dpr_protocol_operation_descriptor_promo_code podpc       
    where podpc.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
   (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id)) as promo_codes,       
  coalesce(pod.protocol_dealer_access_type, p.dealer_access_type) as protocol_dealer_access_type, 
  coalesce(
   (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
    from dpr_protocol_operation_descriptor_dealer podd       
    where podd.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
   (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
    from dpr_protocol_dealer_access pda
         join dsy_dealer d on (d.dealer_id = pda.dealer_id)
    where pda.protocol_id = p.protocol_id and pda.is_particular_dealer = true and pda.is_deleted = false)) as dealer_numbers,
  coalesce(
   (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
    from dpr_protocol_operation_descriptor_leaser podl       
    where podl.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
   (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
    from dpr_protocol_leaser pl
         join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
         join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
    where pl.protocol_id = p.protocol_id and pl.is_deleted = false)) as leasers,
  case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) then true else false end is_message 

from dpr_protocol_operation_descriptor pod
     left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
     left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;


ALTER TABLE dpr_protocol_base_condition_ccb ADD CONSTRAINT rel_dpr_protocol_base_condition_ccb_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;



CREATE VIEW v_protocol_accounting_definition_for_grid
 AS
select
  'PAD' || pad.protocol_accounting_definition_id::varchar as protocol_accounting_definition_ident,
  pad.protocol_accounting_definition_id as protocol_accounting_definition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  pc.promo_code_id as promo_code_id,
  pc.promo_code as promo_code,
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  ssc.sub_sub_channel_name as sub_sub_channel_name,
  pad.ope_code as ope_code,
  pad.eotp_code as eotp_code,
  pad.valid_since as valid_since,
  pad.valid_until as valid_until,
  case 
    when currentTimestamp() < pad.valid_since then 'I' 
    when currentTimestamp() between pad.valid_since and pad.valid_until then 'A' 
    when (least(pc.valid_until, ssc.valid_until) < currentTimestamp()) and (currentTimestamp() > pad.valid_until) then 'O' 
    when currentTimestamp() > pad.valid_until then 'T' 
  end as state,
  case 
    when pcssc.promo_code_sub_sub_channel_id is null then true
    when greatest(pc.valid_since, ssc.valid_since) > pad.valid_since then true
    when least(pc.valid_until, ssc.valid_until) < pad.valid_until then true
    else false
  end as is_inconsistent  

from dpr_protocol_accounting_definition pad
     join dpr_promo_code pc on (pc.promo_code_id = pad.promo_code_id)
     join dpr_sub_sub_channel ssc on (ssc.sub_sub_channel_id = pad.sub_sub_channel_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code_sub_sub_channel pcssc on (pcssc.promo_code_id = pad.promo_code_id and pcssc.sub_sub_channel_id = pad.sub_sub_channel_id)
     
union all

select
  'PS' || pcssc.promo_code_sub_sub_channel_id::varchar as protocol_accounting_definition_ident,
  null as protocol_accounting_definition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  pc.promo_code_id as promo_code_id,
  pc.promo_code as promo_code,
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  ssc.sub_sub_channel_name as sub_sub_channel_name,
  null as ope_code,
  null as eotp_code,
  null as valid_since,
  null as valid_until,
  'N' as state,
  false as is_inconsistent

from dpr_promo_code_sub_sub_channel pcssc
     join dpr_promo_code pc on (pc.promo_code_id = pcssc.promo_code_id)
     join dpr_sub_sub_channel ssc on (ssc.sub_sub_channel_id = pcssc.sub_sub_channel_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
where greatest(pc.valid_since, ssc.valid_since) <= currentTimestamp()
      and least(pc.valid_until, ssc.valid_until) >= currentTimestamp()
      and not exists (select 1 from dpr_protocol_accounting_definition pad where pad.promo_code_id = pcssc.promo_code_id and pad.sub_sub_channel_id = pcssc.sub_sub_channel_id)     

union all

select
  'PS' || pcssc.promo_code_sub_sub_channel_id::varchar as protocol_accounting_definition_ident,
  null as protocol_accounting_definition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  pc.promo_code_id as promo_code_id,
  pc.promo_code as promo_code,
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  ssc.sub_sub_channel_name as sub_sub_channel_name,
  null as ope_code,
  null as eotp_code,
  null as valid_since,
  null as valid_until,
  'N' as state,
  case 
    when pcssc.promo_code_sub_sub_channel_id is null then true
    when greatest(pc.valid_since, ssc.valid_since) > pad.valid_since then false
    when least(pc.valid_until, ssc.valid_until) < pad.valid_until then false
    else false
  end as is_inconsistent  

from dpr_protocol_accounting_definition pad
     join dpr_promo_code pc on (pc.promo_code_id = pad.promo_code_id)
     join dpr_sub_sub_channel ssc on (ssc.sub_sub_channel_id = pad.sub_sub_channel_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dpr_promo_code_sub_sub_channel pcssc on (pcssc.promo_code_id = pad.promo_code_id and pcssc.sub_sub_channel_id = pad.sub_sub_channel_id)
where pad.valid_until < currentTimestamp() 
      and not exists (
        select 1 
        from dpr_protocol_accounting_definition pad2 
        where pad2.promo_code_id = pad.promo_code_id and pad2.sub_sub_channel_id = pad.sub_sub_channel_id and pad2.valid_since > pad.valid_until)
      and greatest(pc.valid_since, ssc.valid_since) <= currentTimestamp()
      and least(pc.valid_until, ssc.valid_until) >= currentTimestamp()
      and least(pc.valid_until, ssc.valid_until) > pad.valid_until    
;



CREATE VIEW v_promo_code_for_grid
 AS
select
  pc.promo_code_id as promo_code_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  pc.origin_type as origin_type, 
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,      
  resolveDataLifecycleState(pc.valid_since, pc.valid_until, true) as state,  
  (select string_agg(ssc.sub_sub_channel_name, ', ') from dpr_promo_code_sub_sub_channel pcssc join dpr_sub_sub_channel ssc on (ssc.sub_sub_channel_id = pcssc.sub_sub_channel_id) where pcssc.promo_code_id = pc.promo_code_id) as sub_sub_channel_names, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pc.changed_at as changed_at 

from dpr_promo_code pc
     join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code_group pcg on (pcg.promo_code_group_id = pc.promo_code_group_id)   
     join dsy_user cru on (cru.user_id = pc.created_by)
     join dsy_user chu on (chu.user_id = pc.changed_by)
;



CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,        
  pbc.origin_type as origin_type,
  pbc.protocol_base_condition_code as protocol_base_condition_code,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,     
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  pbc.state as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.protocol_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)

;


CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  par.protocol_authorization_restriction_id || '_' || pbccm.protocol_base_condition_car_model_id as protocol_authorization_inconsistency_ident,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pa.protocol_authorization_id as protocol_authorization_id,
  pa.protocol_authorization_level as protocol_authorization_level, 
  cm.car_model_id as car_model_id, 
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pc.promo_code as promo_code,
  pbccm.default_discount as discount_by_protocol_base_condition,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  par.protocol_authorization_restriction_id as protocol_authorization_restriction_id,       
  par.restriction_value as discount_by_protocol_authorization
  
from dpr_protocol_authorization pa
     join lsy_market_mandant mm on (mm.market_mandant_id = pa.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dpr_protocol_authorization_car_model pacm on (pacm.protocol_authorization_id = pa.protocol_authorization_id)
     join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     join dpr_protocol_authorization_restriction par on (par.protocol_authorization_car_model_id = pacm.protocol_authorization_car_model_id)
     join dpr_promo_code pc on (pc.promo_code_id = par.promo_code_id)
     join dpr_protocol_base_condition_promo_code pbcpc on (pbcpc.promo_code_id = pc.promo_code_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = pacm.car_model_id)
where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccm.default_discount 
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
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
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
  case when p.protocol_state in ('P', 'B', 'O', 'D', 'W') then true else false end as is_open_protocol_state, 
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
     left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
     left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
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
   ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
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
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  pr.responsible_user_group

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
     left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
     left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)             
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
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



CREATE VIEW v_protocol_history_for_grid
 AS
select 
  'P' || ph.protocol_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'P' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ph.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,  
   ph.comment as comment,

   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,    
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,
   
   false as is_deleted   
  
from dpr_protocol_history ph
     join dsy_user chu on (chu.user_id = ph.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = ph.protocol_request_id)

union all

select 
  'C' || pcmh.protocol_car_model_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'C' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pcmh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,          
   ph.comment as comment,
   
   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   cm.car_model_code as car_model_code, 
   cm.car_model_name as car_model_name,
   pcmh.valid_since as protocol_car_model_valid_since,
   pcmh.valid_until as protocol_car_model_valid_until,
   prcm.transform_type as transform_type,
   pcmh.car_count as car_count,
   pcmh.discount as discount,    
   pcmh.dealer_rest_margin as dealer_rest_margin,
   pcmh.dealer_rest_margin_amount as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,

   null as benefit_name,
   null as benefit_description,

   pcmh.is_deleted as is_deleted   
  
from dpr_protocol_car_model_history pcmh
     join dpr_protocol_history ph on (ph.protocol_history_id = pcmh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pcmh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = coalesce(prcm.protocol_request_id, pcmh.deleted_in_protocol_request_id, ph.protocol_request_id))
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcmh.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
    
union all

select 
  'D' || pdah.protocol_dealer_access_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'D' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pdah.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,    
   ph.comment as comment,
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   d.dealer_id as dealer_id,
   d.dealer_number as dealer_number,
   d.dealer_name as dealer_name,
   coalesce(pdah.valid_since, ph.valid_since) as protocol_dealer_valid_since,
   coalesce(pdah.valid_until, ph.valid_until) as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,
   
   pdah.is_deleted as is_deleted   
  
from dpr_protocol_dealer_access_history pdah
     join dpr_protocol_history ph on (ph.protocol_history_id = pdah.protocol_history_id)
     join dsy_user chu on (chu.user_id = pdah.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dsy_dealer d on (d.dealer_id = pdah.dealer_id)        

union all

select 
  'L' || plh.protocol_leaser_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'L' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  plh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,
   ph.comment as comment,
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   c.customer_id as customer_id,
   c.customer_national_ident as customer_national_ident,
   c.customer_legal_name as customer_legal_name,
   coalesce(plh.valid_since, ph.valid_since) as protocol_leaser_valid_since,
   coalesce(plh.valid_until, ph.valid_until) as protocol_leaser_valid_until,
   
   null as benefit_name,
   null as benefit_description,

   plh.is_deleted as is_deleted   
  
from dpr_protocol_leaser_history plh
     join dpr_protocol_history ph on (ph.protocol_history_id = plh.protocol_history_id)
     join dsy_user chu on (chu.user_id = plh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dcu_customer c on (c.customer_id = plh.customer_id)     

union all

select 
  'B' || pbh.protocol_benefit_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'B' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pbh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.financing_type as financing_type,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,
   ph.comment as comment,
   
   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   null::numeric as dealer_rest_margin,
   null::numeric as dealer_rest_margin_amount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   coalesce(b.benefit_name, pbh.benefit_name) as benefit_name,
   pbh.description as benefit_description,
   
   pbh.is_deleted as is_deleted   
  
from dpr_protocol_benefit_history pbh
     join dpr_protocol_history ph on (ph.protocol_history_id = pbh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pbh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dsy_benefit b on (b.benefit_id = pbh.benefit_id)        
     left outer join dpr_protocol_request_benefit prb on (prb.protocol_request_benefit_id = pbh.protocol_request_benefit_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = prb.protocol_request_id)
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
  case when s.deal_number is null then
    case when exists (select 1 from dpr_promo_code pc  
                    where pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  else
    case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
    end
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
  s.car_model_version_code as car_model_version_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,  
  s.production_date as production_date,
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
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.car_model_version_code = s.car_model_version_code)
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

