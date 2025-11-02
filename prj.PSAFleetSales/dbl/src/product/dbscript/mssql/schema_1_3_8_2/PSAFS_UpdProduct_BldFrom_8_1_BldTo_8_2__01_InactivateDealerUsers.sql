begin transaction
go



update dsy_user set active=0,change_user_id=1541212  from dsy_user du
join dsy_user_role dur on dur.user_id =du.user_id
join lsy_user_role_def lurd on lurd.user_role_def_id = dur.user_role_def_id 
WHERE not exists (select * from dsy_user_role dur where du.user_id = dur.user_id and dur.user_role_def_id not in (10,9,8,13))
and not exists (select * from dsy_user_session dus where dus.user_id=du.user_id and dus.login_date>CONVERT(DATETIME, '2019-31-12'))
and exists (select * from esy_sso_user esu where esu.user_id= du.user_id)
and du.active=1
and dur.user_role_def_id in (10,9,8,13) and dur.mandant_id = 1
and du.create_date <CONVERT(DATETIME, '2021-01-06');

update dsy_user set active=0,change_user_id=1541212  from dsy_user du
join dsy_user_role dur on dur.user_id =du.user_id
join lsy_user_role_def lurd on lurd.user_role_def_id = dur.user_role_def_id 
WHERE not exists (select * from dsy_user_role dur where du.user_id = dur.user_id and dur.user_role_def_id not in (10,9,8,13))
and not exists (select * from dsy_user_session dus where dus.user_id=du.user_id and dus.login_date>CONVERT(DATETIME, '2019-31-12'))
and exists (select * from esy_sso_user esu where esu.user_id= du.user_id)
and du.active=1
and dur.user_role_def_id in (10,9,8,13) and dur.mandant_id = 2
and du.create_date <CONVERT(DATETIME, '2021-01-06');

update dsy_user set active=0,change_user_id=1541212  from dsy_user du
join dsy_user_role dur on dur.user_id =du.user_id
join lsy_user_role_def lurd on lurd.user_role_def_id = dur.user_role_def_id 
WHERE not exists (select * from dsy_user_role dur where du.user_id = dur.user_id and dur.user_role_def_id not in (10,9,8,13))
and not exists (select * from dsy_user_session dus where dus.user_id=du.user_id and dus.login_date>CONVERT(DATETIME, '2019-31-12'))
and exists (select * from esy_sso_user esu where esu.user_id= du.user_id)
and du.active=1
and dur.user_role_def_id in (10,9,8,13) and dur.mandant_id = 3
and du.create_date <CONVERT(DATETIME, '2021-01-06');


commit
