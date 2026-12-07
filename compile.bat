@echo off
setlocal enabledelayedexpansion
title Compile Personal Expense Tracker

set JAVAC_CMD=javac
where javac >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    if exist "C:\Program Files\Apache NetBeans\jdk\bin\javac.exe" (
        set JAVAC_CMD="C:\Program Files\Apache NetBeans\jdk\bin\javac.exe"
    ) else if defined JAVA_HOME (
        if exist "%JAVA_HOME%\bin\javac.exe" (
            set JAVAC_CMD="%JAVA_HOME%\bin\javac.exe"
        )
    ) else (
        echo [ERROR] javac compiler not found!
        pause
        exit /b 1
    )
)

if not exist "build\classes" mkdir "build\classes"
echo Compiling Java source files...
%JAVAC_CMD% -encoding UTF-8 -d "build\classes" src\personalexpensetracker\*.java
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Compilation complete with 0 errors!
) else (
    echo [ERROR] Compilation failed.
    pause
)
