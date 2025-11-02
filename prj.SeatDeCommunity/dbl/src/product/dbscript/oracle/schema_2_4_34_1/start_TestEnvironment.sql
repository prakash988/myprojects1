spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__C_InsertExtraDrawPrizeAction.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__C_InsertExtraDrawPrizeAction.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__C_InsertExtraDrawPrizeAction.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__D_SnowExperienceTrophyDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__D_SnowExperienceTrophyDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__D_SnowExperienceTrophyDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__E_Spring2018CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__E_Spring2018CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__E_Spring2018CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__F_UpdateSpring2018CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__F_UpdateSpring2018CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__F_UpdateSpring2018CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__G_UpdateSpring2018CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__G_UpdateSpring2018CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__G_UpdateSpring2018CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_0_BldTo_34_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_34_0_BldTo_34_1__A_UpdateSalesTarget.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_34_0_BldTo_34_1__A_UpdateSalesTarget.sql
PROMPT SEAT_SC_UpdTest_BldFrom_34_0_BldTo_34_1__A_UpdateSalesTarget.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
