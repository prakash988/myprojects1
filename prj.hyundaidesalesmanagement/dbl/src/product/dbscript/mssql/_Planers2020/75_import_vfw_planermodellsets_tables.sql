if exists (
    select * from sysobjects where id = object_id(N'[dbo].[up_insert_VFW_MODELLSETS_TABLES]') and OBJECTPROPERTY(id, N'IsProcedure') = 1
)
begin
    drop procedure up_insert_VFW_MODELLSETS_TABLES
end
go

create procedure up_insert_VFW_MODELLSETS_TABLES
  @ID_PLANER_JAHR int,
  @JVZ_STUFE_VON int,
  @JVZ_STUFE_BIS int,
  @MIN_ANZAHL_01 numeric(10,0),
  @MIN_ANZAHL_02 numeric(10,0),
  @MIN_ANZAHL_03 numeric(10,0),
  @MIN_ANZAHL_04 numeric(10,0),
  @MIN_ANZAHL_05 numeric(10,0),
  @MIN_ANZAHL_06 numeric(10,0),
  @MIN_ANZAHL_07 numeric(10,0),
  @MIN_ANZAHL_08 numeric(10,0),
  @MIN_ANZAHL_09 numeric(10,0),
  @MIN_ANZAHL_10 numeric(10,0),
  @MIN_ANZAHL_11 numeric(10,0),
  @MIN_ANZAHL_12 numeric(10,0),
  @MIN_ANZAHL_13 numeric(10,0),
  @MIN_ANZAHL_14 numeric(10,0)
as
begin
    declare @PLANER_NUTZUNG_TYP varchar(5) = 'VFW'
    declare @MODELL_SET_NAME_01 nvarchar(100) = 'i10'
    declare @MODELL_SET_NAME_02 nvarchar(100) = 'i20 / i20 Active'
    declare @MODELL_SET_NAME_03 nvarchar(100) = 'i30 / i30 Fastback'
    declare @MODELL_SET_NAME_04 nvarchar(100) = 'i30 Kombi'
    declare @MODELL_SET_NAME_05 nvarchar(100) = 'KONA (Benzin/Diesel)'
    declare @MODELL_SET_NAME_06 nvarchar(100) = 'KONA Hybrid'
    declare @MODELL_SET_NAME_07 nvarchar(100) = 'KONA Elektro'
    declare @MODELL_SET_NAME_08 nvarchar(100) = 'Tucson'
    declare @MODELL_SET_NAME_09 nvarchar(100) = 'Tucson (NX4)'
    declare @MODELL_SET_NAME_10 nvarchar(100) = 'Tucson Hybrid (NX4)'
    declare @MODELL_SET_NAME_11 nvarchar(100) = 'Santa Fe (Diesel)'
    declare @MODELL_SET_NAME_12 nvarchar(100) = 'Santa Fe Hybrid'
    declare @MODELL_SET_NAME_13 nvarchar(100) = 'IONIQ Hybrid'
    declare @MODELL_SET_NAME_14 nvarchar(100) = 'IONIQ Plug-in-Hybrid / IONIQ Elektro'

    insert into [dbo].[MODELL_SET_GRUPPE_JVZ_STUFE] ([ID_MODELL_SET_GRUPPE], [JVZ_VON], [JVZ_BIS]) values((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), @JVZ_STUFE_VON, case when @JVZ_STUFE_BIS-1 < 0 then null else @JVZ_STUFE_BIS-1 end);
    declare @JVZ_STUFE_VON_ID int = @@IDENTITY;
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_01 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_01, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_02 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_02, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_03 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_03, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_04 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_04, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_05 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_05, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_06 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_06, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_07 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_07, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_08 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_08, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_09 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_09, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_10 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_10, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_11 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_11, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_12 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_12, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_13 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_13, null);
    insert into [dbo].[MODELL_SET_MIN_ANZAHL] ([ID_MODELL_SET], [ID_MODELL_SET_GRUPPE_STUFE], [MIN_ANZAHL], [MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE]) values( (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME]  = @MODELL_SET_NAME_14 and ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @ID_PLANER_JAHR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)) , @JVZ_STUFE_VON_ID, @MIN_ANZAHL_14, null);

end
go

begin transaction T_MODELL_SETS_VFW

declare @YEAR int = 2020
declare @PLANER_NUTZUNG_TYP varchar(5) = 'VFW'
declare @HAENDLER_VERTRAG_ART_ID int = 13
declare @KARENZZEIT_IN_TAGEN int = 14

-- 1. [MODELL_SET_GRUPPE]
insert into [dbo].[MODELL_SET_GRUPPE] ([NUTZUNG_TYP], [JAHR], [ID_DOKUMENT_ALS_REPORT_SCHABLONE], [KARENZZEIT_IN_TAGEN])  values (@PLANER_NUTZUNG_TYP, @YEAR, null, @KARENZZEIT_IN_TAGEN)


