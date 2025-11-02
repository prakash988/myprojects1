/*
  Update system configuration

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update dsy_system_configuration
set max_diff_between_new_application_and_missing_external_car_in_days = 9999;

commit
go


