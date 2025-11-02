ALTER TABLE SSO_ROLLE
ALTER COLUMN PROGRAM_CODE Varchar(30) NULL
go

update SSO_ROLLE 
set PROGRAM_CODE = 'Geschaeftsfuehrung'
where BEZEICHNUNG = 'Geschäftsführung'

update SSO_ROLLE 
set PROGRAM_CODE = 'Verkaufsmanager'
where BEZEICHNUNG = 'Verkaufsmanager'

update SSO_ROLLE 
set PROGRAM_CODE = 'Verkaufsleiter'
where BEZEICHNUNG = 'Verkaufsleiter'

-- select * from SSO_ROLLE
