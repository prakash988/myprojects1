-- This script inits the tables.
-- 27.1.2019, Ladislav Nagy


begin transaction
go

insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb  V+S', 1 )
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb S', 0)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb V', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Händlerbetrieb V', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Händlerbetrieb V+S', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Servicebetrieb', 0)

commit;

-- select * from HAENDLER_ART
