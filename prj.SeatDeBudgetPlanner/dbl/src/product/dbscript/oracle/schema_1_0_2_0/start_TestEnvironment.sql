spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__B_NewCustomerCategories.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__B_NewCustomerCategories.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__B_NewCustomerCategories.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__C_RegenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__C_RegenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__C_RegenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__D_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__D_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__D_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__E_UpdatePlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__E_UpdatePlanningSheets.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__E_UpdatePlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__F_UpdateCustomerCategoriesAndCarModels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__F_UpdateCustomerCategoriesAndCarModels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__F_UpdateCustomerCategoriesAndCarModels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__G_AddNewCustomerCategories.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__G_AddNewCustomerCategories.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__G_AddNewCustomerCategories.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__H_RegenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__H_RegenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__H_RegenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__I_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__I_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__I_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_4_BldTo_2_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
