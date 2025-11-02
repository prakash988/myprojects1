-- select * from HAENDLER_JVZ
-- select JAHR, count(*) from HAENDLER_JVZ group by JAHR order by 1

-- IT FILLS ONLY JVZ, NO MVZ

-- !!!!!!!!!!!! SOLVE !!!!!!!!!!!!

begin tran


insert into HAENDLER_JVZ (ID_HAENDLER, JAHR, JVZ)
select ID_HAENDLER, 2021, JVZ
from HAENDLER_JVZ
where JAHR = 2020

-- commit