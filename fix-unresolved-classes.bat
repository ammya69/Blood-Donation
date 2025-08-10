@echo off
echo ================================
echo FIXING UNRESOLVED CLASS NAMES
echo ================================

echo.
echo Step 1: Stopping Gradle daemon...
cd /d "C:\Users\Amit Khedkar\AndroidStudioProjects\BloodDonation"
gradlew --stop

echo.
echo Step 2: Cleaning project caches...
rmdir /s /q ".gradle" 2>nul
rmdir /s /q "app\build" 2>nul
rmdir /s /q "build" 2>nul

echo.
echo Step 3: Refreshing dependencies...
gradlew clean --refresh-dependencies

echo.
echo Step 4: Building project...
gradlew build

echo.
echo ================================
echo FIX COMPLETE!
echo ================================
echo.
echo NEXT STEPS:
echo 1. In Android Studio: File ^> Invalidate Caches
echo 2. Check ALL boxes and click "Invalidate and Restart"
echo 3. After restart: File ^> Sync Project with Gradle Files
echo.
echo All unresolved class name errors should be fixed!
echo.
pause
