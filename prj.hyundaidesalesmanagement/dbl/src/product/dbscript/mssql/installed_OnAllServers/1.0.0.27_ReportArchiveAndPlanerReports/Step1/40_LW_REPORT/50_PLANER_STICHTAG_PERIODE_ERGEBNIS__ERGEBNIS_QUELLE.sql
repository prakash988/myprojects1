-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS
-- select * from ARC_PLANER_STICHTAG_PERIODE_ERGEBNIS

alter TABLE PLANER_STICHTAG_PERIODE_ERGEBNIS
add ERGEBNIS_QUELLE Char(1) NULL
        CONSTRAINT CON_PLANER_STICHTAG_PERIODE_ERGEBNIS__ERGEBNIS_QUELLE CHECK (ERGEBNIS_QUELLE in (
'S', -- calculated by the system itself
'I'  -- imported (e.g. from Excel file from HMD)
));
go

update PLANER_STICHTAG_PERIODE_ERGEBNIS
set ERGEBNIS_QUELLE = case when (select count(*) 
                                 from PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET x 
								 where x.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS
								 ) > 0 
                           then 'S'
                           else 'I'
                      end
go

alter TABLE PLANER_STICHTAG_PERIODE_ERGEBNIS
alter column ERGEBNIS_QUELLE Char(1) NOT NULL;
go


alter TABLE ARC_PLANER_STICHTAG_PERIODE_ERGEBNIS
add ERGEBNIS_QUELLE Char(1) NULL;
go
