DECLARE @ownername SYSNAME 
DECLARE @tablename SYSNAME 
DECLARE @indexname SYSNAME 
DECLARE @sql NVARCHAR(4000) 
DECLARE dropindexes CURSOR FOR 

SELECT sysindexes.name, sysobjects.name, sysusers.name 
FROM sysindexes 
JOIN sysobjects ON sysindexes.id = sysobjects.id 
JOIN sysusers ON sysobjects.uid = sysusers.uid 
WHERE indid > 0 
  AND indid < 255 
  AND INDEXPROPERTY(sysobjects.id, sysindexes.name, 'IsStatistics') = 0 
  AND sysobjects.TYPE = N'U' 
  AND NOT EXISTS (SELECT 1 FROM sysobjects WHERE sysobjects.name = sysindexes.name) and sysindexes.name not like '%XPK%'
ORDER BY sysindexes.id, indid DESC 

OPEN dropindexes 
FETCH NEXT FROM dropindexes INTO @indexname, @tablename, @ownername 
WHILE @@fetch_status = 0 
BEGIN 
  SET @sql = N'DROP INDEX '+QUOTENAME(@ownername)+'.'+QUOTENAME(@tablename)+'.'+QUOTENAME(@indexname) 
  PRINT @sql 
  EXEC sp_executesql @sql   
  FETCH NEXT FROM dropindexes INTO @indexname, @tablename, @ownername 
END 
CLOSE dropindexes 
DEALLOCATE dropindexes 
GO 