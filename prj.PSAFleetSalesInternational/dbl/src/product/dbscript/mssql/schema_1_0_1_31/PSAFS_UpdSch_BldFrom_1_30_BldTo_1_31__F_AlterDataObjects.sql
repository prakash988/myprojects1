/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/



ALTER TABLE lcu_customer_interest_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_interest_group
  ON lcu_customer_interest_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_interest_group SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_interest_group as entity     INNER JOIN inserted as i ON entity.customer_interest_group_id = i.customer_interest_group_id END
go



ALTER TABLE dcu_customer_customer_interest ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_customer_interest
  ON dcu_customer_customer_interest
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_customer_interest SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_customer_interest as entity     INNER JOIN inserted as i ON entity.customer_customer_interest_id = i.customer_customer_interest_id END
go



ALTER TABLE dcu_customer_selection ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_selection
  ON dcu_customer_selection
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_selection SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_selection as entity     INNER JOIN inserted as i ON entity.customer_selection_id = i.customer_selection_id END
go




ALTER TABLE dcu_customer_selection_member ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go
ALTER TRIGGER tiu_dcu_customer_selection_member
  ON dcu_customer_selection_member
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_selection_member SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_selection_member as entity     INNER JOIN inserted as i ON entity.customer_selection_member_id = i.customer_selection_member_id END
go



ALTER TABLE dsy_user ALTER COLUMN create_date Datetime2(3) NULL
go
ALTER TABLE dsy_user ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_user
  ON dsy_user
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user SET change_date = CURRENT_TIMESTAMP FROM dsy_user as entity     INNER JOIN inserted as i ON entity.user_id = i.user_id END
go


ALTER TABLE lsy_user_role_def ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_user_role_def
  ON lsy_user_role_def
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_user_role_def SET change_date = CURRENT_TIMESTAMP FROM lsy_user_role_def as entity     INNER JOIN inserted as i ON entity.user_role_def_id = i.user_role_def_id END
go


ALTER TABLE lsy_mandant ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_mandant
  ON lsy_mandant
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_mandant SET change_date = CURRENT_TIMESTAMP FROM lsy_mandant as entity     INNER JOIN inserted as i ON entity.mandant_id = i.mandant_id END
go


ALTER TABLE dsy_user_role ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_user_role
  ON dsy_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_role SET change_date = CURRENT_TIMESTAMP FROM dsy_user_role as entity     INNER JOIN inserted as i ON entity.user_role_id = i.user_role_id END
go


ALTER TABLE dsy_dealer ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_dealer
  ON dsy_dealer
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_dealer SET change_date = CURRENT_TIMESTAMP FROM dsy_dealer as entity     INNER JOIN inserted as i ON entity.dealer_id = i.dealer_id END
go


ALTER TABLE lsy_sales_area ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_sales_area
  ON lsy_sales_area
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_sales_area SET change_date = CURRENT_TIMESTAMP FROM lsy_sales_area as entity     INNER JOIN inserted as i ON entity.sales_area_id = i.sales_area_id END
go


ALTER TABLE dsy_user_sales_area ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_user_sales_area
  ON dsy_user_sales_area
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_sales_area SET change_date = CURRENT_TIMESTAMP FROM dsy_user_sales_area as entity     INNER JOIN inserted as i ON entity.user_sales_area_id = i.user_sales_area_id END
go


ALTER TABLE dsy_dealer_person ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_dealer_person
  ON dsy_dealer_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_dealer_person SET change_date = CURRENT_TIMESTAMP FROM dsy_dealer_person as entity     INNER JOIN inserted as i ON entity.dealer_person_id = i.dealer_person_id END
go


ALTER TABLE dta_task_history ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dta_task_history
  ON dta_task_history
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dta_task_history SET change_date = CURRENT_TIMESTAMP FROM dta_task_history as entity     INNER JOIN inserted as i ON entity.task_history_id = i.task_history_id END
go


