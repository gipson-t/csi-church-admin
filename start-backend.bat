@echo off
set "LOCAL_MVN=c:\Users\admin\.gemini\antigravity\scratch\csi-church-admin\apache-maven-3.9.6\bin\mvn.cmd"
echo ===============================================
echo CSI Church Admin Backend - Quick Start
echo ===============================================
echo.

echo Checking Java installation...
java --version
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17+ from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

echo.
echo Checking Maven installation...
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    if exist "%LOCAL_MVN%" (
        echo Using local Maven: %LOCAL_MVN%
        set "MVN_CMD=%LOCAL_MVN%"
    ) else (
        echo.
        echo Maven is NOT installed and local version not found.
        echo Please run the installation helper or install Maven manually.
        pause
        exit /b 1
    )
) else (
    echo Maven is installed globally!
    set "MVN_CMD=mvn"
)

echo.
echo Building project...
cd c:\Users\admin\.gemini\antigravity\scratch\csi-church-admin\backend-java
call "%MVN_CMD%" clean install -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Build successful! Starting application...
    call "%MVN_CMD%" spring-boot:run
) else (
    echo Build failed. Check errors above.
    pause
    exit /b 1
)

