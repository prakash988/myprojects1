SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__C_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__C_InsertCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__C_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__D_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__E_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_8_BldTo_3_9__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
