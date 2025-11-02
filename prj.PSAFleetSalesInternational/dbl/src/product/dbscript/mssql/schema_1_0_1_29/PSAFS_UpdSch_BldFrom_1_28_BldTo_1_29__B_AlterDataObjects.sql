/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD broker_for_dealer_id Int NULL
go

CREATE INDEX idx_dsy_dealer_6 ON dsy_dealer (broker_for_dealer_id)
go

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_6 FOREIGN KEY (broker_for_dealer_id) REFERENCES dsy_dealer (dealer_id)
go



