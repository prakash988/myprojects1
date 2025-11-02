/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dca_car_bonus_application ADD deleted_by Int NULL
go

ALTER TABLE dca_car_bonus_application ADD deleted_at Datetime2(3) NULL
go

CREATE INDEX idx_dca_car_bonus_application_9 ON dca_car_bonus_application (deleted_by)
go


begin transaction
go

update dca_car_bonus_application
set deleted_by = change_user_id, deleted_at = change_date
where deleted = 1
go

commit
go


ALTER TABLE dca_car_bonus_application ADD CONSTRAINT check_dca_car_bonus_application_2 CHECK ((deleted = 1 and deleted_by is not null and deleted_at is not null) or
(deleted = 0 and deleted_by is null and deleted_at is null))
go


ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_9 FOREIGN KEY (deleted_by) REFERENCES dsy_user (user_id)
go