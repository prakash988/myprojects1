begin transaction
go

UPDATE dcu_customer set www='https://www.google.cz/' ,employee_count=0;

commit;
go