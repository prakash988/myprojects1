spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__B_Club2012Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__B_Club2012Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__B_Club2012Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_20_4_BldTo_20_5__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__A_CreateSaleRegistrations.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__A_CreateSaleRegistrations.sql
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__A_CreateSaleRegistrations.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__B_AssignSalesmanToRankingGroup.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__B_AssignSalesmanToRankingGroup.sql
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__B_AssignSalesmanToRankingGroup.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql
PROMPT SEAT_SC_UpdDev_BldFrom_20_4_BldTo_20_5__C_UpdateCompetitions.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
