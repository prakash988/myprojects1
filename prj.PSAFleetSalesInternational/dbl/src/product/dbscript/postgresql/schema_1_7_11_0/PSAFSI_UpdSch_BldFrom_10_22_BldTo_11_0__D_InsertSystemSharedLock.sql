/*
  Inserts the system shared lock

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_system_shared_lock(
  system_shared_lock_id,
  system_shared_lock_code	
)
values (
  1,
  'APPLICATION_VERSION_LOCK'	
);

commit;



