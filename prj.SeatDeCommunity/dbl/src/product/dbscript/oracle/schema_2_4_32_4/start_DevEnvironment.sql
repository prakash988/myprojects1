spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__B_Club2017CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__B_Club2017CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__B_Club2017CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__C_PostponeClub2017.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__C_PostponeClub2017.sql
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__C_PostponeClub2017.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_32_3_BldTo_32_4__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__A_UpdateCompetitions2017.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__A_UpdateCompetitions2017.sql
PROMPT SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__A_UpdateCompetitions2017.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__B_UpdateSalesmanAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__B_UpdateSalesmanAgreement.sql
PROMPT SEAT_SC_UpdTest_BldFrom_32_3_BldTo_32_4__B_UpdateSalesmanAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_32_3_BldTo_32_4__A_UsersAcceptedAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_32_3_BldTo_32_4__A_UsersAcceptedAgreement.sql
PROMPT SEAT_SC_UpdDev_BldFrom_32_3_BldTo_32_4__A_UsersAcceptedAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
