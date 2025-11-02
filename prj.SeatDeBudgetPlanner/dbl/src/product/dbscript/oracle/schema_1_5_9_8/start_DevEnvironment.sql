spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_7_BldTo_9_8__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__01_NewSalesSupportPlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__01_NewSalesSupportPlanningSheets.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__01_NewSalesSupportPlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__02_InsertSalesSupportActions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__02_InsertSalesSupportActions.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_7_BldTo_9_8__02_InsertSalesSupportActions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
