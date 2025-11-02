/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_contract_type ADD contract_bonus_type Char(1) NULL
        CONSTRAINT contract_bonus_type_check CHECK (contract_bonus_type in ('D', 'C'))
go


begin transaction
go

update lcu_contract_type
set contract_bonus_type = 'D';

commit
go


ALTER TABLE lcu_contract_type ALTER COLUMN contract_bonus_type Char(1) NOT NULL
go


ALTER TABLE lcu_contract_condition_car_model_bonus DROP CONSTRAINT check_lcu_contract_condition_car_model_bonus_1 
go


EXEC sp_rename 'lcu_contract_condition_car_model_bonus.discount_from', 'dependent_value_from', 'COLUMN';
GO

EXEC sp_rename 'lcu_contract_condition_car_model_bonus.discount_to', 'dependent_value_to', 'COLUMN';
GO


ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT check_lcu_contract_condition_car_model_bonus_1 CHECK ((dependent_value_to >= dependent_value_from) )
go



ALTER TABLE lcu_contract_condition ADD recommended_maximal_car_count Int NULL
go


ALTER TABLE dcu_contract_car_model_bonus ADD volume_bonus Numeric(4,2) NULL
go


CREATE TABLE lcu_contract_condition_volume_bonus
(
 contract_condition_volume_bonus_id Int NOT NULL,
 contract_condition_id Int NOT NULL,
 volume_from Int NOT NULL,
 volume_to Int NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_lcu_contract_condition_volume_bonus_1 CHECK ((volume_to >= volume_from))
)
go

CREATE INDEX idx_lcu_contract_condition_volume_bonus_1 ON lcu_contract_condition_volume_bonus (contract_condition_id)
go

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT pk_lcu_contract_condition_volume_bonus PRIMARY KEY (contract_condition_volume_bonus_id)
go

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT ak_lcu_contract_condition_volume_bonus_1 UNIQUE (contract_condition_id,volume_from)
go

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT ak_lcu_contract_condition_volume_bonus_2 UNIQUE (contract_condition_id,volume_to)
go

CREATE TRIGGER tiu_lcu_contract_condition_volume_bonus
  ON lcu_contract_condition_volume_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_condition_volume_bonus SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_condition_volume_bonus as entity     INNER JOIN inserted as i ON entity.contract_condition_volume_bonus_id = i.contract_condition_volume_bonus_id END
go



ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT rel_lcu_contract_condition_volume_bonus_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id)
go

