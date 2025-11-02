
begin transaction
go

update dsy_system_configuration
set usage_of_expired_customer_contract_in_days = 1000;

update dsy_news
set valid_until = '2015-12-31 23:59:59.999'
where news_id = 1;

commit
go