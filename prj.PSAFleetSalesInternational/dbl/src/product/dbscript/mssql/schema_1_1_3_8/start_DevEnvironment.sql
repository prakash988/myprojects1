SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__C_InsertSalesAreaRules.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__C_InsertSalesAreaRules.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__C_InsertSalesAreaRules.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__E_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__E_InsertCustomerContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__E_InsertCustomerContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_3_7_BldTo_3_8__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_3_7_BldTo_3_8__01_InsertKamSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_3_7_BldTo_3_8__01_InsertKamSalesAreas.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_3_7_BldTo_3_8__01_InsertKamSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_3_7_BldTo_3_8__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_3_7_BldTo_3_8__A_UpdateTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_3_7_BldTo_3_8__A_UpdateTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
