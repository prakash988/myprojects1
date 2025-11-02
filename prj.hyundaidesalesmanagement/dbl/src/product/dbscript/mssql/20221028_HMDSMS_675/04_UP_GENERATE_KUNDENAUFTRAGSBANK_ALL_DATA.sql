CREATE PROCEDURE [dbo].[UP_GENERATE_KUNDENAUFTRAGSBANK_ALL_DATA] 
	@date Date = null
AS
BEGIN

if @date is null
	set @date = GetDate()

if not exists (select * from KUNDENAUFTRAGSBANK where STATUS_DATUM=@date)
begin
	exec [dbo].[UP_GENERATE_KUNDENAUFTRAGSBANK_DATA] @date
end

if not exists (select * from KUNDENAUFTRAGSBANK_FAHRZEUG where STATUS_DATUM=@date)
begin
	exec [dbo].[UP_GENERATE_KUNDENAUFTRAGSBANK_FAHRZEUG_DATA] @date
end

END

