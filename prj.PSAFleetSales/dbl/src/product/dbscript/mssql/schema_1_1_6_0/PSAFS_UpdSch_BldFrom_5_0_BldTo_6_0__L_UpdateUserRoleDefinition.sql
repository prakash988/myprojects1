/*
  Updates user role def

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go


update lsy_user_role_def set user_role_name='Business Manager' where user_role_def_id=5;

commit;
go