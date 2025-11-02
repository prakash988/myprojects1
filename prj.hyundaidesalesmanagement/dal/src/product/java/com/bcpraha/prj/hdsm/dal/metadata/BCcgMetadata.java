package com.bcpraha.prj.hdsm.dal.metadata;

/**
 * <p>
 * Title: {@link BCcgMetadata}
 * </p>
 * <p>
 * Description: Metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision: 4655 $
 */

public final class BCcgMetadata {

	public static final String SCHEMA_VERSION = "1.0.0.0";

	/**
	 * Constructs {@link BCcgMetadata}
	 */
	private BCcgMetadata() {
	}

	/* ** GENERATED CODE FROM THE TOAD DATA MODELER ***/

	public static final class DSY_USER_ENTITY {

		public static final String ENTITY_NAME = "dsy_user";

		public static final String SEQUENCE_NAME = "s_dsy_user";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String LOGIN_NAME_FIELD_NAME = "login_name";
		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final String PASSWORD_FIELD_NAME = "password";
		public static final int PASSWORD_LENGTH = 50;
		public static final boolean PASSWORD_NULLABLE = false;

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "visible";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = true;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_USER_ROLE_DEF_ENTITY {

		public static final String ENTITY_NAME = "lsy_user_role_def";

		public static final String SEQUENCE_NAME = "s_lsy_user_role_def";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "user_role_def_id";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String USER_ROLE_CODE_FIELD_NAME = "user_role_code";
		public static final int USER_ROLE_CODE_LENGTH = 30;
		public static final boolean USER_ROLE_CODE_NULLABLE = false;

		public static final String USER_ROLE_NAME_FIELD_NAME = "user_role_name";
		public static final int USER_ROLE_NAME_LENGTH = 50;
		public static final boolean USER_ROLE_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_role";

		public static final String SEQUENCE_NAME = "s_dsy_user_role";

		public static final String USER_ROLE_ID_FIELD_NAME = "user_role_id";
		public static final boolean USER_ROLE_ID_NULLABLE = false;
		public static final String USER_ROLE_ID_ROOT_PRIMARY_KEY = "dsy_user_role.user_role_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "user_role_def_id";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_DEALER_ENTITY {

		public static final String ENTITY_NAME = "dsy_dealer";

		public static final String SEQUENCE_NAME = "s_dsy_dealer";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";
		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = true;

		public static final String STREET_FIELD_NAME = "street";
		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";
		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = true;

		public static final String CITY_FIELD_NAME = "city";
		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final String ZIP_FIELD_NAME = "zip";
		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String FAX_FIELD_NAME = "fax";
		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final String MOBILE_FIELD_NAME = "mobile";
		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String WWW_FIELD_NAME = "www";
		public static final int WWW_LENGTH = 200;
		public static final boolean WWW_NULLABLE = true;

		public static final String DISTRICT_ID_FIELD_NAME = "district_id";
		public static final boolean DISTRICT_ID_NULLABLE = true;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "lsy_district.district_id";

		public static final String MAIN_DEALER_ID_FIELD_NAME = "main_dealer_id";
		public static final boolean MAIN_DEALER_ID_NULLABLE = true;
		public static final String MAIN_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_DISTRICT_ENTITY {

		public static final String ENTITY_NAME = "lsy_district";

		public static final String SEQUENCE_NAME = "s_lsy_district";

		public static final String DISTRICT_ID_FIELD_NAME = "district_id";
		public static final boolean DISTRICT_ID_NULLABLE = false;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "lsy_district.district_id";

		public static final String REGION_ID_FIELD_NAME = "region_id";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "lsy_region.region_id";

		public static final String DISTRICT_CODE_FIELD_NAME = "district_code";
		public static final int DISTRICT_CODE_LENGTH = 30;
		public static final boolean DISTRICT_CODE_NULLABLE = false;

		public static final String DISTRICT_NAME_FIELD_NAME = "district_name";
		public static final int DISTRICT_NAME_LENGTH = 50;
		public static final boolean DISTRICT_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_DISTRICT_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_district";

		public static final String SEQUENCE_NAME = "s_dsy_user_district";

		public static final String USER_DISTRICT_ID_FIELD_NAME = "user_district_id";
		public static final boolean USER_DISTRICT_ID_NULLABLE = false;
		public static final String USER_DISTRICT_ID_ROOT_PRIMARY_KEY = "dsy_user_district.user_district_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String DISTRICT_ID_FIELD_NAME = "district_id";
		public static final boolean DISTRICT_ID_NULLABLE = false;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "lsy_district.district_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DRE_RESOURCE_DATA_ENTITY {

		public static final String ENTITY_NAME = "dre_resource_data";

		public static final String SEQUENCE_NAME = "s_dre_resource_data";

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "resource_data_id";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "dre_resource_data.resource_data_id";

		public static final String BIN_RESOURCE_DATA_FIELD_NAME = "bin_resource_data";
		public static final boolean BIN_RESOURCE_DATA_NULLABLE = true;

		public static final String TEXT_RESOURCE_DATA_FIELD_NAME = "text_resource_data";
		public static final boolean TEXT_RESOURCE_DATA_NULLABLE = true;

		public static final String RESOURCE_DATA_FORMAT_TYPE_FIELD_NAME = "resource_data_format_type";
		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 1;
		public static final boolean RESOURCE_DATA_FORMAT_TYPE_NULLABLE = false;

		public static final String DATA_SIZE_FIELD_NAME = "data_size";
		public static final boolean DATA_SIZE_NULLABLE = false;

		public static final String STORED_DATA_SIZE_FIELD_NAME = "stored_data_size";
		public static final boolean STORED_DATA_SIZE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DRE_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "dre_document";

		public static final String SEQUENCE_NAME = "s_dre_document";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String NAME_FIELD_NAME = "name";
		public static final int NAME_LENGTH = 100;
		public static final boolean NAME_NULLABLE = false;

		public static final String FILENAME_FIELD_NAME = "filename";
		public static final int FILENAME_LENGTH = 255;
		public static final boolean FILENAME_NULLABLE = false;

		public static final String COMMENT_FIELD_NAME = "comment";
		public static final boolean COMMENT_NULLABLE = true;

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "resource_data_id";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "dre_resource_data.resource_data_id";

		public static final String TEMPORAL_FIELD_NAME = "temporal";
		public static final boolean TEMPORAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_EMAIL_ENTITY {

		public static final String ENTITY_NAME = "dsy_email";

		public static final String SEQUENCE_NAME = "s_dsy_email";

		public static final String EMAIL_ID_FIELD_NAME = "email_id";
		public static final boolean EMAIL_ID_NULLABLE = false;
		public static final String EMAIL_ID_ROOT_PRIMARY_KEY = "dsy_email.email_id";

		public static final String EMAIL_FROM_FIELD_NAME = "email_from";
		public static final int EMAIL_FROM_LENGTH = 300;
		public static final boolean EMAIL_FROM_NULLABLE = false;

		public static final String EMAIL_TO_FIELD_NAME = "email_to";
		public static final int EMAIL_TO_LENGTH = 300;
		public static final boolean EMAIL_TO_NULLABLE = false;

		public static final String EMAIL_CC_FIELD_NAME = "email_cc";
		public static final int EMAIL_CC_LENGTH = 300;
		public static final boolean EMAIL_CC_NULLABLE = true;

		public static final String EMAIL_BCC_FIELD_NAME = "email_bcc";
		public static final int EMAIL_BCC_LENGTH = 300;
		public static final boolean EMAIL_BCC_NULLABLE = true;

		public static final String SUBJECT_FIELD_NAME = "subject";
		public static final int SUBJECT_LENGTH = 300;
		public static final boolean SUBJECT_NULLABLE = false;

		public static final String BODY_FIELD_NAME = "body";
		public static final boolean BODY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_TABLE_SEQUENCE_ENTITY {

		public static final String ENTITY_NAME = "dsy_table_sequence";

		public static final String SEQUENCE_NAME = "s_dsy_table_sequence";

		public static final String SEQUENCE_NAME_FIELD_NAME = "sequence_name";
		public static final int SEQUENCE_NAME_LENGTH = 100;
		public static final boolean SEQUENCE_NAME_NULLABLE = false;
		public static final String SEQUENCE_NAME_ROOT_PRIMARY_KEY = "dsy_table_sequence.sequence_name";

		public static final String SEQUENCE_VALUE_FIELD_NAME = "sequence_value";
		public static final boolean SEQUENCE_VALUE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESY_SSO_USER_ENTITY {

		public static final String ENTITY_NAME = "esy_sso_user";

		public static final String SEQUENCE_NAME = "s_esy_sso_user";

		public static final String SSO_USER_ID_FIELD_NAME = "sso_user_id";
		public static final boolean SSO_USER_ID_NULLABLE = false;
		public static final String SSO_USER_ID_ROOT_PRIMARY_KEY = "esy_sso_user.sso_user_id";

		public static final String SSO_USER_IDENT_FIELD_NAME = "sso_user_ident";
		public static final int SSO_USER_IDENT_LENGTH = 30;
		public static final boolean SSO_USER_IDENT_NULLABLE = false;

		public static final String SSO_USER_NAME_FIELD_NAME = "sso_user_name";
		public static final int SSO_USER_NAME_LENGTH = 30;
		public static final boolean SSO_USER_NAME_NULLABLE = false;

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = true;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String POSITION_CODE_FIELD_NAME = "position_code";
		public static final int POSITION_CODE_LENGTH = 30;
		public static final boolean POSITION_CODE_NULLABLE = true;

		public static final String POSITION_NAME_FIELD_NAME = "position_name";
		public static final int POSITION_NAME_LENGTH = 50;
		public static final boolean POSITION_NAME_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String SSO_USER_CREATED_AT_FIELD_NAME = "sso_user_created_at";
		public static final boolean SSO_USER_CREATED_AT_NULLABLE = true;

		public static final String SSO_USER_CHANGED_AT_FIELD_NAME = "sso_user_changed_at";
		public static final boolean SSO_USER_CHANGED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_REGION_ENTITY {

		public static final String ENTITY_NAME = "lsy_region";

		public static final String SEQUENCE_NAME = "s_lsy_region";

		public static final String REGION_ID_FIELD_NAME = "region_id";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "lsy_region.region_id";

		public static final String REGION_CODE_FIELD_NAME = "region_code";
		public static final int REGION_CODE_LENGTH = 30;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final String REGION_NAME_FIELD_NAME = "region_name";
		public static final int REGION_NAME_LENGTH = 50;
		public static final boolean REGION_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_EXTERNAL_SYSTEM_ENTITY {

		public static final String ENTITY_NAME = "lsy_external_system";

		public static final String SEQUENCE_NAME = "s_lsy_external_system";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "lsy_external_system.external_system_id";

		public static final String EXTERNAL_SYSTEM_CODE_FIELD_NAME = "external_system_code";
		public static final int EXTERNAL_SYSTEM_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_SYSTEM_CODE_NULLABLE = false;

		public static final String EXTERNAL_SYSTEM_NAME_FIELD_NAME = "external_system_name";
		public static final int EXTERNAL_SYSTEM_NAME_LENGTH = 50;
		public static final boolean EXTERNAL_SYSTEM_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_EXTERNAL_SYSTEM_LOG_ENTITY {

		public static final String ENTITY_NAME = "dsy_external_system_log";

		public static final String SEQUENCE_NAME = "s_dsy_external_system_log";

		public static final String EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME = "external_system_log_id";
		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY = "dsy_external_system_log.external_system_log_id";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "lsy_external_system.external_system_id";

		public static final String OPERATION_TYPE_FIELD_NAME = "operation_type";
		public static final int OPERATION_TYPE_LENGTH = 1;
		public static final boolean OPERATION_TYPE_NULLABLE = false;

		public static final String PERFORMED_BY_FIELD_NAME = "performed_by";
		public static final boolean PERFORMED_BY_NULLABLE = false;
		public static final String PERFORMED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String PERFORMED_AT_FIELD_NAME = "performed_at";
		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final String PROCESSED_RECORD_COUNT_FIELD_NAME = "processed_record_count";
		public static final boolean PROCESSED_RECORD_COUNT_NULLABLE = true;

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_SYSTEM_MESSAGE_ENTITY {

		public static final String ENTITY_NAME = "lsy_system_message";

		public static final String SEQUENCE_NAME = "s_lsy_system_message";

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "system_message_id";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "lsy_system_message.system_message_id";

		public static final String SYSTEM_MESSAGE_CODE_FIELD_NAME = "system_message_code";
		public static final int SYSTEM_MESSAGE_CODE_LENGTH = 30;
		public static final boolean SYSTEM_MESSAGE_CODE_NULLABLE = false;

		public static final String SYSTEM_MESSAGE_TYPE_FIELD_NAME = "system_message_type";
		public static final int SYSTEM_MESSAGE_TYPE_LENGTH = 1;
		public static final boolean SYSTEM_MESSAGE_TYPE_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_SYSTEM_MESSAGE_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_system_message";

		public static final String SEQUENCE_NAME = "s_dsy_user_system_message";

		public static final String USER_SYSTEM_MESSAGE_ID_FIELD_NAME = "user_system_message_id";
		public static final boolean USER_SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String USER_SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "dsy_user_system_message.user_system_message_id";

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "system_message_id";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "lsy_system_message.system_message_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CONFIRMED_AT_FIELD_NAME = "confirmed_at";
		public static final boolean CONFIRMED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_SESSION_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_session";

		public static final String SEQUENCE_NAME = "s_dsy_user_session";

		public static final String USER_SESSION_ID_FIELD_NAME = "user_session_id";
		public static final boolean USER_SESSION_ID_NULLABLE = false;
		public static final String USER_SESSION_ID_ROOT_PRIMARY_KEY = "dsy_user_session.user_session_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "user_role_def_id";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = true;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String LOGIN_DATE_FIELD_NAME = "login_date";
		public static final boolean LOGIN_DATE_NULLABLE = false;

		public static final String LAST_ACTIVITY_AT_FIELD_NAME = "last_activity_at";
		public static final boolean LAST_ACTIVITY_AT_NULLABLE = false;

		public static final String LOGOUT_DATE_FIELD_NAME = "logout_date";
		public static final boolean LOGOUT_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "lsy_system_message_user_role";

		public static final String SEQUENCE_NAME = "s_lsy_system_message_user_role";

		public static final String SYSTEM_MESSAGE_USER_ROLE_ID_FIELD_NAME = "system_message_user_role_id";
		public static final boolean SYSTEM_MESSAGE_USER_ROLE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_USER_ROLE_ID_ROOT_PRIMARY_KEY = "lsy_system_message_user_role.system_message_user_role_id";

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "system_message_id";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "lsy_system_message.system_message_id";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "user_role_def_id";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_REGION_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_region";

		public static final String SEQUENCE_NAME = "s_dsy_user_region";

		public static final String USER_REGION_ID_FIELD_NAME = "user_region_id";
		public static final boolean USER_REGION_ID_NULLABLE = false;
		public static final String USER_REGION_ID_ROOT_PRIMARY_KEY = "dsy_user_region.user_region_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String REGION_ID_FIELD_NAME = "region_id";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "lsy_region.region_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESY_SSO_USER_ROLE_DEF_ENTITY {

		public static final String ENTITY_NAME = "esy_sso_user_role_def";

		public static final String SEQUENCE_NAME = "s_esy_sso_user_role_def";

		public static final String SSO_USER_ROLE_DEF_ID_FIELD_NAME = "sso_user_role_def_id";
		public static final boolean SSO_USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String SSO_USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "esy_sso_user_role_def.sso_user_role_def_id";

		public static final String USER_ROLE_CODE_FIELD_NAME = "user_role_code";
		public static final int USER_ROLE_CODE_LENGTH = 30;
		public static final boolean USER_ROLE_CODE_NULLABLE = false;

		public static final String USER_ROLE_NAME_FIELD_NAME = "user_role_name";
		public static final int USER_ROLE_NAME_LENGTH = 50;
		public static final boolean USER_ROLE_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESY_SSO_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "esy_sso_user_role";

		public static final String SEQUENCE_NAME = "s_esy_sso_user_role";

		public static final String SSO_USER_ROLE_ID_FIELD_NAME = "sso_user_role_id";
		public static final boolean SSO_USER_ROLE_ID_NULLABLE = false;
		public static final String SSO_USER_ROLE_ID_ROOT_PRIMARY_KEY = "esy_sso_user_role.sso_user_role_id";

		public static final String SSO_USER_ID_FIELD_NAME = "sso_user_id";
		public static final boolean SSO_USER_ID_NULLABLE = false;
		public static final String SSO_USER_ID_ROOT_PRIMARY_KEY = "esy_sso_user.sso_user_id";

		public static final String SSO_USER_ROLE_DEF_ID_FIELD_NAME = "sso_user_role_def_id";
		public static final boolean SSO_USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String SSO_USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "esy_sso_user_role_def.sso_user_role_def_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class V_USER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_user_for_grid";

		public static final String USER_ID_FIELD_NAME = "user_id";

		public static final String SSO_USER_IDENT_FIELD_NAME = "sso_user_ident";

		public static final String SSO_USER_NAME_FIELD_NAME = "sso_user_name";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";

		public static final String LAST_NAME_FIELD_NAME = "last_name";

		public static final String SSO_USER_CREATED_AT_FIELD_NAME = "sso_user_created_at";

		public static final String SSO_USER_CHANGED_AT_FIELD_NAME = "sso_user_changed_at";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String DEALER_CITY_FIELD_NAME = "dealer_city";

		public static final String DEALER_TYPE_NAME_FIELD_NAME = "dealer_type_name";

		public static final String IS_DEALER_ACTIVE_FIELD_NAME = "is_dealer_active";

		public static final String MAIN_DEALER_NUMBER_FIELD_NAME = "main_dealer_number";

		public static final String MAIN_DEALER_NAME_FIELD_NAME = "main_dealer_name";

		public static final String EMAIL_FIELD_NAME = "email";

		public static final String PHONE_FIELD_NAME = "phone";

		public static final String POSITION_NAME_FIELD_NAME = "position_name";

		public static final String SSO_USER_ROLES_FIELD_NAME = "sso_user_roles";

		public static final String USER_ROLES_FIELD_NAME = "user_roles";

		public static final String DISTRICTS_FIELD_NAME = "districts";

		public static final String REGIONS_FIELD_NAME = "regions";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "changed_by_user_name";

		public static final String LAST_LOGIN_AT_FIELD_NAME = "last_login_at";


	}

	/* ** END OF GENERATED CODE ***/

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
