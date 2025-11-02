create PROCEDURE UP_GET_MODELL_BESTELLUNG
@IdHaendler int,
@jahr Int,
@nutzung_typ nvarchar(20)
AS
BEGIN

DECLARE @tvTableD TABLE  
    ( id   INT );  

if @nutzung_typ<>'VFW_FILLIALEN'
begin
	declare @IdHaendlerHaupt int

	select @IdHaendlerHaupt=hinhg.ID_HAENDLER_ALS_HAUPT_STATISTIK from HAENDLER h
	join HAENDLER_IN_HAENDLER_GRUPPE hinhg on (hinhg.ID_HAENDLER = h.ID_HAENDLER and hinhg.JAHR = @jahr)
	where h.ID_HAENDLER=@IdHaendler

	insert into @tvTableD
	select ID_HAENDLER from HAENDLER_IN_HAENDLER_GRUPPE where JAHR=@jahr and ID_HAENDLER_ALS_HAUPT_STATISTIK=@IdHaendlerHaupt
end
else
begin
	insert into @tvTableD
	select @IdHaendler
end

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
             --hh.NUMMER as HAUPT_HAENDLER_NUMMER, -- In view but not in EO.
             
			 Convert(date,
			 case when @nutzung_typ = 'LW' then
				b.BESTELLUNG_DATUM 
			 else
				b.ZULASSUNG_ERFASSUNG_DATUM
			 end,104)
			 as /*F*/DATUM_VON/*/F*/,
             
			 case when @nutzung_typ = 'LW' then
			 --LW \
				 dbo.uf_Min7DateSafe(case when b.ZULASSUNG_VERKAUFSTYP_CODE = 'A2' 
                                        and (b.ZULASSUNG_ERFASSUNG_DATUM >= '2021-09-17' and b.ZULASSUNG_ERFASSUNG_DATUM <= '2022-02-28')
                                        and b.ZULASSUNG_ERFASSUNG_DATUM <= dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, b.FAKTURA_DATUM) 
                                   --then dateadd(day, 90 - 1, b.ZULASSUNG_ERFASSUNG_DATUM)
				   then dbo.uf_Min2DateSafe(dateadd(day, 90 - 1, b.ZULASSUNG_ERFASSUNG_DATUM), '2022-02-28')
                                   else dbo.uf_Min2DateSafe(dateadd(day, -1, b.ZULASSUNG_ERFASSUNG_DATUM), 
                                                            dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, b.FAKTURA_DATUM))
                              end,
                              dateadd(day, - 1, b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM),
                              dateadd(day, - 1, b.FAKTURA_STORNO_DATUM),
                              dateadd(day, - 1, b.KFZ_RUECKNAHME_DATUM),
                              dateadd(day, - 1, b.KUNDENVERTRAG_DATUM),
                              dateadd(day, coalesce(ir.LW_MAX_ALTER_IN_TAGEN, mslw.MAX_ALTER_IN_TAGEN) - 1, cast(getdate() AS date)/*current date without time*/),
                              minms.DATUM_GUELTIG_BIS
                             ) 
			--LW /
			when @nutzung_typ = 'VFW_FILLIALEN' then
			--VFW_FILLIALEN \
				dbo.uf_Min3DateSafe(dateadd(day, - 1, b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM),
                                 dateadd(day, coalesce(ir.VFW_MAX_HALTEDAUER_IN_TAGEN, msvfw.MAX_HALTEDAUER_IN_TAGEN) - 1, b.ZULASSUNG_ERFASSUNG_DATUM),
                                 minms.DATUM_GUELTIG_BIS
                                 ) 
			--VFW_FILLIALEN /				
			when (@nutzung_typ = 'FBC-VFW' or @nutzung_typ = 'VFW') then
			--FBC-VFW \
				dbo.uf_Min3DateSafe(dateadd(day, - 1, b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM),
                                 dateadd(day, coalesce(ir.VFW_MAX_HALTEDAUER_IN_TAGEN, msvfwfbc.MAX_HALTEDAUER_IN_TAGEN) - 1, b.ZULASSUNG_ERFASSUNG_DATUM),
                                 minms.DATUM_GUELTIG_BIS
                                 ) 
								 end
			--FBC-VFW /
			as /*F*/DATUM_BIS/*/F*/,
            Convert(int,msg./*F*/KARENZZEIT_IN_TAGEN/*/F*/) as KARENZZEIT_IN_TAGEN
        from BESTELLUNG b
             join MODELL_MATRIX mm on (b.FSC_CODE = mm.FSC_CODE)
             join MODELL_IN_MODELL_SET minms on (minms.MODELL_NAME = mm.MODELL_NAME)
             join MODELL_GRUPPE_IN_MODELL_SET mginms on (mginms.ID_MODELL_GRUPPE_IN_MODELL_SET = minms.ID_MODELL_GRUPPE_IN_MODELL_SET
                                                         and mginms.MODELL_GRUPPE_NAME = mm.MODELL_GRUPPE_NAME)
             join MODELL_SET ms on (ms.ID_MODELL_SET = mginms.ID_MODELL_SET)

             left join MODELL_SET_LW mslw on (mslw.ID_MODELL_SET = ms.ID_MODELL_SET)
			 left join MODELL_SET_VFW_FILLIALEN msvfw on (msvfw.ID_MODELL_SET = ms.ID_MODELL_SET)
			 left join MODELL_SET_VFW msvfwfbc on (msvfwfbc.ID_MODELL_SET = ms.ID_MODELL_SET)

             join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = ms.ID_MODELL_SET_GRUPPE 
                                            and msg.JAHR = @jahr /*Year specific for the given view*/
                                            and msg.NUTZUNG_TYP = @nutzung_typ)
             
			 join HAENDLER h on (h.ID_HAENDLER = case when @nutzung_typ like '%VFW%' 
				then 
				--FBC or VFW \
					b.ID_HAENDLER_ALS_ZULASSUNG 
				--FBC or VFW /
				else 
				--LW \
					coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) 
				--LW /
				end)

             join HAENDLER_IN_HAENDLER_GRUPPE hinhg on (hinhg.ID_HAENDLER = h.ID_HAENDLER and hinhg.JAHR = @jahr /*Year specific for the given view*/)
             join HAENDLER hh on (hh.ID_HAENDLER = hinhg.ID_HAENDLER_ALS_HAUPT_STATISTIK)
             left outer join V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN ir on (ir.ID_BESTELLUNG = b.ID_BESTELLUNG)
        where 

		  @nutzung_typ = 'VFW'
		  and (
		  --VFW \
		  b.ZULASSUNG_ERFASSUNG_DATUM is not null
          and b.ZULASSUNG_VERKAUFSTYP_CODE = 'A3'
          and b.BESTELLUNG_STORNO_DATUM is null
          and b.FAKTURA_STORNO_DATUM is null
          and b.KFZ_RUECKNAHME_DATUM is null
		  and (ms.NAME<>'Santa Fe (Diesel)' or b.KRAFTSTOFFART='Diesel') 
		  --VFW /
		  )
		  or
		  @nutzung_typ = 'VFW_FILLIALEN'
		  and (
		  --VFW_FILLIALEN \
		  b.ZULASSUNG_ERFASSUNG_DATUM is not null
          and b.ZULASSUNG_VERKAUFSTYP_CODE = 'A3'
          and b.BESTELLUNG_STORNO_DATUM is null
          and b.FAKTURA_STORNO_DATUM is null
          and b.KFZ_RUECKNAHME_DATUM is null
		  --VFW_FILLIALEN /
		  )
		  or 
		  @nutzung_typ = 'LW'
		  and
		  (
		  --LW \
          b.BESTELLUNG_STORNO_DATUM is null
          and (b.BESTELLUNG_DATUM >= '2018-04-12' or FAKTURA_DATUM is not null or PRODUKTION_DATUM is not null)
		  --LW /
		  )
		  or
		  @nutzung_typ = 'FBC-VFW'
		  and (
		  --FBC-VFW \
		  b.ZULASSUNG_ERFASSUNG_DATUM is not null
          and b.ZULASSUNG_VERKAUFSTYP_CODE = 'A3'
          and b.BESTELLUNG_STORNO_DATUM is null
          and b.FAKTURA_STORNO_DATUM is null
          and b.KFZ_RUECKNAHME_DATUM is null
		  and (ms.NAME<>'Santa Fe (Diesel)' or b.KRAFTSTOFFART='Diesel') 
		  --FBC-VFW /
		  )

        ) x
