SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__C_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__C_InsertSystemContactPersons.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__C_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_3_BldTo_3_4__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_3_3_BldTo_3_4__01_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_3_3_BldTo_3_4__01_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_3_3_BldTo_3_4__01_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_3_BldTo_3_4__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_3_BldTo_3_4__01_InsertTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_3_BldTo_3_4__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
