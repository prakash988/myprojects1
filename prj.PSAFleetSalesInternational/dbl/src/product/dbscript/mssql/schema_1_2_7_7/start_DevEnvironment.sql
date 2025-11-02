SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerBranch.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerBranch.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerBranch.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__E_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__E_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__E_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__F_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__F_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__F_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__G_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__H_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__H_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__H_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__I_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_6_BldTo_7_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__A_InsertImportedCarModelSet.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__A_InsertImportedCarModelSet.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__A_InsertImportedCarModelSet.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__B_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__B_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__B_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__C_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__D_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__D_UpdateCustomerContractTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_6_BldTo_7_7__D_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
