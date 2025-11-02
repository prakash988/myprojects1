/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_authorization_car_model_for_grid;
DROP VIEW v_protocol_authorization_inconsistency_for_grid;
DROP VIEW v_protocol_car_model_version_for_grid;
DROP VIEW v_protocol_request_car_model_version_for_grid;
DROP VIEW v_car_model_version_for_grid;

ALTER TABLE dpr_protocol_authorization_discount_history DROP CONSTRAINT rel_dpr_protocol_authorization_discount_history_2;
ALTER TABLE dpr_protocol_authorization_discount_history DROP CONSTRAINT rel_dpr_protocol_authorization_discount_history_1;

ALTER TABLE dpr_protocol_authorization_discount DROP CONSTRAINT rel_dpr_protocol_authorization_discount_2;
ALTER TABLE dpr_protocol_authorization_discount DROP CONSTRAINT rel_dpr_protocol_authorization_discount_1;

DROP VIEW v_protocol_authorization_discount_history_for_grid;

DROP TRIGGER tu_dpr_protocol_authorization_discount_history ON dpr_protocol_authorization_discount_history;
DROP TRIGGER ti_dpr_protocol_authorization_discount_history ON dpr_protocol_authorization_discount_history;

DROP INDEX idx_dpr_protocol_authorization_discount_history_2;
DROP INDEX idx_dpr_protocol_authorization_discount_history_1;

ALTER TABLE dpr_protocol_authorization_discount_history DROP CONSTRAINT pk_dpr_protocol_authorization_discount_history;

DROP TRIGGER tu_dpr_protocol_authorization_discount ON dpr_protocol_authorization_discount;
DROP TRIGGER ti_dpr_protocol_authorization_discount ON dpr_protocol_authorization_discount;

DROP INDEX idx_dpr_protocol_authorization_discount_2;
DROP INDEX idx_dpr_protocol_authorization_discount_1;

ALTER TABLE dpr_protocol_authorization_discount DROP CONSTRAINT ak_dpr_protocol_authorization_discount_1;
ALTER TABLE dpr_protocol_authorization_discount DROP CONSTRAINT pk_dpr_protocol_authorization_discount;

DROP INDEX uidx_dpr_protocol_authorization_car_model_1;


ALTER SEQUENCE s_dpr_protocol_authorization_discount_history RENAME TO s_dpr_protocol_authorization_restriction_history;
ALTER SEQUENCE s_dpr_protocol_authorization_discount RENAME TO s_dpr_protocol_authorization_restriction;

ALTER TABLE dpr_protocol_authorization ADD protocol_authorization_type Character(1) 
        CONSTRAINT protocol_authorization_type_check CHECK (protocol_authorization_type in ('D', 'M'));

begin transaction;

update dpr_protocol_authorization
set protocol_authorization_type = 'D';

commit;

ALTER TABLE dpr_protocol_authorization ALTER COLUMN protocol_authorization_type SET NOT NULL;

ALTER TABLE dpr_protocol_authorization DROP CONSTRAINT ak_dpr_protocol_authorization_1;
ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT ak_dpr_protocol_authorization_1 UNIQUE (market_mandant_id,protocol_authorization_type,protocol_authorization_level,protocol_behavior);


ALTER TABLE dpr_protocol_authorization_car_model DROP CONSTRAINT check_dpr_protocol_authorization_car_model_1;

ALTER TABLE dpr_protocol_authorization_car_model ADD car_model_type Character(1) 
        CONSTRAINT protocol_authorization_car_model_type_check CHECK (car_model_type in ('T', 'M', 'L'));

begin transaction;

update dpr_protocol_authorization_car_model
set car_model_type = case when car_model_id is not null then 'M' else 'L' end;

commit;

ALTER TABLE dpr_protocol_authorization_car_model ALTER COLUMN car_model_type SET NOT NULL; 

ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT check_dpr_protocol_authorization_car_model_1 CHECK ((car_model_type = 'T' and car_model_id is null and external_car_line_id is null and external_car_utilization_id is null) or
(car_model_type = 'M' and car_model_id is not null and external_car_line_id is null and external_car_utilization_id is null) or
(car_model_type = 'L' and car_model_id is null and external_car_line_id is not null and external_car_utilization_id is not null));

CREATE UNIQUE INDEX uidx_dpr_protocol_authorization_car_model_1 ON dpr_protocol_authorization_car_model (protocol_authorization_id,car_model_type,car_model_id,external_car_line_id,external_car_utilization_id);


ALTER TABLE dpr_protocol_authorization_discount RENAME TO dpr_protocol_authorization_restriction;
ALTER TABLE dpr_protocol_authorization_restriction DROP CONSTRAINT discount_value_type_check;

ALTER TABLE dpr_protocol_authorization_restriction RENAME COLUMN protocol_authorization_discount_id TO protocol_authorization_restriction_id;
ALTER TABLE dpr_protocol_authorization_restriction RENAME COLUMN discount_value_type TO restriction_value_type;
ALTER TABLE dpr_protocol_authorization_restriction RENAME COLUMN discount TO restriction_value;

