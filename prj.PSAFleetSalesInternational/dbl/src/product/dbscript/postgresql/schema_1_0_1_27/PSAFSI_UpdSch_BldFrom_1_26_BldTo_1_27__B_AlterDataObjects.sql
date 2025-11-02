/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD is_ds_rrdi_shared_with_citroen Boolean;

begin transaction;

update lsy_market
set is_ds_rrdi_shared_with_citroen = case when market_id in (1, 2) then false else true end; 

commit;

ALTER TABLE lsy_market ALTER COLUMN is_ds_rrdi_shared_with_citroen SET NOT NULL;


DROP VIEW v_customer_rrdi_number_for_grid;

CREATE VIEW v_customer_rrdi_number_for_grid
 AS
select
  crn.customer_rrdi_number_id as customer_rrdi_number_id,
  crn.customer_id as customer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code, 
  crn.active as active,
  crn.rrdi_number as rrdi_number,
  (case when mk.is_ds_rrdi_shared_with_citroen = true and mm.mandant_id = 3 then true else false end) as is_rrdi_number_shared,
  aa.nom_commercial as commercial_name,
  aa.raison_sociale as company_name,
  aa.mot_directeur as short_name,  
  aa.rue_princ as street,
  aa.lieu_princ as location,
  aa.ville_princ as city,
  aa.code_postal_princ as zip,
  aa.prov_princ as province,
  aa.code_pays_princ as country_code,
  aa.lib_pays_princ as country_name,
  aa.email_princ as email,
  aa.tel_princ as phone,
  aa.fax_princ as fax,
  aa.ref_type_acteur as actor_type_code,
  aa.code_fiscal as fiscal_code,
  aa.date_cre_amont as rrdi_created_at,
  aa.date_res as rrdi_terminated_at,      
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  crn.created_at as created_at,
  resolveDisplayName(deu.first_name, deu.last_name) as deactivated_by_user_name,
  crn.deactivated_at as deactivated_at,
  aa.ind_vn as new_cars_activities,  
  aa.date_deb_vn as new_cars_activities_valid_since,
  aa.date_fin_vn as new_cars_activities_valid_until,
  aa.date_perte_vn as new_cars_activities_terminated_at, 
  aa.langue_princ as language_code,
  aa.resp_princ as contact_person_name,
  aa.num_siren as siren_code,
  aa.tax_id as tax_code

from dcu_customer_rrdi_number crn
     join lsy_market_mandant mm on (mm.market_mandant_id = crn.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     join dsy_user cru on (cru.user_id = crn.created_by)
     left outer join lsy_market_mandant citmm on (citmm.market_id = mk.market_id and citmm.mandant_id = 2)
     left outer join dsy_user deu on (deu.user_id = crn.deactivated_by)
     left outer join esy_arcad_actor aa on ((aa.market_mandant_id = case when mk.is_ds_rrdi_shared_with_citroen = true and mm.mandant_id = 3 then citmm.market_mandant_id else mm.market_mandant_id end) and aa.rrdi_number = crn.rrdi_number)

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

