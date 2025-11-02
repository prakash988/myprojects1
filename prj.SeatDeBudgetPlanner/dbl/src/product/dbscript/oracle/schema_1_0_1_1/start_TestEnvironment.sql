spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__B_AlterDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__B_AlterDataObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__B_AlterDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__C_DefaultSeasonalCurve.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__C_DefaultSeasonalCurve.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__C_DefaultSeasonalCurve.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__D_DefaultCarModels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__D_DefaultCarModels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__D_DefaultCarModels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__E_DefaultCustomerCategories.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__E_DefaultCustomerCategories.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__E_DefaultCustomerCategories.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__F_GeneratePlanningLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__F_GeneratePlanningLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__F_GeneratePlanningLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__G_GenerateFC572009.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__G_GenerateFC572009.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__G_GenerateFC572009.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_1_0_BldTo_1_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
