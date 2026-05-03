@echo off
set "JAVA_HOME=c:\Users\DELL\OneDrive\Desktop\New folder\SmartCampusEventManagement\jdk17\jdk-17.0.10+7"
set "PATH=%JAVA_HOME%\bin;c:\Users\DELL\OneDrive\Desktop\New folder\SmartCampusEventManagement\maven\apache-maven-3.9.6\bin;%PATH%"

echo Building Smart Campus Event Management System...
call mvn clean install -DskipTests

echo Starting Application...
call mvn spring-boot:run
pause
