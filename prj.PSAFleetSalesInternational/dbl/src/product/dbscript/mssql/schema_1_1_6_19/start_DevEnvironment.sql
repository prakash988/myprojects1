SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__C_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__C_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__C_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__D_InsertFinancingProviders.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__G_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__G_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__G_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__H_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__H_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__H_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__I_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__J_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__J_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__J_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__K_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__K_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__K_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__L_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__L_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__L_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_18_BldTo_6_19__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_18_BldTo_6_19__A_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_18_BldTo_6_19__A_InsertTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_18_BldTo_6_19__A_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
