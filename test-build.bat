@echo off
echo Testing Gradle build system...
echo.
echo Gradle Version:
gradlew --version
echo.
echo Running clean task:
gradlew clean
echo.
echo Build completed!
pause
