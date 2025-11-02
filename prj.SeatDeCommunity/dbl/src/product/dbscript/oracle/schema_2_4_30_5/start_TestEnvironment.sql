spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__B_SSMN2015CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__B_SSMN2015CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__B_SSMN2015CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__C_SHCV2015CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__C_SHCV2015CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__C_SHCV2015CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_4_BldTo_30_5__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_30_4_BldTo_30_5__A_UpdateCompetitions2015.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_30_4_BldTo_30_5__A_UpdateCompetitions2015.sql
PROMPT SEAT_SC_UpdTest_BldFrom_30_4_BldTo_30_5__A_UpdateCompetitions2015.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
