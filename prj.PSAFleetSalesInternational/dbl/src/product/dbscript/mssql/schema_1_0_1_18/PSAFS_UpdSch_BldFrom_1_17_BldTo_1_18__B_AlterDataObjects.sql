/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD new_customer_contract_minimal_customer_total_vehicle_count Int NOT NULL
go

ALTER TABLE dsy_system_configuration ADD new_customer_contract_minimal_contract_total_vehicle_count Int NOT NULL
go



ALTER TABLE dcu_customer ADD
  no_email_reason Char(1) NULL
        CONSTRAINT no_email_reason_check CHECK (no_email_reason in ('N', 'G'))
go

ALTER TABLE dcu_customer ADD
  email_support_type Char(1) NULL
        CONSTRAINT email_support_type_check CHECK (email_support_type in ('N', 'R', 'C'))
go

ALTER TABLE dcu_customer ADD
  financing_provider_name Nvarchar(100) NULL
go


begin transaction
go

update dcu_customer
set no_email_reason = 'N', email_support_type = null
where email is  null
go

update dcu_customer
set no_email_reason = null, email_support_type = 'R'
where email is not null
go

commit
go

ALTER TABLE dcu_customer ADD CONSTRAINT check_dcu_customer_2 CHECK ((email is null and no_email_reason is not null and email_support_type is null) or
(email is not null and no_email_reason is null and email_support_type is not null))
go



ALTER TABLE dcu_customer_person ADD
  no_email_reason Char(1) NULL
        CONSTRAINT no_email_reason_check_2 CHECK (no_email_reason in ('N', 'G'))
go        
        
ALTER TABLE dcu_customer_person ADD
  email_support_type Char(1) NULL
        CONSTRAINT email_support_type_check_2 CHECK (email_support_type in ('N', 'R', 'C'))
go

begin transaction
go

update dcu_customer_person
set no_email_reason = 'N', email_support_type = null
where email is  null
go

update dcu_customer_person
set no_email_reason = null, email_support_type = 'R'
where email is not null
go

commit
go

ALTER TABLE dcu_customer_person ADD
  CONSTRAINT check_dcu_customer_person_1 CHECK ((email is null and no_email_reason is not null and email_support_type is null) or
(email is not null and no_email_reason is null and email_support_type is not null))
go





CREATE TABLE eca_car_registration
(
  car_registration_id Int NOT NULL,
  mandant_id Int NOT NULL,
  vin Varchar(17) NOT NULL,
  order_number Varchar(30) NULL,
  order_date Datetime2(3) NULL,
  registration_date Datetime2(3) NULL,
  car_line_code Varchar(30) NULL,
  car_body_code Varchar(30) NULL,
  car_design_code Varchar(30) NULL,
  car_engine_type Varchar(30) NULL,
  car_gear_type Varchar(30) NULL,
  car_country_code Varchar(30) NULL,
  car_customer_segment Varchar(30) NULL,
  car_model_year Varchar(30) NULL,
  car_version Varchar(30) NULL,
  car_external_equipment Varchar(30) NULL,
  car_external_colour Varchar(30) NULL,
  car_internal_equipment Varchar(30) NULL,
  car_internal_colour Varchar(30) NULL,
  customer_type Varchar(30) NULL,
  customer_care_type Int NULL,
  salutation_type Int NULL,
  customer_name_1 Nvarchar(100) NULL,
  customer_name_2 Nvarchar(100) NULL,
  street_and_number Nvarchar(50) NULL,
  street_and_number_2 Nvarchar(50) NULL,
  city Nvarchar(50) NULL,
  zip Varchar(10) NULL,
  region Nvarchar(50) NULL,
  country Nvarchar(50) NULL,
  phone Varchar(20) NULL,
  birthday Date NULL,
  dealer_number Varchar(10) NULL,
  dealer_subsidiary_number Varchar(10) NULL,  
  salesman_number Varchar(30) NULL,
  export_date Datetime2(3) NULL,
  create_date Datetime2(3) NULL,
  create_user_id Int NULL,
  change_date Datetime2(3) NULL,
  change_user_id Int NULL
)
go

CREATE INDEX idx_eca_car_registration_1 ON eca_car_registration (mandant_id)
go

ALTER TABLE eca_car_registration ADD CONSTRAINT pk_eca_car_registration PRIMARY KEY (car_registration_id)
go

ALTER TABLE eca_car_registration ADD CONSTRAINT ak_eca_car_registration_1 UNIQUE (mandant_id,vin)
go



