@ECHO OFF
SET "cwd=%cd:~2%%"
SET "safecwd=%cwd:\=/%"
ECHO %safecwd%
mvn clean wildfly:dev -Dcontext.id=libcat -Dhome.dir.path="%safecwd%/lib/home/"