/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

CREATE TRIGGER tiu_dsy_user
  ON dsy_user
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_user SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_user as entity     INNER JOIN inserted as i ON entity.user_id = i.user_id END
go

CREATE TRIGGER tiu_lsy_user_role_def
  ON lsy_user_role_def
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_user_role_def SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_user_role_def as entity     INNER JOIN inserted as i ON entity.user_role_def_id = i.user_role_def_id END
go

CREATE TRIGGER tiu_lsy_mandant
  ON lsy_mandant
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_mandant SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_mandant as entity     INNER JOIN inserted as i ON entity.mandant_id = i.mandant_id END
go

CREATE TRIGGER tiu_dsy_user_role
  ON dsy_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_user_role SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_user_role as entity     INNER JOIN inserted as i ON entity.user_role_id = i.user_role_id END
go

CREATE TRIGGER tiu_dsy_dealer
  ON dsy_dealer
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_dealer SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_dealer as entity     INNER JOIN inserted as i ON entity.dealer_id = i.dealer_id END
go

CREATE TRIGGER tiu_lsy_sales_area
  ON lsy_sales_area
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_sales_area SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_sales_area as entity     INNER JOIN inserted as i ON entity.sales_area_id = i.sales_area_id END
go

CREATE TRIGGER tiu_dsy_user_sales_area
  ON dsy_user_sales_area
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_user_sales_area SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_user_sales_area as entity     INNER JOIN inserted as i ON entity.user_sales_area_id = i.user_sales_area_id END
go

CREATE TRIGGER tiu_dsy_dealer_person
  ON dsy_dealer_person
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_dealer_person SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_dealer_person as entity     INNER JOIN inserted as i ON entity.dealer_person_id = i.dealer_person_id END
go

CREATE TRIGGER tiu_dta_task_history
  ON dta_task_history
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dta_task_history SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dta_task_history as entity     INNER JOIN inserted as i ON entity.task_history_id = i.task_history_id END
go

CREATE TRIGGER tiu_lta_task_category
  ON lta_task_category
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lta_task_category SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lta_task_category as entity     INNER JOIN inserted as i ON entity.task_category_id = i.task_category_id END
go

CREATE TRIGGER tiu_dta_task
  ON dta_task
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dta_task SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dta_task as entity     INNER JOIN inserted as i ON entity.task_id = i.task_id END
go

CREATE TRIGGER tiu_dre_resource_data
  ON dre_resource_data
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dre_resource_data SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dre_resource_data as entity     INNER JOIN inserted as i ON entity.resource_data_id = i.resource_data_id END
go

CREATE TRIGGER tiu_dre_document
  ON dre_document
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dre_document SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dre_document as entity     INNER JOIN inserted as i ON entity.document_id = i.document_id END
go

CREATE TRIGGER tiu_dta_task_document_history
  ON dta_task_document_history
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dta_task_document_history SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dta_task_document_history as entity     INNER JOIN inserted as i ON entity.task_document_history_id = i.task_document_history_id END
go

CREATE TRIGGER tiu_dco_contact
  ON dco_contact
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact as entity     INNER JOIN inserted as i ON entity.contact_id = i.contact_id END
go

CREATE TRIGGER tiu_dco_contact_participant
  ON dco_contact_participant
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_participant SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_participant as entity     INNER JOIN inserted as i ON entity.contact_participant_id = i.contact_participant_id END
go

CREATE TRIGGER tiu_dsy_news
  ON dsy_news
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_news SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_news as entity     INNER JOIN inserted as i ON entity.news_id = i.news_id END
go

CREATE TRIGGER tiu_dsy_news_document
  ON dsy_news_document
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_news_document SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_news_document as entity     INNER JOIN inserted as i ON entity.news_document_id = i.news_document_id END
go

