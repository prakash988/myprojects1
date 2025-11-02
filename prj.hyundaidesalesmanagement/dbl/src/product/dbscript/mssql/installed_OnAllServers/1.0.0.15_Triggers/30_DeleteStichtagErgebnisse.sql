-- select * from PLANER_STICHTAG_PERIODE
-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS

set nocount on
go

create table #TT_CURRENT_SESSION (ID_BENUTZER int)
insert into #TT_CURRENT_SESSION (ID_BENUTZER)
select ID_BENUTZER from BENUTZER where login_name = 'admin'

delete from PLANER_STICHTAG_PERIODE_ERGEBNIS
go

