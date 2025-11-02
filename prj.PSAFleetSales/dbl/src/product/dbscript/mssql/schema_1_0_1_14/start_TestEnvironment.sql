SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__C_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__C_InsertLibraryData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__C_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__D_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__D_InsertLibraryData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__D_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_13_BldTo_1_14__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__01_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__02_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__02_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__02_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__03_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__03_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_13_BldTo_1_14__03_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
