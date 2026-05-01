Write-Host "Building APK..." -ForegroundColor Yellow
.\gradlew.bat assembleDebug

Write-Host "Pushing to Phone..." -ForegroundColor Cyan
# Using the full path just in case your global adb variable is still stubborn
adb install app\build\outputs\apk\debug\app-debug.apk

Write-Host "Done!" -ForegroundColor Green