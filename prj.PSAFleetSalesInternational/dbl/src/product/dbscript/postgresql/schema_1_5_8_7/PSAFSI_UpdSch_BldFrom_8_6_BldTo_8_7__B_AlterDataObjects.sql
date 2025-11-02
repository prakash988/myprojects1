/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_efa_external_financial_approval_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval_document_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE efa_external_financial_approval_log(
 external_financial_approval_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_financial_approval_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_efa_external_financial_approval_log_1 ON efa_external_financial_approval_log (external_system_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_log_2 ON efa_external_financial_approval_log (external_financial_approval_id)
;

ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT pk_efa_external_financial_approval_log PRIMARY KEY (external_financial_approval_log_id)
;

ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT ak_efa_external_financial_approval_log_1 UNIQUE (external_system_log_id,external_financial_approval_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_log
  BEFORE INSERT
  ON efa_external_financial_approval_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_log
  BEFORE UPDATE
  ON efa_external_financial_approval_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval(
 external_financial_approval_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 market_mandant_id Integer,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_efa_external_financial_approval_1 ON efa_external_financial_approval (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_efa_external_financial_approval_1 ON efa_external_financial_approval (external_system_id)
;

CREATE INDEX idx_efa_external_financial_approval_2 ON efa_external_financial_approval (financial_approval_id)
;

CREATE INDEX idx_efa_external_financial_approval_3 ON efa_external_financial_approval (last_external_export_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_4 ON efa_external_financial_approval (market_mandant_id)
;

ALTER TABLE efa_external_financial_approval ADD CONSTRAINT pk_efa_external_financial_approval PRIMARY KEY (external_financial_approval_id)
;

ALTER TABLE efa_external_financial_approval ADD CONSTRAINT ak_efa_external_financial_approval_1 UNIQUE (external_system_id,financial_approval_id)
;

CREATE TRIGGER ti_efa_external_financial_approval
  BEFORE INSERT
  ON efa_external_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval
  BEFORE UPDATE
  ON efa_external_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval_document(
 external_financial_approval_document_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 financial_approval_document_id Integer NOT NULL,
 market_mandant_id Integer,
 external_data_ident Character varying(50),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_efa_external_financial_approval_document_1 ON efa_external_financial_approval_document (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_efa_external_financial_approval_document_1 ON efa_external_financial_approval_document (external_system_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_2 ON efa_external_financial_approval_document (financial_approval_document_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_3 ON efa_external_financial_approval_document (last_external_export_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_4 ON efa_external_financial_approval_document (market_mandant_id)
;

ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT pk_efa_external_financial_approval_document PRIMARY KEY (external_financial_approval_document_id)
;

ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT ak_efa_external_financial_approval_document_1 UNIQUE (external_system_id,financial_approval_document_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_document
  BEFORE INSERT
  ON efa_external_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_document
  BEFORE UPDATE
  ON efa_external_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval_document_log(
 external_financial_approval_document_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_financial_approval_document_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_efa_external_financial_approval_document_log_1 ON efa_external_financial_approval_document_log (external_system_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_log_2 ON efa_external_financial_approval_document_log (external_financial_approval_document_id)
;

ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT pk_efa_external_financial_approval_document_log PRIMARY KEY (external_financial_approval_document_log_id)
;

ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT ak_efa_external_financial_approval_document_log_1 UNIQUE (external_system_log_id,external_financial_approval_document_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_document_log
  BEFORE INSERT
  ON efa_external_financial_approval_document_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_document_log
  BEFORE UPDATE
  ON efa_external_financial_approval_document_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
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
  fa.financial_approval_code as financial_approval_code,   
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fa.buyback_type as buyback_type, 
  fa.is_international_validation as is_international,
  case when fa.financial_approval_state = 'R' then null
       else (
	     select string_agg(fag.authorization_group_name, ', ' order by faa.sort_order) 
         from dfa_financial_approval_authorization_ranking_group faarg
              join dfa_financial_approval_authorization faa ON (faa.financial_approval_authorization_ranking_group_id = faarg.financial_approval_authorization_ranking_group_id)
	          join lfa_financial_approval_authorization_group fag ON (fag.financial_approval_authorization_group_id = faa.financial_approval_authorization_group_id)
         where faa.authorization_state = 'P' and fag.authorization_group_type = 'R' and faarg.financial_approval_id = fa.financial_approval_id
	   )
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
     join lsy_market_mandant mm on (mm.market_mandant_id = coalesce(pt.market_mandant_id, fa.market_mandant_id))  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dcu_customer c on (c.customer_id = coalesce(p.customer_id, fa.customer_id))  
     join dsy_user ru on (ru.user_id = fa.responsible_user_id)
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fa.financial_approval_type_version_id)
     left outer join dfa_financial_approval_type fat on (fat.financial_approval_type_id = fatv.financial_approval_type_id)
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join dsy_user cru on (cru.user_id = fa.created_by)
     join dsy_user chu on (chu.user_id = fa.changed_by)








;


ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_3 FOREIGN KEY (last_external_export_log_id) REFERENCES efa_external_financial_approval_log (external_financial_approval_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT rel_efa_external_financial_approval_log_2 FOREIGN KEY (external_financial_approval_id) REFERENCES efa_external_financial_approval (external_financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_2 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT rel_efa_external_financial_approval_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_3 FOREIGN KEY (last_external_export_log_id) REFERENCES efa_external_financial_approval_document_log (external_financial_approval_document_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT rel_efa_external_financial_approval_document_log_2 FOREIGN KEY (external_financial_approval_document_id) REFERENCES efa_external_financial_approval_document (external_financial_approval_document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_2 FOREIGN KEY (financial_approval_document_id) REFERENCES dfa_financial_approval_document (financial_approval_document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT rel_efa_external_financial_approval_document_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
