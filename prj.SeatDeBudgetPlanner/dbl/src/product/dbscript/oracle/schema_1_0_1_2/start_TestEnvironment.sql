spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__C_RegenerateFC572009.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__C_RegenerateFC572009.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__C_RegenerateFC572009.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__D_GenerateFC662009.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__D_GenerateFC662009.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__D_GenerateFC662009.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__E_CreateFC752009.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__E_CreateFC752009.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__E_CreateFC752009.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__F_FixCustomerCategoryName.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__F_FixCustomerCategoryName.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__F_FixCustomerCategoryName.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__G_NewUnknownCustomerCategory.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__G_NewUnknownCustomerCategory.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__G_NewUnknownCustomerCategory.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__H_RegenerateWholesale.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__H_RegenerateWholesale.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__H_RegenerateWholesale.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__01_AlterDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__01_AlterDataObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__01_AlterDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__02_CreateTestPlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__02_CreateTestPlanningSheets.sql
PROMPT SEAT_BP_UpdTest_BldFrom_1_1_BldTo_1_2__02_CreateTestPlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
