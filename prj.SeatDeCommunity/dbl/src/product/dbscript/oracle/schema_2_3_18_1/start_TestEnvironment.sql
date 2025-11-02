spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__B_CreateGoldNovemberTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__B_CreateGoldNovemberTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__B_CreateGoldNovemberTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__C_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__C_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__C_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__D_UpdateLeonTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__D_UpdateLeonTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__D_UpdateLeonTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_18_0_BldTo_18_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
