spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__C_InsertSystemMessage.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__C_InsertSystemMessage.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__C_InsertSystemMessage.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__D_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__E_InsertUserStateHistory.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__E_InsertUserStateHistory.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__E_InsertUserStateHistory.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__F_DeleteClub2018TrophyShortcut.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__F_DeleteClub2018TrophyShortcut.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__F_DeleteClub2018TrophyShortcut.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__G_UpdateClub2018TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__G_UpdateClub2018TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__G_UpdateClub2018TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_5_BldTo_34_6__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
