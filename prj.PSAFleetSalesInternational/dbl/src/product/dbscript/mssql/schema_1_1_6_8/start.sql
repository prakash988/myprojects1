SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__C_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__C_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__C_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__D_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__D_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__D_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__E_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__E_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__E_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__F_InsertCarModels.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__F_InsertCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_7_BldTo_6_8__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__01_InsertCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__01_InsertCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__01_InsertCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__02_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__02_UpdateCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__02_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__03_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__03_UpdateContractConditionCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__03_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__04_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__04_UpdateCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__04_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__05_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__05_UpdateContractConditionCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__05_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__06_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__06_UpdateCarModels.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_7_BldTo_6_8__06_UpdateCarModels.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
