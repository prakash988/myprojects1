-- This script prolongs the field DATENVERARBEITUNG_TYP.PROGRAM_CODE, 
-- initializes the records in DATENVERARBEITUNG_TYP 
-- and corrects CON_DATENAUSTAUSCH_MELDUNG__TYP.
-- 11.4.2019, Ladislav Nagy

-- select * from DATENVERARBEITUNG_TYP
-- select * from DATENVERARBEITUNG
-- sp_help DATENVERARBEITUNG_TYP

ALTER TABLE DATENVERARBEITUNG_TYP
ALTER COLUMN PROGRAM_CODE Varchar(50) NULL



insert into DATENVERARBEITUNG_TYP (ART, BEZEICHNUNG, PROGRAM_CODE)
values ('I', 'Import der DWH Daten', 'IMPORT_DWH_DATEN')             -- DWH = the system "Hyundai Data Management"

insert into DATENVERARBEITUNG_TYP (ART, BEZEICHNUNG, PROGRAM_CODE)
values ('B', 'Berechnung - LW-Planer - Aktuelles Ergebnis', 'LW_AKTUELLES_ERGEBNIS')

insert into DATENVERARBEITUNG_TYP (ART, BEZEICHNUNG, PROGRAM_CODE)
values ('B', 'Berechnung - VFW-Planer - Aktuelles Ergebnis', 'VFW_AKTUELLES_ERGEBNIS')

insert into DATENVERARBEITUNG_TYP (ART, BEZEICHNUNG, PROGRAM_CODE)
values ('B', 'Berechnung - LW-Planer - Stichtagperiode Ergebnis', 'LW_STICHTAG_PERIODE_ERGEBNIS')

insert into DATENVERARBEITUNG_TYP (ART, BEZEICHNUNG, PROGRAM_CODE)
values ('B', 'Berechnung - VFW-Planer - Stichtagperiode Ergebnis', 'VFW_STICHTAG_PERIODE_ERGEBNIS')


ALTER TABLE DATENVERARBEITUNG_MELDUNG
DROP CONSTRAINT CON_DATENAUSTAUSCH_MELDUNG__TYP

ALTER TABLE DATENVERARBEITUNG_MELDUNG
ADD CONSTRAINT CON_DATENAUSTAUSCH_MELDUNG__TYP CHECK (TYP in (
'E', -- Error
'I', -- Ignored ... e.g. record was ignored and not imported 
'W', -- Warning
'F'  -- inFo
))