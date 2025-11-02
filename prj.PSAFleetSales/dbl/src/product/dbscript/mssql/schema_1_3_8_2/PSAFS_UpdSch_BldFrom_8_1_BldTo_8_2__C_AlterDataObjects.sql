/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dca_car_bonus_application_payment DROP CONSTRAINT car_bonus_application_payment_type_check
go

ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT car_bonus_application_payment_type_check CHECK (payment_type in ('U', 'C', 'A'))
go


