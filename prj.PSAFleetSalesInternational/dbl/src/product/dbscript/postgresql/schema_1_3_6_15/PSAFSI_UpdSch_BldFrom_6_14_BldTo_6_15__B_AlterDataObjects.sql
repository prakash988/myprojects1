/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dfa_financial_approval_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_document_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_authorization
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lfa_financial_approval_customer_category_relation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_authorization_ranking_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dfa_financial_approval DROP COLUMN is_f2m;

ALTER TABLE dfa_financial_approval ADD COLUMN financing_type Character(1) NOT NULL
        CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F'));


ALTER TABLE dfa_financial_approval 
 ADD COLUMN buyback_type Character(1) NOT NULL
        CONSTRAINT ninancial_approval_buyback_type_check CHECK (buyback_type in ('N', 'B', 'N')),
 ADD COLUMN average_monthly_holding_cost Numeric(10,2) NOT NULL,
 ADD COLUMN is_late_payment_penalty Boolean NOT NULL,
 ADD COLUMN is_payment_terms Boolean NOT NULL,
 ADD COLUMN scheduled_delivery_since Timestamp(3) NOT NULL,
 ADD COLUMN scheduled_delivery_until Timestamp(3) NOT NULL,
 ADD COLUMN maximal_mileage Integer,
 ADD COLUMN minimal_retention_in_months Integer,
 ADD COLUMN market_type Character(1) NOT NULL
        CONSTRAINT financial_approval_market_type_check CHECK (market_type in ('R', 'C')),
 ADD COLUMN is_corporate_customer Boolean NOT NULL,
 ADD COLUMN total_customer_inventory Integer,
 ADD COLUMN share_per_brand_in_percentage Numeric(5,2),
 ADD COLUMN is_delivered_from_inventory Boolean NOT NULL,
 ADD COLUMN is_decrease_of_cars Boolean NOT NULL,
 ADD COLUMN created_by Integer NOT NULL,
 ADD COLUMN created_at Timestamp(3) NOT NULL,
 ADD COLUMN changed_by Integer NOT NULL,
 ADD COLUMN changed_at Timestamp(3) NOT NULL;
 
ALTER TABLE dfa_financial_approval  
  ADD CONSTRAINT check_dfa_financial_approval_2 CHECK ((financing_type = 'C' and additional_f2m_margin is null) or
(financing_type = 'F' and additional_f2m_margin is not null));

CREATE INDEX idx_dfa_financial_approval_9 ON dfa_financial_approval (created_by);
CREATE INDEX idx_dfa_financial_approval_10 ON dfa_financial_approval (changed_by);


ALTER TABLE dfa_financial_approval_request
 ADD COLUMN changed_by Integer NOT NULL,
 ADD COLUMN changed_at Timestamp(3) NOT NULL;

CREATE INDEX idx_dfa_financial_approval_request_4 ON dfa_financial_approval_request (changed_by);


ALTER TABLE dfa_financial_approval_request_message 
 ADD COLUMN created_by_authorization_group Integer NOT NULL;

CREATE INDEX idx_dfa_financial_approval_request_message_3 ON dfa_financial_approval_request_message (created_by_authorization_group);



