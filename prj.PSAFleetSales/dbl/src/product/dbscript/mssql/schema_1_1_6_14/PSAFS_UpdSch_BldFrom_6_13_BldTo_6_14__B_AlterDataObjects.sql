/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_dealer_mandant_group ADD ds_dealer_id Int NULL
go

CREATE /*UNIQUE*/ INDEX uidx_dsy_dealer_mandant_group_3 ON dsy_dealer_mandant_group (ds_dealer_id)
go


ALTER TABLE dcu_customer_mandant_group ADD ds_customer_id Int NULL
go


CREATE /*UNIQUE*/ INDEX uidx_dcu_customer_mandant_group_3 ON dcu_customer_mandant_group (ds_customer_id)
go



ALTER TABLE dco_contact_mandant_group ADD ds_contact_id Int NULL
go

CREATE /*UNIQUE*/ INDEX uidx_dco_contact_mandant_group_3 ON dco_contact_mandant_group (ds_contact_id)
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
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.mandant_id = cm.mandant_id and ecl.car_line_code = dbo.resolveCarModelAttributeValues(cm.car_model_id, 'L')) as car_line_name,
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
  cm.state as state,
  cm.is_significant as is_significant, 
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     

go



ALTER VIEW v_user_for_grid
 AS
  select 
  u.user_id as user_id,
  u.login_name as login_name,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.active as active,
  u.visible as visible,
  pur.user_role_code as peugeot_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'P') as peugeot_sales_areas,
  pssou.user_ident as peugeot_external_user_ident,
  pssou.rrdi_number as peugeot_rrdi_number,
  pssou.dealer_number as peugeot_dealer_number,
  pssou.dealer_name as peugeot_dealer_name,
  cur.user_role_code as citroen_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'C') as citroen_sales_areas,
  cssou.user_ident as citroen_external_user_ident,
  cssou.rrdi_number as citroen_rrdi_number,
  cssou.dealer_number as citroen_dealer_number,
  cssou.dealer_name as citroen_dealer_name,
  dur.user_role_code as ds_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'D') as ds_sales_areas,
  dssou.user_ident as ds_external_user_ident,
  dssou.rrdi_number as ds_rrdi_number,
  dssou.dealer_number as ds_dealer_number,
  dssou.dealer_name as ds_dealer_name
  
from dsy_user u
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) pur on (pur.user_id = u.user_id and pur.mandant_code = 'P')
     left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) pssou on (pssou.user_id = u.user_id and pssou.mandant_code = 'P')
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) cur on (cur.user_id = u.user_id and cur.mandant_code = 'C') 
      left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) cssou on (cssou.user_id = u.user_id and cssou.mandant_code = 'C')
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) dur on (dur.user_id = u.user_id and dur.mandant_code = 'D') 
      left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) dssou on (dssou.user_id = u.user_id and dssou.mandant_code = 'D')
     

go



ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_3 FOREIGN KEY (ds_dealer_id) REFERENCES dsy_dealer (dealer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_3 FOREIGN KEY (ds_contact_id) REFERENCES dco_contact (contact_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_3 FOREIGN KEY (ds_customer_id) REFERENCES dcu_customer (customer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

