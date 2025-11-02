spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_34_18_BldTo_34_19__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_34_18_BldTo_34_19__A_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_34_18_BldTo_34_19__A_AlterObjects.sql
PROMPT SEAT_SC_UpdTest_BldFrom_34_18_BldTo_34_19__A_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__A_InsertUsers.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__A_InsertUsers.sql
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__A_InsertUsers.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__B_InsertUsers.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__B_InsertUsers.sql
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__B_InsertUsers.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__C_UpdateSaleTestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__C_UpdateSaleTestData.sql
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__C_UpdateSaleTestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__D_UpdateSaleTestData.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__D_UpdateSaleTestData.sql
PROMPT SEAT_SC_UpdDev_BldFrom_34_18_BldTo_34_19__D_UpdateSaleTestData.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
