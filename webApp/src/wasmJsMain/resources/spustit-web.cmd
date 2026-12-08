@echo off
rem Spusti webovou verzi HelloStanda bez internetu: mistni server + prohlizec.
cd /d "%~dp0"
set PORT=8765

set PY=
where python >nul 2>nul && set PY=python
if not defined PY where py >nul 2>nul && set PY=py
if not defined PY (
    echo Nenalezen Python. Nainstalujte ho z https://www.python.org/downloads/ a spustte znovu.
    pause
    exit /b 1
)

echo HelloStanda bezi na http://127.0.0.1:%PORT%/
echo Aplikaci ukoncite zavrenim tohoto okna.
start "" /b cmd /c "timeout /t 2 /nobreak >nul & start "" http://127.0.0.1:%PORT%/"
%PY% -m http.server %PORT% --bind 127.0.0.1 >nul 2>nul
