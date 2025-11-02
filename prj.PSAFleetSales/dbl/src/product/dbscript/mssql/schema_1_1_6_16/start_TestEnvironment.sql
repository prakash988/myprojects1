SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__C_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__C_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__C_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__D_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__D_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__D_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__E_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__E_InsertSalesAreas.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__E_InsertSalesAreas.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__F_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__F_UpdateCustomerContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__F_UpdateCustomerContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_15_BldTo_6_16__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
