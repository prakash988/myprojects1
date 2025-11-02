spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__C_UpdateSE2014PrizeDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__C_UpdateSE2014PrizeDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__C_UpdateSE2014PrizeDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__D_CLUB2014TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__D_CLUB2014TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__D_CLUB2014TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__E_UpdateTrophySteps.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__E_UpdateTrophySteps.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__E_UpdateTrophySteps.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__F_UpdateTrophies.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__F_UpdateTrophies.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__F_UpdateTrophies.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__G_AddTrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__G_AddTrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__G_AddTrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__H_UpdateCompetition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__H_UpdateCompetition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__H_UpdateCompetition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__I_UpdateCompetition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__I_UpdateCompetition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__I_UpdateCompetition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_6_BldTo_26_7__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
