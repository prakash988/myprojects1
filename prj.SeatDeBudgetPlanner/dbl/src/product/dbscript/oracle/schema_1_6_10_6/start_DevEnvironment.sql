spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__B_NewCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__B_NewCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__B_NewCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__C_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__C_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__C_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__D_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__D_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__D_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__E_UpdateCustomerCategories.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__E_UpdateCustomerCategories.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__E_UpdateCustomerCategories.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__F_InsertDefaultData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__F_InsertDefaultData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__F_InsertDefaultData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__G_InsertDefaultData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__G_InsertDefaultData.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__G_InsertDefaultData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_5_BldTo_10_6__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_10_5_BldTo_10_6__01_SpecialCarModelRatioConfigurationData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_10_5_BldTo_10_6__01_SpecialCarModelRatioConfigurationData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_10_5_BldTo_10_6__01_SpecialCarModelRatioConfigurationData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_10_5_BldTo_10_6__01_GenerateUpeDefaultConfiguration.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_10_5_BldTo_10_6__01_GenerateUpeDefaultConfiguration.sql
PROMPT SEAT_BP_UpdDev_BldFrom_10_5_BldTo_10_6__01_GenerateUpeDefaultConfiguration.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