-- 2. [MODELL_SET]
insert into [dbo].[MODELL_SET] ([ID_MODELL_SET_GRUPPE], [ID_MODELL_SET_ALS_HAUPT], [SORTIERUNG_INDEX], [DATUM_VON], [DATUM_BIS], [NAME], [HAENDLER_VERTRAG_ART_ID])
     values ((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 1000, null, null, 'i10', null),
	        ((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 2000, null, null, 'i20 / i20 Active', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 3000, null, null, 'i30 / i30 Fastback', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 3500, null, null, 'i30 Kombi', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 4000, null, null, 'KONA (Benzin/Diesel)', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 4500, null, null, 'KONA Hybrid', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 4700, null, null, 'KONA Elektro', @HAENDLER_VERTRAG_ART_ID),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 5000, null, null, 'Tucson', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 5500, '2020-12-31', null, 'Tucson (NX4)', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 5700, '2020-12-31', null, 'Tucson Hybrid (NX4)', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 6000, null, null, 'Santa Fe (Diesel)', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 6500, '2020-12-31', null, 'Santa Fe Hybrid', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 7000, null, null, 'IONIQ Hybrid', null),
			((select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP), null, 7500, null, null, 'IONIQ Plug-in-Hybrid / IONIQ Elektro', @HAENDLER_VERTRAG_ART_ID)

-- 3. [MODELL_GRUPPE_IN_MODELL_SET]
insert into [dbo].[MODELL_GRUPPE_IN_MODELL_SET] ([MODELL_GRUPPE_NAME], [ID_MODELL_SET])
    values ('i10', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'i10' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i20', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'i20 / i20 Active' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'i30 / i30 Fastback' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'i30 Kombi' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'KONA (Benzin/Diesel)' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'KONA Hybrid' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'KONA Elektro' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'Tucson' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'Tucson (NX4)' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'Tucson Hybrid (NX4)' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Santa Fe', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'Santa Fe (Diesel)' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Santa Fe', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'Santa Fe Hybrid' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('IONIQ', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'IONIQ Hybrid' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('IONIQ', (select [ID_MODELL_SET] from [dbo].[MODELL_SET] where [NAME] = 'IONIQ Plug-in-Hybrid / IONIQ Elektro' and  [ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from MODELL_SET_GRUPPE where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)))

-- 4. [MODELL_IN_MODELL_SET]
insert into [dbo].[MODELL_IN_MODELL_SET] ([MODELL_NAME], [ID_MODELL_GRUPPE_IN_MODELL_SET])
    values ('i10', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i10' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i20', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i20 / i20 Active' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i20 Active', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i20 / i20 Active' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i30 / i30 Fastback' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30 Fastback', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i30 / i30 Fastback' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30 N', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i30 / i30 Fastback' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30 Fastback N', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i30 / i30 Fastback' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('i30 Kombi', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'i30 Kombi' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'KONA (Benzin/Diesel)' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA Hybrid', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'KONA Hybrid' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('KONA Elektro', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'KONA Elektro' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Tucson' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson NX4', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Tucson (NX4)' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Tucson Hybrid', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Tucson Hybrid (NX4)' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Santa Fe', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Santa Fe (Diesel)' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Santa Fe SEVEN', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Santa Fe (Diesel)' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('Santa Fe Hybrid', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'Santa Fe Hybrid' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('IONIQ Hybrid', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'IONIQ Hybrid' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('IONIQ Plug-In Hybrid', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'IONIQ Plug-in-Hybrid / IONIQ Elektro' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP))),
           ('IONIQ Elektro', (select [ID_MODELL_GRUPPE_IN_MODELL_SET] from [dbo].[MODELL_GRUPPE_IN_MODELL_SET] A join [dbo].[MODELL_SET] B on A.ID_MODELL_SET = B.ID_MODELL_SET where B.[NAME] = 'IONIQ Plug-in-Hybrid / IONIQ Elektro' and B.[ID_MODELL_SET_GRUPPE] = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where [JAHR] = @YEAR and [NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP)))

-- 5. [MODELL_SET_VFW]
insert into [dbo].[MODELL_SET_VFW] ([ID_MODELL_SET], [MAX_ALTER_IN_TAGEN], [MAX_HALTEDAUER_IN_TAGEN])
     select
         [ID_MODELL_SET],
         null,
         (case when [MODELL_SET].[NAME] like 'Santa Fe%' then 270 else 180 end)
     from [MODELL_SET] join [MODELL_SET_GRUPPE] on [MODELL_SET].[ID_MODELL_SET_GRUPPE] = [MODELL_SET_GRUPPE].[ID_MODELL_SET_GRUPPE]
	 where  [MODELL_SET_GRUPPE].[JAHR] = @YEAR and [MODELL_SET_GRUPPE].[NUTZUNG_TYP] = @PLANER_NUTZUNG_TYP

-- 6. [MODELL_SET_MIN_ANZAHL]
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, null, 101, 1, 2, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 101, 151, 2, 2, 1, 1, 2, 1, 1, 2, 1, 1, 1, 1, 1, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 151, 201, 2, 2, 1, 1, 2, 1, 1, 3, 2, 1, 1, 1, 1, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 201, 301, 2, 3, 2, 1, 2, 1, 1, 3, 2, 1, 1, 1, 1, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 301, 501, 2, 3, 2, 1, 2, 2, 1, 3, 2, 1, 1, 1, 1, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 501, 701, 2, 3, 2, 1, 2, 2, 1, 4, 2, 2, 1, 1, 2, 1
exec up_insert_VFW_MODELLSETS_TABLES @YEAR, 701, null, 3, 3, 2, 1, 2, 2, 1, 4, 2, 2, 1, 1, 2, 1


--exec up_INFO_MODELL_SET_VFW_DEFINITION

-- rollback transaction T_MODELL_SETS_VFW
commit transaction T_MODELL_SETS_VFW

go

-- select * from MODELL_SET_MIN_ANZAHL as A JOIN MODELL_SET_GRUPPE_JVZ_STUFE as B ON A.ID_MODELL_SET_GRUPPE_STUFE = B.ID_MODELL_SET_GRUPPE_JVZ_STUFE where B.ID_MODELL_SET_GRUPPE = (select [ID_MODELL_SET_GRUPPE] from [dbo].[MODELL_SET_GRUPPE] where JAHR = 2020 and NUTZUNG_TYP = 'VFW')
