/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_creation_descriptor_for_grid;
DROP VIEW v_protocol_operation_descriptor_for_grid;


ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_6;
ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_5;
ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_4;
ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_3;
ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_2;
ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_1;

ALTER TABLE dpr_protocol_operation_descriptor_message DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_message_1;
ALTER TABLE dpr_protocol_operation_descriptor_message DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_message_2;
ALTER TABLE dpr_protocol_operation_descriptor_message DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_message_3;

ALTER TABLE dpr_protocol_operation_descriptor_leaser DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_leaser_2;
ALTER TABLE dpr_protocol_operation_descriptor_leaser DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_leaser_1;
ALTER TABLE dpr_protocol_operation_descriptor_dealer DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_dealer_2;
ALTER TABLE dpr_protocol_operation_descriptor_dealer DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_dealer_1;
ALTER TABLE dpr_protocol_operation_descriptor_promo_code DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_promo_code_2;
ALTER TABLE dpr_protocol_operation_descriptor_promo_code DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_promo_code_1;


ALTER TABLE dsy_system_contact_person DROP CONSTRAINT rel_dsy_system_contact_person_1;
ALTER TABLE dsy_system_contact_person DROP CONSTRAINT rel_dsy_system_contact_person_2;

ALTER TABLE dpr_protocol_type_report DROP CONSTRAINT rel_dpr_protocol_type_report_1;
ALTER TABLE dpr_protocol_type_user_role DROP CONSTRAINT rel_dpr_protocol_type_user_role_2;
ALTER TABLE dpr_protocol_type_user_role DROP CONSTRAINT rel_dpr_protocol_type_user_role_1;

ALTER TABLE dcu_customer_user DROP CONSTRAINT rel_dcu_customer_user_5;
ALTER TABLE dcu_customer_user DROP CONSTRAINT rel_dcu_customer_user_4;
ALTER TABLE dcu_customer_user DROP CONSTRAINT rel_dcu_customer_user_3;
ALTER TABLE dcu_customer_user DROP CONSTRAINT rel_dcu_customer_user_2;
ALTER TABLE dcu_customer_user DROP CONSTRAINT rel_dcu_customer_user_1;

ALTER TABLE dcu_customer_sales_target DROP CONSTRAINT rel_dcu_customer_sales_target_1;
ALTER TABLE dsy_region_sales_target DROP CONSTRAINT rel_dsy_region_sales_target_1;

ALTER TABLE dcu_customer_selection DROP CONSTRAINT rel_dcu_customer_selection_1;
ALTER TABLE dcu_customer_selection DROP CONSTRAINT rel_dcu_customer_selection_2;
ALTER TABLE dcu_customer_selection_member DROP CONSTRAINT rel_dcu_customer_selection_member_3;
ALTER TABLE dcu_customer_selection_member DROP CONSTRAINT rel_dcu_customer_selection_member_2;
ALTER TABLE dcu_customer_selection_member DROP CONSTRAINT rel_dcu_customer_selection_member_1;

ALTER TABLE dsy_news_user_role DROP CONSTRAINT rel_dsy_news_user_role_2;
ALTER TABLE dsy_news_user_role DROP CONSTRAINT rel_dsy_news_user_role_1;
ALTER TABLE dsy_news_document DROP CONSTRAINT rel_dsy_news_document_2;
ALTER TABLE dsy_news_document DROP CONSTRAINT rel_dsy_news_document_1;
ALTER TABLE dsy_news DROP CONSTRAINT rel_dsy_news_1;

DROP VIEW v_news_for_grid;
DROP VIEW v_customer_user_for_grid;
DROP VIEW v_customer_selection_member_for_grid;
DROP VIEW v_customer_selection_for_grid;


DROP INDEX idx_dpr_protocol_operation_descriptor_message_1;
DROP INDEX uidx_dpr_protocol_operation_descriptor_message_1;


DROP TRIGGER tu_dpr_protocol_operation_descriptor_leaser ON dpr_protocol_operation_descriptor_leaser;
DROP TRIGGER ti_dpr_protocol_operation_descriptor_leaser ON dpr_protocol_operation_descriptor_leaser;

