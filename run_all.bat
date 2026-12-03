@echo off
cd /d "%~dp0"
for /d %%W in (Week*) do for /d %%T in (%%W\Task*) do (
  echo === %%T
  pushd %%T
  javac %%~nxT.java ^&^& java %%~nxT
  popd
)
pause
