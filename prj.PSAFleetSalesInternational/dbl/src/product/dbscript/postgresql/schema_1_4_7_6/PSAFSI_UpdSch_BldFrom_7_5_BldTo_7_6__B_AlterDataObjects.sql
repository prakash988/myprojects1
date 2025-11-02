/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_notification DROP CONSTRAINT rel_dfa_financial_approval_notification_3;
DROP INDEX idx_dfa_financial_approval_notification_3;

ALTER TABLE dfa_financial_approval_notification
  DROP COLUMN sent_by
;


DROP SEQUENCE s_epr_external_opportunity
;

CREATE SEQUENCE s_dfa_financial_approval_tooltip
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dfa_financial_approval DROP COLUMN is_corporate_customer;

ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_ratio SET DATA TYPE Numeric(6,2);

ALTER TABLE dfa_financial_approval ADD COLUMN gross_profit_gap Numeric(10,2);

begin transaction;

update dfa_financial_approval 
set gross_profit_gap = 0;

commit;

ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_gap SET NOT NULL;


CREATE TABLE dfa_financial_approval_tooltip(
 financial_approval_tooltip_id Integer NOT NULL,
 financial_approval_field_type Character varying(30) NOT NULL,
 tooltip Text NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_tooltip_1 ON dfa_financial_approval_tooltip (created_by)
;

CREATE INDEX idx_dfa_financial_approval_tooltip_2 ON dfa_financial_approval_tooltip (changed_by)
;

ALTER TABLE dfa_financial_approval_tooltip ADD CONSTRAINT pk_dfa_financial_approval_tooltip PRIMARY KEY (financial_approval_tooltip_id)
;

ALTER TABLE dfa_financial_approval_tooltip ADD CONSTRAINT ak_dfa_financial_approval_tooltip_1 UNIQUE (financial_approval_field_type)
;

CREATE TRIGGER ti_dfa_financial_approval_tooltip
  BEFORE INSERT
  ON dfa_financial_approval_tooltip
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_tooltip
  BEFORE UPDATE
  ON dfa_financial_approval_tooltip
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_tooltip_for_grid
 AS
select
  fat.financial_approval_tooltip_id as financial_approval_tooltip_id,
  fat.financial_approval_field_type as financial_approval_field_type,
  fat.tooltip as tooltip,            
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fat.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fat.changed_at as changed_at
 
 from dfa_financial_approval_tooltip fat  
      join dsy_user cru on (cru.user_id = fat.created_by)
      join dsy_user chu on (chu.user_id = fat.changed_by)
;


ALTER TABLE dfa_financial_approval_tooltip ADD CONSTRAINT rel_dfa_financial_approval_tooltip_1 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_tooltip ADD CONSTRAINT rel_dfa_financial_approval_tooltip_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