where 
 ID_HAENDLER in (SELECT id FROM @tvTableD) 
 and
  -- only Bestellungen that are counted at least one day in the given year
  dateadd(day, x.KARENZZEIT_IN_TAGEN, x.DATUM_BIS) >= '01-01-'+Convert(nvarchar(4),@jahr)
  and x.DATUM_VON < '01-01-'+Convert(nvarchar(4),@jahr+1)
  and x.DATUM_VON <= x.DATUM_BIS
  order by ID_MODELL_SET, DATUM_VON,DATUM_BIS
End
GO
GO


create PROCEDURE [dbo].[UP_GET_MODELL_MATRIX_BESTELLUNG]
@haendlerList nvarchar(max),
@jahr Int,
@nutzung_typ nvarchar(20)
AS
BEGIN

select DISTINCT(b.ID_BESTELLUNG) as /*F*/ID_BESTELLUNG/*/F*/, 
ms.ID_MODELL_SET as /*F*/ID_MODELL_SET/*/F*/, 
mss.DATUM_VON as /*F*/DATUM_VON/*/F*/, 
mss.DATUM_BIS as /*F*/DATUM_BIS/*/F*/, 
ms.MAX_ALTER_IN_TAGEN as /*F*/MAX_ALTER_IN_TAGEN/*/F*/, 
mm.MODELL_NAME as /*F*/MODELL_NAME/*/F*/, 
b.FSC_CODE as /*F*/FSC_CODE/*/F*/, 
b.FGN as /*F*/FGN/*/F*/, 
b.PRODUKTION_DATUM as /*F*/PRODUKTION_DATUM/*/F*/, 
b.ZULASSUNG_DATUM as /*F*/ZULASSUNG_DATUM/*/F*/, 
b.ZULASSUNG_ERFASSUNG_DATUM as /*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/, 
b.MODELL_BEZEICHNUNG as /*F*/MODELL_BEZEICHNUNG/*/F*/, 
b.BESTELLUNG_NUMMER as /*F*/BESTELLUNG_NUMMER/*/F*/, 
b.BESTELLUNG_DATUM as /*F*/BESTELLUNG_DATUM/*/F*/, 
b.FAKTURA_DATUM as /*F*/FAKTURA_DATUM/*/F*/, 
h.nummer as /*F*/HNUMMER/*/F*/, 
Convert(int,coalesce(ir.vfw_Max_Haltedauer_In_Tagen, ms.max_Haltedauer_In_Tagen)) as /*F*/MAX_HALTEDAUER_IN_TAGEN/*/F*/, 
b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM as /*F*/ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/, 
Convert(int,msgr.KARENZZEIT_IN_TAGEN) as /*F*/KARENZZEIT_IN_TAGEN/*/F*/, 
b.BESTELLUNG_STORNO_DATUM as /*F*/BESTELLUNG_STORNO_DATUM/*/F*/, 
b.FAKTURA_STORNO_DATUM as /*F*/FAKTURA_STORNO_DATUM/*/F*/, 
b.KFZ_RUECKNAHME_DATUM as /*F*/KFZ_RUECKNAHME_DATUM/*/F*/, 
b.KUNDENVERTRAG_DATUM  as /*F*/KUNDENVERTRAG_DATUM/*/F*/
from MODELL_MATRIX mm 
inner join MODELL_IN_MODELL_SET mims on mm.MODELL_NAME = mims.MODELL_NAME 
inner join MODELL_GRUPPE_IN_MODELL_SET mgims on (mm.MODELL_GRUPPE_NAME  = mgims.MODELL_GRUPPE_NAME and mims.ID_MODELL_GRUPPE_IN_MODELL_SET = mgims.ID_MODELL_GRUPPE_IN_MODELL_SET) 
inner join MODELL_SET_VFW_FILLIALEN ms on mgims.ID_MODELL_SET = ms.ID_MODELL_SET
inner join MODELL_SET mss on mss.ID_MODELL_SET = ms.ID_MODELL_SET
inner join MODELL_SET_GRUPPE msgr on mss.ID_MODELL_SET_GRUPPE = msgr.ID_MODELL_SET_GRUPPE 
inner join BESTELLUNG b on mm.FSC_CODE = b.FSC_CODE 
inner join HAENDLER h on b.ID_HAENDLER_ALS_ZULASSUNG = h.ID_HAENDLER 
left join V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN ir on ir.ID_BESTELLUNG = b.ID_BESTELLUNG 
where 
h.ID_HAENDLER in (SELECT s FROM [dbo].[Split] (',',@haendlerList))  
and msgr.jahr = @jahr  and msgr.NUTZUNG_TYP = @nutzung_typ and
b.zulassung_Erfassung_Datum < '01-01-'+Convert(nvarchar(4),@jahr+1)--Convert(date,'1.1.2023',104)  
and b.zulassung_Datum is not null and b.ZULASSUNG_VERKAUFSTYP_CODE in ('A3')  
and (b.endkunde_Zulassung_Erfassung_Datum is null or DATEADD(DAY, - 1 + msgr.karenzzeit_In_Tagen, b.endkunde_Zulassung_Erfassung_Datum) >= '01-01-'+Convert(nvarchar(4),@jahr))  
and (b.zulassung_Erfassung_Datum is null or DATEADD(DAY, coalesce(ir.vfw_Max_Haltedauer_In_Tagen, ms.max_Haltedauer_In_Tagen) - 1 + msgr.karenzzeit_In_Tagen, b.zulassung_Erfassung_Datum) >= '01-01-'+Convert(nvarchar(4),@jahr))  
and b.bestellung_Storno_Datum is null  and b.faktura_Storno_Datum is null  and b.kfz_Ruecknahme_Datum is null  
--and ((mss.name != 'Santa Fe (Diesel)') or (b.kraftstoffart = 'Diesel')) 
order by b.bestellung_Datum ASC, b.produktion_Datum ASC, b.bestellung_Nummer ASC

end
