SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

ALTER VIEW [dbo].[V_BD_BLUELINK_FAHRZEUGE]
AS

select 
  vmf.ID_BESTELLUNG,
  vmf.REGION_NAME,
  vmf.DISTRIKT_CODE,
  vmf.ID_HAUPT_HAENDLER as ID_HAENDLER,				--PP 28.07.2023
  vmf.ID_HAUPT_HAENDLER,
  vmf.ID_REGION,
  vmf.ID_DISTRIKT,
  vmf.HAUPT_HAENDLER_NUMMER,
  vmf.HAUPT_HAENDLER_NAME,
  vmf.HAUPT_HAENDLER_NUMMER as HAENDLER_NUMMER,		--PP 28.07.2023
  vmf.HAUPT_HAENDLER_NAME as HAENDLER_NAME,			--PP 28.07.2023
  vmf.FGN,
  vmf.BESTELLUNG_NUMMER,
  vmf.MODELL_NAME,
  vmf.MODELL_BEZEICHNUNG,
  vmf.STATUS,
  vmf.ZULASSUNG_DATUM,
  vmf.ZULASSUNG_ERFASSUNG_DATUM,
  vmf.HAENDLER_NUMMER_ALS_ZULASSUNG,
  vmf.ENDKUNDE_ZULASSUNG_DATUM,
  vmf.ANKUNFT_HAENDLER_DATUM as LIEFERDATUM,
  vmf.VERKAUFSTYP_CODE,
  vmf.ENDKUNDE_VERKAUFSTYP_CODE,
  vmf.BLUELINK_STATUS,
  case when 1 = 1 and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate())
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_STUFE1_ZULASSUNG,
  case when vmf.BLUELINK_STATUS in ('In-Vehicle','In-App') and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate())
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_STUFE1_AKTIVIERUNG,
  case when YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.ENDKUNDE_ZULASSUNG_DATUM is not NULL and vmf.VERKAUFSTYP_CODE not in ('A2', 'A3', 'A4', 'A5', 'F4', 'A7')
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_STUFE2_ZULASSUNG,
  case when (vmf.BLUELINK_STATUS = 'In-App' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.ENDKUNDE_ZULASSUNG_DATUM is not NULL and vmf.VERKAUFSTYP_CODE not in ('A2', 'A3', 'A4', 'A5', 'F4', 'A7'))
			or (vmf.BLUELINK_STATUS = 'In-App' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A2', 'A3', 'A4', 'A5', 'F4') and vmf.ENDKUNDE_VERKAUFSTYP_CODE in ('A1', 'A6', 'A7', 'A8', 'F1', 'F2', 'F3', 'G3'))
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_STUFE2_AKTIVIERUNG,
  case when (vmf.BLUELINK_STATUS not in ('In-App') and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.ENDKUNDE_ZULASSUNG_DATUM is not NULL and vmf.VERKAUFSTYP_CODE not in ('A2', 'A3', 'A4', 'A5', 'F4', 'A7'))
			or (vmf.BLUELINK_STATUS not in ('In-App') and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A2', 'A3', 'A4', 'A5', 'F4') and vmf.ENDKUNDE_VERKAUFSTYP_CODE in ('A1', 'A6', 'A7', 'A8', 'F1', 'F2', 'F3', 'G3'))
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_STUFE2_NICHTAKTIVIERT,
  case when vmf.BLUELINK_STATUS = 'Not-Connected' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A2', 'A3', 'A4', 'A5', 'F4')
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_HDLZUL_KFZ_NICHTAKTIV,
  case when vmf.BLUELINK_STATUS = 'Not-Connected' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A1', 'A6', 'A7', 'A8', 'A9', 'F1', 'F2', 'F3', 'G3', 'G5')
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_KUNZUL_KFZ_NICHTAKTIV,
  case when (vmf.BLUELINK_STATUS = 'In-Vehicle' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A1', 'A6', 'A8', 'A9', 'F1', 'F2', 'F3', 'G3', 'G5'))
			or (vmf.BLUELINK_STATUS = 'In-Vehicle' and YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) and vmf.VERKAUFSTYP_CODE in ('A2', 'A3', 'A4', 'A5', 'F4') and vmf.ENDKUNDE_VERKAUFSTYP_CODE in ('A1', 'A6', 'A7', 'A8', 'F1', 'F2', 'F3', 'G3'))
	   then CAST(1 as bit) else CAST(0 as bit) end as IST_KUNZUL_APP_NICHTAKTIV
from V_BD_MEINE_FAHRZEUGE vmf
where vmf.BLUELINK_STATUS in ('Not-Connected','In-Vehicle','In-App')
and (YEAR(vmf.ZULASSUNG_ERFASSUNG_DATUM) = YEAR(getdate()) or (vmf.VERKAUFSTYP_CODE in ('A2', 'A3', 'A4', 'A5', 'F4') and vmf.ENDKUNDE_VERKAUFSTYP_CODE in ('A1', 'A6', 'A7', 'A8', 'F1', 'F2', 'F3', 'G3')))

GO
