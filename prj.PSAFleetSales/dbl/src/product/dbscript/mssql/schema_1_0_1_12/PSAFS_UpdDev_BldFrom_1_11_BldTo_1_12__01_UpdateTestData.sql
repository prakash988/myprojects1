/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dsy_news
set valid_until = CONVERT(Datetime, '2014-12-31 23:59:59', 20)
where news_id in (1, 3);


commit;
