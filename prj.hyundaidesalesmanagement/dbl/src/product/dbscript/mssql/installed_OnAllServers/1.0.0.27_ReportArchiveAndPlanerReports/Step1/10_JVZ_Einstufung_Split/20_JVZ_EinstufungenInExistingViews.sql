-- The existing views use newly the new JVZ_EINSTUFUNG fields (_LW and _VFW).
-- 10.7.2019, Ladislav Nagy

ALTER VIEW V_BD_LW_PLANER
 AS
  select 
  h./*F*/ID_HAENDLER/*/F*/,
  h.IST_AKTIV/*F*/AKTIV/*/F*/,             
  ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/,
  h./*F*/SALES_EROEFFNUNG_DATUM/*/F*/, 
  h./*F*/SALES_KUENDIGUNG_DATUM/*/F*/,
  r.NAME/*F*/REGION_NAME/*/F*/, 
  d.CODE/*F*/DISTRIKT_CODE/*/F*/, 
  (select case when b.ID_BENUTZER is null 
               then null 
               else b.VORNAME + ' ' + b.NACHNAME -- both fieds are NOT NULL
          end
   from BENUTZER_VERANTWORTLICH_FUER_DISTRIKT bvfd
        join BENUTZER b on (bvfd.ID_BENUTZER = b.ID_BENUTZER)
   where bvfd.ID_DISTRIKT = h.ID_DISTRIKT) as /*F*/DISTRIKT_LEITER_NAME/*/F*/,
  convert(bit,
          case when h.IST_AKTIV = 1 
                    and (jvze.JVZ_EINSTUFUNG_LW is not null or jvz.JVZ is not null)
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
  jvz./*F*/JVZ/*/F*/,
  jvz_vorjahr.JVZ as /*F*/JVZ_VORJAHR/*/F*/,
  jvze./*F*/JVZ_EINSTUFUNG_LW/*/F*/,
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'LW'
         and JAHR = YEAR(GETDATE())
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_LW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_LW, jvz.JVZ)
   ) as /*F*/LW_MINDESTENS/*/F*/,
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'LW'
         and JAHR = YEAR(GETDATE()) - 1
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_LW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_LW, jvz.JVZ)
   ) as /*F*/LW_MINDESTENS_VORJAHR/*/F*/, 
  ae.ANZAHL_GEWERTET as /*F*/GEWERTET/*/F*/, 
  ae.ANZAHL_GEWERTET_OHNE_KARENZ as /*F*/GEWERTET_OHNE_KARENZ/*/F*/,
  ae./*F*/ANZAHL_ROT/*/F*/, 
  ae./*F*/ANZAHL_GRAU/*/F*/,
  case when ae.ANZAHL_ROT = 0 then convert(bit, 1) else convert(bit, 0) end as /*F*/IST_LW_OK/*/F*/ 
from
  HAENDLER h  
  left outer join DISTRIKT d on (h.ID_DISTRIKT = d.ID_DISTRIKT) 
  left outer join REGION r on (d.ID_REGION = r.ID_REGION) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and jvz.JAHR = YEAR(GETDATE())) 
  left outer join HAENDLER_JVZ jvz_vorjahr on (jvz_vorjahr.ID_HAENDLER = h.ID_HAENDLER and jvz_vorjahr.JAHR = YEAR(GETDATE())-1) 
  left outer join HAENDLER_JVZ_EINSTUFUNG jvze on (jvze.ID_HAENDLER = h.ID_HAENDLER and jvze.JAHR = YEAR(GETDATE())) 
  left outer join PLANER_AKTUELLES_ERGEBNIS ae on (ae.ID_HAENDLER = h.ID_HAENDLER and ae.NUTZUNG_TYP = 'LW')

go





ALTER VIEW V_BD_VFW_PLANER
 AS
  select 
  h./*F*/ID_HAENDLER/*/F*/,
  h.IST_AKTIV/*F*/AKTIV/*/F*/,             
  ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/,
  h./*F*/SALES_EROEFFNUNG_DATUM/*/F*/, 
  h./*F*/SALES_KUENDIGUNG_DATUM/*/F*/,
  r.NAME/*F*/REGION_NAME/*/F*/, 
  d.CODE/*F*/DISTRIKT_CODE/*/F*/,   
  (select case when b.ID_BENUTZER is null 
               then null 
               else b.VORNAME + ' ' + b.NACHNAME -- both fieds are NOT NULL
          end
   from BENUTZER_VERANTWORTLICH_FUER_DISTRIKT bvfd
        join BENUTZER b on (bvfd.ID_BENUTZER = b.ID_BENUTZER)
   where bvfd.ID_DISTRIKT = h.ID_DISTRIKT) as /*F*/DISTRIKT_LEITER_NAME/*/F*/,
  convert(bit,
          case when h.IST_AKTIV = 1 
                    and (jvze.JVZ_EINSTUFUNG_VFW is not null or jvz.JVZ is not null)
                    and ha.IST_NEUWAGEN = 1
                    and (h.ID_HAENDLER=hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK or hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK is null)
               then 1
               else 0
          end) as /*F*/IST_VFW_MESSUNG/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,              
  h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,
  h.ORT as /*F*/HAENDLER_ORT/*/F*/,
  hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,
  hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/,
  jvz./*F*/JVZ/*/F*/,
  jvz_vorjahr.JVZ as /*F*/JVZ_VORJAHR/*/F*/,
  jvze./*F*/JVZ_EINSTUFUNG_VFW/*/F*/,
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'VFW'
         and JAHR = YEAR(GETDATE())
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
   ) as /*F*/VFW_MINDESTENS/*/F*/,
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'VFW'
         and JAHR = YEAR(GETDATE()) - 1
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
   ) as /*F*/VFW_MINDESTENS_VORJAHR/*/F*/, 
  ae.ANZAHL_GEWERTET as /*F*/GEWERTET/*/F*/, 
  ae.ANZAHL_GEWERTET_OHNE_KARENZ as /*F*/GEWERTET_OHNE_KARENZ/*/F*/,
  ae./*F*/ANZAHL_ROT/*/F*/, 
  ae./*F*/ANZAHL_GRAU/*/F*/,
  case when ae.ANZAHL_ROT = 0 then convert(bit, 1) else convert(bit, 0) end as /*F*/IST_VFW_OK/*/F*/ 
from
  HAENDLER h  
  left outer join DISTRIKT d on (h.ID_DISTRIKT = d.ID_DISTRIKT) 
  left outer join REGION r on (d.ID_REGION = r.ID_REGION) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and jvz.JAHR = YEAR(GETDATE())) 
  left outer join HAENDLER_JVZ jvz_vorjahr on (jvz_vorjahr.ID_HAENDLER = h.ID_HAENDLER and jvz_vorjahr.JAHR = YEAR(GETDATE())-1) 
  left outer join HAENDLER_JVZ_EINSTUFUNG jvze on (jvze.ID_HAENDLER = h.ID_HAENDLER and jvze.JAHR = YEAR(GETDATE())) 
  left outer join PLANER_AKTUELLES_ERGEBNIS ae on (ae.ID_HAENDLER = h.ID_HAENDLER and ae.NUTZUNG_TYP = 'VFW')

go