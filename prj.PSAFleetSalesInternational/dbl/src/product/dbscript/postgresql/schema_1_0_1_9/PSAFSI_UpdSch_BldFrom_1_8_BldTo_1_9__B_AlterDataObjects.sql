/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_dealer_access
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsy_user ADD last_used_language_id Integer;
CREATE INDEX idx_dsy_user_2 ON dsy_user (last_used_language_id);

ALTER TABLE lsy_language ADD native_language_name Character varying(50);
ALTER TABLE lsy_language ADD is_supported Boolean;


begin transaction;

update lsy_language
set is_supported = case when iso2_code in ('it', 'de', 'fr', 'en') then true else false end,
    native_language_name = case iso2_code
	  when 'it' then 'italiano'
	  when 'de' then 'Deutsche'
	  when 'fr' then 'français'
	  when 'en' then 'English'
	end;

commit;

ALTER TABLE lsy_language ALTER COLUMN is_supported SET NOT NULL;


CREATE TABLE dpr_protocol(
 protocol_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 follow_up_protocol_id Integer,
 protocol_code Character varying(30) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 protocol_state Character(1) NOT NULL
        CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 protocol_state_changed_by Integer NOT NULL,
 protocol_state_changed_at Timestamp(3) NOT NULL,
 responsible_user_group Character(1)
        CONSTRAINT protocol_responsible_user_group_check CHECK (responsible_user_group in ('O', 'M', 'B')),
 new_protocol_not_required Boolean NOT NULL,
 is_sent_to_customer Boolean NOT NULL,
 is_signed Boolean NOT NULL,
 comment Text,
 internal_comment Text,
 dealer_access_type Character(1) NOT NULL
        CONSTRAINT protocol_dealer_access_type_check CHECK (dealer_access_type in ('A', 'N', 'D')),
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_1 ON dpr_protocol (customer_id)
;

CREATE INDEX idx_dpr_protocol_3 ON dpr_protocol (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_4 ON dpr_protocol (created_by)
;

CREATE INDEX idx_dpr_protocol_5 ON dpr_protocol (changed_by)
;

CREATE INDEX idx_dpr_protocol_6 ON dpr_protocol (protocol_state_changed_by)
;

CREATE INDEX idx_dpr_protocol_2 ON dpr_protocol (follow_up_protocol_id)
;

ALTER TABLE dpr_protocol ADD CONSTRAINT pk_dpr_protocol PRIMARY KEY (protocol_id)
;

ALTER TABLE dpr_protocol ADD CONSTRAINT ak_dpr_protocol_1 UNIQUE (protocol_code)
;

CREATE TRIGGER ti_dpr_protocol
  BEFORE INSERT
  ON dpr_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol
  BEFORE UPDATE
  ON dpr_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_history(
 protocol_history_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 protocol_state Character(1) NOT NULL
        CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 responsible_user_group Character(1)
        CONSTRAINT protocol_responsible_user_group_check CHECK (responsible_user_group in ('O', 'M', 'B')),
 new_protocol_not_required Boolean NOT NULL,
 is_sent_to_customer Boolean NOT NULL,
 is_signed Boolean NOT NULL,
 comment Text,
 internal_comment Text,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_history_1 ON dpr_protocol_history (protocol_id)
;

CREATE INDEX idx_dpr_protocol_history_2 ON dpr_protocol_history (changed_by)
;

ALTER TABLE dpr_protocol_history ADD CONSTRAINT pk_dpr_protocol_history PRIMARY KEY (protocol_history_id)
;

CREATE TRIGGER ti_dpr_protocol_history
  BEFORE INSERT
  ON dpr_protocol_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_history
  BEFORE UPDATE
  ON dpr_protocol_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_promo_code(
 protocol_promo_code_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_promo_code_1 ON dpr_protocol_promo_code (protocol_id)
;

CREATE INDEX idx_dpr_protocol_promo_code_2 ON dpr_protocol_promo_code (promo_code_id)
;

ALTER TABLE dpr_protocol_promo_code ADD CONSTRAINT PK_dpr_protocol_promo_code PRIMARY KEY (protocol_promo_code_id)
;

ALTER TABLE dpr_protocol_promo_code ADD CONSTRAINT ak_dpr_protocol_promo_code_1 UNIQUE (protocol_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_protocol_promo_code
  BEFORE INSERT
  ON dpr_protocol_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_promo_code
  BEFORE UPDATE
  ON dpr_protocol_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_number_sequence(
 protocol_number_sequence_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 next_protocol_number Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_number_sequence_1 ON dpr_protocol_number_sequence (market_mandant_id)
;

ALTER TABLE dpr_protocol_number_sequence ADD CONSTRAINT pk_dpr_protocol_number_sequence PRIMARY KEY (protocol_number_sequence_id)
;

ALTER TABLE dpr_protocol_number_sequence ADD CONSTRAINT ak_dca_protocol_number_sequence_1 UNIQUE (market_mandant_id,year)
;

CREATE TRIGGER ti_dpr_protocol_number_sequence
  BEFORE INSERT
  ON dpr_protocol_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_number_sequence
  BEFORE UPDATE
  ON dpr_protocol_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_dealer_access(
 protocol_dealer_access_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_dealer_access_1 ON dpr_protocol_dealer_access (protocol_id)
;

CREATE INDEX idx_dpr_protocol_dealer_access_2 ON dpr_protocol_dealer_access (dealer_id)
;

ALTER TABLE dpr_protocol_dealer_access ADD CONSTRAINT pk_dpr_protocol_dealer_access PRIMARY KEY (protocol_dealer_access_id)
;

ALTER TABLE dpr_protocol_dealer_access ADD CONSTRAINT ak_dpr_protocol_dealer_access_1 UNIQUE (protocol_id,dealer_id)
;

CREATE TRIGGER ti_dpr_protocol_dealer_access
  BEFORE INSERT
  ON dpr_protocol_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_dealer_access
  BEFORE UPDATE
  ON dpr_protocol_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



DROP VIEW v_contract_for_grid;

DROP FUNCTION resolveContractExtensionType( Integer,  character(1),  Boolean);

CREATE FUNCTION resolveProtocolExtensionType(aFollowUpProtocolId Integer,
aProtocolState character(1),
aNewProtocolNotRequired Boolean)
RETURNS character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE 
  protocolExtensionType character(1);     

BEGIN
  if ((aProtocolState = 'A') or (aProtocolState = 'E')) then
    if (aFollowUpProtocolId is not null) then
      protocolExtensionType = 'E';
    elsif (aNewProtocolNotRequired = true) then
      protocolExtensionType = 'N';
    else
      protocolExtensionType = 'P';
    end if;
  
  else
    protocolExtensionType = null;
  end if;                         

  return protocolExtensionType;
END
$$
;

CREATE FUNCTION resolveCustomerOwnerUserName(aCustomerId Integer,
aCustomerCareType character(1),
aMarketMandantId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  userName Text;     
       
BEGIN
  if (aCustomerCareType = 'D') then

    select string_agg(resolveDisplayName(u.first_name, u.last_name), ', ' order by csa.market_mandant_id)
    into userName
    from dcu_customer_sales_area csa
         join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
         join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id) 
         join dsy_user u on (u.user_id = usa.user_id)   
    where c.customer_id = aCustomerId and (aMarketMandantId is null or csa.market_mandant_id = aMarketMandantId);
  elsif (aCustomerCareType = 'D') then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from dcu_customer c        
         join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
         join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
         join dsy_user kamu on (kamu.user_id = kamud.user_id)   
    where c.customer_id = aCustomerId;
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
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,  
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
  resolveProtocolExtensionType(p.follow_up_protocol_id, p.protocol_state, p.new_protocol_not_required) as protocol_extension_type,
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


ALTER TABLE ONLY dcu_customer DROP CONSTRAINT check_dcu_customer_1
;
ALTER TABLE dcu_customer ADD CONSTRAINT check_dcu_customer_1 CHECK ((customer_care_type = 'K') or
(customer_care_type <> 'K' and customer_classification_id is null))
;

CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,     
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
  resolveProtocolExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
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


ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT rel_dpr_protocol_history_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_3 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT rel_dpr_protocol_history_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_6 FOREIGN KEY (protocol_state_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_promo_code ADD CONSTRAINT rel_dpr_protocol_promo_code_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_promo_code ADD CONSTRAINT rel_dpr_protocol_promo_code_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol ADD CONSTRAINT rel_dpr_protocol_2 FOREIGN KEY (follow_up_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_user ADD CONSTRAINT rel_dsy_user_2 FOREIGN KEY (last_used_language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_number_sequence ADD CONSTRAINT rel_dpr_protocol_number_sequence_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access ADD CONSTRAINT rel_dpr_protocol_dealer_access_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_dealer_access ADD CONSTRAINT rel_dpr_protocol_dealer_access_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