CREATE TRIGGER tiu_dsy_news_user_role
  ON dsy_news_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_news_user_role SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_news_user_role as entity     INNER JOIN inserted as i ON entity.news_user_role_id = i.news_user_role_id END
go

CREATE TRIGGER tiu_dsy_system_configuration
  ON dsy_system_configuration
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_system_configuration SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_system_configuration as entity     INNER JOIN inserted as i ON entity.system_configuration_id = i.system_configuration_id END
go

CREATE TRIGGER tiu_dco_contact_document
  ON dco_contact_document
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_document SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_document as entity     INNER JOIN inserted as i ON entity.contact_document_id = i.contact_document_id END
go

CREATE TRIGGER tiu_dco_contact_protocol
  ON dco_contact_protocol
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_protocol SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_protocol as entity     INNER JOIN inserted as i ON entity.contact_protocol_id = i.contact_protocol_id END
go

CREATE TRIGGER tiu_dsy_email
  ON dsy_email
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_email SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_email as entity     INNER JOIN inserted as i ON entity.email_id = i.email_id END
go

CREATE TRIGGER tiu_lsy_dealer_status
  ON lsy_dealer_status
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_dealer_status SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_dealer_status as entity     INNER JOIN inserted as i ON entity.dealer_status_id = i.dealer_status_id END
go

CREATE TRIGGER tiu_lsy_used_car_dealer_type
  ON lsy_used_car_dealer_type
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_used_car_dealer_type SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_used_car_dealer_type as entity     INNER JOIN inserted as i ON entity.used_car_dealer_type_id = i.used_car_dealer_type_id END
go

CREATE TRIGGER tiu_lsy_salutation
  ON lsy_salutation
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_salutation SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_salutation as entity     INNER JOIN inserted as i ON entity.salutation_id = i.salutation_id END
go

CREATE TRIGGER tiu_lsy_job
  ON lsy_job
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_job SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_job as entity     INNER JOIN inserted as i ON entity.job_id = i.job_id END
go

CREATE TRIGGER tiu_lcu_customer_origin
  ON lcu_customer_origin
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_origin SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_origin as entity     INNER JOIN inserted as i ON entity.customer_origin_id = i.customer_origin_id END
go

CREATE TRIGGER tiu_lcu_customer_origin_group
  ON lcu_customer_origin_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_origin_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_origin_group as entity     INNER JOIN inserted as i ON entity.customer_origin_group_id = i.customer_origin_group_id END
go

CREATE TRIGGER tiu_lcu_customer_interest_group
  ON lcu_customer_interest_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_interest_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_interest_group as entity     INNER JOIN inserted as i ON entity.customer_interest_group_id = i.customer_interest_group_id END
go

CREATE TRIGGER tiu_lcu_customer_interest
  ON lcu_customer_interest
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_interest SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_interest as entity     INNER JOIN inserted as i ON entity.customer_interest_id = i.customer_interest_id END
go

CREATE TRIGGER tiu_dsy_table_sequence
  ON dsy_table_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_table_sequence SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_table_sequence as entity     INNER JOIN inserted as i ON entity.sequence_name = i.sequence_name END
go

CREATE TRIGGER tiu_dcu_customer
  ON dcu_customer
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer as entity     INNER JOIN inserted as i ON entity.customer_id = i.customer_id END
go

CREATE TRIGGER tiu_dcu_customer_person
  ON dcu_customer_person
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_person SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_person as entity     INNER JOIN inserted as i ON entity.customer_person_id = i.customer_person_id END
go

CREATE TRIGGER tiu_dsy_dealer_mandant_group
  ON dsy_dealer_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_dealer_mandant_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_dealer_mandant_group as entity     INNER JOIN inserted as i ON entity.dealer_mandant_group_id = i.dealer_mandant_group_id END
go

CREATE TRIGGER tiu_dcu_customer_document
  ON dcu_customer_document
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_document SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_document as entity     INNER JOIN inserted as i ON entity.customer_document_id = i.customer_document_id END
go

