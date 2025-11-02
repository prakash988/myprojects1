spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__C_Club2017TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__C_Club2017TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__C_Club2017TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__D_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__E_UpdateClub2017TrophyDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__E_UpdateClub2017TrophyDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__E_UpdateClub2017TrophyDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__F_AronaSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__F_AronaSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__F_AronaSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__G_ModifyAronaSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__G_ModifyAronaSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__G_ModifyAronaSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_7_BldTo_33_8__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__A_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__A_AlterObjects.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__A_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__B_AronaSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__B_AronaSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_7_BldTo_33_8__B_AronaSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
