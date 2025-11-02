CREATE VIEW V_BD_LAGERWAGEN
 AS
  select 
  h./*F*/ID_HAENDLER/*/F*/,
  h./*F*/AKTIV/*/F*/,             
  ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/,
  h./*F*/SALES_EROEFFNUNG_DATUM/*/F*/, 
  h./*F*/SALES_KUENDIGUNG_DATUM/*/F*/,
  r.NAME/*F*/REGION_NAME/*/F*/, 
  d.CODE/*F*/DISTRIKT_CODE/*/F*/, 
  d.LEITER_NAME as /*F*/DISTRIKT_LEITER_NAME/*/F*/,
  convert(bit,
          case when h.AKTIV = 1 
                    -- TODO  and dealer has a JVZ for the current year 
                    and h.ID_HAENDLER=h.ID_HAENDLER_ALS_HAUPT_STATISTIK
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
  left outer join HAENDLER hh on (h.ID_HAENDLER_ALS_HAUPT_LEGAL = hh.ID_HAENDLER) 

go
