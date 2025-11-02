spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__C_TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__C_TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__C_TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__D_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_6_BldTo_9_7__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_9_6_BldTo_9_7__01_UpdateSalesmanMeetingParticipation.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_9_6_BldTo_9_7__01_UpdateSalesmanMeetingParticipation.sql
PROMPT SEAT_SC_UpdTest_BldFrom_9_6_BldTo_9_7__01_UpdateSalesmanMeetingParticipation.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_9_6_BldTo_9_7__A_CreateUser.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_9_6_BldTo_9_7__A_CreateUser.sql
PROMPT SEAT_SC_UpdDev_BldFrom_9_6_BldTo_9_7__A_CreateUser.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