ALTER TABLE lta_task_category ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lta_task_category
  ON lta_task_category
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lta_task_category SET change_date = CURRENT_TIMESTAMP FROM lta_task_category as entity     INNER JOIN inserted as i ON entity.task_category_id = i.task_category_id END
go


ALTER TABLE dta_task ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dta_task
  ON dta_task
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dta_task SET change_date = CURRENT_TIMESTAMP FROM dta_task as entity     INNER JOIN inserted as i ON entity.task_id = i.task_id END
go


ALTER TABLE dre_resource_data ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dre_resource_data
  ON dre_resource_data
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dre_resource_data SET change_date = CURRENT_TIMESTAMP FROM dre_resource_data as entity     INNER JOIN inserted as i ON entity.resource_data_id = i.resource_data_id END
go


ALTER TABLE dre_document ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dre_document
  ON dre_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dre_document SET change_date = CURRENT_TIMESTAMP FROM dre_document as entity     INNER JOIN inserted as i ON entity.document_id = i.document_id END
go


ALTER TABLE dta_task_document_history ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dta_task_document_history
  ON dta_task_document_history
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dta_task_document_history SET change_date = CURRENT_TIMESTAMP FROM dta_task_document_history as entity     INNER JOIN inserted as i ON entity.task_document_history_id = i.task_document_history_id END
go


ALTER TABLE dco_contact ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact
  ON dco_contact
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact SET change_date = CURRENT_TIMESTAMP FROM dco_contact as entity     INNER JOIN inserted as i ON entity.contact_id = i.contact_id END
go


ALTER TABLE dco_contact_participant ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_participant
  ON dco_contact_participant
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_participant SET change_date = CURRENT_TIMESTAMP FROM dco_contact_participant as entity     INNER JOIN inserted as i ON entity.contact_participant_id = i.contact_participant_id END
go



ALTER TABLE dsy_news ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_news
  ON dsy_news
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_news SET change_date = CURRENT_TIMESTAMP FROM dsy_news as entity     INNER JOIN inserted as i ON entity.news_id = i.news_id END
go


ALTER TABLE dsy_news_document ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_news_document
  ON dsy_news_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_news_document SET change_date = CURRENT_TIMESTAMP FROM dsy_news_document as entity     INNER JOIN inserted as i ON entity.news_document_id = i.news_document_id END
go


ALTER TABLE dsy_news_user_role ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_news_user_role
  ON dsy_news_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_news_user_role SET change_date = CURRENT_TIMESTAMP FROM dsy_news_user_role as entity     INNER JOIN inserted as i ON entity.news_user_role_id = i.news_user_role_id END
go


ALTER TABLE dsy_system_configuration ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_system_configuration
  ON dsy_system_configuration
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_system_configuration SET change_date = CURRENT_TIMESTAMP FROM dsy_system_configuration as entity     INNER JOIN inserted as i ON entity.system_configuration_id = i.system_configuration_id END
go


ALTER TABLE dco_contact_document ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_document
  ON dco_contact_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_document SET change_date = CURRENT_TIMESTAMP FROM dco_contact_document as entity     INNER JOIN inserted as i ON entity.contact_document_id = i.contact_document_id END
go


ALTER TABLE dco_contact_protocol ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_protocol
  ON dco_contact_protocol
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_protocol SET change_date = CURRENT_TIMESTAMP FROM dco_contact_protocol as entity     INNER JOIN inserted as i ON entity.contact_protocol_id = i.contact_protocol_id END
go


ALTER TABLE dsy_email ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_email
  ON dsy_email
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_email SET change_date = CURRENT_TIMESTAMP FROM dsy_email as entity     INNER JOIN inserted as i ON entity.email_id = i.email_id END
go



