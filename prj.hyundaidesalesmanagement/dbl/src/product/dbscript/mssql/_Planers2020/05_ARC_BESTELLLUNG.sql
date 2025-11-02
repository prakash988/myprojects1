-- Creating of the following fields was missing in the previous scripts
-- 12.12.2019, Ladislav Nagy

-- sp_help ARC_BESTELLUNG

alter TABLE ARC_BESTELLUNG
add
 BESTELLUNG_STORNO_DATUM Date NULL,
 FAKTURA_STORNO_DATUM Date NULL,
 KFZ_RUECKNAHME_DATUM Date NULL
go