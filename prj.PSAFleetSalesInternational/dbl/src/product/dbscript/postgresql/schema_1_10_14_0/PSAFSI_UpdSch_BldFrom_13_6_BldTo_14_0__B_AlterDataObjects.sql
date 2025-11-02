/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lsy_external_system_data_configuration
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;


ALTER TABLE dfa_financial_approval ADD requested_total_car_count Integer;

begin transaction;

update dfa_financial_approval
set requested_total_car_count = total_car_count; 

commit;

ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_3;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_3 CHECK ((origin_type <> 'A') or (
total_car_count is not null and
requested_total_car_count is not null and
ice_car_count is not null and
bev_percentage is not null and
bev_car_count is not null and
phev_percentage is not null and
phev_car_count is not null and
gross_profit_per_car is not null and
gross_profit_ratio is not null and
gross_profit_gap is not null and
exchange_rate is not null and
financial_approval_customer_category_id is not null and
sales_type is not null and
financing_type is not null and
((payment_term_lead_time_type_name is not null and payment_term_lead_time_in_days is not null and payment_term_lead_time_type_id is null and payment_term_lead_time_id is null) or
 (payment_term_lead_time_type_name is null and payment_term_lead_time_type_id is not null and 
   ((payment_term_lead_time_in_days is null and payment_term_lead_time_id is not null) or (payment_term_lead_time_in_days is not null and payment_term_lead_time_id is null)))) and
price_guarantee_in_months is not null and
discount_guarantee_in_months is not null and
car_utilization_type is not null and
buyback_type is not null and
scheduled_delivery_since is not null and
scheduled_delivery_until is not null and
market_type is not null and
comment is not null));



CREATE TABLE lsy_external_system_data_configuration
(
  external_system_data_configuration_id Integer NOT NULL,
  external_system_configuration_id Integer NOT NULL,
  data_context_code Character varying(30) NOT NULL,
  external_mandant_code Character varying(30),
  external_mandant_subsidiary_code Character varying(30),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_lsy_external_system_data_configuration_1 ON lsy_external_system_data_configuration (external_system_configuration_id)
;


ALTER TABLE lsy_external_system_data_configuration ADD CONSTRAINT pk_lsy_external_system_data_configuration PRIMARY KEY (external_system_data_configuration_id)
;


ALTER TABLE lsy_external_system_data_configuration ADD CONSTRAINT ak_lsy_external_system_data_configuration_1 UNIQUE (external_system_configuration_id,data_context_code)
;


CREATE TRIGGER ti_lsy_external_system_data_configuration
  BEFORE INSERT
  ON lsy_external_system_data_configuration
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_lsy_external_system_data_configuration
  BEFORE UPDATE
  ON lsy_external_system_data_configuration
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE lsy_external_system_data_configuration
  ADD CONSTRAINT rel_lsy_external_system_data_configuration_1
    FOREIGN KEY (external_system_configuration_id)
    REFERENCES lsy_external_system_configuration (external_system_configuration_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
