spool output__SEAT_BP_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__B_AlterObjects.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__C_UpdatePromoteActionTypes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__C_UpdatePromoteActionTypes.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__C_UpdatePromoteActionTypes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__D_UpdatePromoteActionGroupTypes.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__D_UpdatePromoteActionGroupTypes.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__D_UpdatePromoteActionGroupTypes.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__E_UpdateApprovalUserRole.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__E_UpdateApprovalUserRole.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__E_UpdateApprovalUserRole.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__Z_CurrentVersion.sql
PROMPT SEAT_BP_UpdSch_BldFrom_11_11_BldTo_11_12__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
-- 
spool off 
