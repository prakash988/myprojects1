
ALTER TABLE BESTELLUNG DISABLE TRIGGER tgau_BESTELLUNG

begin tran

-- Correct all wrong Bestellungen except the 3 Bestellungen thatr will be corrected by the import.
update BESTELLUNG
set IST_STORNIERT = case when ID_HAENDLER_ALS_FAKTURA is not null 
								or (select sum(Menge) 
									from [imp].[Fahrzeughistorie] h 
									where h.Bestellnummer = BESTELLUNG.BESTELLUNG_NUMMER
										  and h.[Key Factor] = 'KF210') = 1 
						   then convert(bit,0) 
						   else convert(bit,1) 
					  end				      
where IST_STORNIERT <> case when ID_HAENDLER_ALS_FAKTURA is not null 
								or (select sum(Menge) 
									from [imp].[Fahrzeughistorie] h 
									where h.Bestellnummer = BESTELLUNG.BESTELLUNG_NUMMER
										  and h.[Key Factor] = 'KF210') = 1 
						   then convert(bit,0) 
						   else convert(bit,1) 
					  end
     and BESTELLUNG_NUMMER not in ('2103187205', '2103187206', '2103202515')
go

-- Let the 3 Bestellungen correct by the import.
update BESTELLUNG
set DWH_DATE_CHG = null					      
where BESTELLUNG_NUMMER not in ('2103187205', '2103187206', '2103202515')
go

commit;

ALTER TABLE BESTELLUNG ENABLE TRIGGER tgau_BESTELLUNG

/*
select * from BESTELLUNG
where BESTELLUNG_NUMMER in ('2103187205', '2103187206', '2103202515')


select b.BESTELLUNG_NUMMER, b.IST_STORNIERT, v.IST_STORNIERT, b.CREATE_DATE, b.CHANGE_DATE, v.DATE_INS, v.DATE_UPD, v.DATE_CHG
from BESTELLUNG b 
     join V_EXT_IMP_BESTELLUNG v on (b.BESTELLUNG_NUMMER = v.BESTELLUNG_NUMMER)
where b.IST_STORNIERT <> v.IST_STORNIERT --and b.BESTELLUNG_NUMMER = '2103187205'
order by DATE_CHG

*/