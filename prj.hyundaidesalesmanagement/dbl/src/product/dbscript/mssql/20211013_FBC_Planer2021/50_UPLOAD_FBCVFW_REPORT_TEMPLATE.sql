begin tran

insert into DOKUMENT (NAME, ERWEITERUNG, DATUM, DATEI, IST_TEMPORAL, KOMPRESSION_TYP)
select 'FBC-VFW-Report-2021', 'xlsx', getdate(), DATEI, 0, 'B' --(binary/original)
from DOKUMENT
where ID_DOKUMENT = (select min(ID_DOKUMENT) from DOKUMENT)
go

update MODELL_SET_GRUPPE
set ID_DOKUMENT_ALS_REPORT_SCHABLONE = (select MAX(ID_DOKUMENT) from DOKUMENT)
where  NUTZUNG_TYP = 'FBC-VFW' and JAHR = 2021
go

commit

-- Upload manually FBCVFW-Report_2021.xlsx
-- select * from DOKUMENT where ID_DOKUMENT = (select ID_DOKUMENT_ALS_REPORT_SCHABLONE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'FBC-VFW' and JAHR = 2021)
