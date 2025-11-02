spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__B_ChangeSaleEvaluationPeriod.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__B_ChangeSaleEvaluationPeriod.sql
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__B_ChangeSaleEvaluationPeriod.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__C_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__C_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__C_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_15_0_BldTo_16_0__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__A_UpdateCommunityUserPortalIdent.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__A_UpdateCommunityUserPortalIdent.sql
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__A_UpdateCommunityUserPortalIdent.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__B_UpdateSaleRegistrationVin.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__B_UpdateSaleRegistrationVin.sql
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__B_UpdateSaleRegistrationVin.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__C_CreateUser.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__C_CreateUser.sql
PROMPT SEAT_SC_UpdDev_BldFrom_15_0_BldTo_16_0__C_CreateUser.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
