spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__B_NewSalesmanCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__B_NewSalesmanCompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__B_NewSalesmanCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_0_BldTo_20_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
