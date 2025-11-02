SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__E_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__E_InsertLibraryData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__E_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__F_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__F_InsertLibraryData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__F_InsertLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__G_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_4_BldTo_1_5__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__01_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__02_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__02_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__02_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__03_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__03_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_1_4_BldTo_1_5__03_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
