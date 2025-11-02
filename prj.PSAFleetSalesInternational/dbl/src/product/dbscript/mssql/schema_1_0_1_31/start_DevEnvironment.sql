SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__C_UpdateCustomerInterests.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__C_UpdateCustomerInterests.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__C_UpdateCustomerInterests.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_30_BldTo_1_31__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__A_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__A_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__A_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__B_InsertCustomerSelections.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__B_InsertCustomerSelections.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__B_InsertCustomerSelections.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__C_InsertCustomerSelectionMembers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__C_InsertCustomerSelectionMembers.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_30_BldTo_1_31__C_InsertCustomerSelectionMembers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
