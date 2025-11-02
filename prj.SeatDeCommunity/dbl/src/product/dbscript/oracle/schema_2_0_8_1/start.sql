spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterObjects.sql
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__C_UpdateTrophy.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__C_UpdateTrophy.sql
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__C_UpdateTrophy.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__D_ReportViews.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__D_ReportViews.sql
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__D_ReportViews.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdProduct_BldFrom_8_0_BldTo_8_1__01_AlterObjects.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdProduct_BldFrom_8_0_BldTo_8_1__01_AlterObjects.sql
PROMPT SEAT_SC_UpdProduct_BldFrom_8_0_BldTo_8_1__01_AlterObjects.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
