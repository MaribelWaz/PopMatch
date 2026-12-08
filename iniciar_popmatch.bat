@echo off
title PopMatch - Entorno Local (ADB + FastAPI)

echo [1/3] Vinculando puerto 8000 del emulador con el PC...
"%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" reverse tcp:8000 tcp:8000

echo [2/3] Comprobando dependencias de Python...
cd /d "%~dp0backend-api"
pip install -q -r requirements.txt

echo [3/3] Iniciando servidor FastAPI...
uvicorn main:app --reload --host 0.0.0.0 --port 8000
pause