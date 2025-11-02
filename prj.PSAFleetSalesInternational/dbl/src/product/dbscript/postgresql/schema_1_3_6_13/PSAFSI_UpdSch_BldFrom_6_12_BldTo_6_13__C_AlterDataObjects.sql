/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dfa_financial_approval
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_process_template
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lfa_financial_approval_authorization_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_request_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_request
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_request_message
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_request_message_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_request_authorization_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



CREATE TABLE dfa_financial_approval(
 financial_approval_id Integer NOT NULL,
 customer_id Integer,
 market_mandant_id Integer,
 profitability_study_id Integer,
 financial_approval_process_template_id Integer,
 responsible_user_id Integer NOT NULL,
 financial_approval_state Character(1) NOT NULL
        CONSTRAINT financial_approval_state_check CHECK (financial_approval_state in ('P', 'R', 'A', 'C', 'E')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_1 CHECK ((customer_id is not null and market_mandant_id is not null and profitability_study_id is null) or
(customer_id is null and market_mandant_id is null and profitability_study_id is not null)
)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_1 ON dfa_financial_approval (customer_id)
;

CREATE INDEX idx_dfa_financial_approval_2 ON dfa_financial_approval (market_mandant_id)
;

CREATE INDEX idx_dfa_financial_approval_3 ON dfa_financial_approval (profitability_study_id)
;

CREATE INDEX idx_dfa_financial_approval_4 ON dfa_financial_approval (financial_approval_process_template_id)
;

CREATE INDEX idx_dfa_financial_approval_5 ON dfa_financial_approval (responsible_user_id)
;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT pk_dfa_financial_approval PRIMARY KEY (financial_approval_id)
;

CREATE TRIGGER ti_dfa_financial_approval
  BEFORE INSERT
  ON dfa_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval
  BEFORE UPDATE
  ON dfa_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_process_template(
 financial_approval_process_template_id Integer NOT NULL,
 template_name Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dfa_financial_approval_process_template ADD CONSTRAINT pk_dfa_financial_approval_process_template PRIMARY KEY (financial_approval_process_template_id)
;

CREATE TRIGGER ti_dfa_financial_approval_process_template
  BEFORE INSERT
  ON dfa_financial_approval_process_template
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_process_template
  BEFORE UPDATE
  ON dfa_financial_approval_process_template
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lfa_financial_approval_authorization_group(
 financial_approval_authorization_group_id Integer NOT NULL,
 authorization_group_name Character varying(100) NOT NULL,
 user_role_def_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lfa_financial_approval_authorization_group_1 ON lfa_financial_approval_authorization_group (user_role_def_id)
;

ALTER TABLE lfa_financial_approval_authorization_group ADD CONSTRAINT pk_lfa_financial_approval_authorization_group PRIMARY KEY (financial_approval_authorization_group_id)
;

ALTER TABLE lfa_financial_approval_authorization_group ADD CONSTRAINT ak_lfa_financial_approval_authorization_group_1 UNIQUE (authorization_group_name)
;

CREATE TRIGGER ti_lfa_financial_approval_authorization_group
  BEFORE INSERT
  ON lfa_financial_approval_authorization_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lfa_financial_approval_authorization_group
  BEFORE UPDATE
  ON lfa_financial_approval_authorization_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_request_type(
 financial_approval_request_type_id Integer NOT NULL,
 request_type_name Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dfa_financial_approval_request_type ADD CONSTRAINT pk_dfa_financial_approval_request_type PRIMARY KEY (financial_approval_request_type_id)
;

ALTER TABLE dfa_financial_approval_request_type ADD CONSTRAINT ak_dfa_financial_approval_request_type_1 UNIQUE (request_type_name)
;

CREATE TRIGGER ti_dfa_financial_approval_request_type
  BEFORE INSERT
  ON dfa_financial_approval_request_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_request_type
  BEFORE UPDATE
  ON dfa_financial_approval_request_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_request(
 financial_approval_request_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 financial_approval_request_type_id Integer NOT NULL,
 subject Character varying(200) NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_request_1 ON dfa_financial_approval_request (financial_approval_id)
;

CREATE INDEX idx_dfa_financial_approval_request_2 ON dfa_financial_approval_request (financial_approval_request_type_id)
;

CREATE INDEX idx_dfa_financial_approval_request_3 ON dfa_financial_approval_request (created_by)
;

ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT pk_dfa_financial_approval_request PRIMARY KEY (financial_approval_request_id)
;

ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT ak_dfa_financial_approval_request_1 UNIQUE (financial_approval_id,financial_approval_request_type_id,subject)
;

CREATE TRIGGER ti_dfa_financial_approval_request
  BEFORE INSERT
  ON dfa_financial_approval_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_request
  BEFORE UPDATE
  ON dfa_financial_approval_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_request_message(
 financial_approval_request_message_id Integer NOT NULL,
 financial_approval_request_id Integer NOT NULL,
 message Text NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_request_message_1 ON dfa_financial_approval_request_message (financial_approval_request_id)
;

CREATE INDEX idx_dfa_financial_approval_request_message_2 ON dfa_financial_approval_request_message (created_by)
;

ALTER TABLE dfa_financial_approval_request_message ADD CONSTRAINT pk_dfa_financial_approval_request_message PRIMARY KEY (financial_approval_request_message_id)
;

CREATE TRIGGER ti_dfa_financial_approval_request_message
  BEFORE INSERT
  ON dfa_financial_approval_request_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_request_message
  BEFORE UPDATE
  ON dfa_financial_approval_request_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_request_message_document(
 financial_approval_request_message_document_id Integer NOT NULL,
 financial_approval_request_message_id Integer NOT NULL,
 document_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_request_message_document_1 ON dfa_financial_approval_request_message_document (financial_approval_request_message_id)
;

CREATE INDEX idx_dfa_financial_approval_request_message_document_2 ON dfa_financial_approval_request_message_document (document_id)
;

ALTER TABLE dfa_financial_approval_request_message_document ADD CONSTRAINT pk_dfa_financial_approval_request_message_document PRIMARY KEY (financial_approval_request_message_document_id)
;

ALTER TABLE dfa_financial_approval_request_message_document ADD CONSTRAINT ak_dfa_financial_approval_request_message_document_1 UNIQUE (financial_approval_request_message_id,document_id)
;

CREATE TRIGGER ti_dfa_financial_approval_request_message_document
  BEFORE INSERT
  ON dfa_financial_approval_request_message_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_request_message_document
  BEFORE UPDATE
  ON dfa_financial_approval_request_message_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_request_authorization_group(
 financial_approval_request_authorization_group_id Integer NOT NULL,
 financial_approval_request_id Integer NOT NULL,
 financial_approval_authorization_group_id Integer NOT NULL,
 is_creator Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_request_authorization_group_1 ON dfa_financial_approval_request_authorization_group (financial_approval_request_id)
;

CREATE INDEX idx_dfa_financial_approval_request_authorization_group_2 ON dfa_financial_approval_request_authorization_group (financial_approval_authorization_group_id)
;

ALTER TABLE dfa_financial_approval_request_authorization_group ADD CONSTRAINT pk_dfa_financial_approval_request_authorization_group PRIMARY KEY (financial_approval_request_authorization_group_id)
;

ALTER TABLE dfa_financial_approval_request_authorization_group ADD CONSTRAINT ak_dfa_financial_approval_request_authorization_group_1 UNIQUE (financial_approval_request_id,financial_approval_authorization_group_id,is_creator)
;

CREATE TRIGGER ti_dfa_financial_approval_request_authorization_group
  BEFORE INSERT
  ON dfa_financial_approval_request_authorization_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_request_authorization_group
  BEFORE UPDATE
  ON dfa_financial_approval_request_authorization_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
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
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  ps.profitability_study_code as profitability_study_code,   
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name
     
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

;

CREATE VIEW v_financial_approval_request_for_grid
 AS
select 
  far.financial_approval_request_id as financial_approval_request_id,
  far.financial_approval_id as financial_approval_id,
  fart.request_type_name as request_type_name,
  far.subject as subject,  
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  far.created_at as created_at
    
from dfa_financial_approval_request far
     join dfa_financial_approval_request_type fart on (fart.financial_approval_request_type_id = far.financial_approval_request_type_id)
     join dsy_user cu on (cu.user_id = far.created_by)
     
;


ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_3 FOREIGN KEY (profitability_study_id) REFERENCES dpr_profitability_study (profitability_study_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_4 FOREIGN KEY (financial_approval_process_template_id) REFERENCES dfa_financial_approval_process_template (financial_approval_process_template_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT rel_dfa_financial_approval_5 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lfa_financial_approval_authorization_group ADD CONSTRAINT rel_lfa_financial_approval_authorization_group_1 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT rel_dfa_financial_approval_request_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT rel_dfa_financial_approval_request_2 FOREIGN KEY (financial_approval_request_type_id) REFERENCES dfa_financial_approval_request_type (financial_approval_request_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request ADD CONSTRAINT rel_dfa_financial_approval_request_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_message ADD CONSTRAINT rel_dfa_financial_approval_request_message_1 FOREIGN KEY (financial_approval_request_id) REFERENCES dfa_financial_approval_request (financial_approval_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_message ADD CONSTRAINT rel_dfa_financial_approval_request_message_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_message_document ADD CONSTRAINT rel_dfa_financial_approval_request_message_document_1 FOREIGN KEY (financial_approval_request_message_id) REFERENCES dfa_financial_approval_request_message (financial_approval_request_message_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_message_document ADD CONSTRAINT rel_dfa_financial_approval_request_message_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_authorization_group ADD CONSTRAINT rel_dfa_financial_approval_request_authorization_group_1 FOREIGN KEY (financial_approval_request_id) REFERENCES dfa_financial_approval_request (financial_approval_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_request_authorization_group ADD CONSTRAINT rel_dfa_financial_approval_request_authorization_group_2 FOREIGN KEY (financial_approval_authorization_group_id) REFERENCES lfa_financial_approval_authorization_group (financial_approval_authorization_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
