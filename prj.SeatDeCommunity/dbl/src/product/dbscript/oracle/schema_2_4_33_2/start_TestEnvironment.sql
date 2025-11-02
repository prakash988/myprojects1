spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__C_SNI2017LotteryDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__C_SNI2017LotteryDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__C_SNI2017LotteryDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__D_SNI2017SlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__D_SNI2017SlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__D_SNI2017SlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__E_SNI2017SlotMachineImageUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__E_SNI2017SlotMachineImageUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__E_SNI2017SlotMachineImageUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__F_SNI2017SlotMachineUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__F_SNI2017SlotMachineUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__F_SNI2017SlotMachineUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__G_SNI2017SlotMachineCopyImages.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__G_SNI2017SlotMachineCopyImages.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__G_SNI2017SlotMachineCopyImages.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__H_SNI2017SlotMachineUpdate.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__H_SNI2017SlotMachineUpdate.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__H_SNI2017SlotMachineUpdate.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_33_1_BldTo_33_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_33_1_BldTo_33_2__A_SNI2017SlotMachineDefinitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_33_1_BldTo_33_2__A_SNI2017SlotMachineDefinitions.sql
PROMPT SEAT_SC_UpdTest_BldFrom_33_1_BldTo_33_2__A_SNI2017SlotMachineDefinitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
spool off 
