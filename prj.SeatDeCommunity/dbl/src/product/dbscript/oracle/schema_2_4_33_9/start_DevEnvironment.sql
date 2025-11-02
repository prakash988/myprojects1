spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__C_Club2018CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__C_Club2018CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__C_Club2018CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__D_Club2018CompetitionUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__D_Club2018CompetitionUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__D_Club2018CompetitionUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__E_Club2018TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__E_Club2018TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__E_Club2018TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__F_Club2018CompetitionUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__F_Club2018CompetitionUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__F_Club2018CompetitionUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_8_BldTo_33_9__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__A_UpdateCompetitions2018.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__A_UpdateCompetitions2018.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__A_UpdateCompetitions2018.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__B_UpdateSalesmanAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__B_UpdateSalesmanAgreement.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_8_BldTo_33_9__B_UpdateSalesmanAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
