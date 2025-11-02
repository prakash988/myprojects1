/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

CREATE FUNCTION resolveUserSalesAreas (@aUserId bigint, @aMandantCode VarChar(30))
RETURNS NVarChar(max)
BEGIN
  DECLARE @salesAreas NVarChar(max);     
  DECLARE @salesAreaName NVarChar(100);     
  
  DECLARE salesAreaCursor CURSOR FOR 
    select sa.sales_area_name
    from dsy_user_sales_area usa
         join lsy_sales_area sa on (sa.sales_area_id = usa.sales_area_id)
         join lsy_mandant m on (m.mandant_id = usa.mandant_id) 
    where usa.user_id = @aUserId and m.mandant_code = @aMandantCode;
         
  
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


CREATE VIEW v_user_for_grid
 AS
  select 
  u.user_id as user_id,
  u.login_name as login_name,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.visible as visible,
  pur.user_role_code as peugeot_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'P') as peugeot_sales_areas,
  cur.user_role_code as citroen_user_role_code,
  dbo.resolveUserSalesAreas(u.user_id, 'C') as citroen_sales_areas
  
from dsy_user u
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) pur on (pur.user_id = u.user_id and pur.mandant_code = 'P')
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) cur on (cur.user_id = u.user_id and cur.mandant_code = 'C') 
 

go
