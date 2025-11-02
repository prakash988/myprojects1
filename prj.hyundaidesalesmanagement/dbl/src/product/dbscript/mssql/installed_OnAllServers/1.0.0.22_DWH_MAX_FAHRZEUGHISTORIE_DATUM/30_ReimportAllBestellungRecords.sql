begin tran

update BESTELLUNG
set DWH_DATE_CHG = null					      
go

commit