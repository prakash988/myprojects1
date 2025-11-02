exec sp_set_sess

exec sp_set_session_context @key, null 


alter procedure up_GetCurrentIdBenutzer 
@IdBenutzer int OUTPUT
as 
begin
  set @IdBenutzer = cast(77 as int)
end

declare @IdBenutzerOut int
exec up_GetCurrentIdBenutzer @IdBenutzerOut OUTPUT
select @IdBenutzerOut



insert into BENUTZER (VORNAME, NACHNAME)
values ('Jiøí', 'Líkaø')

select * from BENUTZER



= @IdBenutzerOut OUTPUT;\r\n\r\n"



create procedure up_SetCurrentIdBenutzer 
@ID_BENUTER int
as 
begin
  declare @@ID_BENUTZER int 
  set @@ID_BENUTZER = @ID_BENUTER 
end

exec up_SetCurrentIdBenutzer 77

select @@ID_BENUTZER



CREATE PROCEDURE dbo.spe_UNIV_F_HAE__EXIST
@ID_HAENDLER int
AS

DECLARE @FORGET int

BEGIN
SELECT @FORGET=UNIV_F_HAENDLER.ID_HAENDLER
FROM UNIV_F_HAENDLER
WHERE ID_HAENDLER = @ID_HAENDLER

IF @@ROWCOUNT=0
  INSERT INTO UNIV_F_HAENDLER (ID_HAENDLER)
  SELECT @ID_HAENDLER

END
GO

