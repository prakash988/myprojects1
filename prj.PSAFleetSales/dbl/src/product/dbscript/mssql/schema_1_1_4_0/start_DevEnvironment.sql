SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__C_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__C_InsertCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__C_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__D_UpdateContractConditionSpecialBonusData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__D_UpdateContractConditionSpecialBonusData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__D_UpdateContractConditionSpecialBonusData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__E_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__E_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__F_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__F_InsertCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__F_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__G_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__G_UpdateSystemConfiguration.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__G_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__H_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__H_UpdateSystemConfiguration.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__H_UpdateSystemConfiguration.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__I_UpdateContractConditionSpecialBonus.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__I_UpdateContractConditionSpecialBonus.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__I_UpdateContractConditionSpecialBonus.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__J_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__J_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__J_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__K_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__K_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__L_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__L_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__L_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__M_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__M_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__M_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__N_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__N_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__N_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__O_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__O_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__O_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__P_UpdateCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__P_UpdateCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__P_UpdateCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Q_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Q_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Q_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__R_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__R_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__R_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__S_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__S_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__S_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__T_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__T_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__T_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__U_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__U_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__U_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__V_UpdateCitroenCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__V_UpdateCitroenCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__V_UpdateCitroenCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__W_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__W_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__W_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__X_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__X_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__X_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_9_BldTo_4_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_9_BldTo_4_0__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_9_BldTo_4_0__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_9_BldTo_4_0__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