ALTER TABLE dpr_protocol_authorization_restriction ADD CONSTRAINT protocol_authorization_restriction_value_type_check CHECK (restriction_value_type in ('P', 'A'));


CREATE INDEX idx_dpr_protocol_authorization_restriction_1 ON dpr_protocol_authorization_restriction (protocol_authorization_car_model_id);
CREATE INDEX idx_dpr_protocol_authorization_restriction_2 ON dpr_protocol_authorization_restriction (promo_code_id);

ALTER TABLE dpr_protocol_authorization_restriction ADD CONSTRAINT pk_dpr_protocol_authorization_restriction PRIMARY KEY (protocol_authorization_restriction_id);
ALTER TABLE dpr_protocol_authorization_restriction ADD CONSTRAINT ak_dpr_protocol_authorization_restriction_1 UNIQUE (protocol_authorization_car_model_id,promo_code_id,restriction_value_type);

CREATE TRIGGER ti_dpr_protocol_authorization_restriction
  BEFORE INSERT
  ON dpr_protocol_authorization_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization_restriction
  BEFORE UPDATE
  ON dpr_protocol_authorization_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dpr_protocol_authorization_discount_history RENAME TO dpr_protocol_authorization_restriction_history;
ALTER TABLE dpr_protocol_authorization_restriction_history RENAME COLUMN protocol_authorization_discount_history_id TO protocol_authorization_restriction_history_id;
ALTER TABLE dpr_protocol_authorization_restriction_history RENAME COLUMN protocol_authorization_discount_id TO protocol_authorization_restriction_id;
ALTER TABLE dpr_protocol_authorization_restriction_history RENAME COLUMN discount TO restriction_value;

CREATE INDEX idx_dpr_protocol_authorization_restriction_history_1 ON dpr_protocol_authorization_restriction_history (protocol_authorization_restriction_id);
CREATE INDEX idx_dpr_protocol_authorization_restriction_history_2 ON dpr_protocol_authorization_restriction_history (changed_by);

ALTER TABLE dpr_protocol_authorization_restriction_history ADD CONSTRAINT pk_dpr_protocol_authorization_restriction_history PRIMARY KEY (protocol_authorization_restriction_history_id);

CREATE TRIGGER ti_dpr_protocol_authorization_restriction_history
  BEFORE INSERT
  ON dpr_protocol_authorization_restriction_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization_restriction_history
  BEFORE UPDATE
  ON dpr_protocol_authorization_restriction_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_protocol_authorization_restriction_history_for_grid
 AS
select 
  parh.protocol_authorization_restriction_history_id as protocol_authorization_restriction_history_id,
  parh.protocol_authorization_restriction_id as protocol_authorization_restriction_id,
  parh.restriction_value as restriction_value,
  par.restriction_value_type as restriction_value_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  parh.changed_at as changed_at  

from dpr_protocol_authorization_restriction_history parh
     join dpr_protocol_authorization_restriction par on (par.protocol_authorization_restriction_id = parh.protocol_authorization_restriction_id) 
     join dsy_user chu on (chu.user_id = parh.changed_by) 
;

CREATE VIEW v_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  cmv.car_model_id as car_model_id,
  cmv.car_model_trn_id as car_model_trn_id,  
  ecmv.external_car_model_version_id as external_car_model_version_id,   
  ecmv.lcdv_code as lcdv_code,
  ecmv.car_model_version_name as car_model_version_name,
  ecmv.state as state,  
  ecmv.is_significant as is_significant,
  case when coalesce(cm.default_car_model_version_id, cmt.default_car_model_version_id) = cmv.car_model_version_id then true else false end as is_default_version,
  ecmv.car_line_code as car_line_code,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_model_year_version_code as car_model_year_version_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order
  
from lca_car_model_version cmv
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = cmv.external_car_model_version_id)
     left outer join lca_car_model cm on (cm.car_model_id = cmv.car_model_id)
     left outer join lca_car_model_trn cmt on (cmt.car_model_trn_id = cmv.car_model_trn_id)     
;

CREATE VIEW v_protocol_base_condition_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
  cmv.car_model_id as car_model_id,
  cmv.external_car_model_version_id as external_car_model_version_id,   
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  case when pbccm.default_car_model_version_id is null then cmv.is_default_version 
       when pbccm.default_car_model_version_id = cmv.car_model_version_id then true 
       else false 
  end as is_default_version,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order
  
from dpr_protocol_base_condition_car_model pbccm
     join v_car_model_version_for_grid cmv on (cmv.car_model_id = pbccm.car_model_id)
     
;


CREATE VIEW v_protocol_car_model_version_for_grid
 AS
select
  pcmv.protocol_car_model_version_id as protocol_car_model_version_id,
  pcmv.protocol_car_model_id as protocol_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,  
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  pcmv.is_selected as is_selected,
  pcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
			 from dpr_profitability_study_car_model_version_option pscmvo
			      join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
			 where pscmvo.profitability_study_car_model_version_id = pscmv.external_car_model_version_id) 
  end as profitability_study_option_codes,
  pcmv.change_date as protocol_car_model_version_change_date    
  
