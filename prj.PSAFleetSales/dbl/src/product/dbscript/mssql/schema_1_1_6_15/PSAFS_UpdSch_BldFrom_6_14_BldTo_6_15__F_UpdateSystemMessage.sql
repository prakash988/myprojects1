begin transaction;

update lsy_system_message set system_message_type='P' where system_message_id=2002;

 commit; 