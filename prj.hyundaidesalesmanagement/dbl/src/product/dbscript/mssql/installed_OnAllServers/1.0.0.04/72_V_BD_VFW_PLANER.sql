-- This script creates a view V_BD_VFW_PLANER and renames the view V_BD_LAGERWAGEN to V_BD_LW_PLANER.
-- 05.03.2019, Ladislav Nagy


CREATE VIEW V_BD_VFW_PLANER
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
          end) as /*F*/IST_VFW_MESSUNG/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,              
  h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,
  h.ORT as /*F*/HAENDLER_ORT/*/F*/,
  hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,
  hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/,
  100 as /*F*/JVZ/*/F*/, -- TODO
  95 as /*F*/JVZ_VORJAHR/*/F*/, -- TODO
  105 as /*F*/JVZ_EINSTUFUNG/*/F*/, -- TODO 
  15 as /*F*/VFW_MINDESTENS/*/F*/, -- TODO
  13 as /*F*/VFW_MINDESTENS_VORJAHR/*/F*/, -- TODO
  15 as /*F*/GEWERTET/*/F*/, -- TODO
  12 as /*F*/GEWERTET_OHNE_KARENZ/*/F*/, -- TODO
  0 as /*F*/ANZAHL_ROT/*/F*/, -- TODO
  3 as /*F*/ANZAHL_GRAU/*/F*/, -- TODO
  convert(bit, 1) as /*F*/IST_VFW_OK/*/F*/ -- TODO 
from
  HAENDLER h  
  left outer join DISTRIKT d on (h.ID_DISTRIKT = d.ID_DISTRIKT) 
  left outer join REGION r on (d.ID_REGION = r.ID_REGION) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE())) 
go

-- select * from V_BD_VFW_PLANER

DROP VIEW V_BD_LAGERWAGEN
go

CREATE VIEW V_BD_LW_PLANER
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
