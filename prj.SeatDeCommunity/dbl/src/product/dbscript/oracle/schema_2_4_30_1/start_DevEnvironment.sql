spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__B_CreateDealerCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__B_CreateDealerCompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__B_CreateDealerCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__C_NewDealerAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__C_NewDealerAgreement.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__C_NewDealerAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__D_UpdateDealerCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__D_UpdateDealerCompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__D_UpdateDealerCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__E_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__E_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__E_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_30_0_BldTo_30_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_30_0_BldTo_30_1__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_30_0_BldTo_30_1__01_AlterObjects.sql
PROMPT SEAT_SC_UpdTest_BldFrom_30_0_BldTo_30_1__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__A_InsertDealerEvaluableData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__A_InsertDealerEvaluableData.sql
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__A_InsertDealerEvaluableData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__B_InsertDealerAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__B_InsertDealerAgreement.sql
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__B_InsertDealerAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__C_UpdateDealerCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__C_UpdateDealerCompetitionDefinition.sql
PROMPT SEAT_SC_UpdDev_BldFrom_30_0_BldTo_30_1__C_UpdateDealerCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
