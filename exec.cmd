@ECHO OFF
REM
REM This file is part of libcat
REM Copyright (C) MMXXV Lowbrow Software Development
REM
REM libcat is free software: you can redistribute it and/or modify
REM it under the terms of the GNU General Public License as published by
REM the Free Software Foundation, either version 3 of the License, or
REM (at your option) any later version.
REM
REM libcat is distributed in the hope that it will be useful,
REM but WITHOUT ANY WARRANTY; without even the implied warranty of
REM MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
REM GNU General Public License for more details.
REM
REM You should have received a copy of the GNU General Public License
REM along with libcat.  If not, see <http://www.gnu.org/licenses/>.
REM
SET mode=%1%
SET context=%2%
SET home=%3%
SET safehome=%home:*:=%
SET safehome=%safehome:\=/%
ECHO Mode      = %mode%
ECHO Context   = %context%
ECHO Home      = %home%
ECHO Safe home = %safehome%
mvn clean wildfly:dev -Dcontext.id="%context%" -Dhome.dir.path="%safehome%"