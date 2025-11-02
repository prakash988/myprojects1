-- sp_help [imp.BESTELLUNGEN_TOTAL]
-- sp_help BESTELLUNG

begin tran

update BESTELLUNG
set DWH_DATE_CHG = null		
where DWH_DATE_CHG is not null	
go

commit