/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction DROP CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_2;
ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction DROP CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_3;
ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction DROP CONSTRAINT rel_dfa_financial_approval_type_authorization_volume_restrict_1;

ALTER TABLE ONLY dfa_financial_approval_type_authorization_volume_restriction DROP CONSTRAINT check_dfa_financial_approval_type_authorization_volume_rest_1;

DROP TRIGGER tu_dfa_financial_approval_type_authorization_volume_restriction ON dfa_financial_approval_type_authorization_volume_restriction;
DROP TRIGGER ti_dfa_financial_approval_type_authorization_volume_restriction ON dfa_financial_approval_type_authorization_volume_restriction;

DROP INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_3;
DROP INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_2;
DROP INDEX idx_dfa_financial_approval_type_authorization_volume_restrict_1;

DROP INDEX uidx_dfa_financial_approval_type_authorization_volume_restric_2;
DROP INDEX uidx_dfa_financial_approval_type_authorization_volume_restric_1;

ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction DROP CONSTRAINT pk_dfa_financial_approval_type_authorization_volume_restriction;



ALTER TABLE dfa_financial_approval DROP CONSTRAINT rel_dfa_financial_approval_11;
ALTER TABLE dfa_financial_approval DROP CONSTRAINT rel_dfa_financial_approval_8;

DROP INDEX idx_dfa_financial_approval_11;
DROP INDEX idx_dfa_financial_approval_8;


ALTER SEQUENCE s_dfa_financial_approval_type_authorization_volume_restriction RENAME TO s_dfa_financial_approval_type_authorization_restriction;

