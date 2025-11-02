spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__B_ModifyUnknownSortOrder.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__B_ModifyUnknownSortOrder.sql
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__B_ModifyUnknownSortOrder.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__C_ModifyCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__C_ModifyCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__C_ModifyCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_5_1_BldTo_6_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_5_1_BldTo_6_0__01_ImportDWHActionsAndApplications.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_5_1_BldTo_6_0__01_ImportDWHActionsAndApplications.sql
PROMPT SEAT_BP_UpdTest_BldFrom_5_1_BldTo_6_0__01_ImportDWHActionsAndApplications.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
