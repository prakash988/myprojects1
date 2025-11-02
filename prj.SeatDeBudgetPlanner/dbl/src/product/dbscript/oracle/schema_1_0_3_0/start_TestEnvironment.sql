spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__C_InsertVolumePlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__C_InsertVolumePlanningSheets.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__C_InsertVolumePlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__D_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__D_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__D_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__E_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__E_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__E_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__F_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__F_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__F_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_2_1_BldTo_3_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_2_1_BldTo_3_0__01_TestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_2_1_BldTo_3_0__01_TestData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_2_1_BldTo_3_0__01_TestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
