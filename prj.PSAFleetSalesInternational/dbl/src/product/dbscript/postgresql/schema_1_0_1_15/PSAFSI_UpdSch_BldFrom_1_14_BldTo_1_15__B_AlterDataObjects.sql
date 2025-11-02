/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_arcad_actor
  ALTER COLUMN ind_vn TYPE Boolean USING ind_vn::boolean,
  ALTER COLUMN ind_vn SET NOT NULL
;


ALTER TABLE esy_arcad_actor
  ALTER COLUMN ind_pr TYPE Boolean USING ind_pr::boolean,
  ALTER COLUMN ind_pr SET NOT NULL
;


ALTER TABLE esy_arcad_actor
  ALTER COLUMN ind_apv TYPE Boolean USING ind_apv::boolean,
  ALTER COLUMN ind_apv SET NOT NULL
;


ALTER TABLE esy_arcad_actor
  ALTER COLUMN ind_vo TYPE Boolean USING ind_vo::boolean,
  ALTER COLUMN ind_vo SET NOT NULL
;

DROP VIEW v_protocol_car_model_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;
DROP VIEW v_protocol_type_for_grid;
DROP VIEW v_promo_code_for_grid;

DROP FUNCTION resolveProtocolBaseConditionLifecycleState(timestamp without time zone, timestamp without time zone, bigint);

DROP FUNCTION resolveDataLifecycleState( timestamp without time zone,  timestamp without time zone);

CREATE SEQUENCE s_dcu_customer_rrdi_number
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_number_sequence ADD next_protocol_type_number Integer;

begin transaction;

update dpr_protocol_number_sequence
set next_protocol_type_number = 1;

commit;

ALTER TABLE dpr_protocol_number_sequence ALTER COLUMN next_protocol_type_number SET NOT NULL;


CREATE TABLE oauth2_authorized_client(
 client_registration_id Character varying(100) NOT NULL,
 principal_name Character varying(200) NOT NULL,
 access_token_type Character varying(100) NOT NULL,
 access_token_value Text NOT NULL,
 access_token_issued_at Timestamp(3) NOT NULL,
 access_token_expires_at Timestamp(3) NOT NULL,
 access_token_scopes Character varying(1000),
 refresh_token_value Text,
 refresh_token_issued_at Timestamp(3),
 created_at Timestamp(3) DEFAULT current_timestamp NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE oauth2_authorized_client ADD CONSTRAINT pk_oauth2_authorized_client PRIMARY KEY (client_registration_id,principal_name)
;

CREATE TRIGGER ti_oauth2_authorized_client
  BEFORE INSERT
  ON oauth2_authorized_client
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_oauth2_authorized_client
  BEFORE UPDATE
  ON oauth2_authorized_client
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_rrdi_number(
 customer_rrdi_number_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 rrdi_number Character varying(10) NOT NULL,
 active Boolean NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 deactivated_by Integer,
 deactivated_at Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_rrdi_number_1 CHECK ((deactivated_by is not null and deactivated_at is not null and active = false) or
(deactivated_by is null and deactivated_at is null and active = false))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dcu_customer_rrdi_number_1 ON dcu_customer_rrdi_number (customer_id)
;

CREATE INDEX idx_dcu_customer_rrdi_number_2 ON dcu_customer_rrdi_number (market_mandant_id)
;

CREATE UNIQUE INDEX uidx_dcu_customer_rrdi_number_1 ON dcu_customer_rrdi_number (customer_id,market_mandant_id)
WHERE active = true
;

CREATE UNIQUE INDEX uidx_dcu_customer_rrdi_number_2 ON dcu_customer_rrdi_number (market_mandant_id,rrdi_number)
WHERE active = true
;

CREATE INDEX idx_dcu_customer_rrdi_number_3 ON dcu_customer_rrdi_number (created_by)
;

CREATE INDEX idx_dcu_customer_rrdi_number_4 ON dcu_customer_rrdi_number (deactivated_by)
;

ALTER TABLE dcu_customer_rrdi_number ADD CONSTRAINT pk_dcu_customer_rrdi_number PRIMARY KEY (customer_rrdi_number_id)
;

CREATE TRIGGER ti_dcu_customer_rrdi_number
  BEFORE INSERT
  ON dcu_customer_rrdi_number
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_rrdi_number
  BEFORE UPDATE
  ON dcu_customer_rrdi_number
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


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
     join dsy_user deu on (deu.user_id = crn.deactivated_by)
     left outer join esy_arcad_actor aa on (aa.market_mandant_id = mm.market_mandant_id and aa.rrdi_number = crn.rrdi_number)

;

CREATE FUNCTION resolveDataLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aUseCreated boolean)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare 
  loc_current_timestamp TIMESTAMP(3); 
begin 
  loc_current_timestamp := current_timestamp; 
  if (aValidUntil < loc_current_timestamp) then 
    return 'I'; 
  end if; 

  if (aValidSince > loc_current_timestamp) then 
    if (aUseCreated = true) then
      return 'C';
    else
      return 'I';
    end if;     
  end if; 
 
  return 'A';
end;
$$
;


CREATE FUNCTION resolveProtocolBaseConditionLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aDocumentId bigint)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
begin
  if (aDocumentId is null) then
    return 'C'; 
  end if;
 
  return resolveDataLifecycleState(aValidSince, aValidUntil, true);
end;
$$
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
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,      
  resolveDataLifecycleState(pc.valid_since, pc.valid_until, true) as state,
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



CREATE VIEW v_protocol_type_for_grid
 AS
select 
  pt.protocol_type_id as protocol_type_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,            
  pt.protocol_type_code as protocol_type_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,  
  pt.protocol_buyback_type as protocol_buyback_type,
  (case pt.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pt.changed_at as changed_at   

from dpr_protocol_type pt 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = pt.created_by)  
     left outer join dsy_user chu on (chu.user_id = pt.changed_by)  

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
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  case when current_timestamp between pbc.valid_since and pbc.valid_until then true else false end as active,
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveProtocolBaseConditionLifecycleState(pbc.valid_since, pbc.valid_until, pbc.document_id) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as contract_count,
  0 as car_bonus_application_count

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


CREATE VIEW v_protocol_car_model_for_grid
 AS
select
  pcm.protocol_car_model_id as protocol_car_model_id, 
  pcm.protocol_id as protocol_id,          
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
  pcm.valid_since as valid_since,
  pcm.valid_until as valid_until,
  resolveDataLifecycleState(pcm.valid_since, pcm.valid_until, false) as state,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,    
  cm.lcdv_code as lcdv_code,
  pbccm.sort_order as car_model_sort_order,
  pcm.car_count as car_count,
  pcm.discount as discount,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,    
  0 as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
;



ALTER TABLE dcu_customer_rrdi_number ADD CONSTRAINT rel_dcu_customer_rrdi_number_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_rrdi_number ADD CONSTRAINT rel_dcu_customer_rrdi_number_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_rrdi_number ADD CONSTRAINT rel_dcu_customer_rrdi_number_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_rrdi_number ADD CONSTRAINT rel_dcu_customer_rrdi_number_4 FOREIGN KEY (deactivated_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

