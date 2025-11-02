set /P CURRENT_VERSION=Please, insert the required version of schema(only number, the result will be schema_xxxx):
set CURRENT_SCHEMA=schema_%CURRENT_VERSION%
set OUT_FILE=..\%CURRENT_SCHEMA%\start.sql
set OUT_FILE_TEST=..\%CURRENT_SCHEMA%\start_TestEnvironment.sql
set OUT_FILE_DEV=..\%CURRENT_SCHEMA%\start_DevEnvironment.sql
set NIC=
set CUR_SCRIPT=

echo \set ON_ERROR_STOP on > %OUT_FILE%
echo -- >> %OUT_FILE%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\PSAFSI_UpdSch_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE%
echo -- >> %OUT_FILE%

type %OUT_FILE% > %OUT_FILE_TEST%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\PSAFSI_UpdProduct_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE%
echo -- >> %OUT_FILE%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\PSAFSI_UpdTest_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE_TEST%
echo -- >> %OUT_FILE_TEST%
type %OUT_FILE_TEST% > %OUT_FILE_DEV%


for /F %%l in ('dir /b ..\%CURRENT_SCHEMA%\AnalyseSchema.sql') do echo @@%%l >> %OUT_FILE_TEST%
echo -- >> %OUT_FILE_TEST%

for /F %%l in ('dir /b /ON /A-D ..\%CURRENT_SCHEMA%\PSAFSI_UpdDev_BldFrom_*__*.sql') do call generateRunner_detail.bat %%l >> %OUT_FILE_DEV%
echo -- >> %OUT_FILE_DEV%