from dpr_protocol_car_model_version pcmv
     join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = pcmv.protocol_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = pcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = pcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;


CREATE VIEW v_protocol_request_car_model_version_for_grid
 AS
select
  prcmv.protocol_request_car_model_version_id as protocol_request_car_model_version_id,
  prcmv.protocol_request_car_model_id as protocol_request_car_model_id,   
  cmv.car_model_version_id as car_model_version_id,
  cmv.lcdv_code as lcdv_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,
  cmv.sort_order as sort_order,
  prcmv.is_selected as is_selected,
  prcmv.car_count as car_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select count(*) from dpr_profitability_study_car_model_version_option pscmvo where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_count,
  case when pscmv.profitability_study_car_model_version_id is null then null 
       else (select string_agg(ecmo.car_model_option_code, ', ' order by ecmo.car_model_option_code) 
             from dpr_profitability_study_car_model_version_option pscmvo
                  join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pscmvo.external_car_model_option_id)
             where pscmvo.profitability_study_car_model_version_id = pscmv.profitability_study_car_model_version_id) 
  end as profitability_study_option_codes,
  prcmv.change_date as protocol_request_car_model_version_change_date    
  
from dpr_protocol_request_car_model_version prcmv
     join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = prcmv.protocol_request_car_model_id)
     join v_car_model_version_for_grid cmv on (cmv.car_model_version_id = prcmv.car_model_version_id)
     left outer join dpr_profitability_study_car_model_version pscmv on (pscmv.profitability_study_car_model_id = prcm.profitability_study_car_model_id and pscmv.external_car_model_version_id = cmv.external_car_model_version_id)
     
;



CREATE VIEW v_protocol_authorization_car_model_for_grid
 AS
select 
  pacm.protocol_authorization_car_model_id as protocol_authorization_car_model_id,
  pacm.protocol_authorization_id as protocol_authorization_id,    
  pacm.car_model_type as car_model_type,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(cmecl.external_car_line_id, ecl.external_car_line_id) as external_car_line_id,
  coalesce(cmecl.car_line_code, ecl.car_line_code) as car_line_code,
  coalesce(cmecl.car_line_name, ecl.car_line_name) as car_line_name,
  ecu.external_car_utilization_id as external_car_utilization_id,
  ecu.car_utilization_code as car_utilization_code,
  ecu.car_utilization_name as car_utilization_name

from dpr_protocol_authorization_car_model pacm
     left outer join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     left outer join lca_calculated_car_model_attribute_conditions cmc on (cmc.car_model_id = cm.car_model_id)	 
	 left outer join eca_external_car_line cmecl on (cmecl.market_mandant_id = cm.market_mandant_id and cmecl.car_line_code = coalesce(cmc.car_line_code, resolveCarModelAttributeValues(cm.car_model_id, 'L')))
     left outer join eca_external_car_line ecl on (ecl.external_car_line_id = pacm.external_car_line_id)
     left outer join eca_external_car_utilization ecu on (ecu.external_car_utilization_id = pacm.external_car_utilization_id)
;

CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  par.protocol_authorization_restriction_id || '_' || pbccmb.protocol_base_condition_car_model_bonus_id as protocol_authorization_inconsistency_ident,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pa.protocol_authorization_id as protocol_authorization_id,
  pa.protocol_authorization_level as protocol_authorization_level, 
  cm.car_model_id as car_model_id, 
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pc.promo_code as promo_code,
  pbccmb.dependent_value_from as discount_by_protocol_base_condition,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  par.protocol_authorization_restriction_id as protocol_authorization_restriction_id,       
  par.restriction_value as discount_by_protocol_authorization
  
from dpr_protocol_authorization pa
     join lsy_market_mandant mm on (mm.market_mandant_id = pa.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dpr_protocol_authorization_car_model pacm on (pacm.protocol_authorization_id = pa.protocol_authorization_id)
     join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
     join dpr_protocol_authorization_restriction par on (par.protocol_authorization_car_model_id = pacm.protocol_authorization_car_model_id)
     join dpr_promo_code pc on (pc.promo_code_id = par.promo_code_id)
     join dpr_protocol_base_condition_promo_code pbcpc on (pbcpc.promo_code_id = pc.promo_code_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = pacm.car_model_id)
     join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default)
where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccmb.dependent_value_from     
;


ALTER TABLE dpr_protocol_authorization_restriction ADD CONSTRAINT rel_dpr_protocol_authorization_restriction_1 FOREIGN KEY (protocol_authorization_car_model_id) REFERENCES dpr_protocol_authorization_car_model (protocol_authorization_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_restriction ADD CONSTRAINT rel_dpr_protocol_authorization_restriction_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_restriction_history ADD CONSTRAINT rel_dpr_protocol_authorization_restriction_history_1 FOREIGN KEY (protocol_authorization_restriction_id) REFERENCES dpr_protocol_authorization_restriction (protocol_authorization_restriction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_restriction_history ADD CONSTRAINT rel_dpr_protocol_authorization_restriction_history_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