DROP INDEX idx_dpr_protocol_operation_descriptor_leaser_2;
DROP INDEX idx_dpr_protocol_operation_descriptor_leaser_1;


ALTER TABLE dpr_protocol_operation_descriptor_leaser DROP CONSTRAINT ak_dpr_protocol_operation_descriptor_leaser_1;
ALTER TABLE dpr_protocol_operation_descriptor_leaser DROP CONSTRAINT pk_dpr_protocol_operation_descriptor_leaser;


DROP TRIGGER tu_dpr_protocol_operation_descriptor_dealer ON dpr_protocol_operation_descriptor_dealer;
DROP TRIGGER ti_dpr_protocol_operation_descriptor_dealer ON dpr_protocol_operation_descriptor_dealer;

DROP INDEX idx_dpr_protocol_operation_descriptor_dealer_2;
DROP INDEX idx_dpr_protocol_operation_descriptor_dealer_1;

ALTER TABLE dpr_protocol_operation_descriptor_dealer DROP CONSTRAINT ak_dpr_protocol_operation_descriptor_dealer_1;
ALTER TABLE dpr_protocol_operation_descriptor_dealer DROP CONSTRAINT pk_dpr_protocol_operation_descriptor_dealer;


DROP TRIGGER tu_dpr_protocol_operation_descriptor_promo_code ON dpr_protocol_operation_descriptor_promo_code;
DROP TRIGGER ti_dpr_protocol_operation_descriptor_promo_code ON dpr_protocol_operation_descriptor_promo_code;

DROP INDEX idx_dpr_protocol_operation_descriptor_promo_code_2;
DROP INDEX idx_dpr_protocol_operation_descriptor_promo_code_1;

ALTER TABLE dpr_protocol_operation_descriptor_promo_code DROP CONSTRAINT ak_dpr_protocol_operation_descriptor_promo_code_1;
ALTER TABLE dpr_protocol_operation_descriptor_promo_code DROP CONSTRAINT pk_dpr_protocol_operation_descriptor_promo_code;


ALTER TABLE ONLY dpr_protocol_operation_descriptor DROP CONSTRAINT check_dpr_protocol_operation_descriptor_1;

DROP TRIGGER tu_dpr_protocol_operation_descriptor ON dpr_protocol_operation_descriptor;
DROP TRIGGER ti_dpr_protocol_operation_descriptor ON dpr_protocol_operation_descriptor;

DROP INDEX idx_dpr_protocol_operation_descriptor_6;
DROP INDEX idx_dpr_protocol_operation_descriptor_5;
DROP INDEX idx_dpr_protocol_operation_descriptor_4;
DROP INDEX idx_dpr_protocol_operation_descriptor_3;
DROP INDEX idx_dpr_protocol_operation_descriptor_2;
DROP INDEX idx_dpr_protocol_operation_descriptor_1;

ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT pk_dpr_protocol_operation_descriptor;


DROP TRIGGER tu_dpr_protocol_type_report ON dpr_protocol_type_report;
DROP TRIGGER ti_dpr_protocol_type_report ON dpr_protocol_type_report;
DROP INDEX idx_dpr_protocol_type_report_1;
ALTER TABLE dpr_protocol_type_report DROP CONSTRAINT ak_dpr_protocol_type_report_1;
ALTER TABLE dpr_protocol_type_report DROP CONSTRAINT pk_dpr_protocol_type_report;
DROP TABLE dpr_protocol_type_report;

DROP TRIGGER tu_dcu_customer_sales_target ON dcu_customer_sales_target;
DROP TRIGGER ti_dcu_customer_sales_target ON dcu_customer_sales_target;
DROP INDEX idx_dcu_customer_sales_target_1;
ALTER TABLE dcu_customer_sales_target DROP CONSTRAINT ak_dcu_customer_sales_target_1;
ALTER TABLE dcu_customer_sales_target DROP CONSTRAINT pk_dcu_customer_sales_target;
DROP TABLE dcu_customer_sales_target;

