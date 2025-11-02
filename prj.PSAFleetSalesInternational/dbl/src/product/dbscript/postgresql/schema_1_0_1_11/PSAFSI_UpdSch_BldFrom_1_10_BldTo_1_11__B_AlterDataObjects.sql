/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_contact_for_grid;
DROP VIEW v_customer_for_grid;
DROP VIEW v_contract_for_grid;
DROP VIEW v_customer_selection_member_for_grid;
DROP VIEW v_customer_user_for_grid;
DROP VIEW v_customer_performance_for_grid;
DROP VIEW v_protocol_for_grid;


ALTER TABLE dcu_customer_business_number_sequence DROP CONSTRAINT rel_dcu_customer_business_number_sequence_1;
DROP TRIGGER tu_dcu_customer_business_number_sequence ON dcu_customer_business_number_sequence;
DROP TRIGGER ti_dcu_customer_business_number_sequence ON dcu_customer_business_number_sequence;
DROP INDEX uidx_dcu_customer_business_number_sequence_1;
ALTER TABLE dcu_customer_business_number_sequence DROP CONSTRAINT pk_customer_business_number_sequence;

ALTER TABLE dcu_customer_business_number_sequence RENAME TO dcu_customer_number_sequence;

ALTER SEQUENCE s_dcu_customer_business_number_sequence RENAME TO s_dcu_customer_number_sequence;

CREATE SEQUENCE s_lsy_external_system_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20;
 
CREATE SEQUENCE s_esy_arcad_actor
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20;



ALTER TABLE dcu_customer RENAME COLUMN business_customer_number TO customer_code;
ALTER TABLE dcu_customer ADD customer_national_ident Character varying(30);
ALTER TABLE dcu_customer RENAME COLUMN customer_name TO customer_legal_name;
ALTER TABLE dcu_customer ADD customer_commercial_name Character varying(100);
ALTER TABLE dcu_customer ADD province Character varying(50);
ALTER TABLE dcu_customer ADD customer_address_1 Character varying(100);
ALTER TABLE dcu_customer ADD customer_address_2 Character varying(100);
ALTER TABLE dcu_customer ADD country_id Integer;
ALTER TABLE dcu_customer ALTER COLUMN customer_code TYPE Character varying(30);

begin transaction;

update dcu_customer
set customer_code = null
where exists (
  select 1
  from 
   (select customer_code, market_id
   from dcu_customer
   group by customer_code, market_id
   having count(*) > 1) x where x.customer_code = dcu_customer.customer_code);

update dcu_customer
set customer_national_ident = customer_code, 
	customer_commercial_name = customer_legal_name,
	country_id = (select mc.country_id from lsy_market_country mc where mc.market_id = dcu_customer.market_id);
	
update dcu_customer
set customer_code = 'FS' || (select c.iso2_code from lsy_market_country mc join lsy_country c on (c.country_id = mc.country_id) where mc.market_id = dcu_customer.market_id) || lpad(cast(dcu_customer.customer_id as Text), 7, '0')
where customer_code is null; 
	
commit;
	
ALTER TABLE dcu_customer ALTER COLUMN customer_code SET NOT NULL;	


CREATE UNIQUE INDEX uidx_dcu_customer_1 ON dcu_customer (market_id, customer_national_ident)
WHERE customer_national_ident is not null;

CREATE INDEX idx_dcu_customer_3 ON dcu_customer (country_id);

ALTER TABLE dcu_customer ADD CONSTRAINT ak_dcu_customer_1 UNIQUE (market_id,customer_code);


ALTER TABLE dpr_protocol ADD is_leaser_mandatory Boolean;

begin transaction;

update dpr_protocol
set is_leaser_mandatory = false;

commit;

ALTER TABLE dpr_protocol ALTER COLUMN is_leaser_mandatory SET NOT NULL;


ALTER TABLE dpr_protocol_leaser ADD valid_since Timestamp(3);
ALTER TABLE dpr_protocol_leaser ADD valid_until Timestamp(3);
	
ALTER TABLE dcu_customer_number_sequence RENAME COLUMN customer_business_number_sequence_id TO customer_number_sequence_id;
ALTER TABLE dcu_customer_number_sequence RENAME COLUMN next_customer_business_number TO next_customer_number;

ALTER TABLE dcu_customer_number_sequence ALTER COLUMN next_customer_number TYPE Integer USING next_customer_number::Integer;  

CREATE UNIQUE INDEX uidx_dcu_customer_number_sequence_1 ON dcu_customer_number_sequence (market_id);
ALTER TABLE dcu_customer_number_sequence ADD CONSTRAINT pk_customer_number_sequence PRIMARY KEY (customer_number_sequence_id);

