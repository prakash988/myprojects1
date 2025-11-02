SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__D_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__D_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__D_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__E_DeleteCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__E_DeleteCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__E_DeleteCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__F_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__F_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__F_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__G_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__G_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__G_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_6_BldTo_6_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__A_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__A_InsertCarModelTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__A_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__B_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__B_InsertCarModelTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_6_BldTo_6_7__B_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
