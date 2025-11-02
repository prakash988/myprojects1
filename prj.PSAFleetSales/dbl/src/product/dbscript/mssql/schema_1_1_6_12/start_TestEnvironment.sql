SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__C_UpdateCarModelNumberSequence.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__C_UpdateCarModelNumberSequence.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__C_UpdateCarModelNumberSequence.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__E_UpdateBasicCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__E_UpdateBasicCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__E_UpdateBasicCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__F_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__G_UpdateContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__G_UpdateContractConditions.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__G_UpdateContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__H_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__H_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__H_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_11_BldTo_6_12__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_11_BldTo_6_12__A_UpdateCarModelData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_11_BldTo_6_12__A_UpdateCarModelData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_11_BldTo_6_12__A_UpdateCarModelData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
