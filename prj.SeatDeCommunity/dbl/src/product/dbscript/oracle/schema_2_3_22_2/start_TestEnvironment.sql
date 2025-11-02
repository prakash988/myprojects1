spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__B_Spring2012Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__B_Spring2012Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__B_Spring2012Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__C_TrophyCarDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__C_TrophyCarDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__C_TrophyCarDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__D_TrophyLotteryTicketDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__D_TrophyLotteryTicketDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__D_TrophyLotteryTicketDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__E_UpdateLotteryTicketDescription.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__E_UpdateLotteryTicketDescription.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__E_UpdateLotteryTicketDescription.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__F_UpdateLotteryTicketRegistrationDate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__G_UpdateLotteryTicketDate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__G_UpdateLotteryTicketDate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__G_UpdateLotteryTicketDate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__H_UpdatePointsInTrophyStep.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__H_UpdatePointsInTrophyStep.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__H_UpdatePointsInTrophyStep.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_22_1_BldTo_22_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
