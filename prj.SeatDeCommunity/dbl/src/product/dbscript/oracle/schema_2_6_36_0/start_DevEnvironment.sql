spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__C_Club2024SpinningWheelDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__C_Club2024SpinningWheelDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__C_Club2024SpinningWheelDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_7_BldTo_36_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_35_7_BldTo_36_0__A_Club2024SpinningWheelDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_35_7_BldTo_36_0__A_Club2024SpinningWheelDefinition.sql
PROMPT SEAT_SC_UpdTest_BldFrom_35_7_BldTo_36_0__A_Club2024SpinningWheelDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
