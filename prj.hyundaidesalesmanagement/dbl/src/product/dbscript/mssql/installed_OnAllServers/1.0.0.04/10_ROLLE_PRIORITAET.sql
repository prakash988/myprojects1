

begin tran

-- select * from ROLLE

alter table ROLLE
add PRIORITAET_INDEX Numeric(10,0) NULL;
go

update ROLLE
set PRIORITAET_INDEX = 600
where PROGRAM_CODE = 'SYS_ADM' -- System administrator

update ROLLE
set PRIORITAET_INDEX = 500
where PROGRAM_CODE = 'ID-ADM' -- Innendienst_Admin

update ROLLE
set PRIORITAET_INDEX = 400
where PROGRAM_CODE = 'ID-LES' -- Innendienst_Lesen

update ROLLE
set PRIORITAET_INDEX = 300
where PROGRAM_CODE = 'RGL' -- RGL Regionalleiter

update ROLLE
set PRIORITAET_INDEX = 200
where PROGRAM_CODE = 'DL' -- Distriktleiter

update ROLLE
set PRIORITAET_INDEX = 100
where PROGRAM_CODE = 'HDL' -- Händler

alter table ROLLE
alter column PRIORITAET_INDEX Numeric(10,0) NOT NULL;
go

-- sp_help ROLLE

commit
