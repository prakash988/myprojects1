SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_9_BldTo_6_10__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__01_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__01_UpdateCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__01_UpdateCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__02_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__02_UpdateContractConditionCarModelSets.sql
PRINT 'finished - PSAFS_UpdProduct_BldFrom_6_9_BldTo_6_10__02_UpdateContractConditionCarModelSets.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
