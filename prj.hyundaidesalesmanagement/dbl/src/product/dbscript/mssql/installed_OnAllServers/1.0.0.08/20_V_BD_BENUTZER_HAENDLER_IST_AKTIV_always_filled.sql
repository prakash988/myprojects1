-- select * from V_BD_BENUTZER



ALTER VIEW V_BD_BENUTZER
 AS
  select 
  b./*F*/ID_BENUTZER/*/F*/,
  sb.GUID as /*F*/SSO_GUID/*/F*/,
  sb.USER_NAME as /*F*/SSO_USER_NAME/*/F*/,
  sb.ERSTELLUNG_DATUM as /*F*/SSO_ERSTELLUNG_DATUM/*/F*/,
  sb.AENDERUNG_DATUM as /*F*/SSO_AENDERUNG_DATUM/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  coalesce(h.IST_AKTIV, convert(bit, 0)) as /*F*/HAENDLER_AKTIV/*/F*/,
  h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,
  h.ORT as /*F*/HAENDLER_ORT/*/F*/,
  hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,
  hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/,
  sb.FUNKTION_CODE as /*F*/FUNKTION_CODE/*/F*/,
  sb.FUNKTION_BEZEICHNUNG as /*F*/FUNKTION_BEZEICHNUNG/*/F*/,
  b./*F*/NACHNAME/*/F*/,
  b./*F*/VORNAME/*/F*/,
  sb./*F*/EMAIL/*/F*/,
  sb./*F*/TELEFON/*/F*/,
  (SELECT Stuff(
      (SELECT N'; ' + sr.BEZEICHNUNG 
       FROM SSO_BENUTZER_SSO_ROLLE sbsr 
            join SSO_ROLLE sr on (sbsr.ID_SSO_ROLLE = sr.ID_SSO_ROLLE)
       where sbsr.ID_SSO_BENUTZER = sb.ID_SSO_BENUTZER
         and sr.PROGRAM_CODE in ('Geschaeftsfuehrung', 'Verkaufsmanager', 'Verkaufsleiter')
       order by sr.BEZEICHNUNG
       FOR XML PATH(''),TYPE)
  .value('text()[1]','nvarchar(max)'),1,2,N'')) as /*F*/SSO_ROLLEN/*/F*/,
  (SELECT Stuff(
      (SELECT N'; ' + r.BEZEICHNUNG 
       FROM BENUTZER_ROLLE br 
            join ROLLE r on (br.ID_ROLLE = r.ID_ROLLE)
       where br.ID_BENUTZER = b.ID_BENUTZER
       order by r.BEZEICHNUNG
       FOR XML PATH(''),TYPE)
  .value('text()[1]','nvarchar(max)'),1,2,N'')) as /*F*/SMS_ROLLEN/*/F*/,
  (SELECT Stuff(
      (SELECT N'; ' + r.NAME 
       FROM BENUTZER_VERANTWORTLICH_FUER_REGION bvfr
            join REGION r on (bvfr.ID_REGION = r.ID_REGION)
       where bvfr.ID_BENUTZER = b.ID_BENUTZER
       order by r.NAME
       FOR XML PATH(''),TYPE)
  .value('text()[1]','nvarchar(max)'),1,2,N'')) as /*F*/REGION_LISTE/*/F*/,
  (SELECT Stuff(
      (SELECT N'; ' + d.CODE 
       FROM BENUTZER_VERANTWORTLICH_FUER_DISTRIKT bvfd
            join DISTRIKT d on (bvfd.ID_DISTRIKT = d.ID_DISTRIKT)
       where bvfd.ID_BENUTZER = b.ID_BENUTZER
       order by d.CODE
       FOR XML PATH(''),TYPE)
  .value('text()[1]','nvarchar(max)'),1,2,N'')) as /*F*/DISTRIKT_LISTE/*/F*/,
  b.CREATE_DATE as /*F*/ANGELEGT_AM/*/F*/,
  b.CHANGE_DATE as /*F*/GEAENDERT_AM/*/F*/,
  (select MAX(LOGIN_DATUM) from BENUTZER_SESSION bs where bs.ID_BENUTZER = b.ID_BENUTZER) as /*F*/LETZTER_LOGIN/*/F*/
from
  BENUTZER b
  left outer join SSO_BENUTZER sb on (sb.ID_BENUTZER = b.ID_BENUTZER) 
  left outer join HAENDLER h on (b.ID_HAENDLER = h.ID_HAENDLER) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 

go