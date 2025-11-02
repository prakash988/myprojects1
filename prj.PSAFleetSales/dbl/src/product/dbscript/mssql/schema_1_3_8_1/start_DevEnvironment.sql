SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__C_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__D_InsertFinancingProviders.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__D_InsertFinancingProviders.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__E_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__E_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__E_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__G_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__G_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__G_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__H_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__H_InsertSalesAreas.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__H_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__I_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__I_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__J_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__J_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__J_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__K_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__K_UpdateCustomerContractTypeReports.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__K_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__L_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__L_UpdateCustomerContractTypeReports.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__L_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__M_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__M_UpdateZipSalesArea.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__M_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_0_BldTo_8_1__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__B_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__B_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__B_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__C_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__C_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__C_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__D_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__D_UpdateCustomerContractTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__D_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__E_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__E_UpdateCustomerContractTypeReports.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_8_0_BldTo_8_1__E_UpdateCustomerContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
