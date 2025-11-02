spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__C_Spring2018TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__C_Spring2018TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__C_Spring2018TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__D_UpdateSpring2018CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__D_UpdateSpring2018CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__D_UpdateSpring2018CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_1_BldTo_34_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdProduct_BldFrom_34_1_BldTo_34_2__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_34_1_BldTo_34_2__01_AlterObjects.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_34_1_BldTo_34_2__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
