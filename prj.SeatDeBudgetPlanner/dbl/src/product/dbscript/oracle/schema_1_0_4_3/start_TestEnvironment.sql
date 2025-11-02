spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__C_InsertCustomerCategoryGroups.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__C_InsertCustomerCategoryGroups.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__C_InsertCustomerCategoryGroups.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__D_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__E_UpdateCustomerCategoryContext.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__E_UpdateCustomerCategoryContext.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__E_UpdateCustomerCategoryContext.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__F_UpdateUnknownCustomerCategory.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__F_UpdateUnknownCustomerCategory.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__F_UpdateUnknownCustomerCategory.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__G_RenameTageszulassungenCustomerCategory.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__G_RenameTageszulassungenCustomerCategory.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__G_RenameTageszulassungenCustomerCategory.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_2_BldTo_4_3__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__02_TestGsActionDef.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__02_TestGsActionDef.sql
PROMPT SEAT_BP_UpdTest_BldFrom_4_2_BldTo_4_3__02_TestGsActionDef.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
