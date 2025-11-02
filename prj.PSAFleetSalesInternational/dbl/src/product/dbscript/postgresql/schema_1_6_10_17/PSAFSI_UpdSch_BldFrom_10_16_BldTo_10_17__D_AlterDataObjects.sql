/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_user_role DROP CONSTRAINT ak_dsy_user_role_1;

CREATE UNIQUE INDEX uidx_dsy_user_role_1 ON dsy_user_role (user_id,user_role_def_id,market_id,mandant_id);