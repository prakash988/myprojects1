spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__02_UpdateDwhOrderStatusData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__02_UpdateDwhOrderStatusData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__02_UpdateDwhOrderStatusData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__03_UpdateDwhOrderStatusData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__03_UpdateDwhOrderStatusData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__03_UpdateDwhOrderStatusData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__04_InsertDwhStockStatusData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__04_InsertDwhStockStatusData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__04_InsertDwhStockStatusData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__05_UpdateDwhOrderStatusData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__05_UpdateDwhOrderStatusData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__05_UpdateDwhOrderStatusData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__06_ImportAvData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__06_ImportAvData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_1_BldTo_7_2__06_ImportAvData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_7_1_BldTo_7_2__01_InsertOrderStatusData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_7_1_BldTo_7_2__01_InsertOrderStatusData.sql
PROMPT SEAT_BP_UpdDev_BldFrom_7_1_BldTo_7_2__01_InsertOrderStatusData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
