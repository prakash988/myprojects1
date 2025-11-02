/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD is_car_bonus_application_supported Bit NULL
go

begin transaction
go

update dsy_dealer
set is_car_bonus_application_supported = (case when mandant_id = 1 then 1 else 0 end)
go

commit;

ALTER TABLE dsy_dealer ALTER COLUMN is_car_bonus_application_supported Bit NOT NULL
go



ALTER TABLE lcu_contract_type ADD is_car_count_required_per_default Bit NULL
go

ALTER TABLE lcu_contract_type ADD is_same_dealer_number_for_customer_supported Bit NULL
go


begin transaction
go

update lcu_contract_type
set is_car_count_required_per_default = case when contract_type_code in ('BKML', '5', 'SA', '38', '39', '40', '41') then 1 else 0 end,
    is_same_dealer_number_for_customer_supported = case when contract_type_code in ('BKML', '5', '38', '39', '40', '41') then 1 else 0 end
where contract_type_group_id = 1
go


update lcu_contract_type
set is_car_count_required_per_default = case when contract_type_code in ('121', '122', '123', '125', '126', '127', '128') then 1 else 0 end,
    is_same_dealer_number_for_customer_supported = case when contract_type_code in ('121', '122', '123', '125', '126', '127', '128') then 1 else 0 end
where contract_type_group_id = 101
go

commit
go

ALTER TABLE lcu_contract_type ALTER COLUMN is_car_count_required_per_default Bit NOT NULL
go

ALTER TABLE lcu_contract_type ALTER COLUMN is_same_dealer_number_for_customer_supported Bit NOT NULL
go


CREATE TABLE lcu_contract_type_report
(
 contract_type_report_id Int NOT NULL,
 contract_type_id Int NOT NULL,
 report_type Char(1) NOT NULL
        CONSTRAINT customer_contract_report_type_check CHECK (report_type in ('G', '1', 'A', 'B', 'F')),
 contract_type_alias Nvarchar(100) NULL,
 discount_value_alias Nvarchar(50) NULL,
 is_internal Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_type_report_1 ON lcu_contract_type_report (contract_type_id)
go

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT pk_lcu_contract_type_report PRIMARY KEY (contract_type_report_id)
go

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT ak_lcu_contract_type_report_1 UNIQUE (contract_type_id,report_type)
go

CREATE TRIGGER tiu_lcu_contract_type_report
  ON lcu_contract_type_report
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_type_report SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_type_report as entity     INNER JOIN inserted as i ON entity.contract_type_report_id = i.contract_type_report_id END
go



CREATE TABLE lcu_contract_type_workflow
(
 contract_type_workflow_id Int NOT NULL,
 contract_type_id Int NOT NULL,
 contract_state Char(1) NOT NULL
        CONSTRAINT customer_contract_state_check_2 CHECK (contract_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 user_role_def_id Int NOT NULL,
 is_only_one_year_contract Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_type_workflow_1 ON lcu_contract_type_workflow (contract_type_id)
go

CREATE INDEX idx_lcu_contract_type_workflow_2 ON lcu_contract_type_workflow (user_role_def_id)
go

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT pk_lcu_contract_type_workflow PRIMARY KEY (contract_type_workflow_id)
go

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT ak_lcu_contract_type_workflow_1 UNIQUE (contract_type_id,contract_state,user_role_def_id)
go

CREATE TRIGGER tiu_lcu_contract_type_workflow
  ON lcu_contract_type_workflow
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_type_workflow SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_type_workflow as entity     INNER JOIN inserted as i ON entity.contract_type_workflow_id = i.contract_type_workflow_id END
go



CREATE VIEW v_car_model_set_for_grid
 AS
  select
  cms.car_model_set_id as car_model_set_id,
  cms.mandant_id as mandant_id,
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description,
  cms.active as active,    
  (select count(*) from lca_car_model_set_item cmsi where cmsi.car_model_set_id = cms.car_model_set_id) as car_model_count,
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cms.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cms.changed_at as changed_at
 
 from lca_car_model_set cms   
      join dsy_user cru on (cru.user_id = cms.created_by)
      join dsy_user chu on (chu.user_id = cms.changed_by)
      
go

CREATE VIEW v_car_model_for_grid
 AS
  select
  cm.car_model_id as car_model_id,
  cm.mandant_id as mandant_id,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.active as active,
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then 1 else 0 end as is_used,
  null as car_line_code,
  null as car_line_name,                                                   
  null as body_condition,
  null as design_condition,
  null as engine_condition,
  null as gear_box_condition,
  null as country_condition,
  null as customer_segment_condition,
  null as model_year_condition,
  null as fuel_type_condition,
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)
go



ALTER TABLE lcu_contract_type_report ADD CONSTRAINT rel_lcu_contract_type_report_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT rel_lcu_contract_type_workflow_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT rel_lcu_contract_type_workflow_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
