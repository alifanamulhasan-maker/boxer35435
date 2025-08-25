@ECHO OFF
SET APP_HOME=%~dp0
SET JAVA_EXE=java
"%JAVA_EXE%" -Xmx64m -classpath "%APP_HOME%\gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*