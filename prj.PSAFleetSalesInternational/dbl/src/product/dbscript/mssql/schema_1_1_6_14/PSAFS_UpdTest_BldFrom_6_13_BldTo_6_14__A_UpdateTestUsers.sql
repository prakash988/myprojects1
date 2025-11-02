/*
  Updates the test users

  (c) 2018 Baader Computer, Roman Kunovsky
*/

begin transaction
go


insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  12,
  1,
  1,
  3
);


commit
go

