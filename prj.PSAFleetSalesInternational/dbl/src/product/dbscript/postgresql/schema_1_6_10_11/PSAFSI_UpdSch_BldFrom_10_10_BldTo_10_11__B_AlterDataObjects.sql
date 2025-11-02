/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_sub_sub_channel_for_grid;


ALTER TABLE dpr_sub_sub_channel DROP CONSTRAINT rel_dpr_sub_sub_channel_1;
DROP INDEX idx_dpr_sub_sub_channel_1;


ALTER TABLE dpr_sub_sub_channel RENAME COLUMN market_mandant_id TO market_id;
ALTER TABLE dpr_sub_sub_channel ALTER COLUMN sub_sub_channel_code TYPE Character varying(30);


begin transaction;

update dpr_sub_sub_channel
set market_id = market_id / 100, sub_sub_channel_name = sub_sub_channel_code;

/* Only test data */
delete from dpr_sub_sub_channel
where sub_sub_channel_id in (21, 22);

commit;

ALTER TABLE dpr_sub_sub_channel ALTER COLUMN sub_sub_channel_name TYPE Character varying(4);

CREATE INDEX idx_dpr_sub_sub_channel_1 ON dpr_sub_sub_channel (market_id);

ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT ak_dpr_sub_sub_channel_1 UNIQUE (sub_sub_channel_code)
;


CREATE VIEW v_sub_sub_channel_for_grid
 AS
select
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  mk.market_id as market_id,
  mk.market_name as market_name,
  ssc.sub_sub_channel_code as sub_sub_channel_code,   
  ssc.sub_sub_channel_name as sub_sub_channel_name,   
  ssc.valid_since as valid_since,
  ssc.valid_until as valid_until,      
  case when resolveDataLifecycleState(ssc.valid_since, ssc.valid_until, true) = 'A' then true else false end as active,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ssc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ssc.changed_at as changed_at 

from dpr_sub_sub_channel ssc
     join lsy_market mk on (mk.market_id = ssc.market_id)
     join dsy_user cru on (cru.user_id = ssc.created_by)
     join dsy_user chu on (chu.user_id = ssc.changed_by)
;

ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT rel_dpr_sub_sub_channel_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


CREATE SEQUENCE s_dpr_sub_sub_channel_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE TABLE dpr_sub_sub_channel_sequence(
 sub_sub_channel_sequence_id Integer NOT NULL,
 market_id Integer NOT NULL,
 next_sub_sub_channel_number Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_sub_sub_channel_sequence_1 ON dpr_sub_sub_channel_sequence (market_id)
;

ALTER TABLE dpr_sub_sub_channel_sequence ADD CONSTRAINT pk_dpr_sub_sub_channel_sequence PRIMARY KEY (sub_sub_channel_sequence_id)
;

ALTER TABLE dpr_sub_sub_channel_sequence ADD CONSTRAINT ak_dpr_sub_sub_channel_sequence_1 UNIQUE (market_id)
;

CREATE TRIGGER ti_dpr_sub_sub_channel_sequence
  BEFORE INSERT
  ON dpr_sub_sub_channel_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_sub_sub_channel_sequence
  BEFORE UPDATE
  ON dpr_sub_sub_channel_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dpr_sub_sub_channel_sequence ADD CONSTRAINT rel_dpr_sub_sub_channel_sequence_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


