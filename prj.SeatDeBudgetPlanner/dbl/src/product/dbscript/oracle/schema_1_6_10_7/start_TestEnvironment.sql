spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__B_UpdateCarModelContext2015.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__B_UpdateCarModelContext2015.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__B_UpdateCarModelContext2015.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__C_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__C_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__C_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__D_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__D_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__D_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__E_UpdateReportContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__E_UpdateReportContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__E_UpdateReportContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__F_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__F_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__F_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_6_BldTo_10_7__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
