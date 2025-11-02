/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_type ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));

ALTER TABLE lca_car_model ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));

ALTER TABLE dpr_protocol_base_condition ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));


ALTER TABLE lca_car_model_set ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));


ALTER TABLE dpr_promo_code ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));

ALTER TABLE dpr_protocol ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));
		
begin transaction;

update dpr_protocol_type set origin_type = 'A';
update lca_car_model set origin_type = 'A';
update dpr_protocol_base_condition set origin_type = 'A';
update lca_car_model_set set origin_type = 'A';
update dpr_promo_code set origin_type = 'A';
update dpr_protocol set origin_type = 'A';

commit;


ALTER TABLE dpr_protocol_type ALTER COLUMN origin_type SET NOT NULL;
ALTER TABLE lca_car_model ALTER COLUMN origin_type SET NOT NULL;
ALTER TABLE dpr_protocol_base_condition ALTER COLUMN origin_type SET NOT NULL;
ALTER TABLE lca_car_model_set ALTER COLUMN origin_type SET NOT NULL;
ALTER TABLE dpr_promo_code ALTER COLUMN origin_type SET NOT NULL;
ALTER TABLE dpr_protocol ALTER COLUMN origin_type SET NOT NULL;

