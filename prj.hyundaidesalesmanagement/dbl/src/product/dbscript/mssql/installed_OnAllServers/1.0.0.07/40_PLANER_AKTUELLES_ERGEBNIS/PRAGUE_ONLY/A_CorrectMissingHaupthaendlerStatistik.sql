-- The were 2 dealers in the source data with empty Haupthändler Statistik in the source data.
-- At HMD the problem has been corrected in the meantime. This script corrects it also in the databases in Prague.
-- 26.3.2019, Ladislav Nagy


update HAENDLER_IN_HAENDLER_GRUPPE set ID_HAENDLER_ALS_HAUPT_STATISTIK = ID_HAENDLER where ID_HAENDLER in (1186, 1679)

--  select * from HAENDLER_IN_HAENDLER_GRUPPE where ID_HAENDLER_ALS_HAUPT_STATISTIK is null

