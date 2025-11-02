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
  return TIMESTAMP '2021-03-01 12:00:00.000';
END
$$
;


