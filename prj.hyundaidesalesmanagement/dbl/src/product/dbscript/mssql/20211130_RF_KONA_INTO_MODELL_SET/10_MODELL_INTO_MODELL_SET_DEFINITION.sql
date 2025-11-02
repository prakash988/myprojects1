begin tran 

-- insert model KONA PRE-FL Hybrid into modell_set for RF - 2021 --
insert into MODELL_IN_MODELL_SET (ID_MODELL_GRUPPE_IN_MODELL_SET,MODELL_NAME,DATUM_GUELTIG_BIS) 
select ID_MODELL_GRUPPE_IN_MODELL_SET, N'KONA PRE-FL Hybrid' as MODELL_NAME, NULL as DATUM_GUELTIG_BIS
from MODELL_GRUPPE_IN_MODELL_SET mginms
where mginms.id_modell_set = (
select ID_MODELL_SET from MODELL_SET ms 
where ms.ID_MODELL_SET_GRUPPE = (select mg.ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE mg where mg.JAHR = 2021 and mg.NUTZUNG_TYP = 'RF') 
and NAME = 'KONA HEV'
);

--commit
--rolback