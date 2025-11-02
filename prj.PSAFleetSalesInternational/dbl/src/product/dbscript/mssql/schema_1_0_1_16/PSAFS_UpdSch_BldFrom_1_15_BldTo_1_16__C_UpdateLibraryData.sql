BEGIN TRANSACTION;

update dsy_user
set first_name = '', last_name = 'automatisch'

where user_id = 500
go

COMMIT;