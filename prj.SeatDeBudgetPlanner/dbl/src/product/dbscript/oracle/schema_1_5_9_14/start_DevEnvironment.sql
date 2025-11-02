spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__C_UpdateCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__C_UpdateCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__C_UpdateCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__D_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__D_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__D_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__E_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__E_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__E_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__F_InsertDefaultData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__F_InsertDefaultData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__F_InsertDefaultData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__G_RemoveUserProperties.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__G_RemoveUserProperties.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__G_RemoveUserProperties.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_13_BldTo_9_14__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_13_BldTo_9_14__01_GenerateUpeDefaultConfiguration.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_13_BldTo_9_14__01_GenerateUpeDefaultConfiguration.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_13_BldTo_9_14__01_GenerateUpeDefaultConfiguration.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
