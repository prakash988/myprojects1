/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- News --------------------------------

insert into dsy_news (
  news_id,
  mandant_id,
  title,
  description,
  active,
  valid_since,
  valid_until,
  create_date,
  change_date
)
values (
  1,
  1,
  'Test news #1',
  'Test description',
  1,
  CONVERT(Datetime, '2013-03-01 00:00:00', 20),
  CONVERT(Datetime, '2013-12-31 23:59:59', 20),
  Current_Timestamp,
  Current_Timestamp
);

insert into dsy_news (
  news_id,
  mandant_id,
  title,
  description,
  active,
  valid_since,
  valid_until,
  create_date,
  change_date
)
values (
  2,
  1,
  'Test news #2',
  'Test description',
  1,
  CONVERT(Datetime, '2013-03-01 00:00:00', 20),
  CONVERT(Datetime, '2013-03-10 23:59:59', 20),
  Current_Timestamp,
  Current_Timestamp
);

insert into dsy_news (
  news_id,
  mandant_id,
  title,
  description,
  active,
  valid_since,
  valid_until,
  create_date,
  change_date
)
values (
  3,
  1,
  'Test news #3',
  'Test description',
  0,
  CONVERT(Datetime, '2013-03-01 00:00:00', 20),
  CONVERT(Datetime, '2013-12-31 23:59:59', 20),
  Current_Timestamp,
  Current_Timestamp
);

commit;

