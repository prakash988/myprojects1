@echo off

set "VERSION_SET=false"
set "CREATE_LATEST_SET=false"

goto parse_args

:parse_args
	if "%~1"=="" goto usage
	if "%~1"=="-v" (
		set "VERSION=%~2"
		set "VERSION_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="--create-latest" (
		set "CREATE_LATEST=%~2"
		set "CREATE_LATEST_SET=true"
		shift
		shift
		goto check_vars
	)
	echo Unknown parameter: %~1
	goto usage

:check_vars
	if "%VERSION_SET%"=="false" (
		goto parse_args
    )
    if "%CREATE_LATEST_SET%"=="false" (
		goto parse_args
	)
	goto build

:usage
	echo .\generateUnitTestDockerImage.bat -v dockerImageVersion --create-latest true/false
	goto end

:build
	.\generateDockerImage.bat ^
	-h bcph-postgresql-lp5.secure.sharp.bcpraha.com ^
	-p 5432 ^
	-u psafsi_user ^
	--pass psafsi_user ^
	-d psafsi_unit_test ^
	-r nexus.svc.bcl:2060 ^
	-i psafsi_unit_test ^
	-v %VERSION% ^
	--create-latest %CREATE_LATEST%
	goto end

:end
	endlocal