spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_4_4_BldTo_4_5__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdTest_BldFrom_4_4_BldTo_4_5__01_TestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdTest_BldFrom_4_4_BldTo_4_5__01_TestData.sql
PROMPT SEAT_BP_UpdTest_BldFrom_4_4_BldTo_4_5__01_TestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
