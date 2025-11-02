spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__B_UpdateNewSeatLeonCompetition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__B_UpdateNewSeatLeonCompetition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__B_UpdateNewSeatLeonCompetition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__C_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__C_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__C_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__D_UpdateLotteryPrizes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__D_UpdateLotteryPrizes.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__D_UpdateLotteryPrizes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__E_UpdateTrophies.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__E_UpdateTrophies.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__E_UpdateTrophies.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__F_UpdateLotteryPrizes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__F_UpdateLotteryPrizes.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__F_UpdateLotteryPrizes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_23_7_BldTo_24_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
