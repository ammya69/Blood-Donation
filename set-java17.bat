@echo off
echo Setting Java 17 for Blood Donation Project...

set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

echo.
echo Java version check:
java -version

echo.
echo JAVA_HOME is set to: %JAVA_HOME%
echo.
echo You can now run Gradle commands with Java 17
echo Example: gradlew clean build
echo.
pause
