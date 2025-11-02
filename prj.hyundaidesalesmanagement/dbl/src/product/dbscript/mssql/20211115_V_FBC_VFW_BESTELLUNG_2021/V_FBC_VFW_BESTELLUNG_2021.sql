

CREATE VIEW [dbo].[V_FBC_VFW_BESTELLUNG_2021]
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
             b.ZULASSUNG_ERFASSUNG_DATUM as /*F*/DATUM_VON/*/F*/,
             dbo.uf_Min3DateSafe(dateadd(day, - 1, b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM),
                                 dateadd(day, coalesce(ir.VFW_MAX_HALTEDAUER_IN_TAGEN, msvfw.MAX_HALTEDAUER_IN_TAGEN) - 1, b.ZULASSUNG_ERFASSUNG_DATUM),
                                 minms.DATUM_GUELTIG_BIS
                                 ) as /*F*/DATUM_BIS/*/F*/,
             msg./*F*/KARENZZEIT_IN_TAGEN/*/F*/
        from BESTELLUNG b
             join MODELL_MATRIX mm on (b.FSC_CODE = mm.FSC_CODE)
             join MODELL_IN_MODELL_SET minms on (minms.MODELL_NAME = mm.MODELL_NAME)
             join MODELL_GRUPPE_IN_MODELL_SET mginms on (mginms.ID_MODELL_GRUPPE_IN_MODELL_SET = minms.ID_MODELL_GRUPPE_IN_MODELL_SET
                                                         and mginms.MODELL_GRUPPE_NAME = mm.MODELL_GRUPPE_NAME)
             join MODELL_SET ms on (ms.ID_MODELL_SET = mginms.ID_MODELL_SET)
             join MODELL_SET_VFW msvfw on (msvfw.ID_MODELL_SET = ms.ID_MODELL_SET)
             join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE 
                                            and msg.JAHR = 2021/*Year specific for the given view*/
                                            and msg.NUTZUNG_TYP = 'FBC-VFW')
             join HAENDLER h on (h.ID_HAENDLER = b.ID_HAENDLER_ALS_ZULASSUNG)
             join HAENDLER_IN_HAENDLER_GRUPPE hinhg on (hinhg.ID_HAENDLER = h.ID_HAENDLER and hinhg.JAHR = 2021/*Year specific for the given view*/)
             join HAENDLER hh on (hh.ID_HAENDLER = hinhg.ID_HAENDLER_ALS_HAUPT_STATISTIK)
             left outer join V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN ir on (ir.ID_BESTELLUNG = b.ID_BESTELLUNG)
        where 
          b.ZULASSUNG_ERFASSUNG_DATUM is not null
          and b.ZULASSUNG_VERKAUFSTYP_CODE = 'A3'
          and b.BESTELLUNG_STORNO_DATUM is null
          and b.FAKTURA_STORNO_DATUM is null
          and b.KFZ_RUECKNAHME_DATUM is null
          and (ms.NAME<>'Santa Fe (Diesel)' or b.KRAFTSTOFFART='Diesel') 
        ) x
where 
  -- only Bestellungen that are counted at least one day in the given year
  dateadd(day, x.KARENZZEIT_IN_TAGEN, x.DATUM_BIS) >= '2021-01-01'
  and x.DATUM_VON < '2022-01-01'
  and x.DATUM_VON <= x.DATUM_BIS
GO