CREATE TABLE dfa_financial_approval_document(
 financial_approval_document_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 financial_approval_document_type_id Integer NOT NULL,
 document_id Integer NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_document_1 ON dfa_financial_approval_document (financial_approval_id)
;

CREATE INDEX idx_dfa_financial_approval_document_2 ON dfa_financial_approval_document (financial_approval_document_type_id)
;

CREATE INDEX idx_dfa_financial_approval_document_3 ON dfa_financial_approval_document (document_id)
;

CREATE INDEX idx_dfa_financial_approval_document_4 ON dfa_financial_approval_document (created_by)
;

ALTER TABLE dfa_financial_approval_document ADD CONSTRAINT pk_dfa_financial_approval_document PRIMARY KEY (financial_approval_document_id)
;

CREATE TRIGGER ti_dfa_financial_approval_document
  BEFORE INSERT
  ON dfa_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_document
  BEFORE UPDATE
  ON dfa_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_document_type(
 financial_approval_document_type_id Integer NOT NULL,
 document_type_name Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dfa_financial_approval_document_type ADD CONSTRAINT pk_dfa_financial_approval_document_type PRIMARY KEY (financial_approval_document_type_id)
;

CREATE TRIGGER ti_dfa_financial_approval_document_type
  BEFORE INSERT
  ON dfa_financial_approval_document_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_document_type
  BEFORE UPDATE
  ON dfa_financial_approval_document_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization(
 financial_approval_authorization_id Integer NOT NULL,
 financial_approval_authorization_ranking_group_id Integer NOT NULL,
 financial_approval_authorization_group_id Integer NOT NULL,
 authorization_type Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_type_check CHECK (authorization_type in ('O', 'V')),
 authorization_state Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_state_check CHECK (authorization_state in ('N', 'P', 'A', 'R', 'E')),
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 comment Text,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_authorization_1 CHECK (authorization_type = 'O' or authorization_state <> 'E')
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_1 ON dfa_financial_approval_authorization (financial_approval_authorization_ranking_group_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_2 ON dfa_financial_approval_authorization (financial_approval_authorization_group_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_3 ON dfa_financial_approval_authorization (changed_by)
;

ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT pk_dfa_financial_approval_authorization PRIMARY KEY (financial_approval_authorization_id)
;

ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT ak_dfa_financial_approval_authorization_1 UNIQUE (financial_approval_authorization_ranking_group_id,financial_approval_authorization_group_id)
;

ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT ak_dfa_financial_approval_authorization_2 UNIQUE (financial_approval_authorization_ranking_group_id,sort_order)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization
  BEFORE INSERT
  ON dfa_financial_approval_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization
  BEFORE UPDATE
  ON dfa_financial_approval_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lfa_financial_approval_customer_category_relation(
 financial_approval_customer_category_relation_id Integer NOT NULL,
 financial_approval_customer_category_id Integer NOT NULL,
 customer_business_type_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lfa_financial_approval_customer_category_relation_1 ON lfa_financial_approval_customer_category_relation (financial_approval_customer_category_id)
;

CREATE INDEX idx_lfa_financial_approval_customer_category_relation_2 ON lfa_financial_approval_customer_category_relation (customer_business_type_id)
;

ALTER TABLE lfa_financial_approval_customer_category_relation ADD CONSTRAINT pk_lfa_financial_approval_customer_category_relation PRIMARY KEY (financial_approval_customer_category_relation_id)
;

ALTER TABLE lfa_financial_approval_customer_category_relation ADD CONSTRAINT ak_lfa_financial_approval_customer_category_relation_1 UNIQUE (financial_approval_customer_category_id,customer_business_type_id)
;

CREATE TRIGGER ti_lfa_financial_approval_customer_category_relation
  BEFORE INSERT
  ON lfa_financial_approval_customer_category_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lfa_financial_approval_customer_category_relation
  BEFORE UPDATE
  ON lfa_financial_approval_customer_category_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_authorization_ranking_group(
 financial_approval_authorization_ranking_group_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 ranking Integer NOT NULL,
 authorization_level Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_level_check CHECK (authorization_level in ('N', 'I')),
 authorization_state Character(1) NOT NULL
        CONSTRAINT financial_approval_authorization_state_check CHECK (authorization_state in ('N', 'P', 'A', 'R', 'E')),
 validation_started_at Timestamp(3),
 validation_finished_at Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_authorization_ranking_group_1 CHECK ((authorization_state = 'N' and validation_started_at is null and validation_finished_at is null) or
(authorization_state = 'P' and validation_started_at is not null and validation_finished_at is null) or
(authorization_state in ('A', 'R') and validation_started_at is not null and validation_finished_at is not null) )
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_ranking_group_1 ON dfa_financial_approval_authorization_ranking_group (financial_approval_id)
;

ALTER TABLE dfa_financial_approval_authorization_ranking_group ADD CONSTRAINT pk_dfa_financial_approval_authorization_ranking_group PRIMARY KEY (financial_approval_authorization_ranking_group_id)
;

ALTER TABLE dfa_financial_approval_authorization_ranking_group ADD CONSTRAINT ak_dfa_financial_approval_authorization_ranking_group_1 UNIQUE (financial_approval_id,ranking)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_ranking_group
  BEFORE INSERT
  ON dfa_financial_approval_authorization_ranking_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_ranking_group
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_ranking_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_authorization_for_grid
 AS
select
  faa.financial_approval_authorization_id as financial_approval_authorization_id,
  faarg.financial_approval_id as financial_approval_id,    
  faarg.ranking as ranking,
  faag.authorization_group_name as authorization_group_name,
  faarg.authorization_level as authorization_level,          
  faa.authorization_type as authorization_type, 
  faa.authorization_state as authorization_state,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  faa.changed_at as changed_at,
  faa.comment as comment,    
  faa.sort_order as sort_order
     
from dfa_financial_approval_authorization faa
     join dfa_financial_approval_authorization_ranking_group faarg on (faarg.financial_approval_authorization_ranking_group_id = faa.financial_approval_authorization_ranking_group_id)
     join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = faa.financial_approval_authorization_group_id)
     join dsy_user chu on (chu.user_id = faa.changed_by)
;


DROP VIEW v_financial_approval_for_grid
;
CREATE VIEW v_financial_approval_for_grid
 AS
select 
  fa.financial_approval_id as financial_approval_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  c.customer_id as customer_id,
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  facc.customer_category_name as customer_category_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  coalesce(ps.profitability_study_code, fa.profitability_study_code) as profitability_study_code,  
  ps.created_at as profitability_study_created_at,
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fadt.deal_type_name as deal_type_name,       
  fa.buyback_type as buyback_type, 
  false as is_international
     
from dfa_financial_approval fa
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = fa.profitability_study_id)         
     left outer join dpr_protocol p on (p.protocol_id = ps.protocol_id)
     left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
     join lsy_market_mandant mm on (mm.market_mandant_id = coalesce(pt.market_mandant_id, fa.market_mandant_id))  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dcu_customer c on (c.customer_id = coalesce(p.customer_id, fa.customer_id))  
     join dsy_user ru on (ru.user_id = fa.responsible_user_id)
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join lfa_financial_approval_deal_type fadt on (fadt.financial_approval_deal_type_id = fa.financial_approval_deal_type_id)
;



DROP VIEW v_financial_approval_request_for_grid
;
CREATE VIEW v_financial_approval_request_for_grid
 AS
select 
  far.financial_approval_request_id as financial_approval_request_id,
  far.financial_approval_id as financial_approval_id,
  fart.request_type_name as request_type_name,
  far.subject as subject,  
  (select string_agg(faag.authorization_group_name, ', ' order by faag.authorization_group_name)
   from dfa_financial_approval_request_authorization_group farag       
        join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = farag.financial_approval_authorization_group_id) 
   where farag.financial_approval_request_id = far.financial_approval_request_id) as financial_approval_authorization_groups,
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  far.created_at as created_at,
  resolveDisplayName(ch.first_name, ch.last_name) as changed_by_user_name,
  far.changed_at as changed_at
    
from dfa_financial_approval_request far
     join dfa_financial_approval_request_type fart on (fart.financial_approval_request_type_id = far.financial_approval_request_type_id)
     join dsy_user cu on (cu.user_id = far.created_by)
     join dsy_user ch on (ch.user_id = far.changed_by)
;



ALTER TABLE dfa_financial_approval_document ADD CONSTRAINT rel_dfa_financial_approval_document_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_document ADD CONSTRAINT rel_dfa_financial_approval_document_2 FOREIGN KEY (financial_approval_document_type_id) REFERENCES dfa_financial_approval_document_type (financial_approval_document_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_document ADD CONSTRAINT rel_dfa_financial_approval_document_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_document ADD CONSTRAINT rel_dfa_financial_approval_document_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_9 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_10 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_message ADD CONSTRAINT rel_dfa_financial_approval_request_message_3 FOREIGN KEY (created_by_authorization_group) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT rel_dfa_financial_approval_request_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT rel_dfa_financial_approval_authorization_2 FOREIGN KEY (financial_approval_authorization_group_id) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT rel_dfa_financial_approval_authorization_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lfa_financial_approval_customer_category_relation ADD CONSTRAINT rel_lfa_financial_approval_customer_category_relation_1 FOREIGN KEY (financial_approval_customer_category_id) REFERENCES lfa_financial_approval_customer_category (financial_approval_customer_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lfa_financial_approval_customer_category_relation ADD CONSTRAINT rel_lfa_financial_approval_customer_category_relation_2 FOREIGN KEY (customer_business_type_id) REFERENCES lcu_customer_business_type (customer_business_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_ranking_group ADD CONSTRAINT rel_dfa_financial_approval_authorization_ranking_group_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization ADD CONSTRAINT rel_dfa_financial_approval_authorization_1 FOREIGN KEY (financial_approval_authorization_ranking_group_id) REFERENCES dfa_financial_approval_authorization_ranking_group (financial_approval_authorization_ranking_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
