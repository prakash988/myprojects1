spool output__SEAT_SC_UpdSch.log 
whenever sqlerror exit sql.sqlcode 
-- 
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__A_CheckCurrentSchemaVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__A_CheckCurrentSchemaVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__A_CheckCurrentSchemaVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__B_Club2014Definition.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__B_Club2014Definition.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__B_Club2014Definition.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__C_NewAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__C_NewAgreement.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__C_NewAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__D_NewSystemMessage.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__D_NewSystemMessage.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__D_NewSystemMessage.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__E_NewTeasers.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__E_NewTeasers.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__E_NewTeasers.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__Z_CurrentVersion.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__Z_CurrentVersion.sql
PROMPT SEAT_SC_UpdSch_BldFrom_26_1_BldTo_26_2__Z_CurrentVersion.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__A_UpdateClub2014.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__A_UpdateClub2014.sql
PROMPT SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__A_UpdateClub2014.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
--
PROMPT SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__B_UpdateAgreementAndMessage.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__B_UpdateAgreementAndMessage.sql
PROMPT SEAT_SC_UpdTest_BldFrom_26_1_BldTo_26_2__B_UpdateAgreementAndMessage.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
--
PROMPT SEAT_SC_UpdDev_BldFrom_26_1_BldTo_26_2__A_UsersAcceptedAgreement.sql - starting
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
@@SEAT_SC_UpdDev_BldFrom_26_1_BldTo_26_2__A_UsersAcceptedAgreement.sql
PROMPT SEAT_SC_UpdDev_BldFrom_26_1_BldTo_26_2__A_UsersAcceptedAgreement.sql - finished
select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
-- 
spool off 
