CREATE VIEW [dbo].[V_BD_FBCVFW_PLANER]
 AS
  select 
  h./*F*/ID_HAENDLER/*/F*/,
  h.IST_AKTIV/*F*/AKTIV/*/F*/,             
  ha.IST_NEUWAGEN as /*F*/IST_NEUWAGEN_HAENDLER_ART/*/F*/,
  case when exists (select *
                    from HAENDLER_VERTRAG hv
                    where hv.ID_HAENDLER = h.ID_HAENDLER 
                          and VERTRAG_ART_ID = 1 -- NW/Neuwagen contract
                          and DATUM_BEGINN <= cast(getdate() as date)  
                          and (DATUM_ENDE is null 
                               or DATUM_ENDE >= cast(getdate() as date)
                               ) 
                    ) then convert(bit, 1) else convert(bit, 0) end as /*F*/IST_NEUWAGEN_HAENDLER/*/F*/,  
  h./*F*/SALES_EROEFFNUNG_DATUM/*/F*/, 
  h./*F*/SALES_KUENDIGUNG_DATUM/*/F*/,
  r.NAME/*F*/REGION_NAME/*/F*/, 
  d.CODE/*F*/DISTRIKT_CODE/*/F*/,   
  (select top 1 case when b.ID_BENUTZER is null 
               then null 
               else b.VORNAME + ' ' + b.NACHNAME -- both fieds are NOT NULL
          end
   from BENUTZER_VERANTWORTLICH_FUER_DISTRIKT bvfd
        join BENUTZER b on (bvfd.ID_BENUTZER = b.ID_BENUTZER)
   where bvfd.ID_DISTRIKT = h.ID_DISTRIKT) as /*F*/DISTRIKT_LEITER_NAME/*/F*/,
  convert(bit,
          case when (jvze.JVZ_EINSTUFUNG_VFW is not null or jvz.JVZ is not null)
                    and exists (select *
                                from HAENDLER_VERTRAG hv
                                where hv.ID_HAENDLER = h.ID_HAENDLER 
                                      and VERTRAG_ART_ID = 1 -- NW/Neuwagen contract
                                      and DATUM_BEGINN <= cast(getdate() as date)  
                                      and (DATUM_ENDE is null 
                                           or DATUM_ENDE >= cast(getdate() as date)
                                          ) 
                                )
                    and exists (select *
                                from HAENDLER_VERTRAG hv
                                where hv.ID_HAENDLER = h.ID_HAENDLER 
                                      and VERTRAG_ART_ID = 5 -- Business Center contract
                                      and DATUM_BEGINN <= cast(getdate() as date)  
                                      and (DATUM_ENDE is null 
                                           or DATUM_ENDE >= cast(getdate() as date)
                                          ) 
                                )
                    and (h.ID_HAENDLER=hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK or hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK is null)
               then 1
               else 0
          end) as /*F*/IST_FBC_MESSUNG/*/F*/,
  ha.BEZEICHNUNG as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/,
  h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,              
  h.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,
  h.ORT as /*F*/HAENDLER_ORT/*/F*/,
  hh.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,
  hh.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/, 
  hhp.NUMMER as /*F*/HAUPT_POOLING_HAENDLER_NUMMER/*/F*/,
  hhp.NAME_1 as /*F*/HAUPT_POOLING_HAENDLER_NAME/*/F*/,  
  jvz./*F*/JVZ/*/F*/,
  jvz_vorjahr.JVZ as /*F*/JVZ_VORJAHR/*/F*/,
  jvze./*F*/JVZ_EINSTUFUNG_VFW/*/F*/,
  (select sum(coalesce(xhje.JVZ_EINSTUFUNG_VFW, xhj.JVZ, 0)) 
	   from HAENDLER_IN_HAENDLER_GRUPPE xhing
	   left outer join HAENDLER_JVZ xhj on (xhing.ID_HAENDLER = xhj.ID_HAENDLER and xhj.JAHR = YEAR(GETDATE()))
	   left outer join HAENDLER_JVZ_EINSTUFUNG xhje on (xhing.ID_HAENDLER = xhje.ID_HAENDLER and xhje.JAHR = YEAR(GETDATE()))
	   where xhing.ID_HAENDLER_ALS_HAUPT_POOLING = hihg.ID_HAENDLER_ALS_HAUPT_POOLING    
			and xhing.ID_HAENDLER = xhing.ID_HAENDLER_ALS_HAUPT_STATISTIK /* COUNT ONLY MAIN DEALER OF GROUP OR SINGLE DEALER */   
			and exists(select 1 
					from MODELL_SET_GRUPPE xmsg 
					join MODELL_SET_GRUPPE_PLANER xmsgp on (xmsg.ID_MODELL_SET_GRUPPE = xmsgp.ID_MODELL_SET_GRUPPE)
					where xmsgp.IST_POOLING_AKTIV = 1 
						  and xmsg.JAHR = YEAR(GETDATE())
						  and xmsg.NUTZUNG_TYP = 'FBC-VFW'
				 )) as /*F*/JVZ_POOLING/*/F*/,  
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'FBC-VFW'
         and JAHR = YEAR(GETDATE())
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and (ms.DATUM_VON is null or ms.DATUM_VON <= CAST(GETDATE() AS date)) /*date without time*/
         and (ms.DATUM_BIS is null or ms.DATUM_BIS >= CAST(GETDATE() AS date)) /*date without time*/
         and (ms.HAENDLER_VERTRAG_ART_ID is null 
              or hh.ID_HAENDLER in (select ID_HAENDLER 
                                    from HAENDLER_VERTRAG loc 
                                     where loc.VERTRAG_ART_ID = ms.HAENDLER_VERTRAG_ART_ID 
                                          and (loc.DATUM_BEGINN <= CAST(GETDATE() AS date)) /*date without time*/
                                          and (loc.DATUM_ENDE is null or loc.DATUM_ENDE >= CAST(GETDATE() AS date)) /*date without time*/
                                    )
             )
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
   ) as /*F*/FBC_MINDESTENS/*/F*/,
  (select sum(msma.MIN_ANZAHL)
   from MODELL_SET_GRUPPE msg
        join MODELL_SET ms on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_GRUPPE_JVZ_STUFE msgjs on (msgjs.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE)
        join MODELL_SET_MIN_ANZAHL msma on (msma.ID_MODELL_SET_GRUPPE_STUFE = msgjs.ID_MODELL_SET_GRUPPE_JVZ_STUFE and msma.ID_MODELL_SET = ms.ID_MODELL_SET)
   where msg.NUTZUNG_TYP = 'FBC-VFW'
         and JAHR = YEAR(GETDATE()) - 1
         and ms.ID_MODELL_SET_ALS_HAUPT is null -- count only Modellsets on the highest level
         and (ms.DATUM_VON is null or ms.DATUM_VON <= DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), -1)) /*31.12. of the previous year*/
         and (ms.DATUM_BIS is null or ms.DATUM_BIS >= DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), -1)) /*31.12. of the previous year*/
         and (ms.HAENDLER_VERTRAG_ART_ID is null 
              or hh.ID_HAENDLER in (select ID_HAENDLER 
                                    from HAENDLER_VERTRAG loc 
                                     where loc.VERTRAG_ART_ID = ms.HAENDLER_VERTRAG_ART_ID 
                                          and (loc.DATUM_BEGINN <= DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), -1)) /*31.12. of the previous year*/
                                          and (loc.DATUM_ENDE is null or loc.DATUM_ENDE >= DATEADD(yy, DATEDIFF(yy, 0, GETDATE()), -1)) /*31.12. of the previous year*/
                                    )
             )
         and msgjs.JVZ_VON <= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
         and msgjs.JVZ_BIS >= coalesce(jvze.JVZ_EINSTUFUNG_VFW, jvz.JVZ)
   ) as /*F*/FBC_MINDESTENS_VORJAHR/*/F*/, 
  ae.ANZAHL_GEWERTET as /*F*/GEWERTET/*/F*/, 
  ae.ANZAHL_GEWERTET_OHNE_KARENZ as /*F*/GEWERTET_OHNE_KARENZ/*/F*/,
  ae./*F*/ANZAHL_ROT/*/F*/, 
  ae./*F*/ANZAHL_GRAU/*/F*/,
  case when ae.ANZAHL_ROT = 0 then convert(bit, 1) else convert(bit, 0) end as /*F*/IST_FBC_OK/*/F*/ 
