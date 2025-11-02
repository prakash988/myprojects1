-- This script adds a missing field ROW_VERSION into the table HAENDLER_ART.
-- 6.2.2019, Ladislav Nagy

alter table HAENDLER_ART
add ROW_VERSION Rowversion NULL


-- select * from HAENDLER_ART