DROP TRIGGER tu_dsy_system_contact_person ON dsy_system_contact_person;
DROP TRIGGER ti_dsy_system_contact_person ON dsy_system_contact_person;
DROP INDEX idx_dsy_system_contact_person_1;
DROP INDEX idx_dsy_system_contact_person_2;
ALTER TABLE dsy_system_contact_person DROP CONSTRAINT pk_dsy_system_contact_person;
DROP TABLE dsy_system_contact_person;

ALTER TABLE ONLY dcu_customer_user DROP CONSTRAINT check_dcu_customer_user_1;
DROP TRIGGER tu_dcu_customer_user ON dcu_customer_user;
DROP TRIGGER ti_dcu_customer_user ON dcu_customer_user;
DROP INDEX idx_dcu_customer_user_5;
DROP INDEX idx_dcu_customer_user_4;
DROP INDEX idx_dcu_customer_user_3;
DROP INDEX idx_dcu_customer_user_2;
DROP INDEX idx_dcu_customer_user_1;
ALTER TABLE dcu_customer_user DROP CONSTRAINT ak_dcu_customer_user_1;
ALTER TABLE dcu_customer_user DROP CONSTRAINT pk_dcu_customer_user;
DROP TABLE dcu_customer_user;

DROP TRIGGER tu_dcu_customer_selection_member ON dcu_customer_selection_member;
DROP TRIGGER ti_dcu_customer_selection_member ON dcu_customer_selection_member;
DROP INDEX uidx_dcu_customer_selection_member_1;
DROP INDEX idx_dcu_customer_selection_member_3;
DROP INDEX idx_dcu_customer_selection_member_2;
DROP INDEX idx_dcu_customer_selection_member_1;
ALTER TABLE dcu_customer_selection_member DROP CONSTRAINT pk_dcu_customer_selection_member;
DROP TABLE dcu_customer_selection_member;

DROP TRIGGER tu_dcu_customer_selection ON dcu_customer_selection;
DROP TRIGGER ti_dcu_customer_selection ON dcu_customer_selection;
DROP INDEX idx_dcu_customer_selection_1;
DROP INDEX idx_dcu_customer_selection_2;
ALTER TABLE dcu_customer_selection DROP CONSTRAINT ak_dcu_customer_selection_1;
ALTER TABLE dcu_customer_selection DROP CONSTRAINT pk_dcu_customer_selection;
DROP TABLE dcu_customer_selection;

DROP TRIGGER tu_dsy_region_sales_target ON dsy_region_sales_target;
DROP TRIGGER ti_dsy_region_sales_target ON dsy_region_sales_target;
DROP INDEX idx_dsy_region_sales_target_1;
ALTER TABLE dsy_region_sales_target DROP CONSTRAINT ak_dsy_region_sales_target_1;
ALTER TABLE dsy_region_sales_target DROP CONSTRAINT pk_dsy_region_sales_target;
DROP TABLE dsy_region_sales_target;

DROP TRIGGER tu_dpr_protocol_type_user_role ON dpr_protocol_type_user_role;
DROP TRIGGER ti_dpr_protocol_type_user_role ON dpr_protocol_type_user_role;
DROP INDEX idx_dpr_protocol_type_user_role_2;
DROP INDEX idx_dpr_protocol_type_user_role_1;
ALTER TABLE dpr_protocol_type_user_role DROP CONSTRAINT ak_dpr_protocol_type_user_role_1;
ALTER TABLE dpr_protocol_type_user_role DROP CONSTRAINT pk_dpr_protocol_type_user_role;
DROP TABLE dpr_protocol_type_user_role;

DROP TRIGGER tu_dsy_news_user_role ON dsy_news_user_role;
DROP TRIGGER ti_dsy_news_user_role ON dsy_news_user_role;
DROP INDEX idx_dsy_news_user_role_2;
DROP INDEX idx_dsy_news_user_role_1;
ALTER TABLE dsy_news_user_role DROP CONSTRAINT pk_dsy_news_user_role;
DROP TABLE dsy_news_user_role;

