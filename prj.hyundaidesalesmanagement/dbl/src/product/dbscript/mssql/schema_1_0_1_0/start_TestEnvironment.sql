SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__0_InitCurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__0_InitCurrentVersion.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__0_InitCurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__B_AlterDataObjects.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__C_AlterDataObjects.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__C_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__D_InsertDefaultData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__D_InsertDefaultData.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__D_InsertDefaultData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__E_InsertJobUser.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__E_InsertJobUser.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__E_InsertJobUser.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__Z_CurrentVersion.sql
PRINT 'finished - HDSM_UpdSch_BldFrom_0_0_BldTo_1_0__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - HDSM_UpdTest_BldFrom_0_0_BldTo_1_0__A_InsertTestUsers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r HDSM_UpdTest_BldFrom_0_0_BldTo_1_0__A_InsertTestUsers.sql
PRINT 'finished - HDSM_UpdTest_BldFrom_0_0_BldTo_1_0__A_InsertTestUsers.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
