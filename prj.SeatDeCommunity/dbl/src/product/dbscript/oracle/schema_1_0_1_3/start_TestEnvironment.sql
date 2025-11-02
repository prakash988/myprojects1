spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__B_V_SC_PORTAL_USER.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__B_V_SC_PORTAL_USER.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__B_V_SC_PORTAL_USER.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__C_AlterDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__C_AlterDataObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__C_AlterDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__D_V_SC_PORTAL_USER.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__D_V_SC_PORTAL_USER.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__D_V_SC_PORTAL_USER.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__E_V_SC_REGISTERED_SALESMAN.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__E_V_SC_REGISTERED_SALESMAN.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__E_V_SC_REGISTERED_SALESMAN.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__F_V_SC_REGISTERED_CAR.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__F_V_SC_REGISTERED_CAR.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__F_V_SC_REGISTERED_CAR.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
--
PROMPT SEAT_SC_UpdTest_BldFrom_1_2_BldTo_1_3_01__TestDataForDealerGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_1_2_BldTo_1_3_01__TestDataForDealerGroup.sql
PROMPT SEAT_SC_UpdTest_BldFrom_1_2_BldTo_1_3_01__TestDataForDealerGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__G_UpdateDealerGroups.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__G_UpdateDealerGroups.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__G_UpdateDealerGroups.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_2_BldTo_1_3__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
