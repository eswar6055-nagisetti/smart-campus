@echo off
echo ==============================================
echo Automating GitHub Upload for Smart Campus
echo ==============================================

echo [1/5] Initializing Git repository...
git init

echo [2/5] Adding all files...
git add .

echo [3/5] Committing files...
git commit -m "Initial commit: Production ready with Docker"

echo [4/5] Setting main branch...
git branch -M main

echo [5/5] Configuring remote and pushing to GitHub...
git remote remove origin 2>nul
git remote add origin https://github.com/eswar6055-nagisetti/smart-campus.git
git push -u origin main

echo ==============================================
echo DONE! If there were no red errors, your code is on GitHub!
echo You can now go to Railway.app and deploy the repository.
echo ==============================================
pause
