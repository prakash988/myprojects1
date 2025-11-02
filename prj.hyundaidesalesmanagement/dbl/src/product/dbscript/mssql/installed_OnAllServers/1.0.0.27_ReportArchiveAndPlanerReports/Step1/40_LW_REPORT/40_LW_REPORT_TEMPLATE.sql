-- This script prepares LW-report template.
-- A manual file upload step is necessary.
-- 27.8.2019, Ladislav Nagy
----------------------------------------------


-- select * from DOKUMENT
-- select * from MODELL_SET_GRUPPE


insert into DOKUMENT (NAME, ERWEITERUNG, DATUM, DATEI, IST_TEMPORAL, KOMPRESSION_TYP)
select 'LW-Report-2019', 'xlsx', getdate(), DATEI, 0, 'B' --(binary/original)
from DOKUMENT
where ID_DOKUMENT = (select min(ID_DOKUMENT) from DOKUMENT)
go

update MODELL_SET_GRUPPE
set ID_DOKUMENT_ALS_REPORT_SCHABLONE = (select MAX(ID_DOKUMENT) from DOKUMENT)
where  NUTZUNG_TYP = 'LW' and JAHR = 2019
go



-- !!!!!!!!!!!!!!!!!  UPLOAD THE REPORT TEMPLATE INTO THE TABLE DOKUMENT MANUALLY !!!!!!!!!!!!!!!!!!

-- select * from DOKUMENT where identitycol = (select max(identitycol) from DOKUMENT)


-- Run v:\tool\UniversalDBTool\main\run\product\UniversalDBTool.exe 
-- Choose provider "Microsoft OLE DB Provider for SQL Server" (it is important to choose the right provider)
-- Enter connection "192.168.87.230,28660" (= old MSSQL server)
-- Enter user name and psw. (with saving option)
-- select * from DOKUMENT where ID_DOKUMENT = 69    (use right ID - see select above)  -- 69 DEV, 49 TEST
-- Open
-- Choose field DATEI
-- Load + choose source file
-- HOTOVO


