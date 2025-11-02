-- select * from BENUTZER
-- select * from ROLLE
-- select * from BENUTZER_ROLLE


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
select ID_BENUTZER, (select ID_ROLLE from ROLLE where PROGRAM_CODE = 'ID-ADM')
from BENUTZER 
where ((VORNAME = 'Birk' and NACHNAME = 'Pfennig') 
       or (VORNAME = 'Ladislav' and NACHNAME = 'Nagy'))
     and ID_HAENDLER is null