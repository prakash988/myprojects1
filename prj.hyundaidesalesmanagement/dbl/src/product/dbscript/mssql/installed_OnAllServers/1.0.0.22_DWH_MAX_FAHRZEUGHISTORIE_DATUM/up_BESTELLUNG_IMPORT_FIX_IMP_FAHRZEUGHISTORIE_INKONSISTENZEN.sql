create PROCEDURE up_BESTELLUNG_IMPORT_FIX_IMP_FAHRZEUGHISTORIE_INKONSISTENZEN
@ANZAHL_DER_INKONSISTENZEN int OUTPUT
as
BEGIN 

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
                          end;

    select @ANZAHL_DER_INKONSISTENZEN = @@ROWCOUNT
 
END

go


/*
begin tran

begin 
declare @I int 
exec up_BESTELLUNG_IMPORT_FIX_IMP_FAHRZEUGHISTORIE_INKONSISTENZEN @I OUTPUT
select @I
end

commit

*/