@echo off

set "DB_ENDPOINT_SET=false"
set "DB_USER_SET=false"
set "DB_PASSWORD_SET=false"
set "DB_NAME_SET=false"
set "TARGET_IMAGE_SET=false"
set "DESTINATION_REPOSITORY_SET=false"
set "DB_PORT_SET=false"
set "DB_SCHEMA_VERSION_SET=false"

goto parse_args

:usage
	echo generateDockerImage.bat -h dbHost -p dbPort -u dbUser --pass dbPass -d dbName -r dockerRepo -i targetImage -v version --create-latest t/f
	goto end

:parse_args
	if "%~1"=="" goto usage
	if "%~1"=="-h" (
		set "DB_ENDPOINT=%~2"
		set "DB_ENDPOINT_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-u" (
		set "DB_USER=%~2"
		set "DB_USER_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="--pass" (
		set "DB_PASSWORD=%~2"
		set "DB_PASSWORD_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-d" (
		set "DB_NAME=%~2"
		set "DB_NAME_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-i" (
		set "TARGET_IMAGE=%~2"
		set "TARGET_IMAGE_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-r" (
		set "DESTINATION_REPOSITORY=%~2"
		set "DESTINATION_REPOSITORY_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-p" (
		set "DB_PORT=%~2"
		set "DB_PORT_SET=true"
		shift
		shift
		goto check_vars
	)
	if "%~1"=="-v" (
		set "DB_SCHEMA_VERSION=%~2"
		set "DB_SCHEMA_VERSION_SET=true"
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
	echo
	echo Unknown parameter: %~1
	goto usage

:check_vars
	if "%DB_ENDPOINT_SET%"=="false" (
		goto parse_args
	)
	if "%DB_USER_SET%"=="false" (
		goto parse_args
	)
	if "%DB_PASSWORD_SET%"=="false" (
		goto parse_args
	)
	if "%DB_NAME_SET%"=="false" (
		goto parse_args
	)
	if "%TARGET_IMAGE_SET%"=="false" (
		goto parse_args
	)
	if "%DESTINATION_REPOSITORY_SET%"=="false" (
		goto parse_args
	)
	if "%DB_PORT_SET%"=="false" (
		goto parse_args
	)
	if "%CREATE_LATEST_SET%"=="false" (
		goto parse_args
	)
	if "%DB_SCHEMA_VERSION_SET%"=="false" (
		if "%DB_SCHEMA_VERSION%"=="latest" (
			echo Version is not used to create a 'latest' tagged image, use --create-latest t instead
			goto usage
		)
		goto parse_args
	)


	echo Arguments successfully validated.
	goto build

:build

	for /f "tokens=2 delims==" %%A in ('wmic OS Get localdatetime /value') do set "datetime=%%A"

    set year=%datetime:~0,4%
    set month=%datetime:~4,2%
    set day=%datetime:~6,2%
    set hour=%datetime:~8,2%
    set minute=%datetime:~10,2%
    set second=%datetime:~12,2%

    set timestamp=%year%-%month%-%day%_%hour%-%minute%-%second%

	if "%CREATE_LATEST%"=="true" (
	docker build ^
    	 --build-arg DB_USER=%DB_USER% ^
    	 --build-arg DB_PASS=%DB_PASSWORD% ^
    	 --build-arg DB_HOST=%DB_ENDPOINT% ^
    	 --build-arg DB_PORT=%DB_PORT% ^
    	 --build-arg DB_NAME=%DB_NAME% ^
    	 . -t %DESTINATION_REPOSITORY%/%TARGET_IMAGE%:%DB_SCHEMA_VERSION%_%timestamp% ^
    	 -t %DESTINATION_REPOSITORY%/%TARGET_IMAGE%:latest ^
    	 --no-cache
	) else (
	docker build ^
    	 --build-arg DB_USER=%DB_USER% ^
    	 --build-arg DB_PASS=%DB_PASSWORD% ^
    	 --build-arg DB_HOST=%DB_ENDPOINT% ^
    	 --build-arg DB_PORT=%DB_PORT% ^
    	 --build-arg DB_NAME=%DB_NAME% ^
    	 . -t %DESTINATION_REPOSITORY%/%TARGET_IMAGE%:%DB_SCHEMA_VERSION%_%timestamp% ^
    	 --no-cache
	)

	if %ERRORLEVEL% neq 0 (
       	goto error
    )

	if "%CREATE_LATEST%"=="true" (
		docker push %DESTINATION_REPOSITORY%/%TARGET_IMAGE%:latest

		if %ERRORLEVEL% neq 0 (
			goto error
		)
	)

	docker push %DESTINATION_REPOSITORY%/%TARGET_IMAGE%:%DB_SCHEMA_VERSION%_%timestamp%
	if %ERRORLEVEL% neq 0 (
		goto error
	)
	goto finished

:error
	echo ===== Error =====
	goto end

:finished
	echo ===== Finished =====
	goto end

:end
	endlocal