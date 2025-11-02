/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

alter table dcu_customer_rrdi_number
    drop constraint check_dcu_customer_rrdi_number_1;

alter table dcu_customer_rrdi_number
    add constraint check_dcu_customer_rrdi_number_1
        check (((deactivated_by IS NOT NULL) AND (deactivated_at IS NOT NULL) AND (active = false)) OR
               ((deactivated_by IS NULL) AND (deactivated_at IS NULL) AND (active = true)));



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
     left outer join dsy_user deu on (deu.user_id = crn.deactivated_by)
     left outer join esy_arcad_actor aa on (aa.market_mandant_id = mm.market_mandant_id and aa.rrdi_number = crn.rrdi_number)

;
