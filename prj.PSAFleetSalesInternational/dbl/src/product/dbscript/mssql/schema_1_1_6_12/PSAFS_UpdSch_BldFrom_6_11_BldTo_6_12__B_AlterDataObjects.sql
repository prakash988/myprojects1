/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lca_car_model ADD full_lcdv_code Varchar(16) NULL
go

ALTER TABLE lca_car_model DROP CONSTRAINT car_model_type_check
go

ALTER TABLE lca_car_model ADD CONSTRAINT car_model_type_check CHECK (car_model_type in ('I', 'M', 'B'))
go

ALTER TABLE lca_car_model_set DROP CONSTRAINT car_model_set_type_check
go

ALTER TABLE lca_car_model_set ADD CONSTRAINT car_model_set_type_check CHECK (car_model_set_type in ('I', 'M', 'B'))
go

ALTER TABLE dca_car_model_number_sequence DROP CONSTRAINT car_model_type_check_2
go

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT car_model_type_check_2 CHECK (car_model_type in ('I', 'M', 'B'))
go


begin transaction
go

update lca_car_model 
set full_lcdv_code = car_model_description
where lcdv_code is not null;


update x
set x.car_model_code = x.new_car_model_code,
    x.car_model_type = 'B',
    x.year = x.new_year 

from (select 
        cm.car_model_code, convert(varchar, year(coalesce(cm.create_date, cm.change_date))) + '-B-' + m.mandant_code + right('00000' + convert(varchar, (ROW_NUMBER() OVER(PARTITION BY cm.mandant_id, year(coalesce(cm.create_date, cm.change_date)) ORDER BY cm.mandant_id, year(coalesce(cm.create_date, cm.change_date)) ASC))), 5) as new_car_model_code,
        cm.car_model_type,
		cm.year,
		year(coalesce(cm.create_date, cm.change_date)) as new_year
     from lca_car_model cm
          join lsy_mandant m on (m.mandant_id = cm.mandant_id)
     where cm.year is null) x;




commit
go



ALTER TABLE lca_car_model ALTER COLUMN year Int NOT NULL
go

ALTER TABLE lca_car_model ALTER COLUMN car_model_code Varchar(30) NOT NULL
go

ALTER TABLE lca_car_model ALTER COLUMN car_model_name Nvarchar(100) NOT NULL
go

ALTER TABLE lca_car_model DROP CONSTRAINT check_lca_car_model_1
go

ALTER TABLE lca_car_model ADD CONSTRAINT check_lca_car_model_1 CHECK ((is_specific_car_model = 0 and lcdv_code is null and full_lcdv_code is null ) or
(is_specific_car_model = 1 and lcdv_code is not null and full_lcdv_code is not null))
go



ALTER TABLE lca_car_model ADD CONSTRAINT ak_lca_car_model_1 UNIQUE (mandant_id,year,car_model_code)
go

ALTER TABLE lca_car_model ADD CONSTRAINT ak_lca_car_model_2 UNIQUE (mandant_id,year,car_model_name)
go




ALTER VIEW v_car_model_set_for_grid
 AS
  select
  cms.car_model_set_id as car_model_set_id,
  cms.mandant_id as mandant_id,
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description, 
  cms.car_model_set_type as car_model_set_type, 
  cms.active as active, 
  case when exists (select 1 from lcu_contract_condition cc where cc.car_model_set_id = cms.car_model_set_id) then 1 else 0 end as is_used,   
  (select count(*) from lca_car_model_set_item cmsi where cmsi.car_model_set_id = cms.car_model_set_id) as car_model_count,
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cms.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cms.changed_at as changed_at
 
 from lca_car_model_set cms   
      join dsy_user cru on (cru.user_id = cms.created_by)
      join dsy_user chu on (chu.user_id = cms.changed_by)
where cms.car_model_set_type in ('I', 'M')      
      
go

ALTER VIEW v_car_model_for_grid
 AS
  select
  cm.car_model_id as car_model_id,
  cm.mandant_id as mandant_id,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then 1 else 0 end as is_used,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'L') as car_line_code,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'L') as car_line_name,                                                   
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'B') as body_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') as is_body_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'D') as design_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') as is_design_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'E') as engine_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') as is_engine_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'G') as gear_box_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') as is_gear_box_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'O') as country_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') as is_country_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'C') as customer_segment_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') as is_customer_segment_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'M') as model_year_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') as is_model_year_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'F') as fuel_type_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') as is_fuel_type_condition_included,
  dbo.resolveCarModelAttributeValues(cm.car_model_id, 'U') as utilization_type_condition,
  dbo.resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') as is_utilization_type_condition_included, 
  cm.is_specific_car_model as is_specific_car_model,
  cm.lcdv_code as lcdv_code,  
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     
go