ALTER TABLE lsy_dealer_status ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_dealer_status
  ON lsy_dealer_status
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_dealer_status SET change_date = CURRENT_TIMESTAMP FROM lsy_dealer_status as entity     INNER JOIN inserted as i ON entity.dealer_status_id = i.dealer_status_id END
go


ALTER TABLE lsy_used_car_dealer_type ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_used_car_dealer_type
  ON lsy_used_car_dealer_type
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_used_car_dealer_type SET change_date = CURRENT_TIMESTAMP FROM lsy_used_car_dealer_type as entity     INNER JOIN inserted as i ON entity.used_car_dealer_type_id = i.used_car_dealer_type_id END
go


ALTER TABLE lsy_salutation ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_salutation
  ON lsy_salutation
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_salutation SET change_date = CURRENT_TIMESTAMP FROM lsy_salutation as entity     INNER JOIN inserted as i ON entity.salutation_id = i.salutation_id END
go


ALTER TABLE lsy_job ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_job
  ON lsy_job
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_job SET change_date = CURRENT_TIMESTAMP FROM lsy_job as entity     INNER JOIN inserted as i ON entity.job_id = i.job_id END
go


ALTER TABLE lcu_customer_origin ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_origin
  ON lcu_customer_origin
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_origin SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_origin as entity     INNER JOIN inserted as i ON entity.customer_origin_id = i.customer_origin_id END
go


ALTER TABLE lcu_customer_origin_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_origin_group
  ON lcu_customer_origin_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_origin_group SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_origin_group as entity     INNER JOIN inserted as i ON entity.customer_origin_group_id = i.customer_origin_group_id END
go


ALTER TABLE lcu_customer_interest ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_interest
  ON lcu_customer_interest
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_interest SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_interest as entity     INNER JOIN inserted as i ON entity.customer_interest_id = i.customer_interest_id END
go


ALTER TABLE dsy_table_sequence ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_table_sequence
  ON dsy_table_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_table_sequence SET change_date = CURRENT_TIMESTAMP FROM dsy_table_sequence as entity     INNER JOIN inserted as i ON entity.sequence_name = i.sequence_name END
go


ALTER TABLE dcu_customer ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer
  ON dcu_customer
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer SET change_date = CURRENT_TIMESTAMP FROM dcu_customer as entity     INNER JOIN inserted as i ON entity.customer_id = i.customer_id END
go


ALTER TABLE dcu_customer_person ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_person
  ON dcu_customer_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_person SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_person as entity     INNER JOIN inserted as i ON entity.customer_person_id = i.customer_person_id END
go


ALTER TABLE dsy_dealer_mandant_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_dealer_mandant_group
  ON dsy_dealer_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_dealer_mandant_group SET change_date = CURRENT_TIMESTAMP FROM dsy_dealer_mandant_group as entity     INNER JOIN inserted as i ON entity.dealer_mandant_group_id = i.dealer_mandant_group_id END
go


ALTER TABLE dcu_customer_document ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_document
  ON dcu_customer_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_document SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_document as entity     INNER JOIN inserted as i ON entity.customer_document_id = i.customer_document_id END
go


ALTER TABLE dcu_customer_person_interest ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_person_interest
  ON dcu_customer_person_interest
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_person_interest SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_person_interest as entity     INNER JOIN inserted as i ON entity.customer_person_interest_id = i.customer_person_interest_id END
go


ALTER TABLE dcu_consent_to_personal_data_processing ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_consent_to_personal_data_processing
  ON dcu_consent_to_personal_data_processing
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_consent_to_personal_data_processing SET change_date = CURRENT_TIMESTAMP FROM dcu_consent_to_personal_data_processing as entity     INNER JOIN inserted as i ON entity.consent_to_personal_data_processing_id = i.consent_to_personal_data_processing_id END
go


ALTER TABLE dco_contact_category ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_category
  ON dco_contact_category
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_category SET change_date = CURRENT_TIMESTAMP FROM dco_contact_category as entity     INNER JOIN inserted as i ON entity.contact_category_id = i.contact_category_id END
go


