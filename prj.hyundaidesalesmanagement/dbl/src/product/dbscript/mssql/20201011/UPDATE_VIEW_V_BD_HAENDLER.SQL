USE [HMD_SMS_DEV]
GO

/****** Object:  View [dbo].[V_BD_HAENDLER]    Script Date: 10/11/2021 4:52:46 PM ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


ALTER VIEW [dbo].[V_BD_HAENDLER]
AS select 
h./*F*/ID_HAENDLER/*/F*/
,coalesce(h.IST_AKTIV, convert(bit, 0)) as /*F*/HAENDLER_AKTIV/*/F*/
,ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/
,h.SALES_EROEFFNUNG_DATUM as /*F*/SALES_EROEFFNUNG_DATUM/*/F*/
,h.SALES_KUENDIGUNG_DATUM as /*F*/SALES_KUENDIGUNG_DATUM/*/F*/
,r.[NAME] as /*F*/REGION_NAME/*/F*/
,d.CODE as /*F*/DISTRIKT_CODE/*/F*/
,(select case when b.ID_BENUTZER is null 
               then null 
               else b.VORNAME + ' ' + b.NACHNAME -- both fieds are NOT NULL
          end
   from BENUTZER_VERANTWORTLICH_FUER_DISTRIKT bvfd
        join BENUTZER b on (bvfd.ID_BENUTZER = b.ID_BENUTZER)
   where bvfd.ID_DISTRIKT = h.ID_DISTRIKT and b.ID_HAENDLER = h.ID_HAENDLER) as /*F*/DISTRIKT_LEITER_NAME/*/F*/
,ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/
,h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/
,h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/
,h.ORT as /*F*/HAENDLER_ORT/*/F*/
,hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/
,hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/
,hhp.NUMMER as /*F*/HAUPT_POOLING_HAENDLER_NUMMER/*/F*/
,hhp.NAME_1 as /*F*/HAUPT_POOLING_HAENDLER_NAME/*/F*/
,jvz./*F*/JVZ/*/F*/
,jvz_vorjahr.JVZ as /*F*/JVZ_VORJAHR/*/F*/
from HAENDLER h
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK = hh.ID_HAENDLER)
  left outer join HAENDLER hhp on (hihg.ID_HAENDLER_ALS_HAUPT_POOLING = hhp.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and jvz.JAHR = YEAR(GETDATE())) 
  left outer join HAENDLER_JVZ jvz_vorjahr on (jvz_vorjahr.ID_HAENDLER = h.ID_HAENDLER and jvz_vorjahr.JAHR = YEAR(GETDATE())-1) 
  left outer join DISTRIKT d on h.ID_DISTRIKT = d.ID_DISTRIKT
  left outer join REGION r on d.ID_REGION = r.ID_REGION

GO