CREATE TABLE lsy_region
(
 region_id Int NOT NULL,
 mandant_id Int NOT NULL,
 region_code Varchar(30) NOT NULL,
 region_name Nvarchar(50) NOT NULL,
 is_dealer_region Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lsy_region_1 ON lsy_region (mandant_id)
go

ALTER TABLE lsy_region ADD CONSTRAINT pk_lsy_region PRIMARY KEY (region_id)
go

ALTER TABLE lsy_region ADD CONSTRAINT ak_lsy_region_1 UNIQUE (mandant_id,region_code)
go



CREATE TABLE dsy_region_sales_target
(
 region_sales_target_id Int NOT NULL,
 region_id Int NOT NULL,
 year Int NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 month Int NOT NULL
        CONSTRAINT month_check CHECK ((month >= 1 and month <= 12)),
 sales_target Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dsy_region_sales_target_1 ON dsy_region_sales_target (region_id)
go

ALTER TABLE dsy_region_sales_target ADD CONSTRAINT pk_dsy_region_sales_target PRIMARY KEY (region_sales_target_id)
go

ALTER TABLE dsy_region_sales_target ADD CONSTRAINT ak_dsy_region_sales_target_1 UNIQUE (region_id,year,month)
go


ALTER FUNCTION resolveUserSalesAreas (@aUserId bigint, @aMandantCode VarChar(30), @aResponsible bit)
RETURNS NVarChar(max)
BEGIN
  DECLARE @salesAreas NVarChar(max);     
  DECLARE @salesAreaName NVarChar(100);     
  
  DECLARE salesAreaCursor CURSOR FOR 
    select sa.sales_area_name
    from dsy_user_sales_area usa
         join lsy_sales_area sa on (sa.sales_area_id = usa.sales_area_id)
         join lsy_mandant m on (m.mandant_id = usa.mandant_id) 
    where usa.user_id = @aUserId and m.mandant_code = @aMandantCode and usa.responsible = @aResponsible;
         
  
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
  dbo.resolveUserSalesAreas(u.user_id, 'P', 1) as peugeot_sales_areas,
  pssou.user_ident as peugeot_external_user_ident,
  pssou.rrdi_number as peugeot_rrdi_number,
  pssou.dealer_number as peugeot_dealer_number,
  pssou.dealer_name as peugeot_dealer_name,
  cur.user_role_code as citroen_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'C', 1) as citroen_sales_areas,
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

CREATE PROCEDURE sp_UpdateUserReferences
@aSourceUserId Int,
@aTargetUserId Int
AS
BEGIN

    declare @col1 nvarchar(30)
    declare @col2 nvarchar(30)
    set @col1 = 'create_user_id'
    set @col2 = 'change_user_id'
    
    declare @tbl nvarchar(100)
    declare @isCol1 bit
    declare @isCol2 bit
    declare @q nvarchar(100)

    declare c cursor for (
        SELECT cols.TABLE_NAME, 
            CASE WHEN cols.COLUMN_NAME = @col1 THEN 1 ELSE 0 END,
            CASE WHEN cols.COLUMN_NAME = @col2 THEN 1 ELSE 0 END
        FROM INFORMATION_SCHEMA.COLUMNS as cols
        WHERE cols.COLUMN_NAME IN (@col1, @col2)
            AND cols.TABLE_NAME NOT LIKE '%_sequence' 
            AND cols.TABLE_NAME NOT LIKE 'v_%'
    )
        
    open c
    fetch next from c into @tbl, @isCol1, @isCol2
    while @@FETCH_STATUS = 0 begin
        IF @isCol1 = 1 begin
            SET @q = 'UPDATE ' + @tbl 
                + ' SET ' + @col1 + ' = ' + CAST(@aTargetUserId AS nvarchar(30))
                + ' WHERE ' + @col1 + ' = ' + CAST(@aSourceUserId AS nvarchar(30))
            EXEC(@q)
        end
        IF @isCol2 = 1 begin
            SET @q = 'UPDATE ' + @tbl 
                + ' SET ' + @col2 + ' = ' + CAST(@aTargetUserId AS nvarchar(30))
                + ' WHERE ' + @col2 + ' = ' + CAST(@aSourceUserId AS nvarchar(30))
            EXEC(@q)
        end
        fetch next from c into @tbl, @isCol1, @isCol2
    end
    close c
    deallocate c
    
END
go

ALTER TABLE eca_car_registration ADD CONSTRAINT rel_eca_car_registration_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE lsy_region ADD CONSTRAINT rel_lsy_region_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dsy_region_sales_target ADD CONSTRAINT rel_dsy_region_sales_target_1 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id)
go