ALTER TABLE dsy_dealer_document ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_dealer_document
  ON dsy_dealer_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_dealer_document SET change_date = CURRENT_TIMESTAMP FROM dsy_dealer_document as entity     INNER JOIN inserted as i ON entity.dealer_document_id = i.dealer_document_id END
go


ALTER TABLE dcu_customer_mandant_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_mandant_group
  ON dcu_customer_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_mandant_group SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_mandant_group as entity     INNER JOIN inserted as i ON entity.customer_mandant_group_id = i.customer_mandant_group_id END
go


ALTER TABLE lcu_customer_classification ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_classification
  ON lcu_customer_classification
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_classification SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_classification as entity     INNER JOIN inserted as i ON entity.customer_classification_id = i.customer_classification_id END
go


ALTER TABLE dco_contact_mandant_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_mandant_group
  ON dco_contact_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_mandant_group SET change_date = CURRENT_TIMESTAMP FROM dco_contact_mandant_group as entity     INNER JOIN inserted as i ON entity.contact_mandant_group_id = i.contact_mandant_group_id END
go


ALTER TABLE dcu_contract ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_contract
  ON dcu_contract
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract SET change_date = CURRENT_TIMESTAMP FROM dcu_contract as entity     INNER JOIN inserted as i ON entity.contract_id = i.contract_id END
go


ALTER TABLE lcu_contract_type ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_type
  ON lcu_contract_type
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_type SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_type as entity     INNER JOIN inserted as i ON entity.contract_type_id = i.contract_type_id END
go


ALTER TABLE lcu_contract_type_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_type_group
  ON lcu_contract_type_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_type_group SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_type_group as entity     INNER JOIN inserted as i ON entity.contract_type_group_id = i.contract_type_group_id END
go


ALTER TABLE dcu_contract_history ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_contract_history
  ON dcu_contract_history
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_history SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_history as entity     INNER JOIN inserted as i ON entity.contract_history_id = i.contract_history_id END
go


ALTER TABLE lcu_customer_branch ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_branch
  ON lcu_customer_branch
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_branch SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_branch as entity     INNER JOIN inserted as i ON entity.customer_branch_id = i.customer_branch_id END
go


ALTER TABLE lcu_customer_branch_group ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_customer_branch_group
  ON lcu_customer_branch_group
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_customer_branch_group SET change_date = CURRENT_TIMESTAMP FROM lcu_customer_branch_group as entity     INNER JOIN inserted as i ON entity.customer_branch_group_id = i.customer_branch_group_id END
go


ALTER TABLE lsy_financing_type ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_financing_type
  ON lsy_financing_type
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_financing_type SET change_date = CURRENT_TIMESTAMP FROM lsy_financing_type as entity     INNER JOIN inserted as i ON entity.financing_type_id = i.financing_type_id END
go


ALTER TABLE lsy_financing_provider ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_financing_provider
  ON lsy_financing_provider
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_financing_provider SET change_date = CURRENT_TIMESTAMP FROM lsy_financing_provider as entity     INNER JOIN inserted as i ON entity.financing_provider_id = i.financing_provider_id END
go


ALTER TABLE lca_vehicle_segment ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lca_vehicle_segment
  ON lca_vehicle_segment
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lca_vehicle_segment SET change_date = CURRENT_TIMESTAMP FROM lca_vehicle_segment as entity     INNER JOIN inserted as i ON entity.vehicle_segment_id = i.vehicle_segment_id END
go


ALTER TABLE dcu_customer_vehicle_segment ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_vehicle_segment
  ON dcu_customer_vehicle_segment
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_vehicle_segment SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_vehicle_segment as entity     INNER JOIN inserted as i ON entity.customer_vehicle_segment_id = i.customer_vehicle_segment_id END
go


