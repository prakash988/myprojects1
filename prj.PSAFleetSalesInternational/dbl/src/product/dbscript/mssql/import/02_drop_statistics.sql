DECLARE @ownername SYSNAME 
DECLARE @tablename SYSNAME 
DECLARE @statsname SYSNAME 
DECLARE @sql NVARCHAR(4000) 
DECLARE dropstats CURSOR FOR 

SELECT sysindexes.name, sysobjects.name, sysusers.name 
FROM sysindexes 
JOIN sysobjects ON sysindexes.id = sysobjects.id 
JOIN sysusers ON sysobjects.uid = sysusers.uid 
WHERE indid > 0 
  AND indid < 255 
  AND INDEXPROPERTY(sysobjects.id, sysindexes.name, 'IsStatistics') = 1 
  AND sysobjects.TYPE = N'U'; 

OPEN dropstats 
FETCH NEXT FROM dropstats INTO @statsname, @tablename, @ownername 
WHILE @@fetch_status = 0 
BEGIN 
  SET @sql = N'DROP STATISTICS '+QUOTENAME(@ownername)+'.'+QUOTENAME(@tablename)+'.'+QUOTENAME(@statsname) 
  EXEC sp_executesql @sql   
  PRINT @sql 
  FETCH NEXT FROM dropstats INTO @statsname, @tablename, @ownername 
END 
CLOSE dropstats 
DEALLOCATE dropstats 
GO