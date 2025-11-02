spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__C_DataConversion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__C_DataConversion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__C_DataConversion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__D_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__E_NewCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__E_NewCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__E_NewCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__F_NewCustomerCategoryCodes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__F_NewCustomerCategoryCodes.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__F_NewCustomerCategoryCodes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__G_SwitchCustomerCategoryStructures.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__G_SwitchCustomerCategoryStructures.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__G_SwitchCustomerCategoryStructures.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__H_ModifiyTestWagenCustomerCategoryCode.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__H_ModifiyTestWagenCustomerCategoryCode.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__H_ModifiyTestWagenCustomerCategoryCode.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_7_BldTo_4_8__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__02_TestGsVolumeFigures.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__02_TestGsVolumeFigures.sql
PROMPT SEAT_BP_UpdTest_BldFrom_4_7_BldTo_4_8__02_TestGsVolumeFigures.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
