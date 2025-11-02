
ALTER PROCEDURE [dbo].[UP_GENERATE_KUNDENAUFTRAGSBANK_DATA]
@date Date
as
BEGIN

if @date is null
	set @date = getdate()

if exists (select * from KUNDENAUFTRAGSBANK where STATUS_DATUM=@date)
	delete from KUNDENAUFTRAGSBANK where STATUS_DATUM=@date

select *, NWInProduktion=(select count(*) from [V_BD_KAB_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = 'Backorder'
),
NWImTransit=(
select count(*) from [V_BD_MEINE_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = N'Transport zu Importlager läuft'),
NWImHMDLager=(
select count(*) from [V_BD_MEINE_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = N'Ankunft Importlager'),

NWImHandlerbestandFakturiert=(
select count(*) from [V_BD_MEINE_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'F'
and [STATUS] in (N'Ankunft Händler',N'Transport zu Händler läuft')),
NWImHandlerbestandFakturiertBestaetigt=(
select count(*) from [V_BD_MEINE_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'F'
and [STATUS] = N'Transport zu Händler abgeschlossen'),

VfWImHandlerbestand=(
select count(*) from [V_BD_MEINE_FAHRZEUGE]
where HAUPT_HAENDLER_NUMMER = v.HAUPT_HAENDLER_NUMMER
and [PHASE_BESTELLUNG] = 'Z'
and [VERKAUFSTYP_CODE] in ('A2', 'A3', 'A4', 'A5')
and [KUNDENVERTRAG_DATUM] is not NULL
and [ENDKUNDE_ZULASSUNG_DATUM] is NULL),
EZZiel=Coalesce((
select Coalesce(MVZ,0) from HAENDLER_MVZ
where ID_HAENDLER = v.ID_HAENDLER
and JAHR = case when MONTH(@date) > 11 then YEAR(@date) /*+ 1*/ else YEAR(@date) end	-- - 1
and MONAT = case MONTH(@date)
				when 12 then 1
				else MONTH(@date) + 1 end),0),
EZZiel1=Coalesce((
select Coalesce(MVZ,0) from HAENDLER_MVZ
where ID_HAENDLER = v.ID_HAENDLER
and JAHR = case when MONTH(@date) > 10 then YEAR(@date) /*+ 1*/ else YEAR(@date) end	-- - 1
and MONAT = case MONTH(@date)
				when 11 then 1
				when 12 then 2
				else MONTH(@date) + 1 end),0),
EZZiel2=Coalesce((
select Coalesce(MVZ,0) from HAENDLER_MVZ
where ID_HAENDLER = v.ID_HAENDLER
and JAHR = case when MONTH(@date) > 9 then YEAR(@date) /*+ 1*/ else YEAR(@date) end		-- - 1
and MONAT = case MONTH(@date)
				when 10 then 1
				when 11 then 2
				when 12 then 3
				else MONTH(@date) - 2 end),0)
into #vaTemp
from 
(select distinct ID_HAENDLER=ID_HAUPT_HAENDLER, ID_REGION, ID_DISTRIKT, REGION_NAME, DISTRIKT_CODE, HAUPT_HAENDLER_NAME, HAUPT_HAENDLER_NUMMER, NODE_TYP='H'
from [V_BD_KAB_FAHRZEUGE] vbd
) v

/*
(select va.*,h.ID_HAENDLER,r.ID_REGION,d.ID_DISTRIKT from 
(
select distinct REGION_NAME, DISTRIKT_CODE, HAUPT_HAENDLER_NAME, HAUPT_HAENDLER_NUMMER, NODE_TYP='H'
from [V_BD_MEINE_FAHRZEUGE] vbd
where REGION_NAME is not null and DISTRIKT_CODE is not null and HAUPT_HAENDLER_NAME is not null
) va
join REGION r on r.NAME=va.REGION_NAME
join DISTRIKT d on d.CODE=va.DISTRIKT_CODE
join HAENDLER h on h.NUMMER=va.HAUPT_HAENDLER_NUMMER and h.ID_DISTRIKT=d.ID_DISTRIKT
) v
*/


select * into #vTemp
from #vaTemp
order by REGION_NAME, DISTRIKT_CODE, HAUPT_HAENDLER_NAME

--Models
/*
select ms.ID_MODELL_SET, ms.NAME, ms.MODELL_SET_WERK from MODELL_SET ms
inner join MODELL_SET_GRUPPE msg on msg.ID_MODELL_SET_GRUPPE=ms.ID_MODELL_SET_GRUPPE
where msg.NUTZUNG_TYP='KAB' and msg.JAHR=2022
--order by ms.SORTIERUNG_INDEX
order by  MODELL_SET_WERK, NAME
*/

select ID_MODELL_SET, MODELL_SET_NAME, MODELL_SET_WERK, ID_HAENDLER_ALS_HAUPT
into #carVTemp
from [V_KAB_BESTELLUNG] v
where Jahr=Datepart(year,@date)
group by ID_MODELL_SET, MODELL_SET_NAME, MODELL_SET_WERK,ID_HAENDLER_ALS_HAUPT

select *,NWinProduktion=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET and
[KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = 'Backorder'),
NWimTransit=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = N'Transport zu Importlager läuft'
),
NWimHMDLager=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'B'
and [STATUS] = N'Ankunft Importlager'),

NWImHandlerbestandFakturiert=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'F'
and [STATUS] in (N'Ankunft Händler',N'Transport zu Händler läuft')),
NWImHandlerbestandFakturiertBestaetigt=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET
and [KUNDENVERTRAG_DATUM] is not NULL
and [ZULASSUNG_DATUM] is NULL
and [PHASE_BESTELLUNG] = 'F'
and [STATUS] = N'Transport zu Händler abgeschlossen'),

VfWimHandlerbestand=(select count(*) 
from [V_KAB_BESTELLUNG]
where Jahr=Datepart(year,@date) and ID_HAENDLER_ALS_HAUPT = v.ID_HAENDLER_ALS_HAUPT and
ID_MODELL_SET=v.ID_MODELL_SET
and [PHASE_BESTELLUNG] = 'Z'
and [VERKAUFSTYP_CODE] in ('A2', 'A3', 'A4', 'A5')
and [KUNDENVERTRAG_DATUM] is not NULL
and [ENDKUNDE_ZULASSUNG_DATUM] is NULL
) 
into #carTemp
from #carVTemp v 

declare @idRegion int,@idDistrikt int,@districtCode nvarchar(5), @NodeId int = 0, @Id int = 0,
 @idLocalHaendler int, @modellSetWerk nvarchar(10)

DECLARE @mswTable TABLE  
    ( Id   INT  identity(1,1) NOT NULL ,  
      Name   nvarCHAR(10) );  

DECLARE @sumTable TABLE  
    ( Id   INT  identity(1,1) NOT NULL ,  
      NWinProduktion  int,
	  NWimTransit  int,
	  NWimHMDLager  int,
	  NWImHandlerbestandFakturiert  int,
	  NWImHandlerbestandFakturiertBestaetigt  int,
	  VfWimHandlerbestand  int
	  );  


DECLARE C1 CURSOR FOR

select distinct ID_REGION from #vTemp

OPEN C1
	FETCH NEXT FROM C1 INTO @idRegion
	WHILE (@@FETCH_STATUS = 0) BEGIN
	   
	   set @NodeId = @NodeId + 1

	   insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
	   select ID=@NodeId,PARENT_ID=null, ID_REGION, ID_DISTRIKT=null, ID_HAENDLER=null, ID_MODELL_SET = null,NODE_TYP='R',NAME='Region ' + REGION_NAME, MODELL_SET_WERK=null,
sum(NWinProduktion),sum(NWimTransit),sum(NWimHMDLager),sum(NWImHandlerbestandFakturiert)
,sum(NWImHandlerbestandFakturiertBestaetigt)
,sum(VfWimHandlerbestand),sum(EZZiel),sum(EZZiel1)
,sum(EZZiel2), @date
from #vTemp
where ID_REGION=@idRegion
group by REGION_NAME, ID_REGION

DECLARE C2 CURSOR FOR
	select distinct ID_DISTRIKT, DISTRIKT_CODE from #vTemp
	where ID_REGION=@idRegion
	order by DISTRIKT_CODE
	
OPEN C2
	FETCH NEXT FROM C2 INTO @idDistrikt, @districtCode
	WHILE (@@FETCH_STATUS = 0) BEGIN

	set @Id = @NodeId + @Id + 1

	insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,   VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
select ID=@Id,PARENT_ID=@NodeId,ID_REGION=null, ID_DISTRIKT, ID_HAENDLER=null,ID_MODELL_SET = null, NODE_TYP='D',NAME='Distrikt ' + DISTRIKT_CODE, MODELL_SET_WERK=null,
sum(NWinProduktion),sum(NWimTransit),sum(NWimHMDLager),sum(NWImHandlerbestandFakturiert),sum(NWImHandlerbestandFakturiertBestaetigt),
sum(VfWimHandlerbestand),sum(EZZiel),sum(EZZiel1)
,sum(EZZiel2), @date
from #vTemp
where ID_DISTRIKT=@idDistrikt
group by DISTRIKT_CODE,ID_DISTRIKT
	
	DECLARE C3 CURSOR FOR
	
	select ID_HAENDLER
	from #vTemp
	where ID_DISTRIKT=@idDistrikt
	
OPEN C3
	FETCH NEXT FROM C3 INTO @idLocalHaendler
	WHILE (@@FETCH_STATUS = 0) BEGIN


	insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,	   VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
	select ID=ID_HAENDLER,PARENT_ID=@Id,ID_REGION=@idRegion, ID_DISTRIKT=@idDistrikt, ID_HAENDLER,ID_MODELL_SET = null,NODE_TYP='H',NAME='HDL '+ HAUPT_HAENDLER_NUMMER + ' ' + HAUPT_HAENDLER_NAME, MODELL_SET_WERK=null, 
(NWinProduktion),(NWimTransit),(NWimHMDLager),(NWImHandlerbestandFakturiert),(NWImHandlerbestandFakturiertBestaetigt),
(VfWimHandlerbestand),(EZZiel),(EZZiel1)
,(EZZiel2), @date
from #vTemp
where ID_DISTRIKT=@idDistrikt and ID_HAENDLER=@idLocalHaendler

delete from @mswTable;

insert into @mswTable(Name)
select distinct c.MODELL_SET_WERK 
from #carTemp c
inner join MODELL_SET ms on ms.ID_MODELL_SET=c.ID_MODELL_SET
where c.ID_HAENDLER_ALS_HAUPT=@idLocalHaendler
order by c.MODELL_SET_WERK

	DECLARE C4 CURSOR FOR
	
		select NAME from @mswTable
	
	OPEN C4
	FETCH NEXT FROM C4 INTO @modellSetWerk
	WHILE (@@FETCH_STATUS = 0) BEGIN

	insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,	   VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
	select ID=null,PARENT_ID=@idLocalHaendler,ID_REGION=@idRegion, ID_DISTRIKT=@idDistrikt, ID_HAENDLER = @idLocalHaendler,ID_MODELL_SET=null,NODE_TYP='M',NAME=c.MODELL_SET_WERK, c.MODELL_SET_WERK, 
	sum(NWinProduktion),sum(NWimTransit),sum(NWimHMDLager),sum(NWImHandlerbestandFakturiert),sum(NWImHandlerbestandFakturiertBestaetigt),
	sum(VfWimHandlerbestand),null,null
	,null, @date
	from #carTemp c
	where c.ID_HAENDLER_ALS_HAUPT=@idLocalHaendler
	and c.MODELL_SET_WERK=@modellSetWerk
	group by c.MODELL_SET_WERK

	insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,	   VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
	select ID=null,PARENT_ID=@idLocalHaendler,ID_REGION=@idRegion, ID_DISTRIKT=@idDistrikt, ID_HAENDLER = @idLocalHaendler,c.ID_MODELL_SET,NODE_TYP='M',NAME=c.MODELL_SET_NAME, /*c.MODELL_SET_WERK*/MODELL_SET_WERK=null, 
	(NWinProduktion),(NWimTransit),(NWimHMDLager),(NWImHandlerbestandFakturiert),(NWImHandlerbestandFakturiertBestaetigt),
	(VfWimHandlerbestand),null,null
	,null, @date
	from #carTemp c
	inner join MODELL_SET ms on ms.ID_MODELL_SET=c.ID_MODELL_SET
	where c.ID_HAENDLER_ALS_HAUPT=@idLocalHaendler
	and c.MODELL_SET_WERK=@modellSetWerk
	order by ms.SORTIERUNG_INDEX

	FETCH NEXT FROM C4 INTO  @modellSetWerk
	END

	CLOSE C4
	DEALLOCATE C4

	if exists (select * from @mswTable)
	begin 
		delete from @sumTable;

		insert into @sumTable(NWinProduktion,NWimTransit,NWimHMDLager,NWImHandlerbestandFakturiert,NWImHandlerbestandFakturiertBestaetigt,VfWimHandlerbestand)
		select (NWinProduktion),(NWimTransit),(NWimHMDLager),(NWImHandlerbestandFakturiert),(NWImHandlerbestandFakturiertBestaetigt),(VfWimHandlerbestand)
		from #vTemp
		where ID_DISTRIKT=@idDistrikt and ID_HAENDLER=@idLocalHaendler

		insert into @sumTable(NWinProduktion,NWimTransit,NWimHMDLager,NWImHandlerbestandFakturiert,NWImHandlerbestandFakturiertBestaetigt,VfWimHandlerbestand)
		select 
		sum(NWinProduktion),sum(NWimTransit),sum(NWimHMDLager),sum(NWImHandlerbestandFakturiert),sum(NWImHandlerbestandFakturiertBestaetigt),
		sum(VfWimHandlerbestand)
		from #carTemp c
		where c.ID_HAENDLER_ALS_HAUPT=@idLocalHaendler

		insert into KUNDENAUFTRAGSBANK(ID_NODE,ID_NODE_PARENT,ID_REGION,ID_DISTRIKT,ID_HAENDLER,ID_MODELL_SET,NODE_TYPE,NAME,MODELL_SET_WERK, 	   NW_IN_PRODUKTION,NW_IM_TRANSIT,NW_IM_HMD_LAGER,NW_IM_HAENDLERBESTAND_FAKT,NW_IM_HAENDLERBESTAND_FAKT_BEST,	   VFW_IM_HAENDLERBESTAND,EZ_ZIEL_MONAT1,EZ_ZIEL_MONAT2,	   EZ_ZIEL_MONAT3,STATUS_DATUM)
		select ID=null,PARENT_ID=@idLocalHaendler,ID_REGION=@idRegion, ID_DISTRIKT=@idDistrikt, ID_HAENDLER = @idLocalHaendler,ID_MODELL_SET=null,NODE_TYP='M',NAME='Sonstige', MODELL_SET_WERK='SONSTIGE', 
		MAX(NWinProduktion) - MIN(NWinProduktion),
		MAX(NWimTransit) - MIN(NWimTransit),
		MAX(NWimHMDLager) - MIN(NWimHMDLager),
		MAX(NWImHandlerbestandFakturiert) - MIN(NWImHandlerbestandFakturiert),
		MAX(NWImHandlerbestandFakturiertBestaetigt) - MIN(NWImHandlerbestandFakturiertBestaetigt),
		
		MAX(VfWimHandlerbestand) - MIN(VfWimHandlerbestand),
		null,null,null, @date
		from @sumTable
	end

FETCH NEXT FROM C3 INTO  @idLocalHaendler
	END

	CLOSE C3
	DEALLOCATE C3


FETCH NEXT FROM C2 INTO @idDistrikt,@districtCode
	END

	CLOSE C2
	DEALLOCATE C2

	   FETCH NEXT FROM C1 INTO @idRegion
	END

	CLOSE C1
	DEALLOCATE C1


END
