/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_contract_condition ADD document_id Int NULL
go

CREATE INDEX idx_lcu_contract_condition_3 ON lcu_contract_condition (document_id)
go


CREATE VIEW v_contract_condition_for_grid
 AS
  select 
  cc.contract_condition_id as contract_condition_id,
  ctg.mandant_id as mandant_id,
  ct.contract_type_name as contract_type_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  case when current_timestamp between cc.valid_since and cc.valid_until then 1 else 0 end as active,
  cc.valid_since as valid_since,
  cc.valid_until as valid_until,
  (select count(*) from lcu_contract_condition_car_model cccm where cccm.contract_condition_id = cc.contract_condition_id and cccm.contract_period_id is null) as car_model_count,
  cc.create_date as created_at,
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  cc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.contract_condition_id = cc.contract_condition_id) as contract_count,
  (select count(*) 
   from dca_car_bonus_application cba
        join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
        join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
    where cp.contract_condition_id = cc.contract_condition_id) as car_bonus_application_count

from lcu_contract_condition cc
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = cc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = cc.create_user_id)  
     left outer join dre_document d on (d.document_id = cc.document_id)
     
go

ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
