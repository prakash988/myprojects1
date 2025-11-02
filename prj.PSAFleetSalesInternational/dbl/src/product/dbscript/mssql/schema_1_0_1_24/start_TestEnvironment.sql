SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__C_InsertSalesTargets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__C_InsertSalesTargets.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__C_InsertSalesTargets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__D_UpdateRegions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__D_UpdateRegions.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__D_UpdateRegions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__F_InsertSalesTargets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__F_InsertSalesTargets.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__F_InsertSalesTargets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__G_UpdateLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__G_UpdateLibraryData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__G_UpdateLibraryData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__H_UpdateData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__H_UpdateData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__H_UpdateData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_23_BldTo_1_24__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
