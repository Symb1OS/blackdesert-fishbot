@echo off

cd /d %~dp0
java -Dprofile=${server} -Dlog4j2.configurationFile=log4j2.xml --module-path libs -m bdofishbot.gui/ru.namibios.bdofishbot.gui.Launcher