ALTER TABLE dco_contact_person ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dco_contact_person
  ON dco_contact_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dco_contact_person SET change_date = CURRENT_TIMESTAMP FROM dco_contact_person as entity     INNER JOIN inserted as i ON entity.contact_person_id = i.contact_person_id END
go


ALTER TABLE esy_sso_user ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_esy_sso_user
  ON esy_sso_user
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_sso_user SET change_date = CURRENT_TIMESTAMP FROM esy_sso_user as entity     INNER JOIN inserted as i ON entity.sso_user_id = i.sso_user_id END
go


ALTER TABLE lca_car_model ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lca_car_model
  ON lca_car_model
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lca_car_model SET change_date = CURRENT_TIMESTAMP FROM lca_car_model as entity     INNER JOIN inserted as i ON entity.car_model_id = i.car_model_id END
go


ALTER TABLE lcu_contract_condition ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_condition
  ON lcu_contract_condition
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_condition SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_condition as entity     INNER JOIN inserted as i ON entity.contract_condition_id = i.contract_condition_id END
go


ALTER TABLE lcu_contract_condition_car_model ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_condition_car_model
  ON lcu_contract_condition_car_model
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_condition_car_model SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_condition_car_model as entity     INNER JOIN inserted as i ON entity.contract_condition_car_model_id = i.contract_condition_car_model_id END
go


ALTER TABLE lcu_contract_condition_car_model_bonus ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_condition_car_model_bonus
  ON lcu_contract_condition_car_model_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_condition_car_model_bonus SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_condition_car_model_bonus as entity     INNER JOIN inserted as i ON entity.contract_condition_car_model_bonus_id = i.contract_condition_car_model_bonus_id END
go


ALTER TABLE dcu_contract_period ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_contract_period
  ON dcu_contract_period
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_period SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_period as entity     INNER JOIN inserted as i ON entity.contract_period_id = i.contract_period_id END
go


ALTER TABLE dcu_contract_car_model_bonus ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_contract_car_model_bonus
  ON dcu_contract_car_model_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_car_model_bonus SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_car_model_bonus as entity     INNER JOIN inserted as i ON entity.contract_car_model_bonus_id = i.contract_car_model_bonus_id END
go


ALTER TABLE dcu_customer_dealer_access ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_dealer_access
  ON dcu_customer_dealer_access
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_dealer_access SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_dealer_access as entity     INNER JOIN inserted as i ON entity.customer_dealer_access_id = i.customer_dealer_access_id END
go


ALTER TABLE lcu_contract_type_user_role ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lcu_contract_type_user_role
  ON lcu_contract_type_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_type_user_role SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_type_user_role as entity     INNER JOIN inserted as i ON entity.contract_type_user_role_id = i.contract_type_user_role_id END
go


ALTER TABLE dcu_customer_business_number_sequence ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_business_number_sequence
  ON dcu_customer_business_number_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_business_number_sequence SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_business_number_sequence as entity     INNER JOIN inserted as i ON entity.customer_business_number_sequence_id = i.customer_business_number_sequence_id END
go


ALTER TABLE eca_external_car ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_eca_external_car
  ON eca_external_car
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car SET change_date = CURRENT_TIMESTAMP FROM eca_external_car as entity     INNER JOIN inserted as i ON entity.external_car_id = i.external_car_id END
go


ALTER TABLE lsy_region ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_region
  ON lsy_region
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_region SET change_date = CURRENT_TIMESTAMP FROM lsy_region as entity     INNER JOIN inserted as i ON entity.region_id = i.region_id END
go


ALTER TABLE dsy_region_sales_target ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_region_sales_target
  ON dsy_region_sales_target
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_region_sales_target SET change_date = CURRENT_TIMESTAMP FROM dsy_region_sales_target as entity     INNER JOIN inserted as i ON entity.region_sales_target_id = i.region_sales_target_id END
go


