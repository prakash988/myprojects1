@echo off
echo --
echo PROMPT %1 - starting
echo select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as START_TIMESTAMP from dual;
echo @@%1
echo PROMPT %1 - finished
echo select to_char(current_timestamp,'YYYY-MM-DD HH24:MI:SS.FF3') as FINISH_TIMESTAMP from dual;
