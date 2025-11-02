/*
  Inserts i18n data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

/* DE DE */
insert into lsy_locale (
  locale_id,
  language_id,
  country_id)
values(1,22,82);

commit;





