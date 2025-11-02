SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__D_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__D_UpdateZipSalesArea.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__D_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_8_BldTo_7_9__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_8_BldTo_7_9__A_InsertExternalBankProducts.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_8_BldTo_7_9__A_InsertExternalBankProducts.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_8_BldTo_7_9__A_InsertExternalBankProducts.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
