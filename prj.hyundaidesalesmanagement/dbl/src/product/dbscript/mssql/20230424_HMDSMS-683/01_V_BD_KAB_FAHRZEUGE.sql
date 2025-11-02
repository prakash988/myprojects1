ALTER VIEW [dbo].[V_BD_KAB_FAHRZEUGE]
AS

select 
m.MODELL_SET_WERK,a.* from 
(
select 
  vmf.ID_BESTELLUNG,
  REGION_NAME = r.NAME,
  DISTRIKT_CODE = d.CODE,
  vmf.ID_HAENDLER,
  vmf.ID_HAUPT_HAENDLER,
  r.ID_REGION,
  d.ID_DISTRIKT,
  vmf.HAUPT_HAENDLER_NUMMER,
  vmf.HAUPT_HAENDLER_NAME,
  vmf.HAENDLER_NUMMER,
  vmf.HAENDLER_NAME,
  vmf.FGN,
  vmf.BESTELLUNG_NUMMER,
  vmf.MODELL_NAME,
  vmf.MODELL_BEZEICHNUNG,
  vmf.MODELL_CODE,
  vmf.FSC_CODE,
  vmf.FARBE_NAME_AUSSEN,
  vmf.PHASE_BESTELLUNG,
  vmf.STATUS,
  vmf.STATUS_DATUM_VON,     
  vmf.BESTELLUNG_DATUM,
  vmf.PRODUKTION_DATUM,
  vmf.ANKUNFT_HAENDLER_DATUM,
  vmf.FAKTURA_DATUM,
  vmf.STANDTAGE_SEIT_FAKTURA,
  vmf.KUNDENVERTRAG_DATUM,
  vmf.ZULASSUNG_DATUM,
  CAST(NULL as datetime) as PLAN_ZULASSUNG_DATUM,
  vmf.HAENDLER_NUMMER_ALS_ZULASSUNG,
  vmf.ENDKUNDE_ZULASSUNG_DATUM,
  vmf.VERKAUFSTYP_NAME,
  vmf.VERKAUFSTYP_CODE,
  vmf.ENDKUNDE_NAME,
  vmf.KUNDENVERTRAG_ART,
  ID_MODELL_SET = (select ms.ID_MODELL_SET
					from MODELL_MATRIX mm
					join MODELL_IN_MODELL_SET minms on (minms.MODELL_NAME = mm.MODELL_NAME)
					join MODELL_GRUPPE_IN_MODELL_SET mginms on (mginms.ID_MODELL_GRUPPE_IN_MODELL_SET = minms.ID_MODELL_GRUPPE_IN_MODELL_SET
																and mginms.MODELL_GRUPPE_NAME = mm.MODELL_GRUPPE_NAME)
					join MODELL_SET ms on ms.ID_MODELL_SET = mginms.ID_MODELL_SET
					join MODELL_SET_GRUPPE msg on msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE and msg.JAHR = YEAR(getdate()) and msg.NUTZUNG_TYP = 'KAB'
					where mm.FSC_CODE = vmf.FSC_CODE
  ),
  ZULASSUNG_ERFASST_AM=vmf.ZULASSUNG_ERFASSUNG_DATUM, 
  STANDTAGE_SEIT_LIEFERUNG=vmf.STANDTAGE_SEIT_HAENDLER_ANKUNFT
from V_BD_MEINE_FAHRZEUGE vmf
join HAENDLER h on h.ID_HAENDLER=vmf.ID_HAUPT_HAENDLER 
join DISTRIKT d on d.ID_DISTRIKT=h.ID_DISTRIKT
join REGION r on r.ID_REGION=d.ID_REGION

where [KUNDENVERTRAG_DATUM] is not NULL
and ([ZULASSUNG_DATUM] is NULL
  and ((([PHASE_BESTELLUNG] = 'B' and [STATUS] in (N'Backorder', N'	', N'in Transit', N'Ankunft Importlager', N'im PDI', N'Transport zu Importlager läuft'))
        or ([PHASE_BESTELLUNG] = 'F' and [STATUS] in (N'Ankunft Händler', N'Transport zu Händler läuft',N'im Händlerbestand (fakturiert)',N'Transport zu Händler abgeschlossen',N'im Händlerbestand (fakturiert und bestätigt)')
		)))
      or ([PHASE_BESTELLUNG] = 'Z' and [VERKAUFSTYP_CODE] in ('A2', 'A3', 'A4', 'A5') and [ENDKUNDE_ZULASSUNG_DATUM] is NULL))
) a
left join MODELL_SET m on a.ID_MODELL_SET=m.ID_MODELL_SET

GO
