spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__C_ClubEvaluationPeriodsUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__C_ClubEvaluationPeriodsUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__C_ClubEvaluationPeriodsUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__D_ClubEvaluationPeriodsUpdate2.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__D_ClubEvaluationPeriodsUpdate2.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__D_ClubEvaluationPeriodsUpdate2.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_3_BldTo_35_4__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdProduct_BldFrom_35_3_BldTo_35_4__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_35_3_BldTo_35_4__01_AlterObjects.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_35_3_BldTo_35_4__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
