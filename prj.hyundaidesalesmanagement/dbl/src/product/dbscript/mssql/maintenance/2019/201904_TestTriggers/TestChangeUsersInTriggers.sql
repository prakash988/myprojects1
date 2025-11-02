select * from PLANER_AUSNAHMEGENEHMIGUNG with(nolock)

update PLANER_AUSNAHMEGENEHMIGUNG
set CREATE_USER = (select ID_BENUTZER from BENUTZER where LOGIN_NAME = 'admin'),
    CHANGE_USER = (select ID_BENUTZER from BENUTZER where LOGIN_NAME = 'admin')




select * from PLANER_AUSNAHMEGENEHMIGUNG
select * from BENUTZER


begin tran
select modellset.ID_MODELL_SET, modellset.DATUM_VON, modellset.DATUM_BIS, modellset.MAX_ALTER_IN_TAGEN, mm.MODELL_GRUPPE_NAME, mm.MODELL_NAME, b.FSC_CODE, b.ID_BESTELLUNG, b.FGN, b.PRODUKTION_DATUM, b.ZULASSUNG_DATUM, b.ZULASSUNG_ERFASSUNG_DATUM, b.MODELL_BEZEICHNUNG, b.BESTELLUNG_NUMMER, b.BESTELLUNG_DATUM, h.NUMMER from HAENDLER as h inner join BESTELLUNG as b on h.ID_HAENDLER = coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) left join MODELL_MATRIX as mm on b.FSC_CODE = mm.FSC_CODE inner join (select mgms.MODELL_GRUPPE_NAME, msmsg.ID_MODELL_SET, msmsg.NAME, msmsg.DATUM_VON, msmsg.DATUM_BIS, msmsg.MAX_ALTER_IN_TAGEN from MODELL_GRUPPE_IN_MODELL_SET as mgms inner join (select ms.ID_MODELL_SET, ms.DATUM_VON, ms.DATUM_BIS, ms.NAME, mslw.MAX_ALTER_IN_TAGEN from MODELL_SET_LW as mslw left join MODELL_SET as ms on ms.ID_MODELL_SET = mslw.ID_MODELL_SET left join MODELL_SET_GRUPPE as mg on ms.ID_MODELL_SET_GRUPPE = mg.ID_MODELL_SET_GRUPPE where mg.JAHR = :jahr) as msmsg on msmsg.ID_MODELL_SET = mgms.ID_MODELL_SET) as modellset on modellset.NAME = mm.MODELL_NAME where coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) in ('11086') and b.BESTELLUNG_DATUM < '1.1.2020' and (b.ZULASSUNG_DATUM is null or b.ZULASSUNG_DATUM >= '1.1.2019') and (b.PRODUKTION_DATUM is null or b.PRODUKTION_DATUM >= '1.1.2019')

drop table #TT_CURRENT_SESSION

	if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)
						begin
								create table #TT_CURRENT_SESSION (ID_BENUTZER int)

								insert into #TT_CURRENT_SESSION
								values (5) -- PARAMETER
						end
				else
						begin
								update #TT_CURRENT_SESSION
								set ID_BENUTZER = 5 -- PARAMETER
						end



--- 
update #TT_CURRENT_SESSION
set ID_BENUTZER = 5 -- PARAMETER

select * from PLANER_AUSNAHMEGENEHMIGUNG


if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)  begin      create table #TT_CURRENT_SESSION (ID_BENUTZER int)     		
insert into #TT_CURRENT_SESSION     		values (1)  end else  begin    
update #TT_CURRENT_SESSION    set ID_BENUTZER = 1  end 
update BENUTZER set CHANGE_USER = 123 where ID_BENUTZER = 16                


insert into PLANER_STICHTAG_PERIODE_ERGEBNIS (CHANGE_USER, CREATE_USER, BASIS_BEDINGUNGEN_TEST_DATUM, ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, SIND_BASIS_BEDINGUNGEN_ERFUELLT) 
values (1, 11, '2019-04-30 19:00:20.5070000', 15377, 4, 0)                                                 select SCOPE_IDENTITY() AS GENERATED_KEYS

select * from PLANER_STICHTAG_PERIODE_ERGEBNIS where identitycol = 10896
delete from PLANER_STICHTAG_PERIODE_ERGEBNIS where identitycol = 10896

select * from PLANER_AUSNAHMEGENEHMIGUNG where identitycol = 10896
sp_help PLANER_AUSNAHMEGENEHMIGUNG



begin tran

if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)  begin      create table #TT_CURRENT_SESSION (ID_BENUTZER int)     		
insert into #TT_CURRENT_SESSION     		values (1)  end else  begin    
update #TT_CURRENT_SESSION    set ID_BENUTZER = 1  end 
update BENUTZER set CHANGE_USER = 123 where ID_BENUTZER = 16                

insert into PLANER_AUSNAHMEGENEHMIGUNG (ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, BEGRUENDUNG)  values (11086, 13, 'Lada Begr.')

rollback

select * from PLANER_AUSNAHMEGENEHMIGUNG 

select * from HAENDLER where NUMMER = 1086


declare @p1 int
set @p1=78
exec sp_prepexec @p1 output,N'@P0 bigint,@P1 bigint,@P2 datetime2,@P3 bigint,@P4 bigint,@P5 bit',N'
',1,1,'2019-04-30 19:00:20.5070000',15377,4,0
select @p1





