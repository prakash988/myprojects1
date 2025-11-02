/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_request_solicitation_scoring_kpi_value
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dcu_customer ADD scoring_reference_protocol_request_solicitation_id Integer;
CREATE INDEX idx_dcu_customer_26 ON dcu_customer (scoring_reference_protocol_request_solicitation_id);

begin transaction;

update dcu_customer
set scoring_reference_protocol_request_solicitation_id = (select prs.protocol_request_id from dpr_protocol_request_solicitation prs where prs.protocol_solicitation_id = scoring_reference_protocol_solicitation_id)
where scoring_reference_protocol_solicitation_id is not null;

commit;


ALTER TABLE dpr_protocol_request_solicitation ADD original_car_pool_total_count Integer;
ALTER TABLE dpr_protocol_request_solicitation ADD car_pool_total_count Integer;

begin transaction;

update dpr_protocol_request_solicitation
set original_car_pool_total_count = coalesce((select sum(pscp.car_count)
                                     from dpr_protocol_solicitation ps
                                          join dpr_protocol_solicitation_car_pool pscp on (pscp.protocol_solicitation_id = ps.protocol_solicitation_id and pscp.car_pool_type = ps.car_pool_type)
									 where ps.protocol_solicitation_id = dpr_protocol_request_solicitation.protocol_solicitation_id), 0)
where protocol_solicitation_id is not null;

update dpr_protocol_request_solicitation
set car_pool_total_count = original_car_pool_total_count
where original_car_pool_total_count is not null;

commit;

ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT check_dpr_protocol_request_solicitation_1 CHECK ((protocol_solicitation_id is null and original_car_pool_total_count is null and car_pool_total_count is null) or
(protocol_solicitation_id is not null and original_car_pool_total_count is not null and car_pool_total_count is not null));


CREATE TABLE dpr_protocol_request_solicitation_scoring_kpi_value(
 protocol_request_solicitation_scoring_kpi_value_id Integer NOT NULL,
 protocol_request_id Integer NOT NULL,
 scoring_kpi_value_id Integer NOT NULL,
 volume Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_solicitation_scoring_kpi_value_1 ON dpr_protocol_request_solicitation_scoring_kpi_value (protocol_request_id)
;

CREATE INDEX idx_dpr_protocol_request_solicitation_scoring_kpi_value_2 ON dpr_protocol_request_solicitation_scoring_kpi_value (scoring_kpi_value_id)
;

ALTER TABLE dpr_protocol_request_solicitation_scoring_kpi_value ADD CONSTRAINT pk_dpr_protocol_request_solicitation_scoring_kpi_value PRIMARY KEY (protocol_request_solicitation_scoring_kpi_value_id)
;

ALTER TABLE dpr_protocol_request_solicitation_scoring_kpi_value ADD CONSTRAINT ak_dpr_protocol_request_solicitation_scoring_kpi_value_1 UNIQUE (protocol_request_id,scoring_kpi_value_id)
;

CREATE TRIGGER ti_dpr_protocol_request_solicitation_scoring_kpi_value
  BEFORE INSERT
  ON dpr_protocol_request_solicitation_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_solicitation_scoring_kpi_value
  BEFORE UPDATE
  ON dpr_protocol_request_solicitation_scoring_kpi_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_26 FOREIGN KEY (scoring_reference_protocol_request_solicitation_id) REFERENCES dpr_protocol_request_solicitation (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_solicitation_scoring_kpi_value ADD CONSTRAINT rel_dpr_protocol_request_solicitation_scoring_kpi_value_1 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request_solicitation (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_solicitation_scoring_kpi_value ADD CONSTRAINT rel_dpr_protocol_request_solicitation_scoring_kpi_value_2 FOREIGN KEY (scoring_kpi_value_id) REFERENCES dpr_scoring_kpi_value (scoring_kpi_value_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


