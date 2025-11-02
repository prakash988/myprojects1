spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__B_UpdateCustomerCategoryStructure.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__B_UpdateCustomerCategoryStructure.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__B_UpdateCustomerCategoryStructure.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__C_GenerateValueLevels.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__C_GenerateValueLevels.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__C_GenerateValueLevels.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__D_RegenerateValueContexts.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__D_RegenerateValueContexts.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__D_RegenerateValueContexts.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_10_0_BldTo_10_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__01_AlterObjects.sql
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__02_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__02_AlterObjects.sql
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__02_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__03_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__03_AlterObjects.sql
PROMPT SEAT_BP_UpdProduct_BldFrom_10_0_BldTo_10_1__03_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
