@echo off
echo Forcing Android Studio Sync...

echo Step 1: Stopping Gradle daemon...
gradlew --stop

echo Step 2: Refreshing dependencies and recompiling scripts...
gradlew --refresh-dependencies --recompile-scripts

echo Step 3: Running a test build...
gradlew clean

echo.
echo =====================================
echo Android Studio Sync Helper Complete!
echo =====================================
echo.
echo Instructions:
echo 1. Close Android Studio completely
echo 2. Run this batch file
echo 3. Reopen Android Studio
echo 4. Click "Sync Project with Gradle Files"
echo.
pause