DROP TRIGGER tu_dsy_news_document ON dsy_news_document;
DROP TRIGGER ti_dsy_news_document ON dsy_news_document;
DROP INDEX idx_dsy_news_document_2;
DROP INDEX idx_dsy_news_document_1;
ALTER TABLE dsy_news_document DROP CONSTRAINT pk_dsy_news_document;
DROP TABLE dsy_news_document;

DROP TRIGGER tu_dsy_news ON dsy_news;
DROP TRIGGER ti_dsy_news ON dsy_news;
DROP INDEX idx_dsy_news_1;
ALTER TABLE dsy_news DROP CONSTRAINT pk_dsy_news;
DROP TABLE dsy_news;

ALTER SEQUENCE s_dpr_protocol_operation_descriptor_leaser RENAME TO s_dpr_protocol_creation_descriptor_leaser;
ALTER SEQUENCE s_dpr_protocol_operation_descriptor_dealer RENAME TO s_dpr_protocol_creation_descriptor_dealer;
ALTER SEQUENCE s_dpr_protocol_operation_descriptor_promo_code RENAME TO s_dpr_protocol_creation_descriptor_promo_code;
ALTER SEQUENCE s_dpr_protocol_operation_descriptor RENAME TO s_dpr_protocol_creation_descriptor;

DROP SEQUENCE s_dpr_protocol_type_report;
DROP SEQUENCE s_dcu_customer_sales_target;
DROP SEQUENCE s_dsy_system_contact_person;
DROP SEQUENCE s_dcu_customer_user;
DROP SEQUENCE s_dcu_customer_selection_member;
DROP SEQUENCE s_dcu_customer_selection;
DROP SEQUENCE s_dsy_region_sales_target;
DROP SEQUENCE s_dpr_protocol_type_user_role;
DROP SEQUENCE s_dsy_news_user_role;
DROP SEQUENCE s_dsy_news_document;
DROP SEQUENCE s_dsy_news;


CREATE SEQUENCE s_dpr_customer_protocol_mass_creation_market_mandant
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_customer_protocol_mass_creation_promo_code
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;



ALTER TABLE lsy_market ADD is_scoring_tool_protocol_solicitation_document_mandatory Boolean;
ALTER TABLE lsy_market ADD is_customer_protocol_mass_creation_supported Boolean;
ALTER TABLE lsy_market ADD is_default_discount_generated_in_protocol_solicitation Boolean;

begin transaction;

update lsy_market
set is_scoring_tool_protocol_solicitation_document_mandatory = false,
    is_customer_protocol_mass_creation_supported = false,
    is_default_discount_generated_in_protocol_solicitation = false;

commit;

ALTER TABLE lsy_market ALTER COLUMN is_scoring_tool_protocol_solicitation_document_mandatory SET NOT NULL;
ALTER TABLE lsy_market ALTER COLUMN is_customer_protocol_mass_creation_supported SET NOT NULL;
ALTER TABLE lsy_market ALTER COLUMN is_default_discount_generated_in_protocol_solicitation SET NOT NULL;

ALTER TABLE lsy_market ADD CONSTRAINT check_lsy_market_1 CHECK (is_protocol_management_supported = true or (is_customer_protocol_mass_creation_supported = false and is_default_discount_generated_in_protocol_solicitation = false));


ALTER TABLE dpr_protocol_operation_descriptor_message DROP CONSTRAINT check_dpr_protocol_operation_descriptor_message_2;

ALTER TABLE dpr_protocol_operation_descriptor_message RENAME COLUMN protocol_operation_descriptor_id TO protocol_creation_descriptor_id;

ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT check_dpr_protocol_operation_descriptor_message_2 CHECK ((protocol_creation_descriptor_id is not null and protocol_modification_descriptor_id is null) or
(protocol_creation_descriptor_id is null and protocol_modification_descriptor_id is not null));

