CREATE VIEW [dbo].[V_LW_BESTELLUNG_2023]
as
select x.*
from (select b./*F*/ID_BESTELLUNG/*/F*/,
             ms./*F*/ID_MODELL_SET/*/F*/,
             minms.MODELL_NAME as /*F*/MODELL_NAME/*/F*/, -- Necessary because of Min. Anzahl unterschiedliche Modelle
             b./*F*/MODELL_BEZEICHNUNG/*/F*/,
             b./*F*/FGN/*/F*/,
             b./*F*/BESTELLUNG_NUMMER/*/F*/,
             h./*F*/ID_HAENDLER/*/F*/,
             h.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/,
             hh.ID_HAENDLER as /*F*/ID_HAENDLER_ALS_HAUPT/*/F*/,
             hh.NUMMER as HAUPT_HAENDLER_NUMMER, -- In view but not in EO.
             b.BESTELLUNG_DATUM as /*F*/DATUM_VON/*/F*/,
             dbo.uf_Min7DateSafe(case when b.ZULASSUNG_VERKAUFSTYP_CODE = 'A2' 
                                        and (b.ZULASSUNG_ERFASSUNG_DATUM >= '2021-09-17' and b.ZULASSUNG_ERFASSUNG_DATUM <= '2023-02-28')
                                        and b.ZULASSUNG_ERFASSUNG_DATUM <= dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, b.FAKTURA_DATUM) 
                                   --then dateadd(day, 90 - 1, b.ZULASSUNG_ERFASSUNG_DATUM)
				   then dbo.uf_Min2DateSafe(dateadd(day, 90 - 1, b.ZULASSUNG_ERFASSUNG_DATUM), '2023-02-28')
                                   else dbo.uf_Min2DateSafe(dateadd(day, -1, b.ZULASSUNG_ERFASSUNG_DATUM), 
                                                            dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, b.FAKTURA_DATUM))
                              end,
                              dateadd(day, - 1, b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM),
                              dateadd(day, - 1, b.FAKTURA_STORNO_DATUM),
                              dateadd(day, - 1, b.KFZ_RUECKNAHME_DATUM),
                              dateadd(day, - 1, b.KUNDENVERTRAG_DATUM),
                              dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, cast(getdate() AS date)/*current date without time*/),
                              minms.DATUM_GUELTIG_BIS
                             ) as /*F*/DATUM_BIS/*/F*/,
                msg./*F*/KARENZZEIT_IN_TAGEN/*/F*/
        from BESTELLUNG b
             join MODELL_MATRIX mm on (b.FSC_CODE = mm.FSC_CODE)
             join MODELL_IN_MODELL_SET minms on (minms.MODELL_NAME = mm.MODELL_NAME)
             join MODELL_GRUPPE_IN_MODELL_SET mginms on (mginms.ID_MODELL_GRUPPE_IN_MODELL_SET = minms.ID_MODELL_GRUPPE_IN_MODELL_SET
                                                         and mginms.MODELL_GRUPPE_NAME = mm.MODELL_GRUPPE_NAME)
             join MODELL_SET ms on (ms.ID_MODELL_SET = mginms.ID_MODELL_SET)
             join MODELL_SET_LW mslw on (mslw.ID_MODELL_SET = ms.ID_MODELL_SET)
             join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE 
                                            and msg.JAHR = 2023 /*Year specific for the given view*/
                                            and msg.NUTZUNG_TYP = 'LW')
             join HAENDLER h on (h.ID_HAENDLER = coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG))
             join HAENDLER_IN_HAENDLER_GRUPPE hinhg on (hinhg.ID_HAENDLER = h.ID_HAENDLER and hinhg.JAHR = 2023 /*Year specific for the given view*/)
             join HAENDLER hh on (hh.ID_HAENDLER = hinhg.ID_HAENDLER_ALS_HAUPT_STATISTIK)
             left outer join V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN ir on (ir.ID_BESTELLUNG = b.ID_BESTELLUNG)
        where 
          b.BESTELLUNG_STORNO_DATUM is null
          and (b.BESTELLUNG_DATUM >= '2018-04-12' or FAKTURA_DATUM is not null or PRODUKTION_DATUM is not null)
        ) x
where 
  -- only Bestellungen that are counted at least one day in the given year
  dateadd(day, x.KARENZZEIT_IN_TAGEN, x.DATUM_BIS) >= '2023-01-01'
  and x.DATUM_VON < '2024-01-01'
  and x.DATUM_VON <= x.DATUM_BIS
GO


