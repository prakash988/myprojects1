spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__C_CreateDealerAward2013Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__C_CreateDealerAward2013Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__C_CreateDealerAward2013Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__D_UpdateDealerEvaluationGroupName.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__D_UpdateDealerEvaluationGroupName.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__D_UpdateDealerEvaluationGroupName.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__E_UpdatePeriodShortName.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__E_UpdatePeriodShortName.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__E_UpdatePeriodShortName.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_5_BldTo_25_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__A_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__A_AlterObjects.sql
PROMPT SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__A_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__B_InsertDealerKPIs.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__B_InsertDealerKPIs.sql
PROMPT SEAT_SC_UpdTest_BldFrom_24_5_BldTo_25_0__B_InsertDealerKPIs.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_24_5_BldTo_25_0__A_InsertDealerEvaluableData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_24_5_BldTo_25_0__A_InsertDealerEvaluableData.sql
PROMPT SEAT_SC_UpdDev_BldFrom_24_5_BldTo_25_0__A_InsertDealerEvaluableData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
