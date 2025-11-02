exec up_INFO_MODELL_SET_VFW_DEFINITION
select * from imp.HÄNDLERSTAMM
select * from HAENDLER
select * from HAENDLER_ART
select * from imp.HÄNDLERSTAMM

exec up_INFO_MODELL_SET_LW_DEFINITION

select top 3 * from DOKUMENT with(nolock) order by ID_DOKUMENT desc
select count(*) from DOKUMENT order by ID_DOKUMENT desc
select MAX(ID_DOKUMENT) from DOKUMENT order by ID_DOKUMENT desc
insert into DOKUMENT (NAME, ERWEITERUNG, DATUM, DATEI, IST_TEMPORAL, KOMPRESSION_TYP)
select 'Test', ERWEITERUNG, '2019-07-23', DATEI, 0, 'Z'
from DOKUMENT where ID_DOKUMENT = 1


select * from REPORT_ARCHIV
insert into REPORT_ARCHIV (ID_DOKUMENT, ID_REPORT_TYP, ID_ROLLE, PARAMETER, PARAMETER_BESCHREIBUNG, BEMERKUNG, DAUER, DATENSTAND_DATUM)
select (select max(ID_DOKUMENT) from DOKUMENT where NAME = 'Test'),
       (select ID_REPORT_TYP from REPORT_TYP where PROGRAM_CODE = 'LW'),
	   (select ID_ROLLE from ROLLE where PROGRAM_CODE = 'ID-ADM'),
	   'Alle Händler - Parameter',
	   'Alle Händler - Parameterbeschreibung',
	   'Bemerkung vom Benutzer',
	   1234,
	   '2019-07-23 07:21:34'

select * from REPORT_TYP
select * from ROLLE

