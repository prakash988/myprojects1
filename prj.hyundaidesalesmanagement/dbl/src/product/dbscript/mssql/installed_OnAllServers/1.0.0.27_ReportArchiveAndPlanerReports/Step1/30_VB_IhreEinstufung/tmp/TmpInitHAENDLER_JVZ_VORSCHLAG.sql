-- select * from HAENDLER_JVZ_VORSCHLAG order by ID_HAENDLER

begin tran

insert into HAENDLER_JVZ_VORSCHLAG (ID_HAENDLER, JAHR, JVZ_VORSCHLAG)
select j.ID_HAENDLER, j.JAHR, j.JVZ
from HAENDLER h
     join HAENDLER_JVZ j on (h.ID_HAENDLER = j.ID_HAENDLER)
where j.JAHR = 2019
      and convert (int, h.NUMMER) % 3 = 0

insert into HAENDLER_JVZ_VORSCHLAG (ID_HAENDLER, JAHR, JVZ_VORSCHLAG)
select j.ID_HAENDLER, j.JAHR, j.JVZ + 1
from HAENDLER h
     join HAENDLER_JVZ j on (h.ID_HAENDLER = j.ID_HAENDLER)
where j.JAHR = 2019
      and convert (int, h.NUMMER) % 3 = 1

insert into HAENDLER_JVZ_VORSCHLAG (ID_HAENDLER, JAHR, JVZ_VORSCHLAG)
select j.ID_HAENDLER, j.JAHR, case when j.JVZ - 1 < 0 then 0 else j.JVZ - 1 end
from HAENDLER h
     join HAENDLER_JVZ j on (h.ID_HAENDLER = j.ID_HAENDLER)
where j.JAHR = 2019
      and convert (int, h.NUMMER) % 3 = 2

commit