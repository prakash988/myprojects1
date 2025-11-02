/*
  Inserts i18n data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_locale (
  locale_id,
  language_id	
)
select 
  1000 + language_id,
  language_id
from lsy_language;

insert into dre_resource_bundle (
  resource_bundle_id,
  resource_bundle_code,
  resource_bundle_name
)
values (
  1,
  'DYNAMIC_DATA_RESOURCE_BUNDLE',
  'Dynamic data resource bundle'	
);

commit;





