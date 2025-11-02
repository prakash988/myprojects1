set /P CURRENT_VERSION=Please, insert the required version of schema(only number, the result will be schema_xxxx):
set CURRENT_SCHEMA=schema_%CURRENT_VERSION%
set OUT_FILE=..\%CURRENT_SCHEMA%\start.sql
set OUT_FILE_TEST=..\%CURRENT_SCHEMA%\start_TestEnvironment.sql
set OUT_FILE_DEV=..\%CURRENT_SCHEMA%\start_DevEnvironment.sql
set NIC=
set CUR_SCRIPT=

echo spool output__SEAT_BP_UpdSch.log > %OUT_FILE%
echo whenever sqlerror exit sql.sqlcode >> %OUT_FILE%
echo -- >> %OUT_FILE%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\SEAT_BP_UpdSch_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE%
echo -- >> %OUT_FILE%

type %OUT_FILE% > %OUT_FILE_TEST%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\SEAT_BP_UpdProduct_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE%
echo -- >> %OUT_FILE%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\SEAT_BP_UpdTest_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE_TEST%
echo -- >> %OUT_FILE_TEST%
type %OUT_FILE_TEST% > %OUT_FILE_DEV%


for /F %%l in ('dir /b ..\%CURRENT_SCHEMA%\AnalyseSchema.sql') do echo @@%%l >> %OUT_FILE_TEST%
echo -- >> %OUT_FILE_TEST%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\SEAT_BP_UpdDev_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE_DEV%
echo -- >> %OUT_FILE_DEV%

echo spool off >> %OUT_FILE%
rem echo whenever sqlerror continue >> %OUT_FILE%

echo spool off >> %OUT_FILE_TEST%
rem echo whenever sqlerror continue >> %OUT_FILE_TEST%

echo spool off >> %OUT_FILE_DEV%
rem echo whenever sqlerror continue >> %OUT_FILE_DEV%
