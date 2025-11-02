spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__C_DealerCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__C_DealerCompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__C_DealerCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__D_DealerAgreementDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__D_DealerAgreementDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__D_DealerAgreementDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_9_1_BldTo_9_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_9_1_BldTo_9_2__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_9_1_BldTo_9_2__01_AlterObjects.sql
PROMPT SEAT_SC_UpdTest_BldFrom_9_1_BldTo_9_2__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__A_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__A_AlterObjects.sql
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__A_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__C_CreateUsers.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__C_CreateUsers.sql
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__C_CreateUsers.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__D_RegisterDealer.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__D_RegisterDealer.sql
PROMPT SEAT_SC_UpdDev_BldFrom_9_1_BldTo_9_2__D_RegisterDealer.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
