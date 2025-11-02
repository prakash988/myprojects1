-- The source fields [Sales Kündigung zum] and [Sales Eröffnung zum] were strings by mistake.
-- And the empty values were not null values, but empty strings.
-- The migration strinp imported these values as 1.1.1900.
-- This script corrects this problem.
-- Note: Hyundai IT corrected the source data type in the meantime.
-- 21.3.2019, Ladislav Nagy


begin tran

update HAENDLER 
set SALES_EROEFFNUNG_DATUM = null
where NUMMER in (select [Händler] from [imp].[HÄNDLERSTAMM] where [Sales Eröffnung zum] = '')

update HAENDLER 
set SALES_KUENDIGUNG_DATUM = null
where NUMMER in (select [Händler] from [imp].[HÄNDLERSTAMM] where [Sales Kündigung zum] = '')

commit

/*
select * from [imp].[HÄNDLERSTAMM] where [Sales Kündigung zum] = ''
select * from [imp].[HÄNDLERSTAMM] where [Sales Eröffnung zum] = ''


select * from [imp].[HÄNDLERSTAMM] where Händler = 1006
select * from HAENDLER where NUMMER = 1006
select * from HAENDLER where SALES_EROEFFNUNG_DATUM > SALES_KUENDIGUNG_DATUM
*/