SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__C_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__C_InsertSystemContactPersons.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__C_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__D_InsertContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__D_InsertContractTypeReports.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__D_InsertContractTypeReports.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_5_BldTo_6_6__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_5_BldTo_6_6__01_UpdateDealerData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_5_BldTo_6_6__01_UpdateDealerData.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_5_BldTo_6_6__01_UpdateDealerData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdDev_BldFrom_6_5_BldTo_6_6__A_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdDev_BldFrom_6_5_BldTo_6_6__A_InsertCarModelTestData.sql
PRINT 'finished - PSAFS_UpdDev_BldFrom_6_5_BldTo_6_6__A_InsertCarModelTestData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