ALTER TABLE lsy_external_system ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_external_system
  ON lsy_external_system
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_external_system SET change_date = CURRENT_TIMESTAMP FROM lsy_external_system as entity     INNER JOIN inserted as i ON entity.external_system_id = i.external_system_id END
go


ALTER TABLE ecu_external_customer_person ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_ecu_external_customer_person
  ON ecu_external_customer_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE ecu_external_customer_person SET change_date = CURRENT_TIMESTAMP FROM ecu_external_customer_person as entity     INNER JOIN inserted as i ON entity.external_customer_person_id = i.external_customer_person_id END
go


ALTER TABLE ecu_external_customer ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_ecu_external_customer
  ON ecu_external_customer
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE ecu_external_customer SET change_date = CURRENT_TIMESTAMP FROM ecu_external_customer as entity     INNER JOIN inserted as i ON entity.external_customer_id = i.external_customer_id END
go


ALTER TABLE esy_external_dealer_person ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_esy_external_dealer_person
  ON esy_external_dealer_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_external_dealer_person SET change_date = CURRENT_TIMESTAMP FROM esy_external_dealer_person as entity     INNER JOIN inserted as i ON entity.external_dealer_person_id = i.external_dealer_person_id END
go


ALTER TABLE dca_car_bonus_application ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dca_car_bonus_application
  ON dca_car_bonus_application
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application as entity     INNER JOIN inserted as i ON entity.car_bonus_application_id = i.car_bonus_application_id END
go


ALTER TABLE dca_car_bonus_application_payment ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dca_car_bonus_application_payment
  ON dca_car_bonus_application_payment
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_payment SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_payment as entity     INNER JOIN inserted as i ON entity.car_bonus_application_payment_id = i.car_bonus_application_payment_id END
go


ALTER TABLE dsy_external_system_log ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_external_system_log
  ON dsy_external_system_log
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_external_system_log SET change_date = CURRENT_TIMESTAMP FROM dsy_external_system_log as entity     INNER JOIN inserted as i ON entity.external_system_log_id = i.external_system_log_id END
go


ALTER TABLE dca_car_bonus_application_number_sequence ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dca_car_bonus_application_number_sequence
  ON dca_car_bonus_application_number_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_number_sequence SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_number_sequence as entity     INNER JOIN inserted as i ON entity.car_bonus_application_number_sequence_id = i.car_bonus_application_number_sequence_id END
go


ALTER TABLE dcu_customer_opt_in_email ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_opt_in_email
  ON dcu_customer_opt_in_email
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_opt_in_email SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_opt_in_email as entity     INNER JOIN inserted as i ON entity.customer_opt_in_email_id = i.customer_opt_in_email_id END
go


ALTER TABLE dcu_customer_person_opt_in_email ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dcu_customer_person_opt_in_email
  ON dcu_customer_person_opt_in_email
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_person_opt_in_email SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_person_opt_in_email as entity     INNER JOIN inserted as i ON entity.customer_person_opt_in_email_id = i.customer_person_opt_in_email_id END
go


ALTER TABLE lsy_system_message ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_lsy_system_message
  ON lsy_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_system_message SET change_date = CURRENT_TIMESTAMP FROM lsy_system_message as entity     INNER JOIN inserted as i ON entity.system_message_id = i.system_message_id END
go


ALTER TABLE dsy_user_system_message ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_user_system_message
  ON dsy_user_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_system_message SET change_date = CURRENT_TIMESTAMP FROM dsy_user_system_message as entity     INNER JOIN inserted as i ON entity.user_system_message_id = i.user_system_message_id END
go


ALTER TABLE dsy_user_session ADD DEFAULT CURRENT_TIMESTAMP FOR create_date
go

ALTER TRIGGER tiu_dsy_user_session
  ON dsy_user_session
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_session SET change_date = CURRENT_TIMESTAMP FROM dsy_user_session as entity     INNER JOIN inserted as i ON entity.user_session_id = i.user_session_id END
go