CREATE TRIGGER tiu_dcu_customer_person_interest
  ON dcu_customer_person_interest
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_person_interest SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_person_interest as entity     INNER JOIN inserted as i ON entity.customer_person_interest_id = i.customer_person_interest_id END
go

CREATE TRIGGER tiu_dcu_consent_to_personal_data_processing
  ON dcu_consent_to_personal_data_processing
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_consent_to_personal_data_processing SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_consent_to_personal_data_processing as entity     INNER JOIN inserted as i ON entity.consent_to_personal_data_processing_id = i.consent_to_personal_data_processing_id END
go

CREATE TRIGGER tiu_dco_contact_category
  ON dco_contact_category
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_category SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_category as entity     INNER JOIN inserted as i ON entity.contact_category_id = i.contact_category_id END
go

CREATE TRIGGER tiu_dsy_dealer_document
  ON dsy_dealer_document
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_dealer_document SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_dealer_document as entity     INNER JOIN inserted as i ON entity.dealer_document_id = i.dealer_document_id END
go

CREATE TRIGGER tiu_dcu_customer_mandant_group
  ON dcu_customer_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_mandant_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_mandant_group as entity     INNER JOIN inserted as i ON entity.customer_mandant_group_id = i.customer_mandant_group_id END
go

CREATE TRIGGER tiu_lcu_customer_classification
  ON lcu_customer_classification
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_classification SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_classification as entity     INNER JOIN inserted as i ON entity.customer_classification_id = i.customer_classification_id END
go

CREATE TRIGGER tiu_dco_contact_mandant_group
  ON dco_contact_mandant_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_mandant_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_mandant_group as entity     INNER JOIN inserted as i ON entity.contact_mandant_group_id = i.contact_mandant_group_id END
go

CREATE TRIGGER tiu_dcu_contract
  ON dcu_contract
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_contract SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_contract as entity     INNER JOIN inserted as i ON entity.contract_id = i.contract_id END
go

CREATE TRIGGER tiu_lcu_contract_type
  ON lcu_contract_type
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_type SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_type as entity     INNER JOIN inserted as i ON entity.contract_type_id = i.contract_type_id END
go

CREATE TRIGGER tiu_lcu_contract_type_group
  ON lcu_contract_type_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_type_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_type_group as entity     INNER JOIN inserted as i ON entity.contract_type_group_id = i.contract_type_group_id END
go

CREATE TRIGGER tiu_dcu_contract_history
  ON dcu_contract_history
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_contract_history SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_contract_history as entity     INNER JOIN inserted as i ON entity.contract_history_id = i.contract_history_id END
go

CREATE TRIGGER tiu_lcu_customer_branch
  ON lcu_customer_branch
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_branch SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_branch as entity     INNER JOIN inserted as i ON entity.customer_branch_id = i.customer_branch_id END
go

CREATE TRIGGER tiu_lcu_customer_branch_group
  ON lcu_customer_branch_group
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_customer_branch_group SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_customer_branch_group as entity     INNER JOIN inserted as i ON entity.customer_branch_group_id = i.customer_branch_group_id END
go

CREATE TRIGGER tiu_lsy_financing_type
  ON lsy_financing_type
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_financing_type SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_financing_type as entity     INNER JOIN inserted as i ON entity.financing_type_id = i.financing_type_id END
go

CREATE TRIGGER tiu_lsy_financing_provider
  ON lsy_financing_provider
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_financing_provider SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_financing_provider as entity     INNER JOIN inserted as i ON entity.financing_provider_id = i.financing_provider_id END
go

CREATE TRIGGER tiu_lca_vehicle_segment
  ON lca_vehicle_segment
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lca_vehicle_segment SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lca_vehicle_segment as entity     INNER JOIN inserted as i ON entity.vehicle_segment_id = i.vehicle_segment_id END
go

