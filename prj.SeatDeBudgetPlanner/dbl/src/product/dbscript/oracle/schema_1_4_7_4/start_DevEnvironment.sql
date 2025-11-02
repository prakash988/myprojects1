spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_7_3_BldTo_7_4__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__01_AlterObjects.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__02_InsertDWHProductionData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__02_InsertDWHProductionData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__02_InsertDWHProductionData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__03_ImportAdditionalStockVolumeFigures.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__03_ImportAdditionalStockVolumeFigures.sql
PROMPT SEAT_BP_UpdTest_BldFrom_7_3_BldTo_7_4__03_ImportAdditionalStockVolumeFigures.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__01_UpdateStockBalancingPlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__01_UpdateStockBalancingPlanningSheets.sql
PROMPT SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__01_UpdateStockBalancingPlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__02_CreateStockBalancingBudgetSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__02_CreateStockBalancingBudgetSheets.sql
PROMPT SEAT_BP_UpdDev_BldFrom_7_3_BldTo_7_4__02_CreateStockBalancingBudgetSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