CREATE SEQUENCE s_dfa_financial_approval_authorization_rule_relation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dfa_financial_approval_car_segment_relation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dfa_financial_approval_authorization_rule_relation(
 financial_approval_authorization_rule_relation_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 financial_approval_authorization_rule_version_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_relation_1 ON dfa_financial_approval_authorization_rule_relation (financial_approval_id)
;

CREATE INDEX idx_dfa_financial_approval_authorization_rule_relation_2 ON dfa_financial_approval_authorization_rule_relation (financial_approval_authorization_rule_version_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_relation ADD CONSTRAINT pk_dfa_financial_approval_authorization_rule_relation PRIMARY KEY (financial_approval_authorization_rule_relation_id)
;

ALTER TABLE dfa_financial_approval_authorization_rule_relation ADD CONSTRAINT ak_dfa_financial_approval_authorization_rule_relation_1 UNIQUE (financial_approval_id,financial_approval_authorization_rule_version_id)
;

CREATE TRIGGER ti_dfa_financial_approval_authorization_rule_relation
  BEFORE INSERT
  ON dfa_financial_approval_authorization_rule_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_authorization_rule_relation
  BEFORE UPDATE
  ON dfa_financial_approval_authorization_rule_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dfa_financial_approval_car_segment_relation(
 financial_approval_car_segment_relation_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 financial_approval_car_segment_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_car_segment_relation_1 ON dfa_financial_approval_car_segment_relation (financial_approval_id)
;

CREATE INDEX idx_dfa_financial_approval_car_segment_relation_2 ON dfa_financial_approval_car_segment_relation (financial_approval_car_segment_id)
;

ALTER TABLE dfa_financial_approval_car_segment_relation ADD CONSTRAINT pk_dfa_financial_approval_car_segment_relation PRIMARY KEY (financial_approval_car_segment_relation_id)
;

ALTER TABLE dfa_financial_approval_car_segment_relation ADD CONSTRAINT ak_dfa_financial_approval_car_segment_relation_1 UNIQUE (financial_approval_id,financial_approval_car_segment_id)
;

CREATE TRIGGER ti_dfa_financial_approval_car_segment_relation
  BEFORE INSERT
  ON dfa_financial_approval_car_segment_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_car_segment_relation
  BEFORE UPDATE
  ON dfa_financial_approval_car_segment_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


begin transaction;

insert into dfa_financial_approval_authorization_rule_relation (
  financial_approval_authorization_rule_relation_id,
  financial_approval_id,
  financial_approval_authorization_rule_version_id
)
select 
  case when fa.financial_approval_id < 1000000 then fa.financial_approval_id*10 + 1 else nextval('s_dfa_financial_approval_authorization_rule_relation') end,
  fa.financial_approval_id,
  fa.financial_approval_authorization_rule_version_id
from dfa_financial_approval fa
where fa.financial_approval_authorization_rule_version_id is not null;


insert into dfa_financial_approval_car_segment_relation (
  financial_approval_car_segment_relation_id,
  financial_approval_id,
  financial_approval_car_segment_id)
select 
  case when fa.financial_approval_id < 1000000 then fa.financial_approval_id*10 + 1 else nextval('s_dfa_financial_approval_car_segment_relation') end,
  fa.financial_approval_id,
  fa.financial_approval_car_segment_id
from dfa_financial_approval fa
where fa.financial_approval_car_segment_id is not null;
  

commit;


ALTER TABLE dfa_financial_approval ADD COLUMN car_utilization_type Character(1) 
        CONSTRAINT financial_approval_car_utilization_type_check CHECK (car_utilization_type in ('P', 'C', 'A'));

begin transaction;

update dfa_financial_approval
set car_utilization_type = (select facs.car_utilization_type from lfa_financial_approval_car_segment facs where facs.financial_approval_car_segment_id = dfa_financial_approval.financial_approval_car_segment_id);

commit;
		
ALTER TABLE dfa_financial_approval ALTER COLUMN car_utilization_type SET NOT NULL; 

DROP VIEW v_financial_approval_for_grid;


ALTER TABLE dfa_financial_approval DROP COLUMN financial_approval_authorization_rule_version_id;
ALTER TABLE dfa_financial_approval DROP COLUMN financial_approval_car_segment_id;


ALTER TABLE dfa_financial_approval_type_authorization_volume_restriction RENAME TO dfa_financial_approval_type_authorization_restriction;


ALTER TABLE dfa_financial_approval_type_authorization_restriction RENAME COLUMN financial_approval_type_authorization_volume_restriction_id TO financial_approval_type_authorization_restriction_id;
ALTER TABLE dfa_financial_approval_type_authorization_restriction RENAME COLUMN threshold TO volume_threshold;
ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD COLUMN margin_threshold Numeric(5,2);

ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD
  CONSTRAINT check_dfa_financial_approval_type_authorization_restriction_1 CHECK ((financial_approval_type_authorization_id is not null and financial_approval_type_authorization_trn_id is null) or
(financial_approval_type_authorization_id is null and financial_approval_type_authorization_trn_id is not null));

ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD
  CONSTRAINT check_dfa_financial_approval_type_authorization_restriction_2 CHECK (volume_threshold is not null or margin_threshold is not null);
  

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_restriction_1 ON dfa_financial_approval_type_authorization_restriction (financial_approval_type_authorization_id,market_id)
WHERE financial_approval_type_authorization_id is not null;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_type_authorization_restriction_2 ON dfa_financial_approval_type_authorization_restriction (financial_approval_type_authorization_trn_id,market_id)
WHERE financial_approval_type_authorization_trn_id is not  null;

CREATE INDEX idx_dfa_financial_approval_type_authorization_restriction_1 ON dfa_financial_approval_type_authorization_restriction (financial_approval_type_authorization_id);

CREATE INDEX idx_dfa_financial_approval_type_authorization_restriction_2 ON dfa_financial_approval_type_authorization_restriction (financial_approval_type_authorization_trn_id);

CREATE INDEX idx_dfa_financial_approval_type_authorization_restriction_3 ON dfa_financial_approval_type_authorization_restriction (market_id);

ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD CONSTRAINT pk_dfa_financial_approval_type_authorization_restriction PRIMARY KEY (financial_approval_type_authorization_restriction_id);

CREATE TRIGGER ti_dfa_financial_approval_type_authorization_restriction
  BEFORE INSERT
  ON dfa_financial_approval_type_authorization_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_type_authorization_restriction
  BEFORE UPDATE
  ON dfa_financial_approval_type_authorization_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dfa_financial_approval_authorization_rule_restriction 
  DROP CONSTRAINT financial_approval_authorization_rule_restriction_type_check;

begin transaction;

update dfa_financial_approval_authorization_rule_restriction
set restriction_type = 'LV'
where restriction_type = 'EV';

commit;

ALTER TABLE dfa_financial_approval_authorization_rule_restriction 
  ADD CONSTRAINT financial_approval_authorization_rule_restriction_type_check CHECK (restriction_type in ('V', 'M', 'GA', 'GP', 'BB', 'RE', 'MI', 'IV', 'LV'));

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
  fat.financial_approval_type_name as financial_approval_type_name, 
  fa.financial_approval_state as financial_approval_state,
  fa.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  fa.sales_type as sales_type,
  fa.financing_type as financing_type,
  fadt.deal_type_name as deal_type_name,       
  fa.buyback_type as buyback_type, 
  case when exists (
    select 1
    from dfa_financial_approval_authorization_rule_relation faarr
         join dfa_financial_approval_authorization_rule_version faarv on (faarv.financial_approval_authorization_rule_version_id = faarr.financial_approval_authorization_rule_version_id)
         join dfa_financial_approval_authorization_rule faar on (faar.financial_approval_authorization_rule_id = faarv.financial_approval_authorization_rule_id)
    where faarr.financial_approval_id = fa.financial_approval_id and faar.authorization_level = 'I'   
    )
    then true else false end as is_international,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fa.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fa.changed_at as changed_at
     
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
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fa.financial_approval_type_version_id)
     left outer join dfa_financial_approval_type fat on (fat.financial_approval_type_id = fatv.financial_approval_type_id)
     join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
     join lfa_financial_approval_deal_type fadt on (fadt.financial_approval_deal_type_id = fa.financial_approval_deal_type_id)
     join dsy_user cru on (cru.user_id = fa.created_by)
     join dsy_user chu on (chu.user_id = fa.changed_by);



DROP VIEW v_financial_approval_type_for_grid
;
CREATE VIEW v_financial_approval_type_for_grid
 AS
select
  fat.financial_approval_type_id as financial_approval_type_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,       
  fat.financial_approval_type_code as financial_approval_type_code, 
  fat.financial_approval_type_name as financial_approval_type_name, 
  (select string_agg(facc.customer_category_name, ', ' order by facc.customer_category_name)
   from dfa_financial_approval_type_customer_category fatcc
        join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fatcc.financial_approval_customer_category_id)
   where fatcc.financial_approval_type_id = fat.financial_approval_type_id) as customer_category_names,
  fat.car_utilization_type as car_utilization_type,  
  (select max(fata.ranking) 
   from dfa_financial_approval_type_authorization fata
   where fata.financial_approval_type_version_id = fatv.financial_approval_type_version_id) as highest_ranking,  
  case when (exists (
    select 1 
    from dfa_financial_approval fa 
         join dfa_financial_approval_type_version fatv2 on (fatv2.financial_approval_type_version_id = fa.financial_approval_type_version_id)
    where fatv2.financial_approval_type_id = fat.financial_approval_type_id)) 
  then true else false end is_used, 
  coalesce(fatv.is_obsolete, false) as is_obsolete, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  fat.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  fat.changed_at as changed_at
 
from dfa_financial_approval_type fat
     left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fat.current_financial_approval_type_version_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
     join dsy_user cru on (cru.user_id = fat.created_by)
     join dsy_user chu on (chu.user_id = fat.changed_by)
;



DROP VIEW v_financial_approval_type_authorization_for_grid
;
CREATE VIEW v_financial_approval_type_authorization_for_grid
 AS
select
  fata.financial_approval_type_authorization_id as financial_approval_type_authorization_id,
  fata.financial_approval_type_version_id as financial_approval_type_version_id,
  faag.authorization_group_name as authorization_group_name,
  fata.ranking as ranking,
  fata.authorization_level as authorization_level,
  fata.authorization_type as authorization_type,
  fata.is_buyback as is_buyback,    
  fata.is_f2m as is_f2m,    
  fata.is_mandatory as is_mandatory,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_restriction fatar where fatar.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatar.volume_threshold is not null)) then true else false end is_volume_restriction,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_restriction fatar where fatar.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatar.margin_threshold is not null)) then true else false end is_margin_restriction,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatamr.included = true) as included_market_codes,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_id = fata.financial_approval_type_authorization_id and fatamr.included = false) as excluded_market_codes
      
