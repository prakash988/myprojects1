SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__C_UpdateSystemProperties.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__C_UpdateSystemProperties.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__C_UpdateSystemProperties.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__D_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__D_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__D_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__E_InsertSystemMessage2.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__E_InsertSystemMessage2.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__E_InsertSystemMessage2.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_8_2_BldTo_8_3__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
