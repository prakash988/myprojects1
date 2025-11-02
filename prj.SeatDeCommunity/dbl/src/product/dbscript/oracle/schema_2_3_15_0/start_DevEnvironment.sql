spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__B_UpdateDealerEvaluationGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__B_UpdateDealerEvaluationGroup.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__B_UpdateDealerEvaluationGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__C_UpdateDealerEvaluationPeriod.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__C_UpdateDealerEvaluationPeriod.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__C_UpdateDealerEvaluationPeriod.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__D_UpdateDealerEvaluationGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__D_UpdateDealerEvaluationGroup.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__D_UpdateDealerEvaluationGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__E_UpdateDealerGroupDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__E_UpdateDealerGroupDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__E_UpdateDealerGroupDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_14_0_BldTo_15_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__A_UpdateDealerRankingGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__A_UpdateDealerRankingGroup.sql
PROMPT SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__A_UpdateDealerRankingGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__B_CreateTestDealerEvaluation.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__B_CreateTestDealerEvaluation.sql
PROMPT SEAT_SC_UpdDev_BldFrom_14_0_BldTo_15_0__B_CreateTestDealerEvaluation.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
