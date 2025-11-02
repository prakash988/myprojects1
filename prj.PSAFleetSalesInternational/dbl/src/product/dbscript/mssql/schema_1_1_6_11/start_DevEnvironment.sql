SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_10_BldTo_6_11__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__A_UpdateCarModelData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__A_UpdateCarModelData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__A_UpdateCarModelData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__B_InsertExternalCarModelAttributeTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__B_InsertExternalCarModelAttributeTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__B_InsertExternalCarModelAttributeTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__C_InsertExternalCarModelAttributeTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__C_InsertExternalCarModelAttributeTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_10_BldTo_6_11__C_InsertExternalCarModelAttributeTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_10_BldTo_6_11__C_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_10_BldTo_6_11__C_InsertCarModelTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_10_BldTo_6_11__C_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