CREATE TRIGGER ti_dcu_customer_number_sequence
  BEFORE INSERT
  ON dcu_customer_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_number_sequence
  BEFORE UPDATE
  ON dcu_customer_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_external_system_configuration(
 external_system_configuration_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 external_market_code Character varying(30),
 external_mandant_code Character varying(30),
 external_mandant_subsidiary_code Character varying(30),
 is_import_supported Boolean NOT NULL,
 is_export_supported Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_external_system_configuration_1 ON lsy_external_system_configuration (external_system_id)
;

CREATE INDEX idx_lsy_external_system_configuration_2 ON lsy_external_system_configuration (market_mandant_id)
;

ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT pk_lsy_external_system_configuration PRIMARY KEY (external_system_configuration_id)
;

ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT ak_lsy_external_system_configuration_1 UNIQUE (external_system_id,market_mandant_id)
;

CREATE TRIGGER ti_lsy_external_system_configuration
  BEFORE INSERT
  ON lsy_external_system_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_external_system_configuration
  BEFORE UPDATE
  ON lsy_external_system_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_arcad_actor(
 arcad_actor_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 code_acteur Character varying(10) NOT NULL,
 ref_type_acteur Character varying(3),
 mot_directeur Character varying(20),
 nom_commercial Character varying(32),
 raison_sociale Character varying(32),
 date_cre_amont Timestamp(3),
 date_res Timestamp(3),
 code_marque Character varying(2),
 code_pays Character varying(2),
 code_pays_i Character varying(2),
 ind_vn Character(1),
 ind_pr Character(1),
 ind_apv Character(1),
 ind_vo Character(1),
 date_deb_vn Timestamp(3),
 date_fin_vn Timestamp(3),
 date_deb_pr Timestamp(3),
 date_fin_pr Timestamp(3),
 date_deb_apv Timestamp(3),
 date_fin_apv Timestamp(3),
 date_deb_vo Timestamp(3),
 date_fin_vo Timestamp(3),
 date_perte_vn Timestamp(3),
 date_perte_pr Timestamp(3),
 date_perte_apv Timestamp(3),
 date_perte_vo Timestamp(3),
 rue_princ Character varying(32),
 lieu_princ Character varying(32),
 code_postal_princ Character varying(8),
 ville_princ Character varying(32),
 code_pays_princ Character varying(2),
 lib_pays_princ Character varying(32),
 prov_princ Character varying(2),
 langue_princ Character varying(2),
 resp_princ Character varying(32),
 email_princ Character varying(70),
 tel_princ Character varying(20),
 fax_princ Character varying(20),
 num_siren Character varying(16),
 code_fiscal Character varying(16),
 tax_id Character varying(16),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_arcad_actor_1 ON esy_arcad_actor (market_mandant_id)
;

ALTER TABLE esy_arcad_actor ADD CONSTRAINT pk_esy_arcad_actor PRIMARY KEY (arcad_actor_id)
;

ALTER TABLE esy_arcad_actor ADD CONSTRAINT ak_esy_arcad_actor_1 UNIQUE (market_mandant_id,code_acteur)
;

CREATE TRIGGER ti_esy_arcad_actor
  BEFORE INSERT
  ON esy_arcad_actor
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_arcad_actor
  BEFORE UPDATE
  ON esy_arcad_actor
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_contact_for_grid
 AS
select
  c.contact_id as contact_id,   
  coalesce(dmm.market_id, cu.market_id) as market_id, 
  coalesce(dmk.market_name, cumk.market_name) as market_name,
  dmd.mandant_code as mandant_code,
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  cu.customer_national_ident as contact_target_number,
  coalesce(d.dealer_name, cu.customer_legal_name) as contact_target_name,
  coalesce(d.dealer_number, coalesce(cu.customer_national_ident, substring(cu.customer_legal_name, 1, 3))) as contact_target_title,
  coalesce(d.zip, cu.zip) as contact_target_zip,
  coalesce(d.city, cu.city) as contact_target_city,
  cuc.customer_classification_name as customer_classification_name,   
  resolveContactTrafficLight(c.contact_state, c.contact_start_date) as traffic_light,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,
  c.responsible_user_id as responsible_user_id,     
  resolveDisplayName(cru.first_name, cru.last_name) as responsible_user_name,
  resolveDisplayName(ccu.first_name, ccu.last_name) as contact_created_by_user_name,
  c.contact_created_at as contact_created_at,
  resolveContactParticipants(c.contact_id) as contact_participants,
  cu.customer_buy_phase_state as customer_buy_phase_state, 
  c.is_confidential as is_confidential
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
	 left outer join lsy_market_mandant dmm on (dmm.market_mandant_id = d.market_mandant_id)
	 left outer join lsy_market dmk on (dmk.market_id = dmm.market_id)
	 left outer join lsy_mandant dmd on (dmd.mandant_id = dmm.mandant_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
	 left outer join lsy_market cumk on (cumk.market_id = cu.market_id)
     left outer join lcu_customer_classification cuc on (cuc.customer_classification_id = cu.customer_classification_id)     
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
;



CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  c.vehicle_annual_demand as vehicle_annual_demand, 
  c.vehicle_annual_demand_for_mandant as vehicle_annual_demand_for_mandant,  
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs where cvs.customer_id = c.customer_id) as vehicle_count
  
from dcu_customer c 
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)

;

CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id, 
  cu.customer_id as customer_id,        
  cu.customer_code as customer_code,
  cu.customer_national_ident as customer_national_ident,
  cu.customer_legal_name as customer_legal_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  pt.protocol_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type, 
  ch.contract_state as contract_state,
  resolveProtocolProlongationType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = ch.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)	
	 join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(cu.preferred_kam_district_id, cu.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)  

