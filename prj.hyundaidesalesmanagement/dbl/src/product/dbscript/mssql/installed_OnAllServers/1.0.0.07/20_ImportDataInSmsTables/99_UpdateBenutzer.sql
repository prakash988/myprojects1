begin tran

update BENUTZER set ID_HAENDLER = null
update BENUTZER set ID_HAENDLER = 1008 where LOGIN_NAME = 'SALESMAN' or NACHNAME = 'Bittinger' or NACHNAME = 'Meier' 
-- select * from BENUTZER

commit