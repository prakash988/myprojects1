@echo off
echo ===========================================
echo LEO7G MOBILE APP - Expo Development Server
echo ===========================================
echo Current Directory: %cd%
echo.
echo IMPORTANT: This script ensures we're running
echo the MOBILE APP, not the web application!
echo.
echo Directory Structure:
echo - Mobile App: %cd%
echo - Web App: D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise
echo.
echo Starting Expo development server...
echo ===========================================
npx expo start --web --port 8082