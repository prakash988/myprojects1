/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_user ADD user_origin_type Character(1) 
        CONSTRAINT user_origin_type_check CHECK (user_origin_type in ('P', 'F'));

begin transaction;

update dsy_user
set user_origin_type = 'P';

commit;

ALTER TABLE dsy_user ALTER COLUMN user_origin_type SET NOT NULL;


ALTER TABLE dfa_financial_approval ADD external_market_mandant_code Character varying(30);

ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_1;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_1 CHECK ((customer_id is not null and market_mandant_id is not null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is not null and market_mandant_id is null and external_market_mandant_code is not null and protocol_id is null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null and origin_type <> 'A') or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is not null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is not null and profitability_study_id is null and profitability_study_code is not null) or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is null and profitability_study_id is not null and profitability_study_code is null)
);


ALTER TABLE lfa_financial_approval_authorization_group DROP CONSTRAINT financial_approval_authorization_group_type;
ALTER TABLE lfa_financial_approval_authorization_group ADD CONSTRAINT financial_approval_authorization_group_type_check CHECK (authorization_group_type in ('R', 'C', 'H'));

ALTER TABLE ONLY lfa_financial_approval_authorization_group DROP CONSTRAINT check_lfa_financial_approval_authorization_group_1
;
ALTER TABLE lfa_financial_approval_authorization_group ADD CONSTRAINT check_lfa_financial_approval_authorization_group_1 CHECK ((authorization_group_type = 'R' and user_role_def_id is not null) or
(authorization_group_type in ('C', 'H') and user_role_def_id is null) )
;


DROP VIEW v_financial_approval_for_grid
;
CREATE VIEW v_financial_approval_for_grid
 AS

select 
  fa.financial_approval_id as financial_approval_id,
  mk.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  coalesce(md.mandant_code, fa.external_market_mandant_code) as mandant_code,  
  fa.origin_type as origin_type, 
  c.customer_id as customer_id,
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  facc.customer_category_name as customer_category_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  coalesce(ps.profitability_study_code, fa.profitability_study_code) as profitability_study_code,  
  ps.created_at as profitability_study_created_at,  
  fa.financial_approval_code as financial_approval_code,   
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fa.buyback_type as buyback_type, 
  fa.is_international_validation as is_international,
  case when fa.financial_approval_state = 'R' then 
       (
	     select string_agg(fag.authorization_group_name, ', ' order by faa.sort_order) 
         from dfa_financial_approval_authorization_ranking_group faarg
              join dfa_financial_approval_authorization faa ON (faa.financial_approval_authorization_ranking_group_id = faarg.financial_approval_authorization_ranking_group_id)
	          join lfa_financial_approval_authorization_group fag ON (fag.financial_approval_authorization_group_id = faa.financial_approval_authorization_group_id)
         where faa.authorization_state = 'P' and fag.authorization_group_type = 'R' and faarg.financial_approval_id = fa.financial_approval_id
	   )
       else null
  end as pending_financial_approval_authorization_group_names,  
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fa.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fa.changed_at as changed_at
     
from dfa_financial_approval fa
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = fa.profitability_study_id)         
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = fa.protocol_request_id)         
     left outer join dpr_protocol p on (p.protocol_id = coalesce(ps.protocol_id, pr.protocol_id, fa.protocol_id))
     left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
     left outer join lsy_market_mandant mm on (mm.market_mandant_id = coalesce(pt.market_mandant_id, fa.market_mandant_id))  
     left outer join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dcu_customer c on (c.customer_id = coalesce(p.customer_id, fa.customer_id))  
     join lsy_market mk on (mk.market_id = c.market_id)
     join dsy_user ru on (ru.user_id = fa.responsible_user_id)
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fa.financial_approval_type_version_id)
     left outer join dfa_financial_approval_type fat on (fat.financial_approval_type_id = fatv.financial_approval_type_id)
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join dsy_user cru on (cru.user_id = fa.created_by)
     join dsy_user chu on (chu.user_id = fa.changed_by)
;

