SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__D_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__D_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__D_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__E_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__E_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__E_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_12_BldTo_6_13__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_12_BldTo_6_13__01_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_12_BldTo_6_13__01_AlterObjects.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_12_BldTo_6_13__01_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
