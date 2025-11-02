spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__B_UpdateCompetitionDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__B_UpdateCompetitionDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__B_UpdateCompetitionDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__C_UpdateSalesCompetitionDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__C_UpdateSalesCompetitionDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__C_UpdateSalesCompetitionDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__D_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__D_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__D_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__E_UpdateDealerDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__E_UpdateDealerDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__E_UpdateDealerDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_11_0_BldTo_12_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_11_0_BldTo_12_0__01_UpdateCars.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_11_0_BldTo_12_0__01_UpdateCars.sql
PROMPT SEAT_SC_UpdTest_BldFrom_11_0_BldTo_12_0__01_UpdateCars.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_11_0_BldTo_12_0__A_CreateRegionsAndDistrictsData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_11_0_BldTo_12_0__A_CreateRegionsAndDistrictsData.sql
PROMPT SEAT_SC_UpdDev_BldFrom_11_0_BldTo_12_0__A_CreateRegionsAndDistrictsData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
