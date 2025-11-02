spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__C_UpdateIbizaAndAronaCompetitionDefinition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__C_UpdateIbizaAndAronaCompetitionDefinition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__C_UpdateIbizaAndAronaCompetitionDefinition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__D_SalesmanClubSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__D_SalesmanClubSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__D_SalesmanClubSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__E_UpdateSalesmanClubSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__E_UpdateSalesmanClubSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__E_UpdateSalesmanClubSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_6_BldTo_33_7__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_6_BldTo_33_7__A_SalesmanClubSlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_6_BldTo_33_7__A_SalesmanClubSlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_6_BldTo_33_7__A_SalesmanClubSlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
