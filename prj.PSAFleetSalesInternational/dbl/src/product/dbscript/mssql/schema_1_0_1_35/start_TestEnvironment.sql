SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__C_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__C_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__C_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__D_InsertContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__D_InsertContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__D_InsertContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__E_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__F_UpdateContractCondition.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__F_UpdateContractCondition.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__F_UpdateContractCondition.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__G_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__G_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__G_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__H_InsertContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__H_InsertContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__H_InsertContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__I_InsertContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__I_InsertContractTypeUserRoles.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__I_InsertContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__J_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__J_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__J_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__K_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__K_InsertCarModel.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__K_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__L_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__L_InsertSalesAreas.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__L_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__M_InsertContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__M_InsertContractTypeUserRoles.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__M_InsertContractTypeUserRoles.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__N_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__N_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__N_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__O_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__O_InsertCarModel.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__O_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__P_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__P_InsertCarModel.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__P_InsertCarModel.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_1_34_BldTo_1_35__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
