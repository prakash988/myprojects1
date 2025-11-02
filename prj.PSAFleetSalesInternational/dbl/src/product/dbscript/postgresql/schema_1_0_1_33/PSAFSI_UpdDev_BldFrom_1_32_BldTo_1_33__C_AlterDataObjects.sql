/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE OR REPLACE FUNCTION currentTimestamp()
RETURNS Timestamp(3)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
BEGIN
  return now();
END
$$
;
