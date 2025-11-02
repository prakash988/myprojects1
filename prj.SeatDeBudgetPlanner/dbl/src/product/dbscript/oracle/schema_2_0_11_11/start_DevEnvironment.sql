spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__C_UpdatePromoteActionTypes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__C_UpdatePromoteActionTypes.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__C_UpdatePromoteActionTypes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__D_InsertUpeValues.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__D_InsertUpeValues.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__D_InsertUpeValues.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__E_DeleteUserRole.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__E_DeleteUserRole.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__E_DeleteUserRole.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__F_InsertPromoteActionType.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__F_InsertPromoteActionType.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__F_InsertPromoteActionType.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__G_InsertJobUsers.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__G_InsertJobUsers.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__G_InsertJobUsers.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__H_UpdatePromoteActionTypes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__H_UpdatePromoteActionTypes.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__H_UpdatePromoteActionTypes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_10_BldTo_11_11__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_11_10_BldTo_11_11__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_11_10_BldTo_11_11__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_11_10_BldTo_11_11__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_11_10_BldTo_11_11__01_InsertTestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_11_10_BldTo_11_11__01_InsertTestData.sql
PROMPT SEAT_BP_UpdDev_BldFrom_11_10_BldTo_11_11__01_InsertTestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
