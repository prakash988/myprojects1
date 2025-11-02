
begin transaction
go

update dsy_news
set valid_until = '2016-12-31 23:59:59.999'
where news_id = 1;

commit
go