package com.bcpraha.prj.psafs.bl.common.to.metadata;

/**
 * <p>
 * Title: {@link BCcgTOConstraintMetadata}
 * </p>
 * <p>
 * Description: TO constraint metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 27.2.2013 21:55:00
 */
public final class BCcgTOConstraintMetadata {

	/**
	 * Constructs {@link BCcgTOConstraintMetadata}
	 */
	private BCcgTOConstraintMetadata() {
	}

	/* ** GENERATED CODE FROM THE TOAD DATA MODELER ** */

	public static final class DSY_USER_ENTITY {

		public static final boolean USER_ID_NULLABLE = false;

		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final int PASSWORD_LENGTH = 100;
		public static final boolean PASSWORD_NULLABLE = false;

		public static final int PASSWORD_ENCRYPTION_TYPE_LENGTH = 1;
		public static final boolean PASSWORD_ENCRYPTION_TYPE_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CONTACT_DOCUMENTATION_MAX_DAYS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_USER_ROLE_DEF_ENTITY {

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final int USER_ROLE_CODE_LENGTH = 30;
		public static final boolean USER_ROLE_CODE_NULLABLE = false;

		public static final int USER_ROLE_NAME_LENGTH = 50;
		public static final boolean USER_ROLE_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_MANDANT_ENTITY {

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int MANDANT_CODE_LENGTH = 30;
		public static final boolean MANDANT_CODE_NULLABLE = false;

		public static final int MANDANT_NAME_LENGTH = 50;
		public static final boolean MANDANT_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_ENTITY {

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_ENTITY {

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final int RRDI_NUMBER_LENGTH = 10;
		public static final boolean RRDI_NUMBER_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = true;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int WWW_LENGTH = 200;
		public static final boolean WWW_NULLABLE = true;

		public static final boolean DEALER_STATUS_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean PREFERRED_SALES_AREA_ID_NULLABLE = true;

		public static final boolean KAM_SALES_AREA_ID_NULLABLE = true;

		public static final boolean PREFERRED_KAM_SALES_AREA_ID_NULLABLE = true;

		public static final boolean USED_CAR_DEALER_TYPE_ID_NULLABLE = true;

		public static final boolean MAIN_DEALER_ID_NULLABLE = true;

		public static final boolean BROKER_FOR_DEALER_ID_NULLABLE = true;

		public static final boolean IS_MANDANT_DEALER_NULLABLE = false;

		public static final boolean IS_OWNED_BY_MANDANT_NULLABLE = false;

		public static final boolean SALES_CONTRACT_NULLABLE = false;

		public static final boolean SERVICE_CONTRACT_NULLABLE = false;

		public static final boolean SPARE_PARTS_SALES_CONTRACT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALES_AREA_ENTITY {

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final int SALES_AREA_CODE_LENGTH = 30;
		public static final boolean SALES_AREA_CODE_NULLABLE = false;

		public static final int SALES_AREA_NAME_LENGTH = 50;
		public static final boolean SALES_AREA_NAME_NULLABLE = false;

		public static final boolean IS_KAM_SALES_AREA_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SALES_AREA_ENTITY {

		public static final boolean USER_SALES_AREA_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int RESPONSIBILITY_TYPE_LENGTH = 1;
		public static final boolean RESPONSIBILITY_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PERSON_ENTITY {

		public static final boolean DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean SSO_USER_ID_NULLABLE = true;

		public static final boolean SALUTATION_ID_NULLABLE = true;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final boolean JOB_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DTA_TASK_HISTORY_ENTITY {

		public static final boolean TASK_HISTORY_ID_NULLABLE = false;

		public static final boolean TASK_ID_NULLABLE = false;

		public static final boolean DEADLINE_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = true;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LTA_TASK_CATEGORY_ENTITY {

		public static final boolean TASK_CATEGORY_ID_NULLABLE = false;

		public static final int TASK_CATEGORY_NAME_LENGTH = 50;
		public static final boolean TASK_CATEGORY_NAME_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DTA_TASK_ENTITY {

		public static final boolean TASK_ID_NULLABLE = false;

		public static final boolean LAST_TASK_HISTORY_ID_NULLABLE = true;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean TASK_CATEGORY_ID_NULLABLE = false;

		public static final boolean SERIAL_ACTION_ID_NULLABLE = true;

		public static final boolean TASK_CREATED_BY_NULLABLE = false;

		public static final boolean TASK_CREATED_AT_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESOURCE_DATA_ENTITY {

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean BIN_RESOURCE_DATA_NULLABLE = true;

		public static final boolean TEXT_RESOURCE_DATA_NULLABLE = true;

		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 1;
		public static final boolean RESOURCE_DATA_FORMAT_TYPE_NULLABLE = false;

		public static final boolean DATA_SIZE_NULLABLE = false;

		public static final boolean STORED_DATA_SIZE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_DOCUMENT_ENTITY {

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final int NAME_LENGTH = 100;
		public static final boolean NAME_NULLABLE = false;

		public static final int FILENAME_LENGTH = 255;
		public static final boolean FILENAME_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean TEMPORAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DTA_TASK_DOCUMENT_HISTORY_ENTITY {

		public static final boolean TASK_DOCUMENT_HISTORY_ID_NULLABLE = false;

		public static final boolean TASK_HISTORY_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_ENTITY {

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final int CONTACT_STATE_LENGTH = 1;
		public static final boolean CONTACT_STATE_NULLABLE = false;

		public static final int CONTACT_TYPE_LENGTH = 1;
		public static final boolean CONTACT_TYPE_NULLABLE = false;

		public static final boolean CONTACT_CATEGORY_ID_NULLABLE = false;

		public static final boolean CONTACT_START_DATE_NULLABLE = false;

		public static final boolean CONTACT_END_DATE_NULLABLE = true;

		public static final boolean CONTACT_CREATED_BY_NULLABLE = false;

		public static final boolean CONTACT_CREATED_AT_NULLABLE = false;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = false;

		public static final boolean IS_CONFIDENTIAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PARTICIPANT_ENTITY {

		public static final boolean CONTACT_PARTICIPANT_ID_NULLABLE = false;

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final boolean DEALER_PERSON_ID_NULLABLE = true;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = true;

		public static final boolean CONTACT_PERSON_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_NEWS_ENTITY {

		public static final boolean NEWS_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_NEWS_DOCUMENT_ENTITY {

		public static final boolean NEWS_DOCUMENT_ID_NULLABLE = false;

		public static final boolean NEWS_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_NEWS_USER_ROLE_ENTITY {

		public static final boolean NEWS_USER_ROLE_ID_NULLABLE = false;

		public static final boolean NEWS_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYSTEM_CONFIGURATION_ENTITY {

		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE = false;

		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CONTRACT_TOTAL_VEHICLE_COUNT_NULLABLE = false;

		public static final boolean USAGE_OF_EXPIRED_CUSTOMER_CONTRACT_IN_DAYS_NULLABLE = false;

		public static final boolean OPT_IN_EMAIL_RESPONSE_IN_DAYS_NULLABLE = false;

		public static final boolean MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_IN_DAYS_NULLABLE = false;

		public static final boolean MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_WARNING_NULLABLE = false;

		public static final boolean MAX_DIFF_BETWEEN_NEW_APPLICATION_AND_MISSING_EXTERNAL_CAR_IN_DAYS_NULLABLE = false;

		public static final boolean MIN_DIFF_BETWEEN_EXTERNAL_CAR_FIRST_REGISTRATION_DATE_AND_APPLICATION_EXPORT_IN_DAYS_NULLABLE = false;

		public static final boolean MAX_APPLICATION_SALES_CONTRACT_DATE_NULLABLE = true;

		public static final boolean ADVERTISING_SUBSIDY_EXPORT_SINCE_NULLABLE = false;

		public static final boolean PROFLEETS_CONTRACT_EXPORT_SINCE_NULLABLE = false;

		public static final boolean PROFLEETS_APPLICATION_EXPORT_SINCE_NULLABLE = false;

		public static final boolean PROFLEETS_CONTRACT_EXPORT_UNTIL_NULLABLE = true;

		public static final boolean PROFLEETS_APPLICATION_EXPORT_UNTIL_NULLABLE = true;

		public static final boolean CUSTOMER_CONTRACT_PERIOD_SPLIT_REQUIRED_SINCE_NULLABLE = false;

		public static final boolean LAST_DIALOG_IMPORT_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_DOCUMENT_ENTITY {

		public static final boolean CONTACT_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PROTOCOL_ENTITY {

		public static final boolean CONTACT_PROTOCOL_ID_NULLABLE = false;

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final int DECISION_LENGTH = 500;
		public static final boolean DECISION_NULLABLE = true;

		public static final int RESPONSIBILITY_LENGTH = 500;
		public static final boolean RESPONSIBILITY_NULLABLE = true;

		public static final int DEADLINE_LENGTH = 500;
		public static final boolean DEADLINE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_ENTITY {

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final int EMAIL_FROM_LENGTH = 300;
		public static final boolean EMAIL_FROM_NULLABLE = false;

		public static final int EMAIL_TO_LENGTH = 300;
		public static final boolean EMAIL_TO_NULLABLE = false;

		public static final int EMAIL_CC_LENGTH = 300;
		public static final boolean EMAIL_CC_NULLABLE = true;

		public static final int EMAIL_BCC_LENGTH = 300;
		public static final boolean EMAIL_BCC_NULLABLE = true;

		public static final int SUBJECT_LENGTH = 300;
		public static final boolean SUBJECT_NULLABLE = false;

		public static final boolean BODY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TABLE_SEQUENCE_ENTITY {

		public static final int SEQUENCE_NAME_LENGTH = 100;
		public static final boolean SEQUENCE_NAME_NULLABLE = false;

		public static final boolean SEQUENCE_VALUE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_DEALER_STATUS_ENTITY {

		public static final boolean DEALER_STATUS_ID_NULLABLE = false;

		public static final int STATUS_CODE_LENGTH = 30;
		public static final boolean STATUS_CODE_NULLABLE = false;

		public static final int STATUS_NAME_LENGTH = 50;
		public static final boolean STATUS_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALUTATION_ENTITY {

		public static final boolean SALUTATION_ID_NULLABLE = false;

		public static final int SALUTATION_CODE_LENGTH = 30;
		public static final boolean SALUTATION_CODE_NULLABLE = false;

		public static final int SALUTATION_NAME_LENGTH = 50;
		public static final boolean SALUTATION_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_USED_CAR_DEALER_TYPE_ENTITY {

		public static final boolean USED_CAR_DEALER_TYPE_ID_NULLABLE = false;

		public static final int USED_CAR_DEALER_TYPE_CODE_LENGTH = 30;
		public static final boolean USED_CAR_DEALER_TYPE_CODE_NULLABLE = false;

		public static final int USED_CAR_DEALER_TYPE_NAME_LENGTH = 50;
		public static final boolean USED_CAR_DEALER_TYPE_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_ENTITY {

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean RESPONSIBLE_DEALER_PERSON_ID_NULLABLE = true;

		public static final boolean KAM_SALES_AREA_ID_NULLABLE = true;

		public static final boolean PREFERRED_KAM_SALES_AREA_ID_NULLABLE = true;

		public static final int BUSINESS_CUSTOMER_NUMBER_LENGTH = 10;
		public static final boolean BUSINESS_CUSTOMER_NUMBER_NULLABLE = true;

		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;
		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = true;

		public static final int CUSTOMER_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_NULLABLE = false;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int NO_EMAIL_REASON_LENGTH = 1;
		public static final boolean NO_EMAIL_REASON_NULLABLE = true;

		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final int WWW_LENGTH = 200;
		public static final boolean WWW_NULLABLE = true;

		public static final boolean IS_NEW_CUSTOMER_NULLABLE = false;

		public static final int CUSTOMER_BROKER_IDENT_LENGTH = 30;
		public static final boolean CUSTOMER_BROKER_IDENT_NULLABLE = true;

		public static final int CUSTOMER_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_TYPE_NULLABLE = false;

		public static final int CUSTOMER_BUY_PHASE_STATE_LENGTH = 1;
		public static final boolean CUSTOMER_BUY_PHASE_STATE_NULLABLE = false;

		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;

		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = true;

		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = true;

		public static final boolean EMPLOYEE_COUNT_NULLABLE = true;

		public static final boolean MASTER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE = true;

		public static final int CUSTOMER_DEALER_ACCESS_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_DEALER_ACCESS_TYPE_NULLABLE = true;

		public static final boolean PRIVATE_VEHICLE_LIFETIME_NULLABLE = true;

		public static final boolean ANNUAL_PRIVATE_VEHICLE_MILEAGE_NULLABLE = true;

		public static final boolean COMMERCIAL_VEHICLE_LIFETIME_NULLABLE = true;

		public static final boolean ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_NULLABLE = true;

		public static final boolean VEHICLE_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_NULLABLE = true;

		public static final boolean FINANCING_TYPE_ID_NULLABLE = true;

		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = true;

		public static final int FINANCING_PROVIDER_NAME_LENGTH = 100;
		public static final boolean FINANCING_PROVIDER_NAME_NULLABLE = true;

		public static final boolean CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE = true;

		public static final boolean CUSTOMER_ADDRESS_CHANGED_AT_NULLABLE = true;

		public static final boolean CUSTOMER_PROFILE_CHANGED_BY_NULLABLE = true;

		public static final boolean CUSTOMER_PROFILE_CHANGED_AT_NULLABLE = true;

		public static final boolean VEHICLE_PROFILE_CHANGED_BY_NULLABLE = true;

		public static final boolean VEHICLE_PROFILE_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_CONTRACT_ID_NULLABLE = true;

		public static final boolean MAX_CUSTOMER_USERS_NULLABLE = true;

		public static final boolean NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_JOB_ENTITY {

		public static final boolean JOB_ID_NULLABLE = false;

		public static final int JOB_CODE_LENGTH = 30;
		public static final boolean JOB_CODE_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 50;
		public static final boolean JOB_NAME_NULLABLE = false;

		public static final boolean IS_DEALER_JOB_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_ENTITY {

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean SALUTATION_ID_NULLABLE = true;

		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final int TITLE_LENGTH = 50;
		public static final boolean TITLE_NULLABLE = true;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final boolean BIRTHDAY_NULLABLE = true;

		public static final int BUSINESS_PHONE_LENGTH = 20;
		public static final boolean BUSINESS_PHONE_NULLABLE = true;

		public static final int PRIVATE_PHONE_LENGTH = 20;
		public static final boolean PRIVATE_PHONE_NULLABLE = true;

		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int NO_EMAIL_REASON_LENGTH = 1;
		public static final boolean NO_EMAIL_REASON_NULLABLE = true;

		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE = true;

		public static final boolean IS_MAIN_NULLABLE = false;

		public static final boolean IS_DRIVER_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_MANDANT_GROUP_ENTITY {

		public static final boolean DEALER_MANDANT_GROUP_ID_NULLABLE = false;

		public static final boolean PEUGEOT_DEALER_ID_NULLABLE = false;

		public static final boolean CITROEN_DEALER_ID_NULLABLE = false;

		public static final boolean DS_DEALER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_ORIGIN_ENTITY {

		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;

		public static final int CUSTOMER_ORIGIN_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_ORIGIN_CODE_NULLABLE = false;

		public static final int CUSTOMER_ORIGIN_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_ORIGIN_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_ORIGIN_GROUP_ENTITY {

		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CUSTOMER_ORIGIN_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_ORIGIN_GROUP_CODE_NULLABLE = false;

		public static final int CUSTOMER_ORIGIN_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_ORIGIN_GROUP_NAME_NULLABLE = false;

		public static final boolean IS_DEALER_GROUP_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DOCUMENT_ENTITY {

		public static final boolean CUSTOMER_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_INTEREST_GROUP_ENTITY {

		public static final boolean CUSTOMER_INTEREST_GROUP_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CUSTOMER_INTEREST_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_INTEREST_GROUP_CODE_NULLABLE = false;

		public static final int CUSTOMER_INTEREST_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_INTEREST_GROUP_NAME_NULLABLE = false;

		public static final int CUSTOMER_INTEREST_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_INTEREST_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_INTEREST_ENTITY {

		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_GROUP_ID_NULLABLE = false;

		public static final int CUSTOMER_INTEREST_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_INTEREST_CODE_NULLABLE = false;

		public static final int CUSTOMER_INTEREST_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_INTEREST_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_INTEREST_ENTITY {

		public static final boolean CUSTOMER_PERSON_INTEREST_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY {

		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean CONSENT_GIVEN_NULLABLE = true;

		public static final boolean CONSENT_CHANGED_BY_NULLABLE = false;

		public static final boolean CONSENT_CHANGED_AT_NULLABLE = false;

		public static final boolean PHONE_NOT_ALLOWED_NULLABLE = false;

		public static final boolean MOBILE_NOT_ALLOWED_NULLABLE = false;

		public static final boolean POST_NOT_ALLOWED_NULLABLE = false;

		public static final boolean EMAIL_NOT_ALLOWED_NULLABLE = false;

		public static final boolean UNDELIVERABLE_ADDRESS_NULLABLE = false;

		public static final boolean MARKET_RESEARCH_NOT_ALLOWED_NULLABLE = false;

		public static final boolean INCORRECT_ADDRESS_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_DECEASED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_CATEGORY_ENTITY {

		public static final boolean CONTACT_CATEGORY_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CONTACT_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CONTACT_CATEGORY_CODE_NULLABLE = false;

		public static final int CONTACT_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CONTACT_CATEGORY_NAME_NULLABLE = false;

		public static final boolean IS_DEALER_CATEGORY_NULLABLE = false;

		public static final boolean IS_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_DOCUMENT_ENTITY {

		public static final boolean DEALER_DOCUMENT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_MANDANT_GROUP_ENTITY {

		public static final boolean CUSTOMER_MANDANT_GROUP_ID_NULLABLE = false;

		public static final boolean PEUGEOT_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CITROEN_CUSTOMER_ID_NULLABLE = false;

		public static final boolean DS_CUSTOMER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CLASSIFICATION_ENTITY {

		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CUSTOMER_CLASSIFICATION_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CLASSIFICATION_CODE_NULLABLE = false;

		public static final int CUSTOMER_CLASSIFICATION_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CLASSIFICATION_NAME_NULLABLE = false;

		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_MANDANT_GROUP_ENTITY {

		public static final boolean CONTACT_MANDANT_GROUP_ID_NULLABLE = false;

		public static final boolean PEUGEOT_CONTACT_ID_NULLABLE = false;

		public static final boolean CITROEN_CONTACT_ID_NULLABLE = false;

		public static final boolean DS_CONTACT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_ENTITY {

		public static final boolean CONTRACT_ID_NULLABLE = false;

		public static final boolean LAST_CONTRACT_HISTORY_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean FOLLOW_UP_CONTRACT_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CERTIFICATE_SUBSIDIARIES_NULLABLE = false;

		public static final boolean CERTIFICATE_EMPLOYEE_NULLABLE = false;

		public static final boolean APPENDIX_A_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final int DEALER_NUMBER_FOR_CUSTOMER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_FOR_CUSTOMER_NULLABLE = true;

		public static final int ADVERTISING_SUBSIDY_TYPE_LENGTH = 1;
		public static final boolean ADVERTISING_SUBSIDY_TYPE_NULLABLE = true;

		public static final boolean GLOBAL_ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final boolean MAX_EMPLOYEE_CERTIFICATES_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_ENTITY {

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_GROUP_ID_NULLABLE = false;

		public static final int CONTRACT_TYPE_CODE_LENGTH = 30;
		public static final boolean CONTRACT_TYPE_CODE_NULLABLE = false;

		public static final int CONTRACT_TYPE_NAME_LENGTH = 50;
		public static final boolean CONTRACT_TYPE_NAME_NULLABLE = false;

		public static final int CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CONTRACT_USAGE_TYPE_NULLABLE = false;

		public static final int CONTRACT_BONUS_TYPE_LENGTH = 1;
		public static final boolean CONTRACT_BONUS_TYPE_NULLABLE = false;

		public static final boolean FOR_MANDANT_CUSTOMER_NULLABLE = false;

		public static final boolean FOR_NON_MANDANT_CUSTOMER_NULLABLE = false;

		public static final boolean ACTION_CODE_SUPPORTED_NULLABLE = false;

		public static final boolean ACTION_BONUS_SUPPORTED_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_NULLABLE = false;

		public static final boolean IS_CAR_COUNT_REQUIRED_PER_DEFAULT_NULLABLE = false;

		public static final boolean IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_NULLABLE = false;

		public static final boolean IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_NULLABLE = false;

		public static final boolean IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_NULLABLE = false;

		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_GROUP_ENTITY {

		public static final boolean CONTRACT_TYPE_GROUP_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CONTRACT_TYPE_GROUP_CODE_LENGTH = 30;
		public static final boolean CONTRACT_TYPE_GROUP_CODE_NULLABLE = false;

		public static final int CONTRACT_TYPE_GROUP_NAME_LENGTH = 50;
		public static final boolean CONTRACT_TYPE_GROUP_NAME_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_HISTORY_ENTITY {

		public static final boolean CONTRACT_HISTORY_ID_NULLABLE = false;

		public static final boolean CONTRACT_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final int CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CONTRACT_USAGE_TYPE_NULLABLE = false;

		public static final int CONTRACT_STATE_LENGTH = 1;
		public static final boolean CONTRACT_STATE_NULLABLE = false;

		public static final boolean CONTRACT_STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean CONTRACT_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE = true;

		public static final boolean NEW_CONTRACT_NOT_REQUIRED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BRANCH_ENTITY {

		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;

		public static final int CUSTOMER_BRANCH_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_BRANCH_CODE_NULLABLE = false;

		public static final int CUSTOMER_BRANCH_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_BRANCH_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BRANCH_GROUP_ENTITY {

		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CUSTOMER_BRANCH_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_BRANCH_GROUP_CODE_NULLABLE = false;

		public static final int CUSTOMER_BRANCH_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_BRANCH_GROUP_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_FINANCING_TYPE_ENTITY {

		public static final boolean FINANCING_TYPE_ID_NULLABLE = false;

		public static final int FINANCING_TYPE_CODE_LENGTH = 30;
		public static final boolean FINANCING_TYPE_CODE_NULLABLE = false;

		public static final int FINANCING_TYPE_NAME_LENGTH = 50;
		public static final boolean FINANCING_TYPE_NAME_NULLABLE = false;

		public static final boolean IS_FINANCING_PROVIDER_NECESSARY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_FINANCING_PROVIDER_ENTITY {

		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int FINANCING_PROVIDER_NAME_LENGTH = 100;
		public static final boolean FINANCING_PROVIDER_NAME_NULLABLE = false;

		public static final int FINANCING_PROVIDER_CONTEXT_LENGTH = 1;
		public static final boolean FINANCING_PROVIDER_CONTEXT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_VEHICLE_SEGMENT_ENTITY {

		public static final boolean VEHICLE_SEGMENT_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int VEHICLE_SEGMENT_CODE_LENGTH = 30;
		public static final boolean VEHICLE_SEGMENT_CODE_NULLABLE = false;

		public static final int VEHICLE_SEGMENT_NAME_LENGTH = 50;
		public static final boolean VEHICLE_SEGMENT_NAME_NULLABLE = false;

		public static final int VEHICLE_SEGMENT_DESCRIPTION_LENGTH = 100;
		public static final boolean VEHICLE_SEGMENT_DESCRIPTION_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_ESTIMATED_TOTAL_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY {

		public static final boolean CUSTOMER_VEHICLE_SEGMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean VEHICLE_SEGMENT_ID_NULLABLE = false;

		public static final boolean TOTAL_VEHICLE_COUNT_NULLABLE = true;

		public static final boolean MANDANT_VEHICLE_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PERSON_ENTITY {

		public static final boolean CONTACT_PERSON_ID_NULLABLE = false;

		public static final boolean SALUTATION_ID_NULLABLE = true;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_SSO_USER_ENTITY {

		public static final boolean SSO_USER_ID_NULLABLE = false;

		public static final int USER_IDENT_LENGTH = 30;
		public static final boolean USER_IDENT_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = true;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int RRDI_NUMBER_LENGTH = 10;
		public static final boolean RRDI_NUMBER_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = true;

		public static final int CAR_MODEL_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;

		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = true;

		public static final int FULL_LCDV_CODE_LENGTH = 16;
		public static final boolean FULL_LCDV_CODE_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = true;

		public static final boolean IS_SIGNIFICANT_NULLABLE = true;

		public static final boolean IS_SPECIFIC_CAR_MODEL_NULLABLE = false;

		public static final boolean IS_UPDATE_ENABLED_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_ENTITY {

		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean IS_NOT_USED_CAR_MODELS_ALLOWED_NULLABLE = false;

		public static final boolean IS_CAR_COUNT_REQUIRED_NULLABLE = false;

		public static final boolean IS_DEFAULT_BONUS_SHOWN_NULLABLE = false;

		public static final boolean IS_DEFAULT_DISCOUNT_RECOMMENDED_NULLABLE = false;

		public static final boolean RECOMMENDED_MAXIMAL_CAR_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY {

		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY {

		public static final boolean CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean DEPENDENT_VALUE_FROM_NULLABLE = false;

		public static final boolean DEPENDENT_VALUE_TO_NULLABLE = false;

		public static final boolean BONUS_NULLABLE = false;

		public static final boolean ACTION_BONUS_NULLABLE = true;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_PERIOD_ENTITY {

		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;

		public static final boolean CONTRACT_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY {

		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean BONUS_NULLABLE = true;

		public static final boolean VOLUME_BONUS_NULLABLE = true;

		public static final boolean ACTION_BONUS_NULLABLE = true;

		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final boolean BONUS_COMMENT_NULLABLE = true;

		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DEALER_ACCESS_ENTITY {

		public static final boolean CUSTOMER_DEALER_ACCESS_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_USER_ROLE_ENTITY {

		public static final boolean CONTRACT_TYPE_USER_ROLE_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY {

		public static final boolean CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int NEXT_CUSTOMER_BUSINESS_NUMBER_LENGTH = 10;
		public static final boolean NEXT_CUSTOMER_BUSINESS_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_ENTITY {

		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int ORDER_NUMBER_LENGTH = 6;
		public static final boolean ORDER_NUMBER_NULLABLE = false;

		public static final boolean ORDER_DATE_NULLABLE = true;

		public static final int PRODUCTION_ORDER_NUMBER_LENGTH = 10;
		public static final boolean PRODUCTION_ORDER_NUMBER_NULLABLE = true;

		public static final int SALES_CONTRACT_NUMBER_LENGTH = 30;
		public static final boolean SALES_CONTRACT_NUMBER_NULLABLE = true;

		public static final boolean SALES_CONTRACT_DATE_NULLABLE = true;

		public static final boolean REGISTRATION_DATE_NULLABLE = true;

		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final int CAR_LINE_CODE_LENGTH = 30;
		public static final boolean CAR_LINE_CODE_NULLABLE = true;

		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final int CAR_BODY_CODE_LENGTH = 30;
		public static final boolean CAR_BODY_CODE_NULLABLE = true;

		public static final int CAR_DESIGN_CODE_LENGTH = 30;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = true;

		public static final int CAR_ENGINE_TYPE_LENGTH = 30;
		public static final boolean CAR_ENGINE_TYPE_NULLABLE = true;

		public static final int CAR_GEAR_TYPE_LENGTH = 30;
		public static final boolean CAR_GEAR_TYPE_NULLABLE = true;

		public static final int CAR_COUNTRY_CODE_LENGTH = 30;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = true;

		public static final int CAR_CUSTOMER_SEGMENT_LENGTH = 30;
		public static final boolean CAR_CUSTOMER_SEGMENT_NULLABLE = true;

		public static final int CAR_MODEL_YEAR_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_NULLABLE = true;

		public static final int CAR_MODEL_YEAR_VERSION_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_VERSION_NULLABLE = true;

		public static final int CAR_MODEL_VERSION_LENGTH = 30;
		public static final boolean CAR_MODEL_VERSION_NULLABLE = true;

		public static final int CAR_EXTERNAL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_EXTERNAL_EQUIPMENT_NULLABLE = true;

		public static final int CAR_EXTERNAL_EQUIPMENT_NAME_LENGTH = 50;
		public static final boolean CAR_EXTERNAL_EQUIPMENT_NAME_NULLABLE = true;

		public static final int CAR_EXTERNAL_COLOUR_CODE_LENGTH = 30;
		public static final boolean CAR_EXTERNAL_COLOUR_CODE_NULLABLE = true;

		public static final int CAR_EXTERNAL_COLOUR_NAME_LENGTH = 50;
		public static final boolean CAR_EXTERNAL_COLOUR_NAME_NULLABLE = true;

		public static final int CAR_INTERNAL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_INTERNAL_EQUIPMENT_NULLABLE = true;

		public static final int CAR_INTERNAL_EQUIPMENT_NAME_LENGTH = 50;
		public static final boolean CAR_INTERNAL_EQUIPMENT_NAME_NULLABLE = true;

		public static final int CAR_INTERNAL_COLOUR_CODE_LENGTH = 30;
		public static final boolean CAR_INTERNAL_COLOUR_CODE_NULLABLE = true;

		public static final int CAR_INTERNAL_COLOUR_NAME_LENGTH = 50;
		public static final boolean CAR_INTERNAL_COLOUR_NAME_NULLABLE = true;

		public static final int CAR_LICENCE_PLATE_LENGTH = 30;
		public static final boolean CAR_LICENCE_PLATE_NULLABLE = true;

		public static final int CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE = true;

		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = true;

		public static final boolean CUSTOMER_SALUTATION_TYPE_NULLABLE = true;

		public static final int CUSTOMER_NAME_1_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_1_NULLABLE = true;

		public static final int CUSTOMER_NAME_2_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_2_NULLABLE = true;

		public static final int STREET_AND_NUMBER_LENGTH = 50;
		public static final boolean STREET_AND_NUMBER_NULLABLE = true;

		public static final int STREET_AND_NUMBER_2_LENGTH = 50;
		public static final boolean STREET_AND_NUMBER_2_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final int REGION_LENGTH = 50;
		public static final boolean REGION_NULLABLE = true;

		public static final int COUNTRY_LENGTH = 50;
		public static final boolean COUNTRY_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final boolean BIRTHDAY_NULLABLE = true;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final int DEALER_SUBSIDIARY_NUMBER_LENGTH = 10;
		public static final boolean DEALER_SUBSIDIARY_NUMBER_NULLABLE = true;

		public static final boolean IGNORE_DEALER_NULLABLE = false;

		public static final int SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean SALESMAN_NUMBER_NULLABLE = true;

		public static final boolean EXPORT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_REGION_ENTITY {

		public static final boolean REGION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int REGION_CODE_LENGTH = 30;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final int REGION_NAME_LENGTH = 50;
		public static final boolean REGION_NAME_NULLABLE = false;

		public static final boolean IS_DEALER_REGION_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_REGION_SALES_TARGET_ENTITY {

		public static final boolean REGION_SALES_TARGET_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean MONTH_NULLABLE = false;

		public static final boolean SALES_TARGET_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_EXTERNAL_SYSTEM_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int EXTERNAL_SYSTEM_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_SYSTEM_CODE_NULLABLE = false;

		public static final int EXTERNAL_SYSTEM_NAME_LENGTH = 50;
		public static final boolean EXTERNAL_SYSTEM_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final int EXTERNAL_CUSTOMER_PERSON_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_CUSTOMER_PERSON_IDENT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final int EXTERNAL_CUSTOMER_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_CUSTOMER_IDENT_NULLABLE = false;

		public static final int BUSINESS_CUSTOMER_NUMBER_LENGTH = 10;
		public static final boolean BUSINESS_CUSTOMER_NUMBER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_PERSON_ENTITY {

		public static final boolean EXTERNAL_DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean DEALER_PERSON_ID_NULLABLE = false;

		public static final int EXTERNAL_DEALER_PERSON_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_DEALER_PERSON_IDENT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final int CAR_BONUS_APPLICATION_NUMBER_LENGTH = 10;
		public static final boolean CAR_BONUS_APPLICATION_NUMBER_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final int ORDER_NUMBER_LENGTH = 6;
		public static final boolean ORDER_NUMBER_NULLABLE = false;

		public static final boolean ORDER_NUMBER_INDEX_NULLABLE = false;

		public static final boolean SALES_CONTRACT_DATE_NULLABLE = false;

		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = true;

		public static final int CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE = true;

		public static final int SHORT_VIN_LENGTH = 17;
		public static final boolean SHORT_VIN_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_ID_NULLABLE = true;

		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;

		public static final boolean DISCOUNT_NULLABLE = false;

		public static final boolean BONUS_NULLABLE = false;

		public static final int FINANCING_TYPE_LENGTH = 1;
		public static final boolean FINANCING_TYPE_NULLABLE = false;

		public static final int BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean BANK_PRODUCT_NUMBER_NULLABLE = true;

		public static final int ORIGINAL_BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean ORIGINAL_BANK_PRODUCT_NUMBER_NULLABLE = true;

		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = true;

		public static final int EMPLOYEE_CERTIFICATE_NUMBER_LENGTH = 30;
		public static final boolean EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE = true;

		public static final boolean FINANCING_TYPE_ID_NULLABLE = true;

		public static final boolean FINANCING_CONTRACT_END_DATE_NULLABLE = true;

		public static final int BUY_BACK_TYPE_LENGTH = 1;
		public static final boolean BUY_BACK_TYPE_NULLABLE = true;

		public static final int OTHER_BUY_BACK_PARTY_LENGTH = 100;
		public static final boolean OTHER_BUY_BACK_PARTY_NULLABLE = true;

		public static final boolean CAR_BONUS_APPLICATION_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean SPECIAL_BONUS_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean ADVERTISING_SUBSIDY_EXPORT_REQUIRED_NULLABLE = false;

		public static final int APPLICATION_STATE_LENGTH = 1;
		public static final boolean APPLICATION_STATE_NULLABLE = false;

		public static final boolean APPLICATION_STATE_CHANGED_BY_NULLABLE = true;

		public static final boolean APPLICATION_STATE_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_CHARGED_BACK_NULLABLE = false;

		public static final boolean DELETED_NULLABLE = false;

		public static final boolean DELETED_BY_NULLABLE = true;

		public static final boolean DELETED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_PAYMENT_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final int EXTERNAL_PAYMENT_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_PAYMENT_IDENT_NULLABLE = false;

		public static final int PAYMENT_NUMBER_LENGTH = 30;
		public static final boolean PAYMENT_NUMBER_NULLABLE = false;

		public static final int PAYMENT_TYPE_LENGTH = 1;
		public static final boolean PAYMENT_TYPE_NULLABLE = false;

		public static final boolean PAYMENT_DATE_NULLABLE = false;

		public static final boolean AMOUNT_NULLABLE = false;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final int INVOICE_NUMBER_LENGTH = 30;
		public static final boolean INVOICE_NUMBER_NULLABLE = true;

		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final boolean CAR_PRICE_NULLABLE = true;

		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final int ACTION_DESCRIPTION_LENGTH = 100;
		public static final boolean ACTION_DESCRIPTION_NULLABLE = true;

		public static final boolean EXTERNAL_PAYMENT_CREATED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EXTERNAL_SYSTEM_LOG_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final int OPERATION_TYPE_LENGTH = 1;
		public static final boolean OPERATION_TYPE_NULLABLE = false;

		public static final boolean PERFORMED_BY_NULLABLE = false;

		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final int DATA_EXPORT_TYPE_LENGTH = 10;
		public static final boolean DATA_EXPORT_TYPE_NULLABLE = true;

		public static final boolean PROCESSED_RECORD_COUNT_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int NEXT_CAR_BONUS_APPLICATION_NUMBER_LENGTH = 10;
		public static final boolean NEXT_CAR_BONUS_APPLICATION_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_OPT_IN_EMAIL_ENTITY {

		public static final boolean CUSTOMER_OPT_IN_EMAIL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final boolean SENT_BY_NULLABLE = false;

		public static final boolean SENT_AT_NULLABLE = false;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = false;

		public static final boolean RESPONSE_RECEIVED_AT_NULLABLE = true;

		public static final boolean CANCELED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY {

		public static final boolean CUSTOMER_PERSON_OPT_IN_EMAIL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final boolean SENT_BY_NULLABLE = false;

		public static final boolean SENT_AT_NULLABLE = false;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = false;

		public static final boolean RESPONSE_RECEIVED_AT_NULLABLE = true;

		public static final boolean CANCELED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SYSTEM_MESSAGE_ENTITY {

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int SYSTEM_MESSAGE_CODE_LENGTH = 30;
		public static final boolean SYSTEM_MESSAGE_CODE_NULLABLE = false;

		public static final int SYSTEM_MESSAGE_TYPE_LENGTH = 1;
		public static final boolean SYSTEM_MESSAGE_TYPE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SYSTEM_MESSAGE_ENTITY {

		public static final boolean USER_SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean CONFIRMED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SESSION_ENTITY {

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean LOGIN_DATE_NULLABLE = false;

		public static final boolean LAST_ACTIVITY_AT_NULLABLE = false;

		public static final boolean LOGOUT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_CUSTOMER_INTEREST_ENTITY {

		public static final boolean CUSTOMER_CUSTOMER_INTEREST_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SELECTION_ENTITY {

		public static final boolean CUSTOMER_SELECTION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CUSTOMER_SELECTION_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_SELECTION_NAME_NULLABLE = false;

		public static final boolean EXPORTED_BY_NULLABLE = true;

		public static final boolean EXPORTED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SELECTION_MEMBER_ENTITY {

		public static final boolean CUSTOMER_SELECTION_MEMBER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_SELECTION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = true;

		public static final boolean IS_PREFERRED_CUSTOMER_PERSON_ADDRESS_NULLABLE = false;

		public static final boolean IS_PREFERRED_CUSTOMER_PERSON_INTEREST_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY {

		public static final boolean CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY {

		public static final boolean CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE = false;

		public static final boolean CONTRACT_ID_NULLABLE = false;

		public static final boolean APPLICATION_FROM_NULLABLE = false;

		public static final boolean APPLICATION_TO_NULLABLE = false;

		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY {

		public static final boolean CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_NULLABLE = false;

		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE = false;

		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final int ADVERTISING_SUBSIDY_TYPE_LENGTH = 1;
		public static final boolean ADVERTISING_SUBSIDY_TYPE_NULLABLE = false;

		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY {

		public static final boolean CONTRACT_CONDITION_VOLUME_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;

		public static final boolean VOLUME_FROM_NULLABLE = false;

		public static final boolean VOLUME_TO_NULLABLE = false;

		public static final boolean BONUS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_USER_ENTITY {

		public static final boolean CUSTOMER_USER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean SALUTATION_ID_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = false;

		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = false;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = false;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = false;

		public static final int BUSINESS_PHONE_LENGTH = 20;
		public static final boolean BUSINESS_PHONE_NULLABLE = true;

		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final boolean PASSWORD_SENT_BY_NULLABLE = true;

		public static final boolean PASSWORD_SENT_AT_NULLABLE = true;

		public static final boolean FIRST_LOGIN_DATE_NULLABLE = true;

		public static final boolean IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_NULLABLE = false;

		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_NULLABLE = true;

		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY {

		public static final boolean CONTRACT_EMPLOYEE_CERTIFICATE_ID_NULLABLE = false;

		public static final boolean CONTRACT_ID_NULLABLE = false;

		public static final int CERTIFICATE_NUMBER_LENGTH = 30;
		public static final boolean CERTIFICATE_NUMBER_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final boolean GENERATED_BY_NULLABLE = false;

		public static final boolean GENERATED_AT_NULLABLE = false;

		public static final boolean IS_USED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYSTEM_CONTACT_PERSON_ENTITY {

		public static final boolean SYSTEM_CONTACT_PERSON_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final boolean PHOTO_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_LOG_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_LOG_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final boolean REFERENCE_DATE_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY {

		public static final boolean SYSTEM_MESSAGE_USER_ROLE_ID_NULLABLE = false;

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY {

		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;

		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = false;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final boolean IS_AVAILABLE_NULLABLE = false;

		public static final boolean IS_APPLICABLE_NULLABLE = false;

		public static final int SPECIAL_BONUS_APPLICATION_COMMENT_LENGTH = 100;
		public static final boolean SPECIAL_BONUS_APPLICATION_COMMENT_NULLABLE = true;

		public static final boolean IS_READONLY_NULLABLE = false;

		public static final boolean IS_BANK_PRODUCT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_SPECIAL_BONUS_ENTITY {

		public static final boolean CONTRACT_SPECIAL_BONUS_ID_NULLABLE = false;

		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;

		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;

		public static final boolean IS_AVAILABLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_ZIP_SALES_AREA_ENTITY {

		public static final boolean ZIP_SALES_AREA_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final int ZIP_RULE_LENGTH = 30;
		public static final boolean ZIP_RULE_NULLABLE = false;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SALES_TARGET_ENTITY {

		public static final boolean CUSTOMER_SALES_TARGET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean MONTH_NULLABLE = false;

		public static final boolean SALES_TARGET_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ATTRIBUTE_ENTITY {

		public static final boolean CAR_MODEL_ATTRIBUTE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final int ATTRIBUTE_TYPE_LENGTH = 1;
		public static final boolean ATTRIBUTE_TYPE_NULLABLE = false;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final int VALUE_LENGTH = 30;
		public static final boolean VALUE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ENTITY {

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int CAR_MODEL_SET_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_SET_CODE_NULLABLE = false;

		public static final int CAR_MODEL_SET_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_SET_NAME_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_DESCRIPTION_NULLABLE = true;

		public static final int CAR_MODEL_SET_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_SET_TYPE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ITEM_ENTITY {

		public static final boolean CAR_MODEL_SET_ITEM_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY {

		public static final boolean CAR_MODEL_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_MODEL_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_CAR_MODEL_SET_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_REPORT_ENTITY {

		public static final boolean CONTRACT_TYPE_REPORT_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final int REPORT_TYPE_LENGTH = 1;
		public static final boolean REPORT_TYPE_NULLABLE = false;

		public static final int CONTRACT_TYPE_ALIAS_LENGTH = 100;
		public static final boolean CONTRACT_TYPE_ALIAS_NULLABLE = true;

		public static final int DISCOUNT_VALUE_ALIAS_LENGTH = 50;
		public static final boolean DISCOUNT_VALUE_ALIAS_NULLABLE = true;

		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_WORKFLOW_ENTITY {

		public static final boolean CONTRACT_TYPE_WORKFLOW_ID_NULLABLE = false;

		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;

		public static final int CONTRACT_STATE_LENGTH = 1;
		public static final boolean CONTRACT_STATE_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean IS_ONLY_ONE_YEAR_CONTRACT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = false;

		public static final int CAR_LINE_CODE_LENGTH = 4;
		public static final boolean CAR_LINE_CODE_NULLABLE = false;

		public static final int CAR_BODY_CODE_LENGTH = 2;
		public static final boolean CAR_BODY_CODE_NULLABLE = false;

		public static final int CAR_DESIGN_CODE_LENGTH = 1;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = false;

		public static final int CAR_ENGINE_CODE_LENGTH = 2;
		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;

		public static final int CAR_GEAR_BOX_CODE_LENGTH = 1;
		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;

		public static final int CAR_COUNTRY_CODE_LENGTH = 2;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = false;

		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;
		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = false;

		public static final int CAR_MODEL_YEAR_CODE_LENGTH = 1;
		public static final boolean CAR_MODEL_YEAR_CODE_NULLABLE = false;

		public static final int CAR_MODEL_YEAR_VERSION_CODE_LENGTH = 1;
		public static final boolean CAR_MODEL_YEAR_VERSION_CODE_NULLABLE = false;

		public static final int CAR_MODEL_YEAR_NAME_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_NAME_NULLABLE = false;

		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;
		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;

		public static final int CAR_FUEL_CODE_LENGTH = 3;
		public static final boolean CAR_FUEL_CODE_NULLABLE = false;

		public static final int CAR_TAX_CODE_LENGTH = 2;
		public static final boolean CAR_TAX_CODE_NULLABLE = true;

		public static final int CAR_MODEL_VERSION_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_VERSION_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean IS_SIGNIFICANT_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LINE_ENTITY {

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_LINE_CODE_LENGTH = 4;
		public static final boolean CAR_LINE_CODE_NULLABLE = false;

		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_BODY_ENTITY {

		public static final boolean EXTERNAL_CAR_BODY_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_BODY_CODE_LENGTH = 2;
		public static final boolean CAR_BODY_CODE_NULLABLE = false;

		public static final int CAR_BODY_NAME_LENGTH = 50;
		public static final boolean CAR_BODY_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_DESIGN_ENTITY {

		public static final boolean EXTERNAL_CAR_DESIGN_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_DESIGN_CODE_LENGTH = 1;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = false;

		public static final int CAR_DESIGN_NAME_LENGTH = 50;
		public static final boolean CAR_DESIGN_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_ENGINE_ENTITY {

		public static final boolean EXTERNAL_CAR_ENGINE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_ENGINE_CODE_LENGTH = 2;
		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;

		public static final int CAR_ENGINE_NAME_LENGTH = 50;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY {

		public static final boolean EXTERNAL_CAR_GEAR_BOX_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_GEAR_BOX_CODE_LENGTH = 1;
		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;

		public static final int CAR_GEAR_BOX_NAME_LENGTH = 50;
		public static final boolean CAR_GEAR_BOX_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_COUNTRY_ENTITY {

		public static final boolean EXTERNAL_CAR_COUNTRY_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_COUNTRY_CODE_LENGTH = 2;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = false;

		public static final int CAR_COUNTRY_NAME_LENGTH = 50;
		public static final boolean CAR_COUNTRY_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_CUSTOMER_SEGMENT_ENTITY {

		public static final boolean EXTERNAL_CAR_CUSTOMER_SEGMENT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;
		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = false;

		public static final int CAR_CUSTOMER_SEGMENT_NAME_LENGTH = 50;
		public static final boolean CAR_CUSTOMER_SEGMENT_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_FUEL_ENTITY {

		public static final boolean EXTERNAL_CAR_FUEL_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_FUEL_CODE_LENGTH = 3;
		public static final boolean CAR_FUEL_CODE_NULLABLE = false;

		public static final int CAR_FUEL_NAME_LENGTH = 50;
		public static final boolean CAR_FUEL_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_TAX_ENTITY {

		public static final boolean EXTERNAL_CAR_TAX_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_TAX_CODE_LENGTH = 2;
		public static final boolean CAR_TAX_CODE_NULLABLE = false;

		public static final int CAR_TAX_NAME_LENGTH = 50;
		public static final boolean CAR_TAX_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_UTILIZATION_ENTITY {

		public static final boolean EXTERNAL_CAR_UTILIZATION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;
		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;

		public static final int CAR_UTILIZATION_NAME_LENGTH = 50;
		public static final boolean CAR_UTILIZATION_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_PROPERTY_ENTITY {

		public static final boolean EXTERNAL_CAR_PROPERTY_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_PROPERTY_CODE_LENGTH = 30;
		public static final boolean CAR_PROPERTY_CODE_NULLABLE = false;

		public static final int CAR_PROPERTY_NAME_LENGTH = 500;
		public static final boolean CAR_PROPERTY_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_PROPERTY_TYPE_ENTITY {

		public static final boolean EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_PROPERTY_ID_NULLABLE = false;

		public static final int CAR_PROPERTY_TYPE_CODE_LENGTH = 30;
		public static final boolean CAR_PROPERTY_TYPE_CODE_NULLABLE = false;

		public static final int CAR_PROPERTY_TYPE_NAME_LENGTH = 500;
		public static final boolean CAR_PROPERTY_TYPE_NAME_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE = false;

		public static final int PROPERTY_VALUE_LENGTH = 500;
		public static final boolean PROPERTY_VALUE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_FAULT_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final int APPLICATION_FAULT_TYPE_LENGTH = 1;
		public static final boolean APPLICATION_FAULT_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_BANK_PRODUCT_ENTITY {

		public static final boolean EXTERNAL_BANK_PRODUCT_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean BANK_PRODUCT_NUMBER_NULLABLE = false;

		public static final int BANK_PRODUCT_CODE_LENGTH = 30;
		public static final boolean BANK_PRODUCT_CODE_NULLABLE = false;

		public static final int BANK_PRODUCT_NAME_LENGTH = 100;
		public static final boolean BANK_PRODUCT_NAME_NULLABLE = false;

		public static final int CAMPAIGN_NAME_LENGTH = 100;
		public static final boolean CAMPAIGN_NAME_NULLABLE = true;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final int CUSTOMER_CONTRACT_USAGE_TYPES_LENGTH = 30;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPES_NULLABLE = true;

		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final boolean REQUEST_DATE_NULLABLE = false;

		public static final boolean AMOUNT_NULLABLE = true;

		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final boolean UPDATE_ENABLED_NULLABLE = false;

		public static final boolean DELETED_NULLABLE = false;

		public static final int BANK_PRODUCT_DELETION_TYPE_LENGTH = 1;
		public static final boolean BANK_PRODUCT_DELETION_TYPE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY {

		public static final boolean CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_NULLABLE = false;

		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BANK_PRODUCT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY {

		public static final boolean EXTERNAL_CAR_LCDV_CODE_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final int CAR_MODEL_VERSION_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_VERSION_NAME_NULLABLE = false;

		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	/* ** END OF GENERATED CODE ** */

}
