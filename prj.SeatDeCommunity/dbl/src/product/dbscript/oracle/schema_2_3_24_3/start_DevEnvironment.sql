spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__B_Club2013Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__B_Club2013Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__B_Club2013Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__C_CreateView.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__C_CreateView.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__C_CreateView.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__D_CreateEnjoy2Drive2013Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__D_CreateEnjoy2Drive2013Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__D_CreateEnjoy2Drive2013Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__E_UpdateEnjoy2DriveCompetition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__E_UpdateEnjoy2DriveCompetition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__E_UpdateEnjoy2DriveCompetition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__F_InsertEnjoy2DriveTeaser.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__F_InsertEnjoy2DriveTeaser.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__F_InsertEnjoy2DriveTeaser.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_24_2_BldTo_24_3__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__A_CreateSaleRegistrations.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__A_CreateSaleRegistrations.sql
PROMPT SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__A_CreateSaleRegistrations.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__B_AssignSalesmanToRankingGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__B_AssignSalesmanToRankingGroup.sql
PROMPT SEAT_SC_UpdDev_BldFrom_24_2_BldTo_24_3__B_AssignSalesmanToRankingGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
