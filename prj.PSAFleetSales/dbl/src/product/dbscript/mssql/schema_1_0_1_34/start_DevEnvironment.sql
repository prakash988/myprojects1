SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__C_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__D_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__E_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__E_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__E_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__F_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__F_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__F_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__G_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__G_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__G_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__H_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__H_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__H_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__I_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__I_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__I_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__J_UpdateContract.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__J_UpdateContract.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__J_UpdateContract.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__K_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__K_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__K_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__L_UpdateJobNames.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__L_UpdateJobNames.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__L_UpdateJobNames.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__M_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__M_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__M_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__O_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__O_UpdateContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__O_UpdateContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_33_BldTo_1_34__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__B_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_1_33_BldTo_1_34__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
