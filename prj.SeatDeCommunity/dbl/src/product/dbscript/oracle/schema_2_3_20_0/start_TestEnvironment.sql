spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__C_UpdateGoldOctoberAndNovemberTrophies.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__C_UpdateGoldOctoberAndNovemberTrophies.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__C_UpdateGoldOctoberAndNovemberTrophies.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__D_UpdateLotteryTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__D_UpdateLotteryTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__D_UpdateLotteryTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__E_UpdateLotteryTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__E_UpdateLotteryTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__E_UpdateLotteryTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_19_0_BldTo_20_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