if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)
				begin
				    create table #TT_CURRENT_SESSION (ID_BENUTZER int)
				insert into #TT_CURRENT_SESSION
				     		values (16)
							end
				else
				  begin
				   update #TT_CURRENT_SESSION
				   set ID_BENUTZER = 16
				  end



ALTER PROCEDURE [dbo].[up_GET_CURRENT_ID_BENUTZER]
@ID_BENUTZER int OUTPUT
as
BEGIN 
  declare @result int
  set @result = NULL

  if (OBJECT_ID('tempdb.dbo.#TT_CURRENT_SESSION') IS NOT NULL)
    begin
      -- There might be only 1 record in the temporary table
      select @result = ID_BENUTZER 
      from #TT_CURRENT_SESSION
    end

/*
  -- temporary table does not exist or does not contain any ID
  if (@result IS NULL)
    begin
      -- Normally it never happens
      raiserror('Unbekannter Benutzer!', 16, -1)
    end
*/
  select @ID_BENUTZER = @result
END


update BENUTZER set CHANGE_USER = null where ID_BENUTZER = 16
select * from BENUTZER with(nolock)

commit

select * from tempdb.sys.tables with(nolock) where name like '%CURRENT%'
select * from tempdb..#TT_CURRENT_SESSION_________________________________________________________________________________________________0000000812CA with(nolock)
select * from tempdb..#TT_CURRENT_SESSION_________________________________________________________________________________________________00000008142B with(nolock)







select * from HAENDLER where NUMMER = 1086

select modellset.ID_MODELL_SET, modellset.DATUM_VON, modellset.DATUM_BIS, modellset.MAX_ALTER_IN_TAGEN, mm.MODELL_GRUPPE_NAME, mm.MODELL_NAME, b.FSC_CODE, b.ID_BESTELLUNG, b.FGN, 
b.PRODUKTION_DATUM, b.ZULASSUNG_DATUM, b.ZULASSUNG_ERFASSUNG_DATUM, b.MODELL_BEZEICHNUNG, b.BESTELLUNG_NUMMER, b.BESTELLUNG_DATUM, h.NUMMER 
from HAENDLER as h 
     inner join BESTELLUNG as b on h.ID_HAENDLER = coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) 
	 left join MODELL_MATRIX as mm on b.FSC_CODE = mm.FSC_CODE 
	 inner join (select mgms.MODELL_GRUPPE_NAME, msmsg.ID_MODELL_SET, msmsg.NAME, msmsg.DATUM_VON, msmsg.DATUM_BIS, msmsg.MAX_ALTER_IN_TAGEN 
	             from MODELL_GRUPPE_IN_MODELL_SET as mgms 
				      inner join (select ms.ID_MODELL_SET, ms.DATUM_VON, ms.DATUM_BIS, ms.NAME, mslw.MAX_ALTER_IN_TAGEN 
					              from MODELL_SET_LW as mslw 
								       left join MODELL_SET as ms on ms.ID_MODELL_SET = mslw.ID_MODELL_SET 
									   left join MODELL_SET_GRUPPE as mg on ms.ID_MODELL_SET_GRUPPE = mg.ID_MODELL_SET_GRUPPE 
								  where mg.JAHR = 2019) as msmsg on msmsg.ID_MODELL_SET = mgms.ID_MODELL_SET
								  ) as modellset on modellset.NAME = mm.MODELL_NAME
where coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) in ('11086') 
      and b.BESTELLUNG_DATUM < '1.1.2020' 
	  and (b.ZULASSUNG_DATUM is null or b.ZULASSUNG_DATUM >= '1.1.2019') 
	  and (b.PRODUKTION_DATUM is null or b.PRODUKTION_DATUM >= '1.1.2019')
	  and (b.PRODUKTION_DATUM is null 
	       or (/*DATEADD(DAY, modellset.MAX_ALTER_IN_TAGEN - 1, b.PRODUKTION_DATUM) < '1.1.2020' 
		       and*/ DATEADD(DAY, modellset.MAX_ALTER_IN_TAGEN - 1, b.PRODUKTION_DATUM) >= '1.1.2019'))
and mm.MODELL_GRUPPE_NAME = 'Tucson'



mgms.ID_MODELL_SET where mgms.MODELL_GRUPPE_NAME like '%tu%') as modellset on modellset.NAME = mm.MODELL_NAME where coalesce(b.ID_HAENDLER_ALS_FAKTURA, b.ID_HAENDLER_ALS_BESTELLUNG) in ('14957') and b.BESTELLUNG_DATUM < '1.1.2020' and (b.ZULASSUNG_DATUM is null or b.ZULASSUNG_DATUM >= '1.1.2019') and (b.PRODUKTION_DATUM is null or (DATEADD(DAY, modellset.MAX_ALTER_IN_TAGEN - 1, b.PRODUKTION_DATUM) < '1.1.2020' and DATEADD(DAY, modellset.MAX_ALTER_IN_TAGEN - 1, b.PRODUKTION_DATUM) >= '1.1.2019'))



sp_who2





if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)  
begin      
  create table #TT_CURRENT_SESSION (ID_BENUTZER int)     		
  insert into #TT_CURRENT_SESSION     		
  values (:ID_BENUTZER)  
end 
else  
begin    
  update #TT_CURRENT_SESSION    
  set ID_BENUTZER = :ID_BENUTZER  
end 


								update #TT_CURRENT_SESSION
								set ID_BENUTZER = 5 -- PARAMETER

update BENUTZER set CHANGE_USER = 100 where ID_BENUTZER = 16

select * from BENUTZER with(nolock)


