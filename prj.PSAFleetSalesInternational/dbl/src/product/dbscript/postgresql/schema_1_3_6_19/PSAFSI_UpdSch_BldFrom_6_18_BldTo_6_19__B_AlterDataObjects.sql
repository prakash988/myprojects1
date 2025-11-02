/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD is_alphanumeric_zip_code_supported Boolean;

begin transaction;

update lsy_market
set is_alphanumeric_zip_code_supported = case when market_id = 7 then true else false end;

commit;

ALTER TABLE lsy_market ALTER COLUMN is_alphanumeric_zip_code_supported SET NOT NULL;