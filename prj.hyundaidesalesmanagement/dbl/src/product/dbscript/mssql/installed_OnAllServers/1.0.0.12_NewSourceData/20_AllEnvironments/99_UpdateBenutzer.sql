begin tran

update BENUTZER set ID_HAENDLER = null where ID_HAENDLER is not null

update BENUTZER 
set ID_HAENDLER = (select ID_HAENDLER from HAENDLER where NUMMER = '1008')
where LOGIN_NAME = 'SALESMAN' or NACHNAME = 'Bittinger' or NACHNAME = 'Meier' 

-- select * from BENUTZER

commit