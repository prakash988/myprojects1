begin tran
go

ALTER VIEW V_BD_BENUTZER
 AS
  select 
  b./*F*/ID_BENUTZER/*/F*/,
  sb.USER_NAME as /*F*/SSO_USER_NAME/*/F*/,
  sb.ERSTELLUNG_DATUM as /*F*/SSO_ERSTELLUNG_DATUM/*/F*/,
  sb.AENDERUNG_DATUM as /*F*/SSO_AENDERUNG_DATUM/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  h.IST_AKTIV as /*F*/HAENDLER_AKTIV/*/F*/,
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
  ' ' as /*F*/SSO_ROLLEN/*/F*/,
  ' ' as /*F*/SMS_ROLLEN/*/F*/,
  ' ' as /*F*/REGION_LISTE/*/F*/,
  ' ' as /*F*/DISTRIKT_LISTE/*/F*/,
  b.CREATE_DATE as /*F*/ANGELEGT_AM/*/F*/,
  b.CREATE_DATE as /*F*/GEAENDERT_AM/*/F*/,
  convert(date, '2019-01-21 07:08:09', 120) as /*F*/LETZTER_LOGIN/*/F*/
from
  BENUTZER b
  left outer join SSO_BENUTZER sb on (sb.ID_BENUTZER = b.ID_BENUTZER) 
  left outer join HAENDLER h on (b.ID_HAENDLER = h.ID_HAENDLER) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 

go


ALTER VIEW V_BD_LAGERWAGEN
 AS
  select 
  h./*F*/ID_HAENDLER/*/F*/,
  h.IST_AKTIV/*F*/AKTIV/*/F*/,             
  ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/,
  h./*F*/SALES_EROEFFNUNG_DATUM/*/F*/, 
  h./*F*/SALES_KUENDIGUNG_DATUM/*/F*/,
  r.NAME/*F*/REGION_NAME/*/F*/, 
  d.CODE/*F*/DISTRIKT_CODE/*/F*/, 
  d.LEITER_NAME as /*F*/DISTRIKT_LEITER_NAME/*/F*/,
  convert(bit,
          case when h.IST_AKTIV = 1 
                    and jvz.JVZ is not null
                    and ha.IST_NEUWAGEN = 1
                    and (h.ID_HAENDLER=hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK or hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK is null)
               then 1
               else 0
          end) as /*F*/IST_LW_MESSUNG/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,              
  h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,
  h.ORT as /*F*/HAENDLER_ORT/*/F*/,
  hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,
  hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/,
  100 as /*F*/JVZ/*/F*/, -- TODO
  95 as /*F*/JVZ_VORJAHR/*/F*/, -- TODO
  105 as /*F*/JVZ_EINSTUFUNG/*/F*/, -- TODO 
  15 as /*F*/LW_MINDESTENS/*/F*/, -- TODO
  13 as /*F*/LW_MINDESTENS_VORJAHR/*/F*/, -- TODO
  15 as /*F*/GEWERTET/*/F*/, -- TODO
  12 as /*F*/GEWERTET_OHNE_KARENZ/*/F*/, -- TODO
  0 as /*F*/ANZAHL_ROT/*/F*/, -- TODO
  3 as /*F*/ANZAHL_GRAU/*/F*/, -- TODO
  convert(bit, 1) as /*F*/IST_LW_OK/*/F*/ -- TODO 
from
  HAENDLER h  
  left outer join DISTRIKT d on (h.ID_DISTRIKT = d.ID_DISTRIKT) 
  left outer join REGION r on (d.ID_REGION = r.ID_REGION) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE())) 
go

commit