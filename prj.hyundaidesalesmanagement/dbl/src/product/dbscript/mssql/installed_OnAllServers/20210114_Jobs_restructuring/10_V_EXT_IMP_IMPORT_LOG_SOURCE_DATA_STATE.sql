CREATE VIEW [dbo].[V_EXT_IMP_IMPORT_LOG_SOURCE_DATA_STATE]
AS
select 1 as /*F*/ID/*/F*/,
       MAX(IMP_END) as /*F*/MAX_IMP_END/*/F*/
from V_EXT_IMP_IMPORT_LOG
where IMP_JOB = 'Datenabgleich'
GO
