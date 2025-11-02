/*
Created: 15.06.2020
Modified: 16.06.2020
Model: PSA Fleet Sales International (1.0.1.1)
Database: PostgreSQL 10
*/


-- Create foreign keys (relationships) section ------------------------------------------------- 

ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_3 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_1 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT rel_dsy_user_sales_area_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT rel_dsy_user_sales_area_2 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dre_document ADD CONSTRAINT rel_dre_document_1 FOREIGN KEY (resource_data_id) REFERENCES dre_resource_data (resource_data_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_2 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_3 FOREIGN KEY (contact_created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT rel_dsy_user_sales_area_3 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_news ADD CONSTRAINT rel_dsy_news_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_news_document ADD CONSTRAINT rel_dsy_news_document_1 FOREIGN KEY (news_id) REFERENCES dsy_news (news_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_news_document ADD CONSTRAINT rel_dsy_news_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_news_user_role ADD CONSTRAINT rel_dsy_news_user_role_1 FOREIGN KEY (news_id) REFERENCES dsy_news (news_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_news_user_role ADD CONSTRAINT rel_dsy_news_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_system_configuration ADD CONSTRAINT rel_dsy_system_configuration_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_document ADD CONSTRAINT rel_dco_contact_document_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_document ADD CONSTRAINT rel_dco_contact_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_protocol ADD CONSTRAINT rel_dco_contact_protocol_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_3 FOREIGN KEY (dealer_status_id) REFERENCES lsy_dealer_status (dealer_status_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_3 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_4 FOREIGN KEY (used_car_dealer_type_id) REFERENCES lsy_used_car_dealer_type (used_car_dealer_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_2 FOREIGN KEY (responsible_dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_3 FOREIGN KEY (preferred_kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_4 FOREIGN KEY (job_id) REFERENCES lsy_job (job_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_2 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_3 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_1 FOREIGN KEY (peugeot_dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_2 FOREIGN KEY (citroen_dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_origin ADD CONSTRAINT rel_lcu_customer_origin_1 FOREIGN KEY (customer_origin_group_id) REFERENCES lcu_customer_origin_group (customer_origin_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_4 FOREIGN KEY (customer_origin_id) REFERENCES lcu_customer_origin (customer_origin_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_5 FOREIGN KEY (master_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_document ADD CONSTRAINT rel_dcu_customer_document_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_document ADD CONSTRAINT rel_dcu_customer_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT rel_lcu_customer_interest_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_interest ADD CONSTRAINT rel_lcu_customer_interest_1 FOREIGN KEY (customer_interest_group_id) REFERENCES lcu_customer_interest_group (customer_interest_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT rel_dcu_customer_person_interest_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT rel_dcu_customer_person_interest_2 FOREIGN KEY (customer_interest_id) REFERENCES lcu_customer_interest (customer_interest_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT rel_dcu_consent_to_personal_data_processing_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT rel_dcu_consent_to_personal_data_processing_2 FOREIGN KEY (consent_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_category ADD CONSTRAINT rel_dco_contact_category_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_4 FOREIGN KEY (contact_category_id) REFERENCES dco_contact_category (contact_category_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_document ADD CONSTRAINT rel_dsy_dealer_document_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_document ADD CONSTRAINT rel_dsy_dealer_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_3 FOREIGN KEY (last_consent_to_personal_data_processing_id) REFERENCES dcu_consent_to_personal_data_processing (consent_to_personal_data_processing_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_5 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT rel_lcu_customer_origin_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_1 FOREIGN KEY (peugeot_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_2 FOREIGN KEY (citroen_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_classification ADD CONSTRAINT rel_lcu_customer_classification_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_lcu_customer_6 FOREIGN KEY (customer_classification_id) REFERENCES lcu_customer_classification (customer_classification_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_1 FOREIGN KEY (peugeot_contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_2 FOREIGN KEY (citroen_contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_5 FOREIGN KEY (main_dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_group ADD CONSTRAINT rel_lcu_contract_type_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type ADD CONSTRAINT rel_lcu_contract_type_1 FOREIGN KEY (contract_type_group_id) REFERENCES lcu_contract_type_group (contract_type_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_3 FOREIGN KEY (last_contract_history_id) REFERENCES dcu_contract_history (contract_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_2 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT rel_lcu_customer_branch_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_customer_branch ADD CONSTRAINT rel_lcu_customer_branch_1 FOREIGN KEY (customer_branch_group_id) REFERENCES lcu_customer_branch_group (customer_branch_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_7 FOREIGN KEY (customer_branch_id) REFERENCES lcu_customer_branch (customer_branch_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_lcu_customer_8 FOREIGN KEY (financing_type_id) REFERENCES lsy_financing_type (financing_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_9 FOREIGN KEY (financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT rel_lca_vehicle_segment_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT rel_dcu_customer_vehicle_segment_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT rel_dcu_customer_vehicle_segment_2 FOREIGN KEY (vehicle_segment_id) REFERENCES lca_vehicle_segment (vehicle_segment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_person ADD CONSTRAINT rel_dco_contact_person_1 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_4 FOREIGN KEY (contact_person_id) REFERENCES dco_contact_person (contact_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_financing_provider ADD CONSTRAINT rel_lsy_financing_provider_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE esy_sso_user ADD CONSTRAINT rel_esy_sso_user_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE esy_sso_user ADD CONSTRAINT rel_esy_sso_user_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_2 FOREIGN KEY (sso_user_id) REFERENCES esy_sso_user (sso_user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_10 FOREIGN KEY (customer_address_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_11 FOREIGN KEY (customer_profile_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_12 FOREIGN KEY (vehicle_profile_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_3 FOREIGN KEY (responsible_user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_4 FOREIGN KEY (follow_up_contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_4 FOREIGN KEY (contract_state_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT rel_lcu_contract_condition_car_model_bonus_1 FOREIGN KEY (contract_condition_car_model_id) REFERENCES lcu_contract_condition_car_model (contract_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_period ADD CONSTRAINT rel_dcu_contract_period_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_period ADD CONSTRAINT rel_dcu_contract_period_2 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT rel_dcu_contract_car_model_bonus_1 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT rel_dcu_contract_car_model_bonus_2 FOREIGN KEY (contract_condition_car_model_id) REFERENCES lcu_contract_condition_car_model (contract_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_13 FOREIGN KEY (last_contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT rel_dcu_customer_dealer_access_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT rel_dcu_customer_dealer_access_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT rel_lcu_contract_type_user_role_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT rel_lcu_contract_type_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_business_number_sequence ADD CONSTRAINT rel_dcu_customer_business_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_region ADD CONSTRAINT rel_lsy_region_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_2 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_region_sales_target ADD CONSTRAINT rel_dsy_region_sales_target_1 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car ADD CONSTRAINT rel_eca_external_car_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_external_system ADD CONSTRAINT rel_lsy_external_system_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_2 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_esy_external_dealer_person_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_esy_external_dealer_person_2 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_3 FOREIGN KEY (external_car_id) REFERENCES eca_external_car (external_car_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_4 FOREIGN KEY (contract_car_model_bonus_id) REFERENCES dcu_contract_car_model_bonus (contract_car_model_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_5 FOREIGN KEY (financing_type_id) REFERENCES lsy_financing_type (financing_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT rel_car_bonus_application_payment_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_2 FOREIGN KEY (performed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_7 FOREIGN KEY (car_bonus_application_export_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_number_sequence ADD CONSTRAINT rel_dca_car_bonus_application_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_14 FOREIGN KEY (email_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_4 FOREIGN KEY (email_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_system_message ADD CONSTRAINT rel_lsy_system_message_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_15 FOREIGN KEY (external_slave_customer_document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_3 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_4 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_6 FOREIGN KEY (broker_for_dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT rel_dcu_customer_customer_interest_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT rel_dcu_customer_customer_interest_2 FOREIGN KEY (customer_interest_id) REFERENCES lcu_customer_interest (customer_interest_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_selection ADD CONSTRAINT rel_dcu_customer_selection_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_1 FOREIGN KEY (customer_selection_id) REFERENCES dcu_customer_selection (customer_selection_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_3 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_selection ADD CONSTRAINT rel_dcu_customer_selection_2 FOREIGN KEY (exported_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT rel_dcu_customer_person_responsible_person_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT rel_dcu_customer_person_responsible_person_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_advertising_subsidy_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_1 FOREIGN KEY (contract_car_model_bonus_id) REFERENCES dcu_contract_car_model_bonus (contract_car_model_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_2 FOREIGN KEY (contract_advertising_subsidy_id) REFERENCES dcu_contract_advertising_subsidy (contract_advertising_subsidy_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_2 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT rel_lcu_contract_condition_volume_bonus_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_3 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_4 FOREIGN KEY (password_sent_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT rel_dcu_contract_employee_certificate_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT rel_dcu_contract_employee_certificate_2 FOREIGN KEY (generated_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT rel_dsy_system_contact_person_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT rel_dsy_system_contact_person_2 FOREIGN KEY (photo_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_log ADD CONSTRAINT rel_dca_car_bonus_application_log_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT rel_lcu_contract_condition_special_bonus_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT rel_dca_car_bonus_application_special_bonus_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT rel_dca_car_bonus_application_special_bonus_2 FOREIGN KEY (contract_condition_special_bonus_id) REFERENCES lcu_contract_condition_special_bonus (contract_condition_special_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_8 FOREIGN KEY (special_bonus_export_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_3 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT rel_dcu_contract_special_bonus_1 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT rel_dcu_contract_special_bonus_2 FOREIGN KEY (contract_condition_special_bonus_id) REFERENCES lcu_contract_condition_special_bonus (contract_condition_special_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_7 FOREIGN KEY (kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_16 FOREIGN KEY (kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lsy_zip_sales_area ADD CONSTRAINT rel_lsy_zip_sales_area_1 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_8 FOREIGN KEY (preferred_kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_9 FOREIGN KEY (deleted_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT rel_dcu_customer_sales_target_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_attribute ADD CONSTRAINT rel_lca_car_model_attribute_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT rel_lca_car_model_set_item_1 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT rel_lca_car_model_set_item_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_2 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT rel_dca_car_model_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_5 FOREIGN KEY (consent_to_personal_data_processing_given_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT rel_lcu_contract_type_report_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT rel_lcu_contract_type_workflow_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT rel_lcu_contract_type_workflow_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT rel_eca_external_car_model_version_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_line ADD CONSTRAINT rel_eca_external_car_line_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_body ADD CONSTRAINT rel_eca_external_car_body_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_design ADD CONSTRAINT rel_eca_external_car_design_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_engine ADD CONSTRAINT rel_eca_external_car_engine_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT rel_eca_external_car_gear_box_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_country ADD CONSTRAINT rel_eca_external_car_country_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT rel_eca_external_car_customer_segment_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT rel_eca_external_car_fuel_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_tax ADD CONSTRAINT rel_eca_external_car_tax_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_utilization ADD CONSTRAINT rel_eca_external_car_utilization_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_property ADD CONSTRAINT rel_eca_external_car_property_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_property_type ADD CONSTRAINT rel_eca_external_car_property_type_1 FOREIGN KEY (external_car_property_id) REFERENCES eca_external_car_property (external_car_property_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT rel_eca_external_car_model_property_value_1 FOREIGN KEY (external_car_model_version_id) REFERENCES eca_external_car_model_version (external_car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT rel_eca_external_car_model_property_value_2 FOREIGN KEY (external_car_property_type_id) REFERENCES eca_external_car_property_type (external_car_property_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_3 FOREIGN KEY (ds_dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_3 FOREIGN KEY (ds_contact_id) REFERENCES dco_contact (contact_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_3 FOREIGN KEY (ds_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_9 FOREIGN KEY (preferred_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_10 FOREIGN KEY (financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_6 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT rel_dca_car_bonus_application_fault_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE esy_external_bank_product ADD CONSTRAINT rel_esy_external_bank_product_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT rel_dca_car_bonus_application_bank_product_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT rel_dca_car_bonus_application_bank_product_2 FOREIGN KEY (external_bank_product_id) REFERENCES esy_external_bank_product (external_bank_product_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT rel_eca_external_car_lcdv_code_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_11 FOREIGN KEY (application_state_changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;




