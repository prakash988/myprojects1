begin Transaction;


insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG,PRIORITAET_INDEX)
values ('ID-PRAMIN', 'Innendienst_Prämien',450);

commit



-- assigning Rolle to benutzer 'Test All Roles' 
begin transaction;

declare @ID_BENUTZER_JOB int;
select @ID_BENUTZER_JOB = ID_BENUTZER from BENUTZER where VORNAME = 'Test' and NACHNAME ='All Roles';

declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'ID-PRAMIN';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);



commit;
