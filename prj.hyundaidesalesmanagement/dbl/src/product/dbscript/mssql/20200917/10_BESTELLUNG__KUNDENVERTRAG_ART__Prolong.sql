-- Prolong the field BESTELLUNG.KUNDENVERTRAG_ART. We will get a full text.

-- sp_help BESTELLUNG
-- select distinct KUNDENVERTRAG_ART from BESTELLUNG 

alter TABLE BESTELLUNG
alter column KUNDENVERTRAG_ART Nvarchar(30) NULL
go

alter TABLE ARC_BESTELLUNG
alter column KUNDENVERTRAG_ART Nvarchar(30) NULL
go

