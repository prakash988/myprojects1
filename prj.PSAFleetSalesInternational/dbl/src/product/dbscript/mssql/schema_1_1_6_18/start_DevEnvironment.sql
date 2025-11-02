SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__D_InsertFinancingProviders.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_17_BldTo_6_18__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__B_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__D_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__D_InsertTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__D_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__E_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__E_InsertTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_17_BldTo_6_18__E_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
