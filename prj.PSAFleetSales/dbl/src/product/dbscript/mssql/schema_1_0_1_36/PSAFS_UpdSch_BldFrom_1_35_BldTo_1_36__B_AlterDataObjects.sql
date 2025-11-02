/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_user_sales_area DROP CONSTRAINT ak_dsy_user_sales_area_1
go



ALTER TABLE lsy_sales_area ADD is_virtual Bit NULL
go

begin transaction
go

update lsy_sales_area
set is_virtual = 0
go

commit
go


ALTER TABLE lsy_sales_area ALTER COLUMN is_virtual Bit NOT NULL
go


ALTER TABLE dsy_user_sales_area ADD responsibility_type Char(1) NULL
        CONSTRAINT sales_area_responsibility_type_check CHECK (responsibility_type in ('N', 'K', 'B'))
go

begin transaction
go

update dsy_user_sales_area
set responsibility_type = case when responsible = 0 then 'N' else 'K' end
go

commit
go


ALTER TABLE dsy_user_sales_area DROP COLUMN responsible
go


        
ALTER TABLE dsy_user_sales_area ALTER COLUMN responsibility_type Char(1) NOT NULL
go


ALTER TABLE dsy_user_sales_area ADD CONSTRAINT ak_dsy_user_sales_area_1 UNIQUE (user_id,sales_area_id,mandant_id,responsibility_type)
go



ALTER FUNCTION resolveUserSalesAreas (@aUserId bigint, @aMandantCode VarChar(30))
RETURNS NVarChar(max)
BEGIN
  DECLARE @salesAreas NVarChar(max);     
  DECLARE @salesAreaName NVarChar(100);     
  
  DECLARE salesAreaCursor CURSOR FOR 
    select sa.sales_area_name
    from dsy_user_sales_area usa
         join lsy_sales_area sa on (sa.sales_area_id = usa.sales_area_id)
         join lsy_mandant m on (m.mandant_id = usa.mandant_id) 
    where usa.user_id = @aUserId and m.mandant_code = @aMandantCode and usa.responsibility_type in ('K', 'B');
         
  
  SET @salesAreas = ''

  OPEN salesAreaCursor;
  FETCH NEXT FROM salesAreaCursor INTO @salesAreaName;

  WHILE @@FETCH_STATUS = 0
  BEGIN
    if (@salesAreas <> '') begin
      SET @salesAreas = @salesAreas + ', ';
    end
    SET @salesAreas = @salesAreas + @salesAreaName; 

    FETCH NEXT FROM salesAreaCursor INTO @salesAreaName;
  END

  CLOSE salesAreaCursor;
  DEALLOCATE salesAreaCursor; 

  return @salesAreas;
END
go

ALTER VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,
  sa.sales_area_name as sales_area_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)
     join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id) 
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = d.sales_area_id and usa.responsibility_type = 'K')
     left outer join dsy_user u on (u.user_id = usa.user_id)
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
     
go

ALTER VIEW v_news_for_grid
 AS
  select
  n.news_id as news_id,
  n.mandant_id as mandant_id,
  n.title as title,
  n.description as description,
  n.active as active,
  n.valid_since as valid_since,
  n.valid_until as valid_until,      
  n.create_user_id as created_by_user_id,
  n.change_user_id as changed_by_user_id,
  case when d.document_id is null then 0 else 1 end as is_document_attached,
  d.name as document_name
  
from dsy_news n
     left outer join dsy_news_document nd on (nd.news_id = n.news_id)
     left outer join dre_document d on (d.document_id = nd.document_id)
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
  cssou.dealer_name as citroen_dealer_name
  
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

go

ALTER VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  case when d.is_mandant_dealer = 1 then 0 else 1 end as is_local_dealer,
  case when d.is_mandant_dealer = 1 then dbo.resolveDisplayName(kamu.first_name, kamu.last_name) else dbo.resolveDisplayName(dp.first_name, dp.last_name) end as responsible_dealer_person_name,
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = sa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
go

ALTER VIEW v_contract_for_grid
 AS
  select
  c.contract_id as contract_id,       
  d.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  d.dealer_id as dealer_id,    
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,
  d.dealer_number as dealer_number,  
  d.dealer_name as dealer_name,  
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  sa.sales_area_name as sales_area_name,
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  dbo.resolveContractExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  dbo.resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     join dsy_dealer d on (d.dealer_id = cu.dealer_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(cu.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = sa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)  
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)  
     
where cu.master_customer_id is null     
go

