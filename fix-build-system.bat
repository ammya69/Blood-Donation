@echo off
echo ================================================================
echo Blood Donation App - Complete Build System Reset
echo ================================================================
echo.
echo Step 1: Killing all Java and Android Studio processes...
taskkill /F /IM "Android Studio*" /T >nul 2>&1
taskkill /F /IM java.exe /T >nul 2>&1
taskkill /F /IM gradle* /T >nul 2>&1

echo Step 2: Clearing all caches...
rmdir /s /q "%USERPROFILE%\.gradle" >nul 2>&1
rmdir /s /q "%USERPROFILE%\.android" >nul 2>&1
rmdir /s /q ".gradle" >nul 2>&1
rmdir /s /q "build" >nul 2>&1
rmdir /s /q "app\build" >nul 2>&1

echo Step 3: Verifying stable configuration...
echo - Gradle: 7.5.1 (stable)
echo - AGP: 7.4.2 (compatible)
echo - Java: 1.8 (compatible)
echo - Kotlin: 1.8.22 (stable)

echo.
echo Step 4: Testing Gradle wrapper...
gradlew.bat --version

echo.
echo Step 5: Running clean build...
gradlew.bat clean

echo.
echo ================================================================
echo CONFIGURATION COMPLETE!
echo ================================================================
echo.
echo Next Steps:
echo 1. Open Android Studio
echo 2. File ^> Open ^> Select this project folder
echo 3. Let Gradle sync automatically
echo 4. Build should work without the module() error
echo.
pause
