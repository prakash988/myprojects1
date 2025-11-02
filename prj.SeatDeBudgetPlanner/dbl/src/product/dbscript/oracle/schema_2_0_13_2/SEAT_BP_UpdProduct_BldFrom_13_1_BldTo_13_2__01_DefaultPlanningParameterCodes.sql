/*
  Fix transport pp number codes

  (c) 2021 Baader Computer, Simon Kohout
*/

update DSY_SYS_CONFIGURATION
set next_transport_pp_number=100002
where system_configuration_id = 1;

commit;