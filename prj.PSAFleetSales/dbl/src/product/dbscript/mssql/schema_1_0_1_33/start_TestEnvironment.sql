SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__C_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__D_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__E_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__E_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__E_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_32_BldTo_1_33__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
