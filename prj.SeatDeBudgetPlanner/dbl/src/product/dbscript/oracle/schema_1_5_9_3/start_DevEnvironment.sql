spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_9_2_BldTo_9_3__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__01_NewSalesSupportPlanningSheets.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__01_NewSalesSupportPlanningSheets.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__01_NewSalesSupportPlanningSheets.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__02_InsertSalesSupportActions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__02_InsertSalesSupportActions.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__02_InsertSalesSupportActions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__03_InsertSalesSupportActions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__03_InsertSalesSupportActions.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__03_InsertSalesSupportActions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__04_InsertExternalGsActions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__04_InsertExternalGsActions.sql
PROMPT SEAT_BP_UpdDev_BldFrom_9_2_BldTo_9_3__04_InsertExternalGsActions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
