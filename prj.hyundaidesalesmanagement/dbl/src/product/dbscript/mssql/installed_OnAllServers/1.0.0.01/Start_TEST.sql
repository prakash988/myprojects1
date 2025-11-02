SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - 06_ALL_InitDbVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 06_ALL_InitDbVersion.sql 
PRINT 'finished - 06_ALL_InitDbVersion.sql  - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 10_ALL_CheckDbVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 10_ALL_CheckDbVersion.sql
PRINT 'finished - 10_ALL_CheckDbVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 15_ALL_HMD_SMS.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 15_ALL_HMD_SMS.sql 
PRINT 'finished - 15_ALL_HMD_SMS.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 20_ALL_Init_ROLLE.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 20_ALL_Init_ROLLE.sql 
PRINT 'finished - 20_ALL_Init_ROLLE.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 25_ALL_Init_BENUTZER_JobUser.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 25_ALL_Init_BENUTZER_JobUser.sql 
PRINT 'finished - 25_ALL_Init_BENUTZER_JobUser.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 30_ALL_UpdateDbVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 30_ALL_UpdateDbVersion.sql 
PRINT 'finished - 30_ALL_UpdateDbVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - 80_TEST_Init_BENUTZER_Admin.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r 80_TEST_Init_BENUTZER_Admin.sql 
PRINT 'finished - 80_TEST_Init_BENUTZER_Admin.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
