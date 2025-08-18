@echo off
REM =================================================================
REM Spring Boot REST API Boilerplate - Development Helper Script
REM =================================================================

echo.
echo ==========================================
echo Spring Boot REST API Boilerplate
echo ==========================================
echo.

:menu
echo Please select an option:
echo.
echo 1. Start Infrastructure (PostgreSQL + Redis)
echo 2. Stop Infrastructure
echo 3. Start Application
echo 4. Run Tests
echo 5. Build Application
echo 6. Clean and Build
echo 7. View Database (pgAdmin)
echo 8. View Redis (Redis Insight)
echo 9. Open Swagger UI
echo 0. Exit
echo.
set /p choice="Enter your choice (0-9): "

if "%choice%"=="1" goto start_infra
if "%choice%"=="2" goto stop_infra
if "%choice%"=="3" goto start_app
if "%choice%"=="4" goto run_tests
if "%choice%"=="5" goto build_app
if "%choice%"=="6" goto clean_build
if "%choice%"=="7" goto open_pgadmin
if "%choice%"=="8" goto open_redis_insight
if "%choice%"=="9" goto open_swagger
if "%choice%"=="0" goto exit
goto invalid

:start_infra
echo.
echo Starting Infrastructure Services...
docker-compose -f docker-compose.dev.yml up -d
echo.
echo Services started! Checking status...
docker-compose -f docker-compose.dev.yml ps
echo.
pause
goto menu

:stop_infra
echo.
echo Stopping Infrastructure Services...
docker-compose -f docker-compose.dev.yml down
echo.
echo Services stopped!
echo.
pause
goto menu

:start_app
echo.
echo Starting Spring Boot Application...
echo.
call mvnw.cmd spring-boot:run
pause
goto menu

:run_tests
echo.
echo Running Tests...
echo.
call mvnw.cmd test
echo.
pause
goto menu

:build_app
echo.
echo Building Application...
echo.
call mvnw.cmd package -DskipTests
echo.
pause
goto menu

:clean_build
echo.
echo Clean and Build Application...
echo.
call mvnw.cmd clean package
echo.
pause
goto menu

:open_pgadmin
echo.
echo Starting pgAdmin...
docker-compose --profile tools up -d pgadmin
echo.
echo pgAdmin will be available at: http://localhost:8080
echo Email: admin@boilerplate.com
echo Password: admin
echo.
start http://localhost:8080
pause
goto menu

:open_redis_insight
echo.
echo Starting Redis Insight...
docker-compose --profile tools up -d redis-insight
echo.
echo Redis Insight will be available at: http://localhost:8001
echo.
start http://localhost:8001
pause
goto menu

:open_swagger
echo.
echo Opening Swagger UI...
echo.
echo Make sure the application is running first!
echo.
start http://localhost:8080/swagger-ui.html
pause
goto menu

:invalid
echo.
echo Invalid choice. Please try again.
echo.
pause
goto menu

:exit
echo.
echo Goodbye!
echo.
exit /b 0
