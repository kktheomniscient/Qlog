Write-Host "Building Release APK..." -ForegroundColor Yellow
.\gradlew.bat assembleRelease

Write-Host "Pushing to Phone (Release)..." -ForegroundColor Cyan
# Using the full path just in case your global adb variable is still stubborn
adb install -r app\build\outputs\apk\release\app-release.apk

Write-Host "Done!" -ForegroundColor Green