/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lca_car_model_trn ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));

		
begin transaction;

update lca_car_model_trn set origin_type = 'A';

commit;


ALTER TABLE lca_car_model_trn ALTER COLUMN origin_type SET NOT NULL;
