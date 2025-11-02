SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__C_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__C_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__C_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__D_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__D_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__E_UpdateSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__E_UpdateSystemContactPersons.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__E_UpdateSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__F_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__G_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__G_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__G_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__H_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__H_AlterObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__H_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__I_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__I_AlterObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__I_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__J_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__J_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__J_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__K_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__K_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__K_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__L_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__L_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__L_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__M_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__M_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__M_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__N_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__N_InsertSalesAreas.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__N_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__O_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__O_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__O_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__P_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__P_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__P_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Q_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Q_AlterObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Q_AlterObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__R_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__R_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__R_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__S_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__S_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__S_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__T_InsertUserRoleDef.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__T_InsertUserRoleDef.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__T_InsertUserRoleDef.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__U_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__U_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__U_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__V_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__V_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__V_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_0_BldTo_6_1__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_0_BldTo_6_1__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_0_BldTo_6_1__01_InsertTestData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_0_BldTo_6_1__01_InsertTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__B_UpdateCustomerContractConditions.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__B_UpdateCustomerContractConditions.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__C_UpdateCustomerContractTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__C_UpdateCustomerContractTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__D_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__D_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_0_BldTo_6_1__D_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
