-- Upload manually VFW-Report_2020.xlsx 

-- select * from DOKUMENT where ID_DOKUMENT = (select ID_DOKUMENT_ALS_REPORT_SCHABLONE from MODELL_SET_GRUPPE where JAHR = 2020 and NUTZUNG_TYP = 'VFW')