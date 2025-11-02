SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__C_UpdateSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__C_UpdateSalesAreas.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__C_UpdateSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__G_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__G_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__G_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__H_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__H_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__H_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__I_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__I_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__I_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__J_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__J_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__J_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__K_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__L_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__L_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__L_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_35_BldTo_1_36__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__01_InsertB2BTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__01_InsertB2BTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__01_InsertB2BTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__02_InsertB2BTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__02_InsertB2BTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_35_BldTo_1_36__02_InsertB2BTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
