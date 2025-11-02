SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__C_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__C_InsertDSMandantData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__C_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__D_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__D_InsertDSMandantData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__D_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__E_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__E_InsertDSMandantData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__E_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__F_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__F_InsertDSMandantData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__F_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_13_BldTo_6_14__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__A_UpdateTestUsers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__A_UpdateTestUsers.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__A_UpdateTestUsers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__B_InsertTestDealers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__B_InsertTestDealers.sql
PRINT 'finished - PSAFS_UpdTest_BldFrom_6_13_BldTo_6_14__B_InsertTestDealers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
