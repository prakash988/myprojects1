spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__C_CreateGoldOctoberTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__C_CreateGoldOctoberTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__C_CreateGoldOctoberTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__D_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__E_UpdateGoldOctoberTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__E_UpdateGoldOctoberTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__E_UpdateGoldOctoberTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__F_UpdateGoldOctoberTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__F_UpdateGoldOctoberTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__F_UpdateGoldOctoberTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_16_0_BldTo_17_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
