@echo off
cd /d %~dp0
if not exist lib\mysql-connector-java-5.1.49.jar (
  echo Missing lib\mysql-connector-java-5.1.49.jar
  echo Download the MySQL JDBC driver into the lib folder first.
  pause
  goto end
)
javac -cp "lib/*" -d bin src\*.java
if %errorlevel% neq 0 goto end
java -cp "bin;lib/*" Main
:end
pause
