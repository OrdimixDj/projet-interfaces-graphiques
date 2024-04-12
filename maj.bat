@echo off
:input
set /p commit=Entrez du texte : 
echo.
if "%commit%"=="" (
	echo Merci d'entrer une valeur !
	echo.
	goto input
)
git config --global core.autocrlf false
git add *
git commit -a -m "%commit%"
git push
pause