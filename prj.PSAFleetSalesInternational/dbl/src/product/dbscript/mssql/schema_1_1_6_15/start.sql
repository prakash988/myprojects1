SET NOCOUNT ON 
GO 
-- 
-- terminates the script on any error. (Requires SQLCMD mode) 
:on error exit 
-- 
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__A_CheckCurrentSchemaVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__A_CheckCurrentSchemaVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__B_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__B_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__C_UpdateContractTypes.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__C_UpdateContractTypes.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__D_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__D_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__D_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__E_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__E_InsertSystemContactPersons.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__E_InsertSystemContactPersons.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__F_UpdateSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__F_UpdateSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__F_UpdateSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__G_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__G_InsertSystemMessage.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__G_InsertSystemMessage.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__H_InsertExternalSystem.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__H_InsertExternalSystem.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__H_InsertExternalSystem.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__I_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__I_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__I_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__J_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__J_InsertDSMandantData.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__J_InsertDSMandantData.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__K_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__K_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__K_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__L_InsertDSContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__L_InsertDSContractType.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__L_InsertDSContractType.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__M_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__M_AlterDataObjects.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__M_AlterDataObjects.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__N_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__N_UpdateZipSalesArea.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__N_UpdateZipSalesArea.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
--
PRINT 'starting - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
:r PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__Z_CurrentVersion.sql
PRINT 'finished - PSAFS_UpdSch_BldFrom_6_14_BldTo_6_15__Z_CurrentVersion.sql - ' + CONVERT(nvarchar(50), CURRENT_TIMESTAMP, 20)
GO
-- 
-- 
