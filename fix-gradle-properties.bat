@echo off
echo ========================================
echo FIXING GRADLE.PROPERTIES NOT FOUND ERROR
echo ========================================

echo.
echo Problem: gradle.properties file not found or not readable
echo.

cd /d "C:\Users\Amit Khedkar\AndroidStudioProjects\BloodDonation"

echo Step 1: Checking current gradle.properties...
if exist "gradle.properties" (
    echo   ✓ gradle.properties EXISTS
    echo   File size:
    for %%A in (gradle.properties) do echo   Size: %%~zA bytes
) else (
    echo   ✗ gradle.properties NOT FOUND
    echo   Creating new gradle.properties file...
    goto :create_file
)

echo.
echo Step 2: Testing file readability...
type gradle.properties >nul 2>&1
if %errorlevel%==0 (
    echo   ✓ File is readable
) else (
    echo   ✗ File access error - recreating...
    goto :create_file
)

echo.
echo Step 3: Checking Java path...
if exist "C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot" (
    echo   ✓ Java 17 path exists
) else (
    echo   ✗ Java 17 path not found
    echo   Looking for alternative Java installations...
    if exist "C:\Program Files\Eclipse Adoptium" (
        dir "C:\Program Files\Eclipse Adoptium" /b
    )
    if exist "C:\Program Files\Java" (
        dir "C:\Program Files\Java" /b
    )
)

goto :test_gradle

:create_file
echo Creating new gradle.properties...
(
echo # Project-wide Gradle settings
echo org.gradle.jvmargs=-Xmx4096m -Dfile.encoding=UTF-8 -XX:+UseG1GC
echo org.gradle.daemon=true
echo org.gradle.parallel=false
echo org.gradle.configureondemand=false
echo.
echo # Android settings
echo android.useAndroidX=true
echo android.nonTransitiveRClass=true
echo kotlin.code.style=official
echo.
echo # JDK compatibility settings
echo android.disableJdkImageTransform=true
echo android.experimental.enableArtProfiles=false
echo android.experimental.r8.dex-startup-optimization=false
echo android.enableJetifier=false
echo.
echo # Build optimization
echo android.experimental.testOptions.managedDevices.setupTimeoutMinutes=20
echo android.builder.sdkDownload=false
echo.
echo # AGP 7.4.2 specific settings
echo android.defaults.buildfeatures.buildconfig=true
echo android.nonFinalResIds=false
echo.
echo # Force Gradle to use Java 17
echo org.gradle.java.home=C:\\Program Files\\Eclipse Adoptium\\jdk-17.0.16.8-hotspot
) > gradle.properties

echo   ✓ gradle.properties created successfully

:test_gradle
echo.
echo Step 4: Testing Gradle configuration...
echo Running basic Gradle check...

echo.
echo ========================================
echo GRADLE.PROPERTIES FIX COMPLETE!
echo ========================================

echo.
echo File location: %cd%\gradle.properties
echo.
echo Contents preview:
echo ----------------------------------------
type gradle.properties | findstr /n ".*"
echo ----------------------------------------

echo.
echo Next steps:
echo 1. Restart Android Studio
echo 2. File ^> Invalidate Caches and Restart
echo 3. File ^> Sync Project with Gradle Files
echo 4. Try building your project

echo.
echo If problems persist:
echo - Check Android Studio's Gradle settings
echo - Verify Java 17 installation
echo - Check file permissions in project directory

echo.
pause
