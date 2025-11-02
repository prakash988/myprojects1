SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__C_UpdateCustomerDocuments.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__C_UpdateCustomerDocuments.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__C_UpdateCustomerDocuments.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__D_CreateContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__D_CreateContractTypeUserRoles.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__D_CreateContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_26_BldTo_1_27__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
