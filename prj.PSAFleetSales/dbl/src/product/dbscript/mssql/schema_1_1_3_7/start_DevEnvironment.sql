SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__C_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__C_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__C_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__D_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__D_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__D_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__E_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__G_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__G_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__H_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__H_UpdateSystemConfiguration.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__H_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__I_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__I_UpdateContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__I_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__J_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__J_InsertCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__J_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__K_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__L_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__L_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__L_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__M_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__M_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__M_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__N_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__N_UpdateSystemConfiguration.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__N_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_6_BldTo_3_7__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__B_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__C_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__C_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_6_BldTo_3_7__C_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
