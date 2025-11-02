
begin transaction
go

update dsy_news
set valid_until = '2023-12-31 23:59:59.999'
where news_id in (1, 1001);

commit
go