CREATE TRIGGER tiu_dcu_customer_vehicle_segment
  ON dcu_customer_vehicle_segment
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_vehicle_segment SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_vehicle_segment as entity     INNER JOIN inserted as i ON entity.customer_vehicle_segment_id = i.customer_vehicle_segment_id END
go

CREATE TRIGGER tiu_dco_contact_person
  ON dco_contact_person
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dco_contact_person SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dco_contact_person as entity     INNER JOIN inserted as i ON entity.contact_person_id = i.contact_person_id END
go

CREATE TRIGGER tiu_esy_sso_user
  ON esy_sso_user
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE esy_sso_user SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM esy_sso_user as entity     INNER JOIN inserted as i ON entity.sso_user_id = i.sso_user_id END
go

CREATE TRIGGER tiu_lca_car_model
  ON lca_car_model
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lca_car_model SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lca_car_model as entity     INNER JOIN inserted as i ON entity.car_model_id = i.car_model_id END
go

CREATE TRIGGER tiu_lcu_contract_condition
  ON lcu_contract_condition
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_condition SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_condition as entity     INNER JOIN inserted as i ON entity.contract_condition_id = i.contract_condition_id END
go

CREATE TRIGGER tiu_lcu_contract_condition_car_model
  ON lcu_contract_condition_car_model
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_condition_car_model SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_condition_car_model as entity     INNER JOIN inserted as i ON entity.contract_condition_car_model_id = i.contract_condition_car_model_id END
go

CREATE TRIGGER tiu_lcu_contract_condition_car_model_bonus
  ON lcu_contract_condition_car_model_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_condition_car_model_bonus SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_condition_car_model_bonus as entity     INNER JOIN inserted as i ON entity.contract_condition_car_model_bonus_id = i.contract_condition_car_model_bonus_id END
go

CREATE TRIGGER tiu_dcu_contract_period
  ON dcu_contract_period
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_contract_period SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_contract_period as entity     INNER JOIN inserted as i ON entity.contract_period_id = i.contract_period_id END
go

CREATE TRIGGER tiu_dcu_contract_car_model_bonus
  ON dcu_contract_car_model_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_contract_car_model_bonus SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_contract_car_model_bonus as entity     INNER JOIN inserted as i ON entity.contract_car_model_bonus_id = i.contract_car_model_bonus_id END
go

CREATE TRIGGER tiu_dcu_customer_dealer_access
  ON dcu_customer_dealer_access
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_dealer_access SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_dealer_access as entity     INNER JOIN inserted as i ON entity.customer_dealer_access_id = i.customer_dealer_access_id END
go

CREATE TRIGGER tiu_lcu_contract_type_user_role
  ON lcu_contract_type_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lcu_contract_type_user_role SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lcu_contract_type_user_role as entity     INNER JOIN inserted as i ON entity.contract_type_user_role_id = i.contract_type_user_role_id END
go

CREATE TRIGGER tiu_dcu_customer_business_number_sequence
  ON dcu_customer_business_number_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_business_number_sequence SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dcu_customer_business_number_sequence as entity     INNER JOIN inserted as i ON entity.customer_business_number_sequence_id = i.customer_business_number_sequence_id END
go

CREATE TRIGGER tiu_eca_car_registration
  ON eca_car_registration
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE eca_car_registration SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM eca_car_registration as entity     INNER JOIN inserted as i ON entity.car_registration_id = i.car_registration_id END
go

CREATE TRIGGER tiu_lsy_region
  ON lsy_region
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_region SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM lsy_region as entity     INNER JOIN inserted as i ON entity.region_id = i.region_id END
go

CREATE TRIGGER tiu_dsy_region_sales_target
  ON dsy_region_sales_target
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_region_sales_target SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),   	 change_date = @current_timestamp FROM dsy_region_sales_target as entity     INNER JOIN inserted as i ON entity.region_sales_target_id = i.region_sales_target_id END
go

