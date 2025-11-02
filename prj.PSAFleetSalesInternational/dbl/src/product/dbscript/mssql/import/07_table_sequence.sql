DECLARE @tablename SYSNAME 
DECLARE @columnname SYSNAME 
DECLARE @sql NVARCHAR(4000) 
DECLARE sequence CURSOR FOR 

SELECT table_name,column_name from information_schema.columns
where ordinal_position = 1 and data_type like 'int' and table_name not like 'v%'



OPEN sequence 
FETCH NEXT FROM sequence INTO @tablename, @columnname
WHILE @@fetch_status = 0 
BEGIN 
  SET @sql = N'declare @max int
  set @max = (select MAX('+@columnname+') from '+(@tablename)+')
  if not exists (select sequence_name from [FleetSalesIMPORT3].[dbo].[dsy_table_sequence] where sequence_name like ''s_''+'''+(@tablename)+''')begin INSERT INTO FleetSalesIMPORT3..dsy_table_sequence(sequence_name,sequence_value,change_date) select top 1 ''s_''+'''+(@tablename)+''', 
  case when @max > 1000000 then @max+1 else 1000001 end,getdate() from '+QUOTENAME(@tablename)
  +'  end
  else begin update [FleetSalesIMPORT3].[dbo].[dsy_table_sequence] set sequence_value = case when @max <1000000 then 1000001 else @max+1 end from '+QUOTENAME(@tablename)+' a where 
  sequence_name like ''s_''+'''+(@tablename)+''' end
  '
  PRINT @sql 
  EXEC sp_executesql @sql   
  FETCH NEXT FROM sequence INTO @tablename, @columnname 
END 
CLOSE sequence 
DEALLOCATE sequence 
GO 


