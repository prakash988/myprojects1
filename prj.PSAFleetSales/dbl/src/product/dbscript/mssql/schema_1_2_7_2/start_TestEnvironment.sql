SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__C_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__C_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__C_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__D_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__D_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__E_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__E_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__F_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__F_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__G_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__G_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__G_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_7_1_BldTo_7_2__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
