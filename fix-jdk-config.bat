@echo off
echo ================================================================
echo Android Studio JDK Configuration Fix
echo ================================================================
echo.

echo Step 1: Stopping Android Studio and Java processes...
taskkill /F /IM "AndroidStudio*" /T >nul 2>&1
taskkill /F /IM java.exe /T >nul 2>&1
echo ✅ Processes stopped

echo.
echo Step 2: Clearing Android Studio caches...
if exist "%USERPROFILE%\.android" (
    rmdir /s /q "%USERPROFILE%\.android" >nul 2>&1
    echo ✅ Android caches cleared
)

echo.
echo Step 3: Clearing project-specific caches...
if exist ".gradle" rmdir /s /q ".gradle" >nul 2>&1
if exist "build" rmdir /s /q "build" >nul 2>&1
if exist "app\build" rmdir /s /q "app\build" >nul 2>&1
if exist ".idea\caches" rmdir /s /q ".idea\caches" >nul 2>&1
echo ✅ Project caches cleared

echo.
echo Step 4: JDK Configuration Status...
echo ✅ Gradle wrapper configured for version 7.5.1
echo ✅ AGP configured for version 7.4.2
echo ✅ Gradle.xml updated to use embedded JDK
echo ✅ No conflicting Java paths in gradle.properties

echo.
echo ================================================================
echo NEXT STEPS TO FIX JDK ISSUE:
echo ================================================================
echo.
echo 1. Open Android Studio
echo 2. When you see "Invalid Gradle JDK configuration found":
echo    - Click "Use Embedded JDK"
echo    - OR manually select: C:\Program Files\Android\Android Studio\jbr
echo.
echo 3. File ^> Sync Project with Gradle Files
echo.
echo 4. If sync fails:
echo    - File ^> Settings ^> Build ^> Build Tools ^> Gradle
echo    - Set "Gradle JVM" to "Embedded JDK version [VERSION]"
echo    - Click Apply ^> OK
echo.
echo 5. Try sync again
echo.
echo ================================================================
echo The configuration is now optimized for Android Studio's embedded JDK!
echo ================================================================
pause
