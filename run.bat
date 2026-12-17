@echo off
rem ============================================================
rem  SaabProject - compile and start the Car Configurator
rem  Double-click this file.
rem ============================================================
setlocal
cd /d "%~dp0"

rem --- 1. Java ---
where javac >nul 2>&1
if errorlevel 1 (
    echo [ERROR] JDK ^(javac^) not found. Install JDK 17 or newer.
    pause
    exit /b 1
)

rem --- 2. JDBC driver ---
if not exist lib mkdir lib
if not exist "lib\mssql-jdbc-*.jar" (
    echo Downloading mssql-jdbc driver into lib\ ...
    curl -fL -o "lib\mssql-jdbc-13.6.3.jre11.jar" "https://repo1.maven.org/maven2/com/microsoft/sqlserver/mssql-jdbc/13.6.3.jre11/mssql-jdbc-13.6.3.jre11.jar"
    if errorlevel 1 (
        echo [ERROR] Could not download the driver.
        pause
        exit /b 1
    )
)

rem --- 3. SQL Server ---
sc query "MSSQL$SQLEXPRESS" | find "RUNNING" >nul
if errorlevel 1 (
    echo [WARNING] SQL Server ^(SQLEXPRESS^) is not running - data will not load.
    echo           Start it with: net start MSSQL$SQLEXPRESS
    echo.
)

rem --- 4. Compile ---
echo Compiling...
if exist out rmdir /s /q out
javac -encoding UTF-8 -cp "lib\*" -d out carconfigurator\*.java
if errorlevel 1 (
    echo [ERROR] Compilation failed - see messages above.
    pause
    exit /b 1
)

rem --- 5. Run ---
echo Starting the program... ^(close its window to finish^)
java -cp "out;lib\*" carconfigurator.MainFrame
if errorlevel 1 pause
