spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__C_InsertPromoteActionTypeData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__C_InsertPromoteActionTypeData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__C_InsertPromoteActionTypeData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__D_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__E_NewCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__E_NewCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__E_NewCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__F_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__F_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__F_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__G_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__G_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__G_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__H_InsertDefaultData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__H_InsertDefaultData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__H_InsertDefaultData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__I_UpdateReportContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__I_UpdateReportContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__I_UpdateReportContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__J_InsertPromoteActionCustomerCategoryStructureData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__J_InsertPromoteActionCustomerCategoryStructureData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__J_InsertPromoteActionCustomerCategoryStructureData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__K_InsertBudgetCustomerCategoryStructureData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__K_InsertBudgetCustomerCategoryStructureData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__K_InsertBudgetCustomerCategoryStructureData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_12_8_BldTo_12_9__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__02_UpdateExternalData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__02_UpdateExternalData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_12_8_BldTo_12_9__02_UpdateExternalData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
