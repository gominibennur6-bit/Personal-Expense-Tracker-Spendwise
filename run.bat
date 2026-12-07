@echo off
setlocal enabledelayedexpansion
title Personal Expense Tracker (SpendWise)

echo =======================================================
echo    Launching Personal Expense Tracker...
echo =======================================================

set JAVA_CMD=java
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    if exist "C:\Program Files\Apache NetBeans\jdk\bin\java.exe" (
        set JAVA_CMD="C:\Program Files\Apache NetBeans\jdk\bin\java.exe"
    ) else if defined JAVA_HOME (
        if exist "%JAVA_HOME%\bin\java.exe" (
            set JAVA_CMD="%JAVA_HOME%\bin\java.exe"
        )
    ) else (
        echo [ERROR] java runtime not found!
        pause
        exit /b 1
    )
)

if not exist "build\classes\personalexpensetracker\Run.class" (
    echo Compiling project...
    call compile.bat
)

echo Starting SpendWise Application...
%JAVA_CMD% -Dfile.encoding=UTF-8 -cp "build\classes" personalexpensetracker.Run