from dfa_financial_approval_type_authorization fata
     join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = fata.financial_approval_authorization_group_id)
;



DROP VIEW v_financial_approval_type_authorization_trn_for_grid
;
CREATE VIEW v_financial_approval_type_authorization_trn_for_grid
 AS
select
  fatat.financial_approval_type_authorization_trn_id as financial_approval_type_authorization_trn_id,
  fatat.financial_approval_type_authorization_id as financial_approval_type_authorization_id,
  fatat.financial_approval_type_version_id as financial_approval_type_version_id,
  fatat.transaction_id as transaction_id,
  faag.authorization_group_name as authorization_group_name,
  fatat.ranking as ranking,
  fatat.authorization_level as authorization_level,
  fatat.authorization_type as authorization_type,
  fatat.is_buyback as is_buyback,    
  fatat.is_f2m as is_f2m,    
  fatat.is_mandatory as is_mandatory,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_restriction fatar where fatar.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatar.volume_threshold is not null)) then true else false end is_volume_restriction,
  case when (exists (select 1 from dfa_financial_approval_type_authorization_restriction fatar where fatar.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatar.margin_threshold is not null)) then true else false end is_margin_restriction,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatamr.included = true) as included_market_codes,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from dfa_financial_approval_type_authorization_market_restriction fatamr
        join lsy_market m on (m.market_id = fatamr.market_id)
   where fatamr.financial_approval_type_authorization_trn_id = fatat.financial_approval_type_authorization_trn_id and fatamr.included = false) as excluded_market_codes,
  fatat.is_deleted as is_deleted,
  fatat.original_change_date as original_change_date
      
from dfa_financial_approval_type_authorization_trn fatat
     left outer join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = fatat.financial_approval_authorization_group_id)
;



ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_restriction_1 FOREIGN KEY (financial_approval_type_authorization_id) REFERENCES dfa_financial_approval_type_authorization (financial_approval_type_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_restriction_3 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_type_authorization_restriction ADD CONSTRAINT rel_dfa_financial_approval_type_authorization_restriction_2 FOREIGN KEY (financial_approval_type_authorization_trn_id) REFERENCES dfa_financial_approval_type_authorization_trn (financial_approval_type_authorization_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_relation ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_relation_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_authorization_rule_relation ADD CONSTRAINT rel_dfa_financial_approval_authorization_rule_relation_2 FOREIGN KEY (financial_approval_authorization_rule_version_id) REFERENCES dfa_financial_approval_authorization_rule_version (financial_approval_authorization_rule_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_car_segment_relation ADD CONSTRAINT rel_dfa_financial_approval_car_segment_relation_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_car_segment_relation ADD CONSTRAINT rel_dfa_financial_approval_car_segment_relation_2 FOREIGN KEY (financial_approval_car_segment_id) REFERENCES lfa_financial_approval_car_segment (financial_approval_car_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
