spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__B_NewSeatLeonDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__B_NewSeatLeonDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__B_NewSeatLeonDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__C_NewSeatLeonLottery.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__C_NewSeatLeonLottery.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__C_NewSeatLeonLottery.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_0_BldTo_23_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__01_UpdateNewSeatLeonCompetition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__01_UpdateNewSeatLeonCompetition.sql
PROMPT SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__01_UpdateNewSeatLeonCompetition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__02_InsertExternalCarData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__02_InsertExternalCarData.sql
PROMPT SEAT_SC_UpdTest_BldFrom_23_0_BldTo_23_1__02_InsertExternalCarData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
