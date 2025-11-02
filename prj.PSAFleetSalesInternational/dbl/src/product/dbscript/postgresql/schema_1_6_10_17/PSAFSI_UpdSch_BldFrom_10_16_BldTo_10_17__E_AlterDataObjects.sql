/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_accounting_definition_for_grid;

ALTER TABLE dpr_protocol_accounting_definition ALTER COLUMN ope_code TYPE Character varying(10);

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






ALTER TABLE dcu_customer_payment_term DROP CONSTRAINT customer_payment_term_state_check;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT customer_payment_term_state_check CHECK (state in ('P', 'R', 'H', 'L', 'A', 'E', 'F', 'C'));

