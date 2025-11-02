spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__C_TrophyDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__C_TrophyDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__C_TrophyDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__D_UpdateTrophyDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__D_UpdateTrophyDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__D_UpdateTrophyDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__E_UpdateTrophyImages.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__E_UpdateTrophyImages.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__E_UpdateTrophyImages.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_20_BldTo_34_21__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdProduct_BldFrom_34_20_BldTo_34_21__01_Generate2018Prizes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_34_20_BldTo_34_21__01_Generate2018Prizes.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_34_20_BldTo_34_21__01_Generate2018Prizes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
