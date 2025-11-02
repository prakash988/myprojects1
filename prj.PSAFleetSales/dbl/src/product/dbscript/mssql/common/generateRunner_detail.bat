@echo off
echo --
echo PRINT 'starting - %1 - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
echo GO
echo :r %1
echo PRINT 'finished - %1 - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
echo GO
