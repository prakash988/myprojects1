spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__C_UpdatePromoteActionType.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__C_UpdatePromoteActionType.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__C_UpdatePromoteActionType.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_8_BldTo_11_9__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__01_InsertTestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__01_InsertTestData.sql
PROMPT SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__01_InsertTestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__02_InsertTestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__02_InsertTestData.sql
PROMPT SEAT_BP_UpdDev_BldFrom_11_8_BldTo_11_9__02_InsertTestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
