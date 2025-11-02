spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__B_AlterDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__C_InsertDealerTable.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__C_InsertDealerTable.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__C_InsertDealerTable.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__D_AlterUserDataObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__D_AlterUserDataObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__D_AlterUserDataObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_1_1_BldTo_1_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__01_TestDateForLotteryWinner.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__01_TestDateForLotteryWinner.sql
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__01_TestDateForLotteryWinner.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__02_V_SC_SOLD_CARS.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__02_V_SC_SOLD_CARS.sql
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__02_V_SC_SOLD_CARS.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__03_V_SC_DEALER_SALES_TARGET.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__03_V_SC_DEALER_SALES_TARGET.sql
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__03_V_SC_DEALER_SALES_TARGET.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__04_V_SC_LAST_CAR_IMPORT.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__04_V_SC_LAST_CAR_IMPORT.sql
PROMPT SEAT_SC_UpdTest_BldFrom_1_1_BldTo_1_2__04_V_SC_LAST_CAR_IMPORT.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
