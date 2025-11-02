spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__B_Enjoy2Drive2014Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__B_Enjoy2Drive2014Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__B_Enjoy2Drive2014Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__C_UpdateClub2014Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__C_UpdateClub2014Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__C_UpdateClub2014Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__D_NewTrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__D_NewTrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__D_NewTrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__E_UpdateTrophyStep.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__E_UpdateTrophyStep.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__E_UpdateTrophyStep.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_2_BldTo_26_3__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
