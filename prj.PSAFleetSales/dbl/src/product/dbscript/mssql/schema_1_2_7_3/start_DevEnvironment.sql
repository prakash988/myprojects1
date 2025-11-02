SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__C_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__C_InsertCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__C_InsertCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_2_BldTo_7_3__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__A_InsertExternalCarModelVersionTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__A_InsertExternalCarModelVersionTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__A_InsertExternalCarModelVersionTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__B_UpdateCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__B_UpdateCarModelTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_7_2_BldTo_7_3__B_UpdateCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
