update lsy_system_message 
set active = 0
where competition_group_type = 'S';

commit;