;



CREATE VIEW v_customer_selection_member_for_grid
 AS
select
  csm.customer_selection_member_id as customer_selection_member_id, 
  csm.customer_selection_id as customer_selection_id,
  csm.customer_id as customer_id, 
  csm.customer_person_id as customer_person_id,     
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  resolveDisplayName(cp.first_name, cp.last_name) as customer_person_name,
  case when csm.is_preferred_customer_person_address = true then cp.street else c.street end as street,
  case when csm.is_preferred_customer_person_address = true then cp.street_number else c.street_number end as street_number,
  case when csm.is_preferred_customer_person_address = true then cp.city else c.city end as city,
  case when csm.is_preferred_customer_person_address = true then cp.zip else c.zip end as zip,
  case when csm.is_preferred_customer_person_address = true then coalesce(cp.business_phone, cp.mobile) else c.phone end as phone,
  case when csm.is_preferred_customer_person_address = true then cp.email else c.email end as email,
  cb.customer_branch_name as customer_branch_name,
  case when csm.is_preferred_customer_person_interest = true then resolveCustomerInterests(null, cp.customer_person_id) else resolveCustomerInterests(c.customer_id, null) end as customer_interests
   
from dcu_customer_selection_member csm
     join dcu_customer c on (c.customer_id = csm.customer_id)
     left outer join dcu_customer_person cp on (cp.customer_person_id = csm.customer_person_id) 
     left outer join lcu_customer_branch cb on (cb.customer_branch_id = c.customer_branch_id)
;



CREATE VIEW v_customer_user_for_grid
 AS
select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,   
  c.market_id as market_id,        
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  s.salutation_name as salutation,
  u.first_name as first_name,
  u.last_name as last_name,
  cu.job_name as job_name,
  cu.street as street,
  cu.street_number as street_number,
  cu.city as city,
  cu.zip as zip,
  cu.business_phone as business_phone,
  cu.fax as fax,
  u.email as email,
  ur.user_role_code as user_role_code,
  resolveDisplayName(cuu.first_name, cuu.last_name) as created_by_user_name,
  cu.create_date as created_at,
  case when u.active = true and cu.first_login_date is not null then true else false end as active
  
from dcu_customer_user cu
     join dsy_user u on (u.user_id = cu.user_id)
     join dcu_customer c on (c.customer_id = cu.customer_id)
     join lsy_salutation s on (s.salutation_id = cu.salutation_id)
     left outer join (
       select ur.user_id, urd.user_role_code, m.market_id
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_market m on (m.market_id = ur.market_id)
     ) ur on (ur.user_id = u.user_id and ur.market_id = c.market_id)
     left outer join dsy_user cuu on (cuu.user_id = cu.create_user_id)
;



CREATE VIEW v_customer_performance_for_grid
 AS
select 
  c.customer_id as customer_id,  
  c.market_id as market_id,     
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  0 as previous_year_first_registration_date_based_applications,
  0 as previous_year_sales_contract_date_based_applications,
  qcst.sales_target as current_quarter_sales_target,
  0 as current_quarter_first_registration_date_based_applications,
  0 as current_quarter_sales_contract_date_based_applications,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else 0*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_first_registration_date_based_percentage,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else 0*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_sales_contract_date_based_percentage,
  ycst.sales_target as current_year_sales_target,
  0 as current_year_first_registration_date_based_applications,
  0 as current_year_sales_contract_date_based_applications,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else 0*100.0/ycst.sales_target end as numeric(8,2)) as current_year_first_registration_date_based_percentage,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else 0*100.0/ycst.sales_target end as numeric(8,2)) as current_year_sales_contract_date_based_percentage,
  nycst.sales_target as next_year_sales_target
  
from dcu_customer c 
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) and cst.month = any(resolveQuarterMonths(current_date))
       group by cst.customer_id
     ) qcst on (c.customer_id = qcst.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date)
       group by cst.customer_id
     ) ycst on (c.customer_id = ycst.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) + 1
       group by cst.customer_id
     ) nycst on (c.customer_id = nycst.customer_id)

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
  resolveCustomerOwnerUserName(c.customer_id, c.customer_care_type, mm.market_mandant_id) as owner_user_name,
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


ALTER TABLE dcu_customer_number_sequence ADD CONSTRAINT rel_dcu_customer_number_sequence_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_3 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT rel_lsy_external_system_configuration_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_external_system_configuration ADD CONSTRAINT rel_lsy_external_system_configuration_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_actor ADD CONSTRAINT rel_esy_arcad_actor_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
