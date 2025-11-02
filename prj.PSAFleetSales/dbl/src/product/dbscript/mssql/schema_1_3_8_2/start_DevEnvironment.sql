SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__D_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__D_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__D_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__E_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__E_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__E_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__F_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__F_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__F_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_1_BldTo_8_2__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__B_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__C_UpdateCustomerContractTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__D_UpdateTestData2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__D_UpdateTestData2023.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__D_UpdateTestData2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__E_UpdateCustomerContractConditions2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__E_UpdateCustomerContractConditions2023.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__E_UpdateCustomerContractConditions2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__F_UpdateCustomerContractTestData2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__F_UpdateCustomerContractTestData2023.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_1_BldTo_8_2__F_UpdateCustomerContractTestData2023.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
