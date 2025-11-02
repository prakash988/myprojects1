spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__C_CupraClub2024CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__C_CupraClub2024CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__C_CupraClub2024CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__D_SeatClub2024CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__D_SeatClub2024CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__D_SeatClub2024CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__E_Cupra2024CompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__E_Cupra2024CompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__E_Cupra2024CompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__F_Cupra2024CompetitionDefinitionUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__F_Cupra2024CompetitionDefinitionUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__F_Cupra2024CompetitionDefinitionUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__G_NewUserRole.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__G_NewUserRole.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__G_NewUserRole.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_35_5_BldTo_35_6__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_35_5_BldTo_35_6__01_TestUser.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_35_5_BldTo_35_6__01_TestUser.sql
PROMPT SEAT_SC_UpdTest_BldFrom_35_5_BldTo_35_6__01_TestUser.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