from
  HAENDLER h  
  left outer join DISTRIKT d on (h.ID_DISTRIKT = d.ID_DISTRIKT) 
  left outer join REGION r on (d.ID_REGION = r.ID_REGION) 
  left outer join HAENDLER_ART ha on (h.ID_HAENDLER_ART = ha.ID_HAENDLER_ART) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg on (h.ID_HAENDLER = hihg.ID_HAENDLER and hihg.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh on (hihg.ID_HAENDLER_ALS_HAUPT_STATISTIK = hh.ID_HAENDLER) 
  left outer join HAENDLER hhp on (hihg.ID_HAENDLER_ALS_HAUPT_POOLING = hhp.ID_HAENDLER) 
  left outer join HAENDLER_JVZ jvz on (jvz.ID_HAENDLER = h.ID_HAENDLER and jvz.JAHR = YEAR(GETDATE())) 
  left outer join HAENDLER_JVZ jvz_vorjahr on (jvz_vorjahr.ID_HAENDLER = h.ID_HAENDLER and jvz_vorjahr.JAHR = YEAR(GETDATE())-1) 
  left outer join HAENDLER_JVZ_EINSTUFUNG jvze on (jvze.ID_HAENDLER = h.ID_HAENDLER and jvze.JAHR = YEAR(GETDATE())) 
  left outer join PLANER_AKTUELLES_ERGEBNIS ae on (ae.ID_HAENDLER = h.ID_HAENDLER and ae.NUTZUNG_TYP = 'FBC-VFW')
GO


