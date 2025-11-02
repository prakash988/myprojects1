/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_operation_descriptor_message_parameter
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_mass_operation ADD operation_state_changed_by Integer NOT NULL;
ALTER TABLE dpr_protocol_mass_operation ADD operation_state_changed_at Timestamp(3) NOT NULL;
ALTER TABLE dpr_protocol_mass_operation ADD created_by Integer NOT NULL;
ALTER TABLE dpr_protocol_mass_operation ADD created_at Timestamp(3) NOT NULL;

CREATE INDEX idx_dpr_protocol_mass_operation_4 ON dpr_protocol_mass_operation (created_by);
CREATE INDEX idx_dpr_protocol_mass_operation_5 ON dpr_protocol_mass_operation (operation_state_changed_by);


CREATE TABLE dpr_protocol_operation_descriptor_message_parameter(
 protocol_operation_descriptor_message_parameter_id Integer NOT NULL,
 protocol_operation_descriptor_message_id Integer NOT NULL,
 string_value Text,
 integer_value Integer,
 date_value Timestamp(3),
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_operation_descriptor_message_parameter_1 CHECK ((string_value is not null and integer_value is null and date_value is null) or
(string_value is null and integer_value is not null and date_value is null) or
(string_value is null and integer_value is null and date_value is not null)

)
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_operation_descriptor_message_parameter_1 ON dpr_protocol_operation_descriptor_message_parameter (protocol_operation_descriptor_message_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_message_parameter ADD CONSTRAINT pk_dpr_protocol_operation_descriptor_message_parameter PRIMARY KEY (protocol_operation_descriptor_message_parameter_id)
;

ALTER TABLE dpr_protocol_operation_descriptor_message_parameter ADD CONSTRAINT ak_dpr_protocol_operation_descriptor_message_parameter_1 UNIQUE (protocol_operation_descriptor_message_id,sort_order)
;

CREATE TRIGGER ti_dpr_protocol_operation_descriptor_message_parameter
  BEFORE INSERT
  ON dpr_protocol_operation_descriptor_message_parameter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_operation_descriptor_message_parameter
  BEFORE UPDATE
  ON dpr_protocol_operation_descriptor_message_parameter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

DROP VIEW v_protocol_creation_descriptor_for_grid;

CREATE VIEW v_protocol_creation_descriptor_for_grid
 AS
select 
  pod.protocol_operation_descriptor_id as protocol_operation_descriptor_id,
  pod.protocol_mass_operation_id as protocol_mass_operation_id,
  pod.operation_type as operation_type, 
  pod.data_consistency_state as data_consistency_state, 
  pod.customer_id as customer_id,
  case when c.customer_id is not null then c.customer_national_ident else pod.customer_national_ident end as customer_national_ident,  
  case when c.customer_id is not null then c.customer_legal_name else pod.customer_name end as customer_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  pod.protocol_valid_since as protocol_valid_since,
  pod.protocol_valid_until as protocol_valid_until,
  pod.protocol_state as protocol_state,
  case when pod.kam_district_id is not null or pod.sales_area_id is not null then resolveProtocolOwnerAreaName(pod.kam_district_id, pod.sales_area_id)
       else pod.owner_area_name end as protocol_owner_area_name,
  (select string_agg(podpc.promo_code, ', ' order by podpc.promo_code)
   from dpr_protocol_operation_descriptor_promo_code podpc       
   where podpc.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as promo_codes,	   
  pod.protocol_dealer_access_type as protocol_dealer_access_type, 
  (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
   from dpr_protocol_operation_descriptor_dealer podd       
   where podd.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as dealer_numbers,
  (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
   from dpr_protocol_operation_descriptor_leaser podl       
   where podl.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as leasers,
  case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) then true else false end is_message 

from dpr_protocol_operation_descriptor pod
     left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
     left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;


ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT rel_dpr_protocol_mass_operation_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT rel_dpr_protocol_mass_operation_5 FOREIGN KEY (operation_state_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_operation_descriptor_message_parameter ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_parameter_1 FOREIGN KEY (protocol_operation_descriptor_message_id) REFERENCES dpr_protocol_operation_descriptor_message (protocol_operation_descriptor_message_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