CREATE UNIQUE INDEX uidx_dpr_protocol_operation_descriptor_message_1 ON dpr_protocol_operation_descriptor_message (protocol_creation_descriptor_id,sort_order)
  WHERE protocol_creation_descriptor_id is not null;

CREATE INDEX idx_dpr_protocol_operation_descriptor_message_1 ON dpr_protocol_operation_descriptor_message (protocol_creation_descriptor_id);



ALTER TABLE dpr_protocol_operation_descriptor RENAME TO dpr_protocol_creation_descriptor;
ALTER TABLE dpr_protocol_creation_descriptor RENAME COLUMN protocol_operation_descriptor_id TO protocol_creation_descriptor_id;
ALTER TABLE dpr_protocol_creation_descriptor RENAME COLUMN follow_up_protocol_operation_descriptor_id TO follow_up_protocol_creation_descriptor_id;

ALTER TABLE dpr_protocol_creation_descriptor ADD CONSTRAINT check_dpr_protocol_creation_descriptor_1 CHECK (kam_district_id is null or sales_area_id is null);

CREATE INDEX idx_dpr_protocol_creation_descriptor_1 ON dpr_protocol_creation_descriptor (protocol_mass_operation_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_2 ON dpr_protocol_creation_descriptor (customer_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_3 ON dpr_protocol_creation_descriptor (protocol_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_4 ON dpr_protocol_creation_descriptor (kam_district_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_5 ON dpr_protocol_creation_descriptor (sales_area_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_6 ON dpr_protocol_creation_descriptor (follow_up_protocol_creation_descriptor_id);

ALTER TABLE dpr_protocol_creation_descriptor ADD CONSTRAINT pk_dpr_protocol_creation_descriptor PRIMARY KEY (protocol_creation_descriptor_id);

CREATE TRIGGER ti_dpr_protocol_creation_descriptor
  BEFORE INSERT
  ON dpr_protocol_creation_descriptor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_creation_descriptor
  BEFORE UPDATE
  ON dpr_protocol_creation_descriptor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE dpr_protocol_operation_descriptor_promo_code RENAME TO dpr_protocol_creation_descriptor_promo_code;

ALTER TABLE dpr_protocol_creation_descriptor_promo_code RENAME COLUMN protocol_operation_descriptor_promo_code_id TO protocol_creation_descriptor_promo_code_id;
ALTER TABLE dpr_protocol_creation_descriptor_promo_code RENAME COLUMN protocol_operation_descriptor_id TO protocol_creation_descriptor_id;

CREATE INDEX idx_dpr_protocol_creation_descriptor_promo_code_1 ON dpr_protocol_creation_descriptor_promo_code (protocol_creation_descriptor_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_promo_code_2 ON dpr_protocol_creation_descriptor_promo_code (promo_code_id);

ALTER TABLE dpr_protocol_creation_descriptor_promo_code ADD CONSTRAINT pk_dpr_protocol_creation_descriptor_promo_code PRIMARY KEY (protocol_creation_descriptor_promo_code_id);
ALTER TABLE dpr_protocol_creation_descriptor_promo_code ADD CONSTRAINT ak_dpr_protocol_creation_descriptor_promo_code_1 UNIQUE (protocol_creation_descriptor_id,promo_code);

CREATE TRIGGER ti_dpr_protocol_creation_descriptor_promo_code
  BEFORE INSERT
  ON dpr_protocol_creation_descriptor_promo_code
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_creation_descriptor_promo_code
  BEFORE UPDATE
  ON dpr_protocol_creation_descriptor_promo_code
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE dpr_protocol_operation_descriptor_dealer RENAME TO dpr_protocol_creation_descriptor_dealer;
ALTER TABLE dpr_protocol_creation_descriptor_dealer RENAME COLUMN protocol_operation_descriptor_dealer_id TO protocol_creation_descriptor_dealer_id;
ALTER TABLE dpr_protocol_creation_descriptor_dealer RENAME COLUMN protocol_operation_descriptor_id TO protocol_creation_descriptor_id;

CREATE INDEX idx_dpr_protocol_creation_descriptor_dealer_1 ON dpr_protocol_creation_descriptor_dealer (protocol_creation_descriptor_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_dealer_2 ON dpr_protocol_creation_descriptor_dealer (dealer_id);

ALTER TABLE dpr_protocol_creation_descriptor_dealer ADD CONSTRAINT pk_dpr_protocol_creation_descriptor_dealer PRIMARY KEY (protocol_creation_descriptor_dealer_id);
ALTER TABLE dpr_protocol_creation_descriptor_dealer ADD CONSTRAINT ak_dpr_protocol_creation_descriptor_dealer_1 UNIQUE (protocol_creation_descriptor_id,dealer_number);

CREATE TRIGGER ti_dpr_protocol_creation_descriptor_dealer
  BEFORE INSERT
  ON dpr_protocol_creation_descriptor_dealer
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_creation_descriptor_dealer
  BEFORE UPDATE
  ON dpr_protocol_creation_descriptor_dealer
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_operation_descriptor_leaser RENAME TO dpr_protocol_creation_descriptor_leaser;
ALTER TABLE dpr_protocol_creation_descriptor_leaser RENAME COLUMN protocol_operation_descriptor_leaser_id TO protocol_creation_descriptor_leaser_id;
ALTER TABLE dpr_protocol_creation_descriptor_leaser RENAME COLUMN protocol_operation_descriptor_id TO protocol_creation_descriptor_id;

CREATE INDEX idx_dpr_protocol_creation_descriptor_leaser_1 ON dpr_protocol_creation_descriptor_leaser (protocol_creation_descriptor_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_leaser_2 ON dpr_protocol_creation_descriptor_leaser (customer_id);

ALTER TABLE dpr_protocol_creation_descriptor_leaser ADD CONSTRAINT pk_dpr_protocol_creation_descriptor_leaser PRIMARY KEY (protocol_creation_descriptor_leaser_id);
ALTER TABLE dpr_protocol_creation_descriptor_leaser ADD CONSTRAINT ak_dpr_protocol_creation_descriptor_leaser_1 UNIQUE (protocol_creation_descriptor_id,customer_national_ident);

CREATE TRIGGER ti_dpr_protocol_creation_descriptor_leaser
  BEFORE INSERT
  ON dpr_protocol_creation_descriptor_leaser
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_creation_descriptor_leaser
  BEFORE UPDATE
  ON dpr_protocol_creation_descriptor_leaser
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_customer_protocol_mass_creation
(
  protocol_mass_operation_id Integer NOT NULL,
  customer_id Integer NOT NULL,
  valid_since Timestamp(3) NOT NULL,
  valid_until Timestamp(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;

CREATE INDEX uidx_dpr_customer_protocol_mass_creation_1 ON dpr_customer_protocol_mass_creation (protocol_mass_operation_id);

CREATE INDEX idx_dpr_customer_protocol_mass_creation_1 ON dpr_customer_protocol_mass_creation (customer_id);

ALTER TABLE dpr_customer_protocol_mass_creation ADD CONSTRAINT pk_dpr_customer_protocol_mass_creation PRIMARY KEY (protocol_mass_operation_id);

CREATE TRIGGER ti_dpr_customer_protocol_mass_creation
  BEFORE INSERT
  ON dpr_customer_protocol_mass_creation
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_customer_protocol_mass_creation
  BEFORE UPDATE
  ON dpr_customer_protocol_mass_creation
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_customer_protocol_mass_creation_market_mandant
(
  customer_protocol_mass_creation_market_mandant_id Integer NOT NULL,
  protocol_mass_operation_id Integer NOT NULL,
  market_mandant_id Integer NOT NULL,
  protocol_type_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_customer_protocol_mass_creation_market_mandant_1 ON dpr_customer_protocol_mass_creation_market_mandant (protocol_mass_operation_id);
CREATE INDEX idx_dpr_customer_protocol_mass_creation_market_mandant_2 ON dpr_customer_protocol_mass_creation_market_mandant (market_mandant_id);
CREATE INDEX idx_dpr_customer_protocol_mass_creation_market_mandant_3 ON dpr_customer_protocol_mass_creation_market_mandant (protocol_type_id);

ALTER TABLE dpr_customer_protocol_mass_creation_market_mandant ADD CONSTRAINT pk_dpr_customer_protocol_mass_creation_market_mandant PRIMARY KEY (customer_protocol_mass_creation_market_mandant_id);
ALTER TABLE dpr_customer_protocol_mass_creation_market_mandant ADD CONSTRAINT ak_dpr_customer_protocol_mass_creation_market_mandant_1 UNIQUE (protocol_mass_operation_id,market_mandant_id);

CREATE TRIGGER ti_dpr_customer_protocol_mass_creation_market_mandant
  BEFORE INSERT
  ON dpr_customer_protocol_mass_creation_market_mandant
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_customer_protocol_mass_creation_market_mandant
  BEFORE UPDATE
  ON dpr_customer_protocol_mass_creation_market_mandant
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_customer_protocol_mass_creation_promo_code
(
  customer_protocol_mass_creation_promo_code_id Integer NOT NULL,
  customer_protocol_mass_creation_market_mandant_id Integer NOT NULL,
  promo_code_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_customer_protocol_mass_creation_promo_code_1 ON dpr_customer_protocol_mass_creation_promo_code (customer_protocol_mass_creation_market_mandant_id);
CREATE INDEX idx_dpr_customer_protocol_mass_creation_promo_code_2 ON dpr_customer_protocol_mass_creation_promo_code (promo_code_id);

ALTER TABLE dpr_customer_protocol_mass_creation_promo_code ADD CONSTRAINT pk_dpr_customer_protocol_mass_creation_promo_code PRIMARY KEY (customer_protocol_mass_creation_promo_code_id);
ALTER TABLE dpr_customer_protocol_mass_creation_promo_code ADD CONSTRAINT ak_dpr_customer_protocol_mass_creation_promo_code_1 UNIQUE (customer_protocol_mass_creation_market_mandant_id,promo_code_id);

CREATE TRIGGER ti_dpr_customer_protocol_mass_creation_promo_code
  BEFORE INSERT
  ON dpr_customer_protocol_mass_creation_promo_code
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_customer_protocol_mass_creation_promo_code
  BEFORE UPDATE
  ON dpr_customer_protocol_mass_creation_promo_code
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE ONLY dpr_protocol_mass_operation DROP CONSTRAINT check_dpr_protocol_mass_operation_1;
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_1 CHECK ((market_id is not null and protocol_base_condition_id is null and operation_type in ('AL', 'TP', 'CC')) or
(market_id is null and protocol_base_condition_id is not null and operation_type in ('PC', 'PU'))
);


CREATE VIEW v_protocol_creation_descriptor_for_grid AS
  select 
    pod.protocol_creation_descriptor_id as protocol_creation_descriptor_id,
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
      from dpr_protocol_creation_descriptor_promo_code podpc       
      where podpc.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
     (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id)) as promo_codes,       
    coalesce(pod.protocol_dealer_access_type, p.dealer_access_type) as protocol_dealer_access_type, 
    coalesce(
     (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
      from dpr_protocol_creation_descriptor_dealer podd       
      where podd.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
     (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
      from dpr_protocol_dealer_access pda
           join dsy_dealer d on (d.dealer_id = pda.dealer_id)
      where pda.protocol_id = p.protocol_id and pda.is_particular_dealer = true and pda.is_deleted = false)) as dealer_numbers,
    coalesce(
     (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
      from dpr_protocol_creation_descriptor_leaser podl       
      where podl.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
     (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
      from dpr_protocol_leaser pl
           join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
           join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
      where pl.protocol_id = p.protocol_id and pl.is_deleted = false)) as leasers,
    case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id) then true else false end is_message,
    pod.execution_state as execution_state 
  
  from dpr_protocol_creation_descriptor pod
       left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
       left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;


CREATE VIEW v_protocol_operation_descriptor_for_grid AS
  select 
    pcd.protocol_creation_descriptor_id as protocol_creation_descriptor_id,
    pcd.protocol_mass_operation_id as protocol_mass_operation_id,
    pcd.operation_type as operation_type, 
    pcd.customer_id as customer_id,
    case when c.customer_id is not null then c.customer_national_ident else pcd.customer_national_ident end as customer_national_ident,  
    case when c.customer_id is not null then c.customer_legal_name else pcd.customer_name end as customer_name,
    p.protocol_id as protocol_id,
    p.protocol_code as protocol_code
  
  from dpr_protocol_creation_descriptor pcd
       left outer join dcu_customer c on (c.customer_id = pcd.customer_id)    
       left outer join dpr_protocol p on (p.protocol_id = pcd.protocol_id)
;



ALTER TABLE dpr_protocol_operation_descriptor_message
  ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_1
    FOREIGN KEY (protocol_creation_descriptor_id)
    REFERENCES dpr_protocol_creation_descriptor (protocol_creation_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_operation_descriptor_message
  ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_2
    FOREIGN KEY (resource_key_id)
    REFERENCES dre_resource_key (resource_key_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_operation_descriptor_message
  ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_3
    FOREIGN KEY (protocol_modification_descriptor_id)
    REFERENCES dpr_protocol_modification_descriptor (protocol_modification_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;



ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_2
    FOREIGN KEY (customer_id)
    REFERENCES dcu_customer (customer_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_3
    FOREIGN KEY (protocol_id)
    REFERENCES dpr_protocol (protocol_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_4
    FOREIGN KEY (kam_district_id)
    REFERENCES lsy_kam_district (kam_district_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_5
    FOREIGN KEY (sales_area_id)
    REFERENCES lsy_sales_area (sales_area_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_promo_code
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_promo_code_1
    FOREIGN KEY (protocol_creation_descriptor_id)
    REFERENCES dpr_protocol_creation_descriptor (protocol_creation_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_promo_code
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_promo_code_2
    FOREIGN KEY (promo_code_id)
    REFERENCES dpr_promo_code (promo_code_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_dealer
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_dealer_1
    FOREIGN KEY (protocol_creation_descriptor_id)
    REFERENCES dpr_protocol_creation_descriptor (protocol_creation_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_dealer
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_dealer_2
    FOREIGN KEY (dealer_id)
    REFERENCES dsy_dealer (dealer_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_leaser
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_leaser_1
    FOREIGN KEY (protocol_creation_descriptor_id)
    REFERENCES dpr_protocol_creation_descriptor (protocol_creation_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor_leaser
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_leaser_2
    FOREIGN KEY (customer_id)
    REFERENCES dcu_customer (customer_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_6
    FOREIGN KEY (follow_up_protocol_creation_descriptor_id)
    REFERENCES dpr_protocol_creation_descriptor (protocol_creation_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_2
    FOREIGN KEY (customer_id)
    REFERENCES dcu_customer (customer_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation_market_mandant
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_market_mandant_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_customer_protocol_mass_creation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation_market_mandant
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_market_mandant_2
    FOREIGN KEY (market_mandant_id)
    REFERENCES lsy_market_mandant (market_mandant_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation_promo_code
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_promo_code_1
    FOREIGN KEY (customer_protocol_mass_creation_market_mandant_id)
    REFERENCES dpr_customer_protocol_mass_creation_market_mandant (customer_protocol_mass_creation_market_mandant_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation_promo_code
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_promo_code_2
    FOREIGN KEY (promo_code_id)
    REFERENCES dpr_promo_code (promo_code_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_customer_protocol_mass_creation_market_mandant
  ADD CONSTRAINT rel_dpr_customer_protocol_mass_creation_market_mandant_3
    FOREIGN KEY (protocol_type_id)
    REFERENCES dpr_protocol_type (protocol_type_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

