/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_accounting_definition_for_grid;
DROP VIEW v_sub_sub_channel_for_grid;
DROP VIEW v_promo_code_for_grid;


begin transaction;

update dpr_sub_sub_channel
set sub_sub_channel_name = substring(sub_sub_channel_name, 1, 2)
where length(sub_sub_channel_name) > 2;

update dpr_protocol_accounting_definition
set ope_code = substring(ope_code, 1, 7)
where length(ope_code) > 7;

update dpr_protocol_accounting_definition
set eotp_code = substring(eotp_code, 1, 24)
where length(eotp_code) > 24;

commit;


ALTER TABLE dpr_sub_sub_channel
  ALTER COLUMN sub_sub_channel_name TYPE Character varying(2)
;


ALTER TABLE dpr_protocol_accounting_definition
  ALTER COLUMN ope_code TYPE Character varying(7)
;


ALTER TABLE dpr_protocol_accounting_definition
  ALTER COLUMN eotp_code TYPE Character varying(24)
;


DROP INDEX uidx_epr_external_protocol_request_1
;
CREATE UNIQUE INDEX uidx_epr_external_protocol_request_1 ON epr_external_protocol_request (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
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


CREATE VIEW v_sub_sub_channel_for_grid
 AS
select
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  mk.market_id as market_id,
  mk.market_name as market_name,
  ssc.sub_sub_channel_code as sub_sub_channel_code,   
  ssc.sub_sub_channel_name as sub_sub_channel_name,   
  ssc.valid_since as valid_since,
  ssc.valid_until as valid_until,      
  case when resolveDataLifecycleState(ssc.valid_since, ssc.valid_until, true) = 'A' then true else false end as active,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ssc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ssc.changed_at as changed_at 

from dpr_sub_sub_channel ssc
     join lsy_market mk on (mk.market_id = ssc.market_id)
     join dsy_user cru on (cru.user_id = ssc.created_by)
     join dsy_user chu on (chu.user_id = ssc.changed_by)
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
    when pcssc.promo_code_sub_sub_channel_id is not null and currentTimestamp() < pad.valid_since then 'I' 
    when pcssc.promo_code_sub_sub_channel_id is not null and currentTimestamp() between pad.valid_since and pad.valid_until then 'A' 
    when pcssc.promo_code_sub_sub_channel_id is not null and (least(pc.valid_until, ssc.valid_until) < currentTimestamp()) and (currentTimestamp() > pad.valid_until) then 'O' 
    when pcssc.promo_code_sub_sub_channel_id is not null and currentTimestamp() > pad.valid_until then 'T' 
    when pcssc.promo_code_sub_sub_channel_id is null then 'O' 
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
