spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__C_SnowExperience2019CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__C_SnowExperience2019CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__C_SnowExperience2019CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__D_UpdateSnowExperience2019CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__D_UpdateSnowExperience2019CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__D_UpdateSnowExperience2019CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__01_AlterObjects.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__02_SnowExperience2019Disabled.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__02_SnowExperience2019Disabled.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__02_SnowExperience2019Disabled.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__E_UpdateSnowExperience2019CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__E_UpdateSnowExperience2019CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_23_BldTo_34_24__E_UpdateSnowExperience2019CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__03_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__03_AlterObjects.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_34_23_BldTo_34_24__03_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
