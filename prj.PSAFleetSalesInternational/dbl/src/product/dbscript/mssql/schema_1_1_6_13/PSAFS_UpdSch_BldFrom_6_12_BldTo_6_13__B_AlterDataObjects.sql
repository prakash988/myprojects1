/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

SET QUOTED_IDENTIFIER ON
go


ALTER TABLE lca_car_model ADD state Char(1) NULL CONSTRAINT car_model_attribute_state_check_14 CHECK (state in ('0', '1', '2', '3'))
go

ALTER TABLE lca_car_model ADD is_significant Bit NULL
go


begin transaction
go

update lca_car_model
set state = '1', is_significant = 1
where is_specific_car_model = 1;

commit
go

ALTER TABLE lca_car_model DROP CONSTRAINT check_lca_car_model_1
go

ALTER TABLE lca_car_model ADD CONSTRAINT check_lca_car_model_1 CHECK ((is_specific_car_model = 0 and lcdv_code is null and full_lcdv_code is null and state is null and is_significant is null) or
(is_specific_car_model = 1 and lcdv_code is not null and full_lcdv_code is not null and state is not null and is_significant is not null)
)
go


ALTER TABLE eca_external_car_model_version ADD is_significant Bit NULL
go


begin transaction
go

update eca_external_car_model_version
set is_significant = 1;

commit
go


ALTER TABLE eca_external_car_model_version ALTER COLUMN is_significant Bit NOT NULL
go





DROP INDEX uidx_eca_external_car_2 ON eca_external_car
go


ALTER TABLE eca_external_car ALTER COLUMN production_order_number Varchar(10) NULL
go


CREATE UNIQUE INDEX uidx_eca_external_car_2 ON eca_external_car (mandant_id, production_order_number)
 WHERE production_order_number is not null
go

