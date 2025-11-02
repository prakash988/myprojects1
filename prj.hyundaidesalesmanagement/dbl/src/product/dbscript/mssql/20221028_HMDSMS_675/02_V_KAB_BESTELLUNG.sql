ALTER VIEW [dbo].[V_KAB_BESTELLUNG]
as
	select b.ID_BESTELLUNG,
			msg.JAHR,
             ms.ID_MODELL_SET,
             ms.NAME as MODELL_SET_NAME,
			 ms.MODELL_SET_WERK,
             b.MODELL_BEZEICHNUNG,
             b.FGN,
			 b.BESTELLUNG_DATUM,
             b.BESTELLUNG_NUMMER,
             h.ID_HAENDLER,
             h.NUMMER as HAENDLER_NUMMER,
             hh.ID_HAENDLER as ID_HAENDLER_ALS_HAUPT,
             hh.NUMMER as HAUPT_HAENDLER_NUMMER,
             b.STATUS,
			 case	when (b.BESTELLUNG_STORNO_DATUM is not null) or (b.BESTELLUNG_DATUM < '2018-04-12' and b.FAKTURA_DATUM is null and b.PRODUKTION_DATUM is null) then convert(char(1), 'S') -- Storniert
					when ZULASSUNG_DATUM is not null and ID_HAENDLER_ALS_ZULASSUNG is not null then convert(char(1), 'Z') -- Zugelassen
					when FAKTURA_DATUM is not null and FAKTURA_STORNO_DATUM is null and KFZ_RUECKNAHME_DATUM is null then convert(char(1), 'F') -- Fakturiert
					else convert(char(1), 'B') -- Bestellt
			 end as PHASE_BESTELLUNG,
			 b.[KUNDENVERTRAG_DATUM],
			 b.[ZULASSUNG_DATUM],
			 b.[ENDKUNDE_ZULASSUNG_DATUM],
			 b.ZULASSUNG_VERKAUFSTYP_CODE as [VERKAUFSTYP_CODE]
        from BESTELLUNG b
             join MODELL_MATRIX mm on (b.FSC_CODE = mm.FSC_CODE)
             join MODELL_IN_MODELL_SET minms on (minms.MODELL_NAME = mm.MODELL_NAME)
             join MODELL_GRUPPE_IN_MODELL_SET mginms on (mginms.ID_MODELL_GRUPPE_IN_MODELL_SET = minms.ID_MODELL_GRUPPE_IN_MODELL_SET
                                                         and mginms.MODELL_GRUPPE_NAME = mm.MODELL_GRUPPE_NAME)
             join MODELL_SET ms on (ms.ID_MODELL_SET = mginms.ID_MODELL_SET)
             join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE 
                                            and msg.NUTZUNG_TYP = 'KAB')
             join HAENDLER h on (h.ID_HAENDLER = coalesce(b.ID_HAENDLER_ALS_AKTUELL, b.ID_HAENDLER_ALS_BESTELLUNG))
             join HAENDLER_IN_HAENDLER_GRUPPE hinhg on (hinhg.ID_HAENDLER = h.ID_HAENDLER and hinhg.JAHR = YEAR(getdate()))
             join HAENDLER hh on (hh.ID_HAENDLER = hinhg.ID_HAENDLER_ALS_HAUPT_STATISTIK)
        where 
             b.BESTELLUNG_STORNO_DATUM is null
			 and b.[ENDKUNDE_ZULASSUNG_DATUM] is NULL

GO