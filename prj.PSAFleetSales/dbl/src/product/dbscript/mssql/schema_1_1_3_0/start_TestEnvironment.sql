SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__C_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__C_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__C_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__D_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__E_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__E_UpdateContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__E_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_39_BldTo_3_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
