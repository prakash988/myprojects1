begin tran

-- select * from MODELL_SET where NAME in ('IONIQ Hybrid', 'KONA Hybrid')

update MODELL_SET 
set DATUM_VON = '2019-09-01'
where NAME in ('IONIQ Hybrid', 'KONA Hybrid')

commit