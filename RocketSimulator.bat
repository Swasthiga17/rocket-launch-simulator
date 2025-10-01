@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

echo.
echo ==================================================
echo            🚀 ROCKET LAUNCH SIMULATOR
echo ==================================================
echo.
echo Mission: Reach orbit (200km altitude, 28000 km/h)
echo Failure: Run out of fuel before orbit
echo.
echo Commands: start_checks, launch, fast_forward X, status, exit
echo.

set stage=Pre-launch
set fuel=100.0
set altitude=0.0
set speed=0.0
set time=0
set systems_go=false
set mission_success=false
set mission_failed=false

:main_loop
set /p "command=>>> "
if "!command!"=="" goto main_loop

if "!command!"=="start_checks" goto start_checks
if "!command!"=="launch" goto launch
if "!command!"=="status" goto status
if "!command!"=="help" goto help
if "!command!"=="exit" goto exit

for /f "tokens=1,2" %%a in ("!command!") do (
    if "%%a"=="fast_forward" goto fast_forward
)

echo ❌ Unknown command: !command!
echo Type 'help' for available commands
goto main_loop

:start_checks
echo 🔍 Running pre-launch checks...
timeout /t 1 /nobreak >nul
echo ✓ Fuel systems: OK
timeout /t 1 /nobreak >nul
echo ✓ Navigation systems: OK
timeout /t 1 /nobreak >nul
echo ✓ Communication systems: OK
timeout /t 1 /nobreak >nul
echo ✓ Life support: OK
set systems_go=true
echo 🎯 All systems are 'Go' for launch.
goto main_loop

:launch
if "!systems_go!"=="false" (
    echo ❌ Error: Please run 'start_checks' first!
    goto main_loop
)
if !time! GTR 0 (
    echo ❌ Error: Launch already initiated!
    goto main_loop
)
echo 🚀 Launch initiated!
echo 🔥 Main engine ignition!
echo 📈 Liftoff!
set stage=Stage1
call :advance_time
call :display_status
goto main_loop

:fast_forward
for /f "tokens=2" %%a in ("!command!") do set seconds=%%a
if "!seconds!"=="" (
    echo ❌ Usage: fast_forward [seconds]
    goto main_loop
)
if "!stage!"=="Pre-launch" (
    echo ❌ Error: Cannot fast-forward before launch!
    goto main_loop
)
if "!mission_success!"=="true" (
    echo ℹ️ Mission already successful!
    goto main_loop
)
if "!mission_failed!"=="true" (
    echo ℹ️ Mission already failed!
    goto main_loop
)

echo ⏩ Fast-forwarding !seconds! seconds...
for /l %%i in (1,1,!seconds!) do (
    call :advance_time
    set /a progress=%%i
    if !progress! equ 30 (
        echo 📊 Progress: 30/!seconds! seconds
        call :display_status
    )
    if !progress! equ 60 (
        echo 📊 Progress: 60/!seconds! seconds
        call :display_status
    )
    if "!mission_success!"=="true" (
        echo ⏹️ Simulation stopped: Orbit achieved!
        goto main_loop
    )
    if "!mission_failed!"=="true" (
        echo ⏹️ Simulation stopped: Mission failed!
        goto main_loop
    )
)
call :display_status
goto main_loop

:advance_time
if "!mission_success!"=="true" exit /b
if "!mission_failed!"=="true" exit /b

set /a time+=1

if "!stage!"=="Stage1" (
    set /a fuel=!fuel! - 25
    set /a fuel=!fuel! / 10
    set /a speed=!speed! + 150
    set /a altitude=!altitude! + !speed! / 3600
    
    if !altitude! geq 50 if !time! geq 60 (
        echo Stage 1 complete. Separating stage. Entering Stage 2.
        set stage=Stage2
    )
)

if "!stage!"=="Stage2" (
    set /a fuel=!fuel! - 12
    set /a fuel=!fuel! / 10
    set /a speed=!speed! + 80
    set /a altitude=!altitude! + !speed! / 3600
    
    if !altitude! geq 200 if !speed! geq 28000 (
        echo Orbit achieved! Mission Successful.
        set mission_success=true
        set stage=Orbit
    )
)

if !fuel! leq 0 if "!mission_success!"=="false" (
    echo Mission Failed due to insufficient fuel.
    set mission_failed=true
    set stage=Failure
)
exit /b

:display_status
echo 🚀 Stage: !stage!, Fuel: !fuel!%%, Altitude: !altitude! km, Speed: !speed! km/h, Time: !time!s
if "!stage!"=="Pre-launch" echo 📊 All systems ready for launch
if "!stage!"=="Stage1" echo 📊 Stage 1: Ascending through atmosphere
if "!stage!"=="Stage2" echo 📊 Stage 2: Continuing to orbit
if "!stage!"=="Orbit" echo 📊 Mission Complete! Satellite in orbit
if "!stage!"=="Failure" echo 📊 Mission Failed: Insufficient fuel
exit /b

:status
call :display_status
goto main_loop

:help
echo.
echo 📋 Available Commands:
echo   start_checks    - Run pre-launch system checks
echo   launch          - Initiate rocket launch
echo   fast_forward X  - Fast-forward by X seconds
echo   status          - Show current status
echo   help            - Show this help
echo   exit            - Exit simulator
echo.
goto main_loop

:exit
echo 👋 Exiting Rocket Launch Simulator. Goodbye!
pause
exit