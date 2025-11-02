CREATE PROCEDURE [dbo].[UP_GET_PLUS_MIN_ANZAHL_HH]
(
	 @idHaendler int,
	 @Jahr int
)
AS
begin
  DECLARE @aktJVZ int
  select @aktJVZ = hj.JVZ from HAENDLER_JVZ hj where hj.ID_HAENDLER = @idHaendler and hj.JAHR = @Jahr

  DECLARE @anzFiliale int
  if @aktJVZ >= 500
	  select @anzFiliale = count(h.ID_HAENDLER) 
	  from HAENDLER_IN_HAENDLER_GRUPPE hhg
	  join HAENDLER h on h.ID_HAENDLER = hhg.ID_HAENDLER and h.IST_AKTIV = 1 
	  and h.ID_HAENDLER_ART in (select ID_HAENDLER_ART from HAENDLER_ART where IST_NEUWAGEN = 1)
	  where hhg.JAHR = 2023
	  and hhg.ID_HAENDLER_ALS_HAUPT_STATISTIK = @idHaendler
	  and hhg.ID_HAENDLER <> @idHaendler
  else set @anzFiliale = 0

  select ms.ID_MODELL_SET, Convert(int,msaf.MIN_ANZAHL * @anzFiliale)
  from MODELL_SET ms
  join MODELL_SET_MIN_ANZAHL_FILIALE msaf on msaf.ID_MODELL_SET = ms.ID_MODELL_SET
  where ms.ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where [NUTZUNG_TYP] = 'VFW' and JAHR = 2023)

end
