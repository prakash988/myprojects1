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

		public static final boolean USER_CODE_NULLABLE = false;
		public static final int USER_CODE_LENGTH = 30;

		public static final boolean USER_IDENT_NULLABLE = false;
		public static final int USER_IDENT_LENGTH = 50;

		public static final boolean EXTERNAL_USER_IDENT_NULLABLE = true;
		public static final int EXTERNAL_USER_IDENT_LENGTH = 50;

		public static final boolean USERNAME_NULLABLE = false;
		public static final int USERNAME_LENGTH = 50;

		public static final boolean FIRST_NAME_NULLABLE = false;
		public static final int FIRST_NAME_LENGTH = 30;

		public static final boolean LAST_NAME_NULLABLE = false;
		public static final int LAST_NAME_LENGTH = 50;

		public static final boolean USER_ORIGIN_TYPE_NULLABLE = false;
		public static final int USER_ORIGIN_TYPE_LENGTH = 1;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean PREFERRED_EMAIL_NULLABLE = true;
		public static final int PREFERRED_EMAIL_LENGTH = 100;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean PREFERRED_PHONE_NULLABLE = true;
		public static final int PREFERRED_PHONE_LENGTH = 20;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean PREFERRED_LANGUAGE_ID_NULLABLE = true;

		public static final boolean LAST_USED_LANGUAGE_ID_NULLABLE = true;

		public static final boolean TIME_ZONE_NULLABLE = true;
		public static final int TIME_ZONE_LENGTH = 50;

		public static final boolean EXTERNAL_INVALID_USER_ROLES_NULLABLE = true;

		public static final boolean EXTERNAL_CORRUPTED_USER_ROLES_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_USER_ROLE_DEF_ENTITY {

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean USER_ROLE_CODE_NULLABLE = false;
		public static final int USER_ROLE_CODE_LENGTH = 30;

		public static final boolean USER_ROLE_NAME_NULLABLE = false;
		public static final int USER_ROLE_NAME_LENGTH = 50;

		public static final boolean EXTERNAL_USER_ROLE_CODE_NULLABLE = true;
		public static final int EXTERNAL_USER_ROLE_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_MANDANT_ENTITY {

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean MANDANT_CODE_NULLABLE = false;
		public static final int MANDANT_CODE_LENGTH = 30;

		public static final boolean MANDANT_NAME_NULLABLE = false;
		public static final int MANDANT_NAME_LENGTH = 50;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_ENTITY {

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = true;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean IS_CONFIDENTIAL_DATA_ACCESSIBLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_ENTITY {

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean DEALER_NUMBER_NULLABLE = false;
		public static final int DEALER_NUMBER_LENGTH = 10;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean FRR_BRS_NUMBER_NULLABLE = true;
		public static final int FRR_BRS_NUMBER_LENGTH = 10;

		public static final boolean WEBDAC_NUMBER_NULLABLE = true;
		public static final int WEBDAC_NUMBER_LENGTH = 10;

		public static final boolean WEBDAC_OIC_NULLABLE = true;
		public static final int WEBDAC_OIC_LENGTH = 30;

		public static final boolean DEALER_NAME_NULLABLE = true;
		public static final int DEALER_NAME_LENGTH = 100;

		public static final boolean DEALER_SHORT_NAME_NULLABLE = true;
		public static final int DEALER_SHORT_NAME_LENGTH = 50;

		public static final boolean COMPANY_NAME_NULLABLE = true;
		public static final int COMPANY_NAME_LENGTH = 100;

		public static final boolean SIREN_CODE_NULLABLE = true;
		public static final int SIREN_CODE_LENGTH = 30;

		public static final boolean FISCAL_CODE_NULLABLE = true;
		public static final int FISCAL_CODE_LENGTH = 30;

		public static final boolean TAX_CODE_NULLABLE = true;
		public static final int TAX_CODE_LENGTH = 30;

		public static final boolean STREET_NULLABLE = true;
		public static final int STREET_LENGTH = 100;

		public static final boolean STREET_NUMBER_NULLABLE = true;
		public static final int STREET_NUMBER_LENGTH = 20;

		public static final boolean LOCATION_NULLABLE = true;
		public static final int LOCATION_LENGTH = 50;

		public static final boolean CITY_NULLABLE = true;
		public static final int CITY_LENGTH = 100;

		public static final boolean ZIP_NULLABLE = true;
		public static final int ZIP_LENGTH = 10;

		public static final boolean PROVINCE_NULLABLE = true;
		public static final int PROVINCE_LENGTH = 50;

		public static final boolean COUNTRY_ID_NULLABLE = true;

		public static final boolean LANGUAGE_ID_NULLABLE = true;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean FAX_NULLABLE = true;
		public static final int FAX_LENGTH = 20;

		public static final boolean MOBILE_NULLABLE = true;
		public static final int MOBILE_LENGTH = 20;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean WWW_NULLABLE = true;
		public static final int WWW_LENGTH = 200;

		public static final boolean DEALER_TYPE_CODE_NULLABLE = true;
		public static final int DEALER_TYPE_CODE_LENGTH = 30;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean PREFERRED_SALES_AREA_ID_NULLABLE = true;

		public static final boolean MAIN_DEALER_ID_NULLABLE = true;

		public static final boolean USED_BUSINESS_TYPE_NULLABLE = true;
		public static final int USED_BUSINESS_TYPE_LENGTH = 1;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean NEW_CARS_ACTIVITIES_NULLABLE = false;

		public static final boolean NEW_CARS_ACTIVITIES_VALID_SINCE_NULLABLE = true;

		public static final boolean NEW_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE = true;

		public static final boolean NEW_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE = true;

		public static final boolean USED_CARS_ACTIVITIES_NULLABLE = false;

		public static final boolean USED_CARS_ACTIVITIES_VALID_SINCE_NULLABLE = true;

		public static final boolean USED_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE = true;

		public static final boolean USED_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE = true;

		public static final boolean AFTER_SALES_ACTIVITIES_NULLABLE = false;

		public static final boolean AFTER_SALES_ACTIVITIES_VALID_SINCE_NULLABLE = true;

		public static final boolean AFTER_SALES_ACTIVITIES_VALID_UNTIL_NULLABLE = true;

		public static final boolean AFTER_SALES_ACTIVITIES_TERMINATED_AT_NULLABLE = true;

		public static final boolean SPARE_PARTS_ACTIVITIES_NULLABLE = false;

		public static final boolean SPARE_PARTS_ACTIVITIES_VALID_SINCE_NULLABLE = true;

		public static final boolean SPARE_PARTS_ACTIVITIES_VALID_UNTIL_NULLABLE = true;

		public static final boolean SPARE_PARTS_ACTIVITIES_TERMINATED_AT_NULLABLE = true;

		public static final boolean COMMERCIAL_CARS_ACTIVITIES_NULLABLE = false;

		public static final boolean COMMERCIAL_CARS_ACTIVITIES_VALID_SINCE_NULLABLE = true;

		public static final boolean COMMERCIAL_CARS_ACTIVITIES_VALID_UNTIL_NULLABLE = true;

		public static final boolean COMMERCIAL_CARS_ACTIVITIES_TERMINATED_AT_NULLABLE = true;

		public static final boolean ARCAD_CREATED_AT_NULLABLE = true;

		public static final boolean ARCAD_TERMINATED_AT_NULLABLE = true;

		public static final boolean IS_SCORING_TOOL_SUPPORTED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALES_AREA_ENTITY {

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = true;

		public static final boolean SALES_AREA_CODE_NULLABLE = false;
		public static final int SALES_AREA_CODE_LENGTH = 30;

		public static final boolean SALES_AREA_NAME_NULLABLE = false;
		public static final int SALES_AREA_NAME_LENGTH = 50;

		public static final boolean SALES_AREA_TYPE_NULLABLE = false;
		public static final int SALES_AREA_TYPE_LENGTH = 1;

		public static final boolean BUSINESS_TYPE_NULLABLE = true;
		public static final int BUSINESS_TYPE_LENGTH = 1;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = true;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PERSON_ENTITY {

		public static final boolean DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = true;

		public static final boolean SALUTATION_ID_NULLABLE = true;

		public static final boolean FIRST_NAME_NULLABLE = false;
		public static final int FIRST_NAME_LENGTH = 30;

		public static final boolean LAST_NAME_NULLABLE = false;
		public static final int LAST_NAME_LENGTH = 50;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean MOBILE_NULLABLE = true;
		public static final int MOBILE_LENGTH = 20;

		public static final boolean JOB_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESOURCE_DATA_ENTITY {

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean BIN_RESOURCE_DATA_NULLABLE = true;

		public static final boolean TEXT_RESOURCE_DATA_NULLABLE = true;

		public static final boolean RESOURCE_DATA_FORMAT_TYPE_NULLABLE = false;
		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 1;

		public static final boolean DATA_SIZE_NULLABLE = false;

		public static final boolean STORED_DATA_SIZE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_DOCUMENT_ENTITY {

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean NAME_NULLABLE = false;
		public static final int NAME_LENGTH = 300;

		public static final boolean FILENAME_NULLABLE = false;
		public static final int FILENAME_LENGTH = 255;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean TEMPORAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_ENTITY {

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final boolean CONTACT_STATE_NULLABLE = false;
		public static final int CONTACT_STATE_LENGTH = 1;

		public static final boolean CONTACT_TYPE_NULLABLE = false;
		public static final int CONTACT_TYPE_LENGTH = 1;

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

	public static final class DSY_SYSTEM_CONFIGURATION_ENTITY {

		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean IMPORTED_CAR_MODEL_SET_NAME_NULLABLE = false;
		public static final int IMPORTED_CAR_MODEL_SET_NAME_LENGTH = 100;

		public static final boolean OPT_IN_EMAIL_RESPONSE_IN_DAYS_NULLABLE = false;

		public static final boolean IS_LOCAL_PROTOCOL_ACCESSIBLE_FOR_ALL_DEALERS_NULLABLE = false;

		public static final boolean IS_NATIONAL_PROTOCOL_EXPORTED_AS_LOCAL_NULLABLE = false;

		public static final boolean MAXIMAL_MIGRATED_PROTOCOL_BASE_CONDITION_VALID_UNTIL_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES_NULLABLE = false;

		public static final boolean IS_BONUS_ON_PRODUCTION_YEAR_SUPPORTED_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_NULLABLE = false;

		public static final boolean IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE = false;

		public static final boolean IS_PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL_NULLABLE = false;

		public static final boolean IS_DISCOUNT_AMOUNT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_REGULAR_INIT_EXPORT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_PASSENGER_CAR_SUPPORTED_NULLABLE = false;

		public static final boolean IS_COMMERCIAL_CAR_SUPPORTED_NULLABLE = false;

		public static final boolean FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS_NULLABLE = false;

		public static final boolean IS_SCORING_TOOL_SUPPORTED_NULLABLE = false;

		public static final boolean IS_SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS_NULLABLE = false;

		public static final boolean MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_NULLABLE = true;

		public static final boolean MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_NULLABLE = true;

		public static final boolean MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_DOCUMENT_ENTITY {

		public static final boolean CONTACT_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean KEYWORD_NULLABLE = false;
		public static final int KEYWORD_LENGTH = 100;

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

		public static final boolean KEYWORD_NULLABLE = false;
		public static final int KEYWORD_LENGTH = 100;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean DECISION_NULLABLE = true;
		public static final int DECISION_LENGTH = 500;

		public static final boolean RESPONSIBILITY_NULLABLE = true;
		public static final int RESPONSIBILITY_LENGTH = 500;

		public static final boolean DEADLINE_NULLABLE = true;
		public static final int DEADLINE_LENGTH = 500;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_ENTITY {

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final boolean EMAIL_FROM_NULLABLE = false;
		public static final int EMAIL_FROM_LENGTH = 300;

		public static final boolean EMAIL_TO_NULLABLE = false;
		public static final int EMAIL_TO_LENGTH = 300;

		public static final boolean EMAIL_CC_NULLABLE = true;
		public static final int EMAIL_CC_LENGTH = 300;

		public static final boolean EMAIL_BCC_NULLABLE = true;
		public static final int EMAIL_BCC_LENGTH = 300;

		public static final boolean SUBJECT_NULLABLE = false;
		public static final int SUBJECT_LENGTH = 300;

		public static final boolean BODY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALUTATION_ENTITY {

		public static final boolean SALUTATION_ID_NULLABLE = false;

		public static final boolean SALUTATION_CODE_NULLABLE = false;
		public static final int SALUTATION_CODE_LENGTH = 30;

		public static final boolean SALUTATION_NAME_NULLABLE = false;
		public static final int SALUTATION_NAME_LENGTH = 50;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_ENTITY {

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean PREFERRED_KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CODE_NULLABLE = false;
		public static final int CUSTOMER_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = true;
		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;

		public static final boolean CUSTOMER_VAT_IDENT_NULLABLE = true;
		public static final int CUSTOMER_VAT_IDENT_LENGTH = 30;

		public static final boolean CUSTOMER_LEGAL_NAME_NULLABLE = false;
		public static final int CUSTOMER_LEGAL_NAME_LENGTH = 100;

		public static final boolean CUSTOMER_COMMERCIAL_NAME_NULLABLE = true;
		public static final int CUSTOMER_COMMERCIAL_NAME_LENGTH = 100;

		public static final boolean DUNS_NUMBER_NULLABLE = true;
		public static final int DUNS_NUMBER_LENGTH = 30;

		public static final boolean STREET_NULLABLE = true;
		public static final int STREET_LENGTH = 100;

		public static final boolean STREET_NUMBER_NULLABLE = true;
		public static final int STREET_NUMBER_LENGTH = 20;

		public static final boolean CITY_NULLABLE = true;
		public static final int CITY_LENGTH = 100;

		public static final boolean ZIP_NULLABLE = true;
		public static final int ZIP_LENGTH = 10;

		public static final boolean PROVINCE_NULLABLE = true;
		public static final int PROVINCE_LENGTH = 50;

		public static final boolean COUNTRY_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ADDRESS_1_NULLABLE = true;
		public static final int CUSTOMER_ADDRESS_1_LENGTH = 100;

		public static final boolean CUSTOMER_ADDRESS_2_NULLABLE = true;
		public static final int CUSTOMER_ADDRESS_2_LENGTH = 100;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean FAX_NULLABLE = true;
		public static final int FAX_LENGTH = 20;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final boolean WWW_NULLABLE = true;
		public static final int WWW_LENGTH = 200;

		public static final boolean PREFERRED_CURRENCY_ID_NULLABLE = true;

		public static final boolean PREFERRED_LANGUAGE_ID_NULLABLE = true;

		public static final boolean CUSTOMER_TYPE_NULLABLE = false;
		public static final int CUSTOMER_TYPE_LENGTH = 1;

		public static final boolean IS_LEASER_NULLABLE = false;

		public static final boolean LEASER_TYPE_NULLABLE = true;
		public static final int LEASER_TYPE_LENGTH = 1;

		public static final boolean TCO_CODE_NULLABLE = true;
		public static final int TCO_CODE_LENGTH = 2;

		public static final boolean CCB_CODE_NULLABLE = true;
		public static final int CCB_CODE_LENGTH = 7;

		public static final boolean CUSTOMER_BUY_PHASE_STATE_NULLABLE = false;
		public static final int CUSTOMER_BUY_PHASE_STATE_LENGTH = 1;

		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean CUSTOMER_RELATION_TYPE_NULLABLE = false;
		public static final int CUSTOMER_RELATION_TYPE_LENGTH = 1;

		public static final boolean MASTER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = true;

		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ACTIVITY_CODE_NULLABLE = true;
		public static final int CUSTOMER_ACTIVITY_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_BUSINESS_TYPE_ID_NULLABLE = true;

		public static final boolean CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean CUSTOMER_BRANCH_EXPERIENCE_NULLABLE = true;
		public static final int CUSTOMER_BRANCH_EXPERIENCE_LENGTH = 100;

		public static final boolean CUSTOMER_BRANCH_EXPERIENCE_COMMENT_NULLABLE = true;

		public static final boolean CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE = true;

		public static final boolean CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE = true;

		public static final boolean IS_PUBLIC_COMPANY_NULLABLE = false;

		public static final boolean IS_PSA_SUPPLIER_NULLABLE = false;

		public static final boolean NATIONAL_TURNOVER_NULLABLE = true;

		public static final boolean SUPPLIER_TURNOVER_NULLABLE = true;

		public static final boolean FIRST_CONTACT_DATE_NULLABLE = true;

		public static final boolean EMPLOYEE_COUNT_NULLABLE = true;

		public static final boolean CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE = true;

		public static final boolean CUSTOMER_ADDRESS_CHANGED_AT_NULLABLE = true;

		public static final boolean CUSTOMER_PROFILE_CHANGED_BY_NULLABLE = true;

		public static final boolean CUSTOMER_PROFILE_CHANGED_AT_NULLABLE = true;

		public static final boolean CUSTOMER_DATA_RECALCULATED_AT_NULLABLE = true;

		public static final boolean MAX_CUSTOMER_USERS_NULLABLE = true;

		public static final boolean NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE = true;

		public static final boolean CEDEX_NULLABLE = true;
		public static final int CEDEX_LENGTH = 30;

		public static final boolean MAIN_CUSTOMER_PERSON_ID_NULLABLE = true;

		public static final boolean CURRENT_CUSTOMER_PAYMENT_TERM_ID_NULLABLE = true;

		public static final boolean SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean SCORING_REFERENCE_PROTOCOL_REQUEST_SOLICITATION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_JOB_ENTITY {

		public static final boolean JOB_ID_NULLABLE = false;

		public static final boolean JOB_CODE_NULLABLE = false;
		public static final int JOB_CODE_LENGTH = 30;

		public static final boolean JOB_NAME_NULLABLE = false;
		public static final int JOB_NAME_LENGTH = 50;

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

		public static final boolean JOB_NAME_NULLABLE = true;
		public static final int JOB_NAME_LENGTH = 100;

		public static final boolean TITLE_NULLABLE = true;
		public static final int TITLE_LENGTH = 50;

		public static final boolean FIRST_NAME_NULLABLE = true;
		public static final int FIRST_NAME_LENGTH = 30;

		public static final boolean LAST_NAME_NULLABLE = false;
		public static final int LAST_NAME_LENGTH = 50;

		public static final boolean STREET_NULLABLE = true;
		public static final int STREET_LENGTH = 100;

		public static final boolean STREET_NUMBER_NULLABLE = true;
		public static final int STREET_NUMBER_LENGTH = 20;

		public static final boolean CITY_NULLABLE = true;
		public static final int CITY_LENGTH = 100;

		public static final boolean ZIP_NULLABLE = true;
		public static final int ZIP_LENGTH = 10;

		public static final boolean BIRTHDAY_NULLABLE = true;

		public static final boolean BUSINESS_PHONE_NULLABLE = true;
		public static final int BUSINESS_PHONE_LENGTH = 20;

		public static final boolean PRIVATE_PHONE_NULLABLE = true;
		public static final int PRIVATE_PHONE_LENGTH = 20;

		public static final boolean MOBILE_NULLABLE = true;
		public static final int MOBILE_LENGTH = 20;

		public static final boolean FAX_NULLABLE = true;
		public static final int FAX_LENGTH = 20;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean NO_EMAIL_REASON_NULLABLE = true;
		public static final int NO_EMAIL_REASON_LENGTH = 1;

		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = true;
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;

		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;

		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE = true;

		public static final boolean IS_DRIVER_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean SECRETARY_CUSTOMER_PERSON_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_ORIGIN_ENTITY {

		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ORIGIN_CODE_NULLABLE = false;
		public static final int CUSTOMER_ORIGIN_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_ORIGIN_NAME_NULLABLE = false;
		public static final int CUSTOMER_ORIGIN_NAME_LENGTH = 50;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_ORIGIN_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_ORIGIN_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_ORIGIN_GROUP_ENTITY {

		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ORIGIN_GROUP_CODE_NULLABLE = false;
		public static final int CUSTOMER_ORIGIN_GROUP_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_ORIGIN_GROUP_NAME_NULLABLE = false;
		public static final int CUSTOMER_ORIGIN_GROUP_NAME_LENGTH = 50;

		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DOCUMENT_ENTITY {

		public static final boolean CUSTOMER_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean KEYWORD_NULLABLE = false;
		public static final int KEYWORD_LENGTH = 100;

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

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_GROUP_CODE_NULLABLE = false;
		public static final int CUSTOMER_INTEREST_GROUP_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_INTEREST_GROUP_NAME_NULLABLE = false;
		public static final int CUSTOMER_INTEREST_GROUP_NAME_LENGTH = 50;

		public static final boolean CUSTOMER_INTEREST_TYPE_NULLABLE = false;
		public static final int CUSTOMER_INTEREST_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_INTEREST_ENTITY {

		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_GROUP_ID_NULLABLE = false;

		public static final boolean CUSTOMER_INTEREST_CODE_NULLABLE = false;
		public static final int CUSTOMER_INTEREST_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_INTEREST_NAME_NULLABLE = false;
		public static final int CUSTOMER_INTEREST_NAME_LENGTH = 50;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_INTEREST_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_INTEREST_CODE_LENGTH = 30;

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

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CONTACT_CATEGORY_CODE_NULLABLE = false;
		public static final int CONTACT_CATEGORY_CODE_LENGTH = 30;

		public static final boolean CONTACT_CATEGORY_NAME_NULLABLE = false;
		public static final int CONTACT_CATEGORY_NAME_LENGTH = 50;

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

		public static final boolean KEYWORD_NULLABLE = false;
		public static final int KEYWORD_LENGTH = 100;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CLASSIFICATION_ENTITY {

		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CLASSIFICATION_CODE_NULLABLE = false;
		public static final int CUSTOMER_CLASSIFICATION_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_CLASSIFICATION_NAME_NULLABLE = false;
		public static final int CUSTOMER_CLASSIFICATION_NAME_LENGTH = 50;

		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_TYPE_ENTITY {

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_CODE_NULLABLE = false;
		public static final int PROTOCOL_TYPE_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_TYPE_NAME_NULLABLE = false;
		public static final int PROTOCOL_TYPE_NAME_LENGTH = 50;

		public static final boolean PROTOCOL_BONUS_TYPE_NULLABLE = false;
		public static final int PROTOCOL_BONUS_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_LEVEL_NULLABLE = false;
		public static final int PROTOCOL_LEVEL_LENGTH = 1;

		public static final boolean PROTOCOL_SALES_TYPE_NULLABLE = false;
		public static final int PROTOCOL_SALES_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_BUYBACK_TYPE_NULLABLE = false;
		public static final int PROTOCOL_BUYBACK_TYPE_LENGTH = 1;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_SET_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_CREATION_STRATEGY_NULLABLE = false;
		public static final int PROTOCOL_CREATION_STRATEGY_LENGTH = 1;

		public static final boolean IS_CAR_COUNT_REQUIRED_NULLABLE = false;

		public static final boolean IS_IMPORTED_CAR_MODEL_SUPPORTED_NULLABLE = false;

		public static final boolean IS_CUSTOM_CAR_MODEL_SUPPORTED_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BRANCH_ENTITY {

		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BRANCH_CODE_NULLABLE = false;
		public static final int CUSTOMER_BRANCH_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_BRANCH_NAME_NULLABLE = false;
		public static final int CUSTOMER_BRANCH_NAME_LENGTH = 50;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_BRANCH_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_BRANCH_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BRANCH_GROUP_ENTITY {

		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BRANCH_GROUP_CODE_NULLABLE = false;
		public static final int CUSTOMER_BRANCH_GROUP_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_BRANCH_GROUP_NAME_NULLABLE = false;
		public static final int CUSTOMER_BRANCH_GROUP_NAME_LENGTH = 50;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_FINANCING_TYPE_ENTITY {

		public static final boolean FINANCING_TYPE_ID_NULLABLE = false;

		public static final boolean FINANCING_TYPE_CODE_NULLABLE = false;
		public static final int FINANCING_TYPE_CODE_LENGTH = 30;

		public static final boolean FINANCING_TYPE_NAME_NULLABLE = false;
		public static final int FINANCING_TYPE_NAME_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PERSON_ENTITY {

		public static final boolean CONTACT_PERSON_ID_NULLABLE = false;

		public static final boolean SALUTATION_ID_NULLABLE = true;

		public static final boolean FIRST_NAME_NULLABLE = false;
		public static final int FIRST_NAME_LENGTH = 30;

		public static final boolean LAST_NAME_NULLABLE = false;
		public static final int LAST_NAME_LENGTH = 50;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CAR_MODEL_CODE_NULLABLE = false;
		public static final int CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean CAR_MODEL_NAME_NULLABLE = false;
		public static final int CAR_MODEL_NAME_LENGTH = 255;

		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = true;

		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_DEFINITION_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_DEFINITION_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean FULL_CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int FULL_CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean STATE_NULLABLE = true;
		public static final int STATE_LENGTH = 1;

		public static final boolean IS_SIGNIFICANT_NULLABLE = true;

		public static final boolean IS_SPECIFIC_CAR_MODEL_NULLABLE = false;

		public static final boolean IS_UPDATE_ENABLED_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean IS_CAR_MODEL_OPTION_DATA_GENERATED_NULLABLE = false;

		public static final boolean IS_CAR_MODEL_VERSION_DATA_GENERATED_NULLABLE = false;

		public static final boolean DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_CODE_NULLABLE = false;
		public static final int PROTOCOL_BASE_CONDITION_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_BASE_CONDITION_NAME_NULLABLE = false;
		public static final int PROTOCOL_BASE_CONDITION_NAME_LENGTH = 100;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean DEFAULT_DISCOUNT_TYPE_NULLABLE = false;
		public static final int DEFAULT_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean TCO_USAGE_TYPE_NULLABLE = false;
		public static final int TCO_USAGE_TYPE_LENGTH = 1;

		public static final boolean CCB_USAGE_TYPE_NULLABLE = false;
		public static final int CCB_USAGE_TYPE_LENGTH = 1;

		public static final boolean CCB_CODE_NULLABLE = true;
		public static final int CCB_CODE_LENGTH = 7;

		public static final boolean NEXT_PROTOCOL_BASE_CONDITION_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE = false;

		public static final boolean DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean DEFAULT_DISCOUNT_NULLABLE = true;

		public static final boolean DEFAULT_DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY {

		public static final boolean CUSTOMER_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean NEXT_CUSTOMER_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_REGION_ENTITY {

		public static final boolean REGION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean REGION_CODE_NULLABLE = false;
		public static final int REGION_CODE_LENGTH = 30;

		public static final boolean REGION_NAME_NULLABLE = false;
		public static final int REGION_NAME_LENGTH = 50;

		public static final boolean IS_DEALER_REGION_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_EXTERNAL_SYSTEM_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_CODE_NULLABLE = false;
		public static final int EXTERNAL_SYSTEM_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_SYSTEM_NAME_NULLABLE = false;
		public static final int EXTERNAL_SYSTEM_NAME_LENGTH = 50;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_PERSON_ENTITY {

		public static final boolean EXTERNAL_DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EXTERNAL_SYSTEM_LOG_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean MANDANT_ID_NULLABLE = true;

		public static final boolean OPERATION_TYPE_NULLABLE = false;
		public static final int OPERATION_TYPE_LENGTH = 1;

		public static final boolean OPERATION_STATE_NULLABLE = false;
		public static final int OPERATION_STATE_LENGTH = 2;

		public static final boolean STARTED_AT_NULLABLE = false;

		public static final boolean PERFORMED_BY_NULLABLE = false;

		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final boolean DATA_EXPORT_TYPE_NULLABLE = true;
		public static final int DATA_EXPORT_TYPE_LENGTH = 10;

		public static final boolean PROCESSED_RECORD_COUNT_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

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

		public static final boolean EMAIL_NULLABLE = false;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = false;
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;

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

		public static final boolean SYSTEM_MESSAGE_CODE_NULLABLE = false;
		public static final int SYSTEM_MESSAGE_CODE_LENGTH = 30;

		public static final boolean SYSTEM_MESSAGE_TYPE_NULLABLE = false;
		public static final int SYSTEM_MESSAGE_TYPE_LENGTH = 1;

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

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = true;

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

	public static final class DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY {

		public static final boolean CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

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

	public static final class LSY_ZIP_KAM_DISTRICT_ENTITY {

		public static final boolean ZIP_KAM_DISTRICT_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = false;

		public static final boolean ZIP_RULE_NULLABLE = false;
		public static final int ZIP_RULE_LENGTH = 30;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = false;

		public static final boolean CREATE_USER_ID_NULLABLE = false;

		public static final boolean CHANGE_DATE_NULLABLE = false;

		public static final boolean CHANGE_USER_ID_NULLABLE = false;

	}

	public static final class LCA_CAR_MODEL_ATTRIBUTE_ENTITY {

		public static final boolean CAR_MODEL_ATTRIBUTE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean ATTRIBUTE_TYPE_NULLABLE = false;
		public static final int ATTRIBUTE_TYPE_LENGTH = 1;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final boolean VALUE_NULLABLE = false;
		public static final int VALUE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ENTITY {

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_CODE_NULLABLE = false;
		public static final int CAR_MODEL_SET_CODE_LENGTH = 30;

		public static final boolean CAR_MODEL_SET_NAME_NULLABLE = false;
		public static final int CAR_MODEL_SET_NAME_LENGTH = 100;

		public static final boolean CAR_MODEL_SET_DESCRIPTION_NULLABLE = true;

		public static final boolean CAR_MODEL_SET_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_SET_TYPE_LENGTH = 1;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_AVAILABLE_FOR_DEALERS_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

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

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_CAR_MODEL_SET_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_DEFINITION_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_DEFINITION_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_VERSION_CODE_NULLABLE = false;
		public static final int CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean CAR_MODEL_VERSION_NAME_NULLABLE = false;
		public static final int CAR_MODEL_VERSION_NAME_LENGTH = 255;

		public static final boolean CAR_LINE_CODE_NULLABLE = false;
		public static final int CAR_LINE_CODE_LENGTH = 4;

		public static final boolean CAR_BODY_CODE_NULLABLE = false;
		public static final int CAR_BODY_CODE_LENGTH = 10;

		public static final boolean CAR_DESIGN_CODE_NULLABLE = true;
		public static final int CAR_DESIGN_CODE_LENGTH = 1;

		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;
		public static final int CAR_ENGINE_CODE_LENGTH = 10;

		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;
		public static final int CAR_GEAR_BOX_CODE_LENGTH = 10;

		public static final boolean CAR_COUNTRY_CODE_NULLABLE = true;
		public static final int CAR_COUNTRY_CODE_LENGTH = 2;

		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = true;
		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;

		public static final boolean CAR_MODEL_YEAR_CODE_NULLABLE = true;
		public static final int CAR_MODEL_YEAR_CODE_LENGTH = 1;

		public static final boolean CAR_MODEL_YEAR_VERSION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_YEAR_VERSION_CODE_LENGTH = 1;

		public static final boolean CAR_MODEL_YEAR_NAME_NULLABLE = true;
		public static final int CAR_MODEL_YEAR_NAME_LENGTH = 30;

		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;
		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;

		public static final boolean CAR_FUEL_CODE_NULLABLE = false;
		public static final int CAR_FUEL_CODE_LENGTH = 10;

		public static final boolean CAR_TAX_CODE_NULLABLE = true;
		public static final int CAR_TAX_CODE_LENGTH = 2;

		public static final boolean COMMERCIAL_CAR_MODEL_CODE_NULLABLE = true;
		public static final int COMMERCIAL_CAR_MODEL_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH = 6;

		public static final boolean LOGISTIC_CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int LOGISTIC_CAR_MODEL_VERSION_CODE_LENGTH = 3;

		public static final boolean CAR_MODEL_SERIE_CODE_NULLABLE = true;
		public static final int CAR_MODEL_SERIE_CODE_LENGTH = 1;

		public static final boolean CAR_MODEL_SPECIAL_SERIE_CODE_NULLABLE = true;
		public static final int CAR_MODEL_SPECIAL_SERIE_CODE_LENGTH = 3;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean IS_SIGNIFICANT_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean INCOMPLETE_NULLABLE = false;

		public static final boolean EXTERNAL_CAP_REFERENCE_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAP_REFERENCE_EFFECTIVE_DATE_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LINE_ENTITY {

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_LINE_CODE_NULLABLE = false;
		public static final int CAR_LINE_CODE_LENGTH = 4;

		public static final boolean CAR_LINE_NAME_NULLABLE = false;
		public static final int CAR_LINE_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean INCOMPLETE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_BODY_ENTITY {

		public static final boolean EXTERNAL_CAR_BODY_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean CAR_BODY_CODE_NULLABLE = false;
		public static final int CAR_BODY_CODE_LENGTH = 10;

		public static final boolean CAR_BODY_NAME_NULLABLE = false;
		public static final int CAR_BODY_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_DESIGN_CODE_NULLABLE = false;
		public static final int CAR_DESIGN_CODE_LENGTH = 1;

		public static final boolean CAR_DESIGN_NAME_NULLABLE = false;
		public static final int CAR_DESIGN_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;
		public static final int CAR_ENGINE_CODE_LENGTH = 10;

		public static final boolean CAR_ENGINE_NAME_NULLABLE = false;
		public static final int CAR_ENGINE_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;
		public static final int CAR_GEAR_BOX_CODE_LENGTH = 10;

		public static final boolean CAR_GEAR_BOX_NAME_NULLABLE = false;
		public static final int CAR_GEAR_BOX_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_COUNTRY_CODE_NULLABLE = false;
		public static final int CAR_COUNTRY_CODE_LENGTH = 2;

		public static final boolean CAR_COUNTRY_NAME_NULLABLE = false;
		public static final int CAR_COUNTRY_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = false;
		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;

		public static final boolean CAR_CUSTOMER_SEGMENT_NAME_NULLABLE = false;
		public static final int CAR_CUSTOMER_SEGMENT_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_FUEL_ENTITY {

		public static final boolean EXTERNAL_CAR_FUEL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_FUEL_CODE_NULLABLE = false;
		public static final int CAR_FUEL_CODE_LENGTH = 10;

		public static final boolean CAR_FUEL_NAME_NULLABLE = false;
		public static final int CAR_FUEL_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_TAX_ENTITY {

		public static final boolean EXTERNAL_CAR_TAX_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_TAX_CODE_NULLABLE = false;
		public static final int CAR_TAX_CODE_LENGTH = 2;

		public static final boolean CAR_TAX_NAME_NULLABLE = false;
		public static final int CAR_TAX_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_UTILIZATION_ENTITY {

		public static final boolean EXTERNAL_CAR_UTILIZATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;
		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;

		public static final boolean CAR_UTILIZATION_NAME_NULLABLE = false;
		public static final int CAR_UTILIZATION_NAME_LENGTH = 50;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_PROPERTY_ENTITY {

		public static final boolean EXTERNAL_CAR_PROPERTY_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_PROPERTY_CODE_NULLABLE = false;
		public static final int CAR_PROPERTY_CODE_LENGTH = 30;

		public static final boolean CAR_PROPERTY_NAME_NULLABLE = false;
		public static final int CAR_PROPERTY_NAME_LENGTH = 500;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean CAR_PROPERTY_TYPE_CODE_NULLABLE = false;
		public static final int CAR_PROPERTY_TYPE_CODE_LENGTH = 30;

		public static final boolean CAR_PROPERTY_TYPE_NAME_NULLABLE = false;
		public static final int CAR_PROPERTY_TYPE_NAME_LENGTH = 500;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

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

		public static final boolean PROPERTY_VALUE_NULLABLE = false;
		public static final int PROPERTY_VALUE_LENGTH = 500;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_MARKET_ENTITY {

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean MARKET_CODE_NULLABLE = false;
		public static final int MARKET_CODE_LENGTH = 30;

		public static final boolean MARKET_NAME_NULLABLE = false;
		public static final int MARKET_NAME_LENGTH = 50;

		public static final boolean NSC_NAME_NULLABLE = true;
		public static final int NSC_NAME_LENGTH = 100;

		public static final boolean IS_INTERNATIONAL_MARKET_NULLABLE = false;

		public static final boolean PREFERRED_LANGUAGE_ID_NULLABLE = false;

		public static final boolean CURRENCY_ID_NULLABLE = false;

		public static final boolean TIME_ZONE_NULLABLE = false;
		public static final int TIME_ZONE_LENGTH = 50;

		public static final boolean DISTANCE_UNIT_TYPE_NULLABLE = false;
		public static final int DISTANCE_UNIT_TYPE_LENGTH = 1;

		public static final boolean IS_DS_RRDI_SHARED_WITH_CITROEN_NULLABLE = false;

		public static final boolean CUSTOMER_NATIONAL_IDENT_TYPE_NULLABLE = true;
		public static final int CUSTOMER_NATIONAL_IDENT_TYPE_LENGTH = 30;

		public static final boolean CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE = true;
		public static final int CUSTOMER_NATIONAL_IDENT_NAME_LENGTH = 50;

		public static final boolean PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE = false;

		public static final boolean CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE = false;

		public static final boolean DEFAULT_DISCOUNT_TYPE_NULLABLE = false;
		public static final int DEFAULT_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE = false;

		public static final boolean IS_SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY_NULLABLE = false;

		public static final boolean SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE = false;

		public static final boolean LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE = false;

		public static final boolean IS_C1ST_CUSTOMER_MANAGEMENT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED_NULLABLE = false;

		public static final boolean IS_DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION_NULLABLE = false;

		public static final boolean IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE = false;

		public static final boolean IS_ALPHANUMERIC_ZIP_CODE_SUPPORTED_NULLABLE = false;

		public static final boolean IS_DVLA_SUPPORTED_NULLABLE = false;

		public static final boolean IS_CAP_REFERENCE_SUPPORTED_NULLABLE = false;

		public static final boolean IS_LOGIN_ENABLED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_MARKET_MANDANT_ENTITY {

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_MANDANT_CODE_NULLABLE = true;
		public static final int EXTERNAL_MANDANT_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_LANGUAGE_ENTITY {

		public static final boolean LANGUAGE_ID_NULLABLE = false;

		public static final boolean LANGUAGE_CODE_NULLABLE = false;
		public static final int LANGUAGE_CODE_LENGTH = 30;

		public static final boolean LANGUAGE_NAME_NULLABLE = false;
		public static final int LANGUAGE_NAME_LENGTH = 50;

		public static final boolean NATIVE_LANGUAGE_NAME_NULLABLE = true;
		public static final int NATIVE_LANGUAGE_NAME_LENGTH = 50;

		public static final boolean ISO2_CODE_NULLABLE = true;
		public static final int ISO2_CODE_LENGTH = 2;

		public static final boolean ISO3_CODE_NULLABLE = true;
		public static final int ISO3_CODE_LENGTH = 3;

		public static final boolean EXTERNAL_LANGUAGE_CODE_NULLABLE = true;
		public static final int EXTERNAL_LANGUAGE_CODE_LENGTH = 30;

		public static final boolean IS_SUPPORTED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_COUNTRY_ENTITY {

		public static final boolean COUNTRY_ID_NULLABLE = false;

		public static final boolean COUNTRY_CODE_NULLABLE = false;
		public static final int COUNTRY_CODE_LENGTH = 30;

		public static final boolean COUNTRY_NAME_NULLABLE = false;
		public static final int COUNTRY_NAME_LENGTH = 50;

		public static final boolean ISO2_CODE_NULLABLE = true;
		public static final int ISO2_CODE_LENGTH = 2;

		public static final boolean ISO3_CODE_NULLABLE = true;
		public static final int ISO3_CODE_LENGTH = 3;

		public static final boolean EXTERNAL_COUNTRY_CODE_NULLABLE = true;
		public static final int EXTERNAL_COUNTRY_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_MARKET_COUNTRY_ENTITY {

		public static final boolean MARKET_COUNTRY_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean COUNTRY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_CURRENCY_ENTITY {

		public static final boolean CURRENCY_ID_NULLABLE = false;

		public static final boolean CURRENCY_CODE_NULLABLE = false;
		public static final int CURRENCY_CODE_LENGTH = 30;

		public static final boolean CURRENCY_NAME_NULLABLE = false;
		public static final int CURRENCY_NAME_LENGTH = 50;

		public static final boolean CURRENCY_SYMBOL_NULLABLE = false;
		public static final int CURRENCY_SYMBOL_LENGTH = 3;

		public static final boolean ISO2_CODE_NULLABLE = true;
		public static final int ISO2_CODE_LENGTH = 2;

		public static final boolean ISO3_CODE_NULLABLE = true;
		public static final int ISO3_CODE_LENGTH = 3;

		public static final boolean EXTERNAL_CURRENCY_CODE_NULLABLE = true;
		public static final int EXTERNAL_CURRENCY_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_KAM_DISTRICT_ENTITY {

		public static final boolean KAM_DISTRICT_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_CODE_NULLABLE = false;
		public static final int KAM_DISTRICT_CODE_LENGTH = 30;

		public static final boolean KAM_DISTRICT_NAME_NULLABLE = false;
		public static final int KAM_DISTRICT_NAME_LENGTH = 50;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY {

		public static final boolean USER_ROLE_MARKET_RESTRICTION_ID_NULLABLE = false;

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY {

		public static final boolean USER_ROLE_MARKET_MANDANT_RESTRICTION_ID_NULLABLE = false;

		public static final boolean USER_ROLE_MARKET_RESTRICTION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROMO_CODE_GROUP_ENTITY {

		public static final boolean PROMO_CODE_GROUP_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_GROUP_NAME_NULLABLE = false;
		public static final int PROMO_CODE_GROUP_NAME_LENGTH = 100;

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

	public static final class DPR_PROMO_CODE_ENTITY {

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_GROUP_ID_NULLABLE = true;

		public static final boolean PROMO_CODE_NULLABLE = false;
		public static final int PROMO_CODE_LENGTH = 2;

		public static final boolean PROMO_CODE_NAME_NULLABLE = false;
		public static final int PROMO_CODE_NAME_LENGTH = 100;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SALES_AREA_ENTITY {

		public static final boolean CUSTOMER_SALES_AREA_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean PREFERRED_SALES_AREA_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_ENTITY {

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CODE_NULLABLE = false;
		public static final int PROTOCOL_CODE_LENGTH = 30;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_STATE_NULLABLE = false;
		public static final int PROTOCOL_STATE_LENGTH = 1;

		public static final boolean PROTOCOL_STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean PROTOCOL_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean RESPONSIBLE_USER_GROUP_NULLABLE = true;
		public static final int RESPONSIBLE_USER_GROUP_LENGTH = 1;

		public static final boolean FINANCING_TYPE_NULLABLE = false;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean TCO_CODE_NULLABLE = true;
		public static final int TCO_CODE_LENGTH = 2;

		public static final boolean CASH_CCB_CODE_NULLABLE = true;
		public static final int CASH_CCB_CODE_LENGTH = 7;

		public static final boolean LEASER_CCB_CODE_NULLABLE = true;
		public static final int LEASER_CCB_CODE_LENGTH = 7;

		public static final boolean IS_SENT_TO_CUSTOMER_NULLABLE = false;

		public static final boolean IS_SIGNED_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final boolean IS_CONFIDENTIAL_NULLABLE = false;

		public static final boolean DEALER_ACCESS_TYPE_NULLABLE = false;
		public static final int DEALER_ACCESS_TYPE_LENGTH = 1;

		public static final boolean IS_LEASER_MANDATORY_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean CURRENT_PROFITABILITY_STUDY_ID_NULLABLE = true;

		public static final boolean CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean LAST_PROTOCOL_HISTORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_HISTORY_ENTITY {

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean PROTOCOL_OWNER_USER_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean PROTOCOL_STATE_NULLABLE = false;
		public static final int PROTOCOL_STATE_LENGTH = 1;

		public static final boolean RESPONSIBLE_USER_GROUP_NULLABLE = true;
		public static final int RESPONSIBLE_USER_GROUP_LENGTH = 1;

		public static final boolean FINANCING_TYPE_NULLABLE = false;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean TCO_CODE_NULLABLE = true;
		public static final int TCO_CODE_LENGTH = 2;

		public static final boolean CASH_CCB_CODE_NULLABLE = true;
		public static final int CASH_CCB_CODE_LENGTH = 7;

		public static final boolean LEASER_CCB_CODE_NULLABLE = true;
		public static final int LEASER_CCB_CODE_LENGTH = 7;

		public static final boolean IS_SENT_TO_CUSTOMER_NULLABLE = false;

		public static final boolean IS_SIGNED_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final boolean IS_CONFIDENTIAL_NULLABLE = false;

		public static final boolean DEALER_ACCESS_TYPE_NULLABLE = false;
		public static final int DEALER_ACCESS_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_PROMO_CODE_ENTITY {

		public static final boolean PROTOCOL_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_NUMBER_SEQUENCE_ENTITY {

		public static final boolean PROTOCOL_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_REQUEST_NUMBER_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_REQUEST_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_TYPE_NUMBER_NULLABLE = false;

		public static final boolean NEXT_PROTOCOL_BASE_CONDITION_NUMBER_NULLABLE = false;

		public static final boolean NEXT_SCORING_GROUP_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_DEALER_ACCESS_ENTITY {

		public static final boolean PROTOCOL_DEALER_ACCESS_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_PARTICULAR_DEALER_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_LOCKS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean LOCK_NAME_NULLABLE = false;
		public static final int LOCK_NAME_LENGTH = 200;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_PAUSED_TRIGGER_GRPS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CALENDARS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean CALENDAR_NAME_NULLABLE = false;
		public static final int CALENDAR_NAME_LENGTH = 200;

		public static final boolean CALENDAR_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SCHEDULER_STATE_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean INSTANCE_NAME_NULLABLE = false;
		public static final int INSTANCE_NAME_LENGTH = 200;

		public static final boolean LAST_CHECKIN_TIME_NULLABLE = false;

		public static final boolean CHECKIN_INTERVAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_FIRED_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 512;

		public static final boolean ENTRY_ID_NULLABLE = false;
		public static final int ENTRY_ID_LENGTH = 95;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean INSTANCE_NAME_NULLABLE = false;
		public static final int INSTANCE_NAME_LENGTH = 200;

		public static final boolean FIRED_TIME_NULLABLE = false;

		public static final boolean SCHED_TIME_NULLABLE = false;

		public static final boolean PRIORITY_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 16;

		public static final boolean JOB_NAME_NULLABLE = true;
		public static final int JOB_NAME_LENGTH = 200;

		public static final boolean JOB_GROUP_NULLABLE = true;
		public static final int JOB_GROUP_LENGTH = 200;

		public static final boolean IS_NONCONCURRENT_NULLABLE = true;

		public static final boolean REQUESTS_RECOVERY_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_BLOB_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean BLOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPROP_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean STR_PROP_1_NULLABLE = true;
		public static final int STR_PROP_1_LENGTH = 512;

		public static final boolean STR_PROP_2_NULLABLE = true;
		public static final int STR_PROP_2_LENGTH = 512;

		public static final boolean STR_PROP_3_NULLABLE = true;
		public static final int STR_PROP_3_LENGTH = 512;

		public static final boolean INT_PROP_1_NULLABLE = true;

		public static final boolean INT_PROP_2_NULLABLE = true;

		public static final boolean LONG_PROP_1_NULLABLE = true;

		public static final boolean LONG_PROP_2_NULLABLE = true;

		public static final boolean DEC_PROP_1_NULLABLE = true;

		public static final boolean DEC_PROP_2_NULLABLE = true;

		public static final boolean BOOL_PROP_1_NULLABLE = true;

		public static final boolean BOOL_PROP_2_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CRON_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean CRON_EXPRESSION_NULLABLE = false;
		public static final int CRON_EXPRESSION_LENGTH = 120;

		public static final boolean TIME_ZONE_ID_NULLABLE = true;
		public static final int TIME_ZONE_ID_LENGTH = 80;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPLE_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean REPEAT_COUNT_NULLABLE = false;

		public static final boolean REPEAT_INTERVAL_NULLABLE = false;

		public static final boolean TIMES_TRIGGERED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_TRIGGERS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final int TRIGGER_NAME_LENGTH = 200;

		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final int TRIGGER_GROUP_LENGTH = 200;

		public static final boolean JOB_NAME_NULLABLE = false;
		public static final int JOB_NAME_LENGTH = 200;

		public static final boolean JOB_GROUP_NULLABLE = false;
		public static final int JOB_GROUP_LENGTH = 200;

		public static final boolean DESCRIPTION_NULLABLE = true;
		public static final int DESCRIPTION_LENGTH = 250;

		public static final boolean NEXT_FIRE_TIME_NULLABLE = true;

		public static final boolean PREV_FIRE_TIME_NULLABLE = true;

		public static final boolean PRIORITY_NULLABLE = true;

		public static final boolean TRIGGER_STATE_NULLABLE = true;
		public static final int TRIGGER_STATE_LENGTH = 16;

		public static final boolean TRIGGER_TYPE_NULLABLE = true;
		public static final int TRIGGER_TYPE_LENGTH = 8;

		public static final boolean START_TIME_NULLABLE = true;

		public static final boolean END_TIME_NULLABLE = true;

		public static final boolean CALENDAR_NAME_NULLABLE = true;
		public static final int CALENDAR_NAME_LENGTH = 200;

		public static final boolean MISFIRE_INSTR_NULLABLE = true;

		public static final boolean JOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_JOB_DETAILS_ENTITY {

		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final int SCHED_NAME_LENGTH = 120;

		public static final boolean JOB_NAME_NULLABLE = false;
		public static final int JOB_NAME_LENGTH = 200;

		public static final boolean JOB_GROUP_NULLABLE = false;
		public static final int JOB_GROUP_LENGTH = 200;

		public static final boolean DESCRIPTION_NULLABLE = true;
		public static final int DESCRIPTION_LENGTH = 250;

		public static final boolean JOB_CLASS_NAME_NULLABLE = false;
		public static final int JOB_CLASS_NAME_LENGTH = 250;

		public static final boolean IS_DURABLE_NULLABLE = false;

		public static final boolean IS_NONCONCURRENT_NULLABLE = false;

		public static final boolean IS_UPDATE_DATA_NULLABLE = false;

		public static final boolean REQUESTS_RECOVERY_NULLABLE = false;

		public static final boolean JOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class SPR_SPRING_SESSION_ENTITY {

		public static final boolean PRIMARY_ID_NULLABLE = false;
		public static final int PRIMARY_ID_LENGTH = 36;

		public static final boolean SESSION_ID_NULLABLE = false;
		public static final int SESSION_ID_LENGTH = 36;

		public static final boolean CREATION_TIME_NULLABLE = false;

		public static final boolean LAST_ACCESS_TIME_NULLABLE = false;

		public static final boolean MAX_INACTIVE_INTERVAL_NULLABLE = false;

		public static final boolean EXPIRY_TIME_NULLABLE = false;

		public static final boolean PRINCIPAL_NAME_NULLABLE = true;
		public static final int PRINCIPAL_NAME_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class SPR_SPRING_SESSION_ATTRIBUTES_ENTITY {

		public static final boolean SESSION_PRIMARY_ID_NULLABLE = false;
		public static final int SESSION_PRIMARY_ID_LENGTH = 36;

		public static final boolean ATTRIBUTE_NAME_NULLABLE = false;
		public static final int ATTRIBUTE_NAME_LENGTH = 200;

		public static final boolean ATTRIBUTE_BYTES_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_LEASER_ENTITY {

		public static final boolean PROTOCOL_LEASER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_LEASER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_MARKET_CODE_NULLABLE = true;
		public static final int EXTERNAL_MARKET_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_MANDANT_CODE_NULLABLE = true;
		public static final int EXTERNAL_MANDANT_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE = true;
		public static final int EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_LANGUAGE_CODE_NULLABLE = true;
		public static final int EXTERNAL_LANGUAGE_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_SERVICE_CODE_NULLABLE = true;
		public static final int EXTERNAL_SERVICE_CODE_LENGTH = 30;

		public static final boolean IS_EXTERNAL_SYSTEM_SUPPORTED_NULLABLE = false;

		public static final boolean IS_IMPORT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_EXPORT_SUPPORTED_NULLABLE = false;

		public static final boolean IS_EXPORT_PROCESSING_SUPPORTED_NULLABLE = false;

		public static final boolean EXPORT_FILE_NAME_PATTERN_NULLABLE = true;
		public static final int EXPORT_FILE_NAME_PATTERN_LENGTH = 255;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ARCAD_ACTOR_ENTITY {

		public static final boolean ARCAD_ACTOR_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean FRR_BRS_NUMBER_NULLABLE = true;
		public static final int FRR_BRS_NUMBER_LENGTH = 10;

		public static final boolean REF_TYPE_ACTEUR_NULLABLE = true;
		public static final int REF_TYPE_ACTEUR_LENGTH = 3;

		public static final boolean MOT_DIRECTEUR_NULLABLE = true;
		public static final int MOT_DIRECTEUR_LENGTH = 20;

		public static final boolean NOM_COMMERCIAL_NULLABLE = true;
		public static final int NOM_COMMERCIAL_LENGTH = 32;

		public static final boolean RAISON_SOCIALE_NULLABLE = true;
		public static final int RAISON_SOCIALE_LENGTH = 32;

		public static final boolean DATE_CRE_AMONT_NULLABLE = true;

		public static final boolean DATE_RES_NULLABLE = true;

		public static final boolean CODE_MARQUE_NULLABLE = true;
		public static final int CODE_MARQUE_LENGTH = 2;

		public static final boolean CODE_PAYS_NULLABLE = true;
		public static final int CODE_PAYS_LENGTH = 2;

		public static final boolean CODE_PAYS_I_NULLABLE = true;
		public static final int CODE_PAYS_I_LENGTH = 2;

		public static final boolean IND_VN_NULLABLE = false;

		public static final boolean IND_PR_NULLABLE = false;

		public static final boolean IND_APV_NULLABLE = false;

		public static final boolean IND_VO_NULLABLE = false;

		public static final boolean IND_VL_NULLABLE = false;

		public static final boolean IND_APVL_NULLABLE = false;

		public static final boolean DATE_DEB_VN_NULLABLE = true;

		public static final boolean DATE_FIN_VN_NULLABLE = true;

		public static final boolean DATE_DEB_PR_NULLABLE = true;

		public static final boolean DATE_FIN_PR_NULLABLE = true;

		public static final boolean DATE_DEB_APV_NULLABLE = true;

		public static final boolean DATE_FIN_APV_NULLABLE = true;

		public static final boolean DATE_DEB_VO_NULLABLE = true;

		public static final boolean DATE_FIN_VO_NULLABLE = true;

		public static final boolean DATE_DEB_VL_NULLABLE = true;

		public static final boolean DATE_FIN_VL_NULLABLE = true;

		public static final boolean DATE_DEB_APVL_NULLABLE = true;

		public static final boolean DATE_FIN_APVL_NULLABLE = true;

		public static final boolean DATE_PERTE_VN_NULLABLE = true;

		public static final boolean DATE_PERTE_PR_NULLABLE = true;

		public static final boolean DATE_PERTE_APV_NULLABLE = true;

		public static final boolean DATE_PERTE_VO_NULLABLE = true;

		public static final boolean DATE_PERTE_VL_NULLABLE = true;

		public static final boolean DATE_PERTE_APVL_NULLABLE = true;

		public static final boolean RUE_PRINC_NULLABLE = true;
		public static final int RUE_PRINC_LENGTH = 32;

		public static final boolean LIEU_PRINC_NULLABLE = true;
		public static final int LIEU_PRINC_LENGTH = 32;

		public static final boolean CODE_POSTAL_PRINC_NULLABLE = true;
		public static final int CODE_POSTAL_PRINC_LENGTH = 8;

		public static final boolean VILLE_PRINC_NULLABLE = true;
		public static final int VILLE_PRINC_LENGTH = 32;

		public static final boolean CODE_PAYS_PRINC_NULLABLE = true;
		public static final int CODE_PAYS_PRINC_LENGTH = 2;

		public static final boolean LIB_PAYS_PRINC_NULLABLE = true;
		public static final int LIB_PAYS_PRINC_LENGTH = 32;

		public static final boolean PROV_PRINC_NULLABLE = true;
		public static final int PROV_PRINC_LENGTH = 2;

		public static final boolean LANGUE_PRINC_NULLABLE = true;
		public static final int LANGUE_PRINC_LENGTH = 2;

		public static final boolean RESP_PRINC_NULLABLE = true;
		public static final int RESP_PRINC_LENGTH = 32;

		public static final boolean EMAIL_PRINC_NULLABLE = true;
		public static final int EMAIL_PRINC_LENGTH = 70;

		public static final boolean TEL_PRINC_NULLABLE = true;
		public static final int TEL_PRINC_LENGTH = 20;

		public static final boolean FAX_PRINC_NULLABLE = true;
		public static final int FAX_PRINC_LENGTH = 20;

		public static final boolean NUM_SIREN_NULLABLE = true;
		public static final int NUM_SIREN_LENGTH = 16;

		public static final boolean CODE_FISCAL_NULLABLE = true;
		public static final int CODE_FISCAL_LENGTH = 16;

		public static final boolean TAX_ID_NULLABLE = true;
		public static final int TAX_ID_LENGTH = 16;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_LOG_ITEM_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean DATA_CONTEXT_CODE_NULLABLE = true;
		public static final int DATA_CONTEXT_CODE_LENGTH = 30;

		public static final boolean PROCESSED_RECORD_COUNT_NULLABLE = false;

		public static final boolean INSERTED_RECORD_COUNT_NULLABLE = false;

		public static final boolean UPDATED_RECORD_COUNT_NULLABLE = false;

		public static final boolean DELETED_RECORD_COUNT_NULLABLE = false;

		public static final boolean FAILED_RECORD_COUNT_NULLABLE = false;

		public static final boolean OPERATION_RESULT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ARCAD_ACTOR_ZONE_ENTITY {

		public static final boolean ARCAD_ASSIGNMENT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean NATURE_CODE_NULLABLE = false;
		public static final int NATURE_CODE_LENGTH = 2;

		public static final boolean ZONE_CODE_NULLABLE = false;
		public static final int ZONE_CODE_LENGTH = 4;

		public static final boolean REGION_CODE_NULLABLE = true;
		public static final int REGION_CODE_LENGTH = 4;

		public static final boolean BUSINESS_TYPE_NULLABLE = true;
		public static final int BUSINESS_TYPE_LENGTH = 2;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ARCAD_ZONE_ENTITY {

		public static final boolean ARCAD_ZONE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean ZONE_CODE_NULLABLE = false;
		public static final int ZONE_CODE_LENGTH = 4;

		public static final boolean REGION_CODE_NULLABLE = true;
		public static final int REGION_CODE_LENGTH = 4;

		public static final boolean BUSINESS_TYPE_NULLABLE = false;
		public static final int BUSINESS_TYPE_LENGTH = 2;

		public static final boolean ZONE_NAME_NULLABLE = true;
		public static final int ZONE_NAME_LENGTH = 20;

		public static final boolean LINKED_RRDI_NUMBER_NULLABLE = true;
		public static final int LINKED_RRDI_NUMBER_LENGTH = 10;

		public static final boolean RESPONSIBLE_USER_IDENT_NULLABLE = true;
		public static final int RESPONSIBLE_USER_IDENT_LENGTH = 7;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ARCAD_REGION_ENTITY {

		public static final boolean ARCAD_REGION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean REGION_CODE_NULLABLE = false;
		public static final int REGION_CODE_LENGTH = 4;

		public static final boolean BUSINESS_TYPE_NULLABLE = false;
		public static final int BUSINESS_TYPE_LENGTH = 2;

		public static final boolean REGION_NAME_NULLABLE = true;
		public static final int REGION_NAME_LENGTH = 20;

		public static final boolean LINKED_RRDI_NUMBER_NULLABLE = true;
		public static final int LINKED_RRDI_NUMBER_LENGTH = 10;

		public static final boolean RESPONSIBLE_USER_IDENT_NULLABLE = true;
		public static final int RESPONSIBLE_USER_IDENT_LENGTH = 7;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;
		public static final int CHANGED_AT_LENGTH = 100;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TRANSACTION_ENTITY {

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final boolean TRANSACTION_CODE_NULLABLE = false;
		public static final int TRANSACTION_CODE_LENGTH = 100;

		public static final boolean PARENT_TRANSACTION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY {

		public static final boolean CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE = false;
		public static final int CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_BUSINESS_CLASSIFICATION_NAME_NULLABLE = false;
		public static final int CUSTOMER_BUSINESS_CLASSIFICATION_NAME_LENGTH = 50;

		public static final boolean EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BUSINESS_TYPE_ENTITY {

		public static final boolean CUSTOMER_BUSINESS_TYPE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE = false;
		public static final int CUSTOMER_BUSINESS_TYPE_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_BUSINESS_TYPE_NAME_NULLABLE = false;
		public static final int CUSTOMER_BUSINESS_TYPE_NAME_LENGTH = 50;

		public static final boolean IS_LEASER_NULLABLE = false;

		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean IS_INTERNATIONAL_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = false;
		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;

		public static final boolean EXTERNAL_CUSTOMER_CATEGORY_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_CATEGORY_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_TRAFFIC_LIGHT_ENTITY {

		public static final boolean CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE = false;
		public static final int CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_TRAFFIC_LIGHT_NAME_NULLABLE = false;
		public static final int CUSTOMER_TRAFFIC_LIGHT_NAME_LENGTH = 50;

		public static final boolean IS_INTERNATIONAL_NULLABLE = false;

		public static final boolean COLOR_NULLABLE = false;
		public static final int COLOR_LENGTH = 7;

		public static final boolean EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_NULLABLE = true;
		public static final int EXTERNAL_CUSTOMER_TRAFFIC_LIGHT_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_CODE_NULLABLE = false;
		public static final int PROTOCOL_CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_TYPE_NULLABLE = false;
		public static final int DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final boolean PREMIUM_COMMENT_NULLABLE = true;

		public static final boolean IS_FLEET_SALES_INCONSISTENCY_NULLABLE = false;

		public static final boolean IS_PROFLEETS_INCONSISTENCY_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_TRN_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_CODE_NULLABLE = true;
		public static final int PROTOCOL_CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_TYPE_NULLABLE = true;
		public static final int DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final boolean PREMIUM_COMMENT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_PERSON_LOG_ENTITY {

		public static final boolean EXTERNAL_DEALER_PERSON_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_ENTITY {

		public static final boolean EXTERNAL_DEALER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_LOG_ENTITY {

		public static final boolean EXTERNAL_DEALER_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_SALES_AREA_ENTITY {

		public static final boolean EXTERNAL_SALES_AREA_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_SALES_AREA_LOG_ENTITY {

		public static final boolean EXTERNAL_SALES_AREA_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SALES_AREA_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_REGION_LOG_ENTITY {

		public static final boolean EXTERNAL_REGION_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_REGION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_REGION_ENTITY {

		public static final boolean EXTERNAL_REGION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_LOG_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_PERSON_LOG_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_PERSON_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_PERSON_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_LEASER_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_LEASER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_LEASER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_LEASER_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_LEASER_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_LEASER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_NUMBER_SEQUENCE_ENTITY {

		public static final boolean USER_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean NEXT_USER_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class OAUTH2_AUTHORIZED_CLIENT_ENTITY {

		public static final boolean CLIENT_REGISTRATION_ID_NULLABLE = false;
		public static final int CLIENT_REGISTRATION_ID_LENGTH = 100;

		public static final boolean PRINCIPAL_NAME_NULLABLE = false;
		public static final int PRINCIPAL_NAME_LENGTH = 200;

		public static final boolean ACCESS_TOKEN_TYPE_NULLABLE = false;
		public static final int ACCESS_TOKEN_TYPE_LENGTH = 100;

		public static final boolean ACCESS_TOKEN_VALUE_NULLABLE = false;

		public static final boolean ACCESS_TOKEN_ISSUED_AT_NULLABLE = false;

		public static final boolean ACCESS_TOKEN_EXPIRES_AT_NULLABLE = false;

		public static final boolean ACCESS_TOKEN_SCOPES_NULLABLE = true;
		public static final int ACCESS_TOKEN_SCOPES_LENGTH = 1000;

		public static final boolean REFRESH_TOKEN_VALUE_NULLABLE = true;

		public static final boolean REFRESH_TOKEN_ISSUED_AT_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_RRDI_NUMBER_ENTITY {

		public static final boolean CUSTOMER_RRDI_NUMBER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean DEACTIVATED_BY_NULLABLE = true;

		public static final boolean DEACTIVATED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_TRN_ENTITY {

		public static final boolean PROTOCOL_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_NEW_PROTOCOL_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = true;

		public static final boolean IS_CURRENT_PROFITABILITY_STUDY_VALID_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_TRN_ENTITY {

		public static final boolean CAR_MODEL_TRN_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CAR_MODEL_CODE_NULLABLE = false;
		public static final int CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean CAR_MODEL_NAME_NULLABLE = false;
		public static final int CAR_MODEL_NAME_LENGTH = 255;

		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = true;

		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_DEFINITION_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_DEFINITION_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean FULL_CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int FULL_CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean STATE_NULLABLE = true;
		public static final int STATE_LENGTH = 1;

		public static final boolean IS_SIGNIFICANT_NULLABLE = true;

		public static final boolean IS_SPECIFIC_CAR_MODEL_NULLABLE = false;

		public static final boolean IS_UPDATE_ENABLED_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean IS_CAR_MODEL_OPTION_DATA_GENERATED_NULLABLE = false;

		public static final boolean IS_CAR_MODEL_VERSION_DATA_GENERATED_NULLABLE = false;

		public static final boolean DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_PROMO_CODE_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_PROMO_CODE_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_PROMO_CODE_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_DEALER_ACCESS_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_DEALER_ACCESS_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_DEALER_ACCESS_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_DEALER_ACCESS_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_DEALER_ACCESS_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_DEALER_ACCESS_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_ENTITY {

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CODE_NULLABLE = false;
		public static final int PROTOCOL_REQUEST_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_REQUEST_TYPE_NULLABLE = false;
		public static final int PROTOCOL_REQUEST_TYPE_LENGTH = 1;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean CURRENT_PROFITABILITY_STUDY_ID_NULLABLE = true;

		public static final boolean CURRENT_FINANCIAL_APPROVAL_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_STATE_NULLABLE = false;
		public static final int PROTOCOL_REQUEST_STATE_LENGTH = 1;

		public static final boolean PROTOCOL_REQUEST_STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = true;

		public static final boolean RESPONSIBLE_USER_GROUP_NULLABLE = true;
		public static final int RESPONSIBLE_USER_GROUP_LENGTH = 1;

		public static final boolean ORIGINAL_VALID_SINCE_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean IS_PROTOCOL_DATA_SUPPORTED_NULLABLE = false;

		public static final boolean CURRENT_PROTOCOL_VALID_SINCE_NULLABLE = true;

		public static final boolean CURRENT_PROTOCOL_VALID_UNTIL_NULLABLE = true;

		public static final boolean CURRENT_PROTOCOL_FINANCING_TYPE_NULLABLE = true;
		public static final int CURRENT_PROTOCOL_FINANCING_TYPE_LENGTH = 1;

		public static final boolean CURRENT_PROTOCOL_COMMENT_NULLABLE = true;

		public static final boolean PROTOCOL_VALID_SINCE_NULLABLE = true;

		public static final boolean PROTOCOL_VALID_UNTIL_NULLABLE = true;

		public static final boolean PROTOCOL_FINANCING_TYPE_NULLABLE = true;
		public static final int PROTOCOL_FINANCING_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_COMMENT_NULLABLE = true;

		public static final boolean IS_PROTOCOL_DATA_CHANGED_NULLABLE = false;

		public static final boolean IS_PROTOCOL_CAR_MODEL_DATA_CHANGED_NULLABLE = false;

		public static final boolean IS_CAR_MODEL_SET_INCONSISTENT_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean LAST_PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_CODE_NULLABLE = false;
		public static final int PROTOCOL_REQUEST_CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CURRENT_CAR_COUNT_NULLABLE = true;

		public static final boolean CURRENT_DISCOUNT_NULLABLE = true;

		public static final boolean CURRENT_DISCOUNT_TYPE_NULLABLE = true;
		public static final int CURRENT_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean CURRENT_DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean CURRENT_DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean TRANSFORM_TYPE_NULLABLE = true;
		public static final int TRANSFORM_TYPE_LENGTH = 1;

		public static final boolean IS_CAR_MODEL_OPTION_DATA_CHANGED_NULLABLE = false;

		public static final boolean IS_CAR_MODEL_VERSION_DATA_CHANGED_NULLABLE = false;

		public static final boolean ORIGINAL_REQUESTED_CAR_COUNT_NULLABLE = true;

		public static final boolean ORIGINAL_REQUESTED_DISCOUNT_NULLABLE = true;

		public static final boolean ORIGINAL_REQUESTED_DISCOUNT_TYPE_NULLABLE = true;
		public static final int ORIGINAL_REQUESTED_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean REQUESTED_CAR_COUNT_NULLABLE = true;

		public static final boolean REQUESTED_DISCOUNT_NULLABLE = true;

		public static final boolean REQUESTED_DISCOUNT_TYPE_NULLABLE = true;
		public static final int REQUESTED_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean REQUESTED_DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean REQUESTED_DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean IS_FLEET_SALES_INCONSISTENCY_NULLABLE = false;

		public static final boolean IS_PROFLEETS_INCONSISTENCY_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_CAR_MODEL_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_CAR_MODEL_TYPE_NULLABLE = false;
		public static final int EXTERNAL_PROTOCOL_CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_CAR_MODEL_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_CAR_MODEL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_TYPE_NULLABLE = false;
		public static final int EXTERNAL_CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_LOG_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CONTACT_PERSON_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CONTACT_PERSON_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean FIRST_NAME_NULLABLE = true;
		public static final int FIRST_NAME_LENGTH = 100;

		public static final boolean LAST_NAME_NULLABLE = true;
		public static final int LAST_NAME_LENGTH = 100;

		public static final boolean SALUTATION_NULLABLE = true;
		public static final int SALUTATION_LENGTH = 30;

		public static final boolean JOB_NAME_NULLABLE = true;
		public static final int JOB_NAME_LENGTH = 100;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean MOBILE_NULLABLE = true;
		public static final int MOBILE_LENGTH = 20;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_LEASER_ENTITY {

		public static final boolean CUSTOMER_LEASER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean LEASER_CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_LEASER_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_LEASER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_LEASER_LOG_ENTITY {

		public static final boolean EXTERNAL_CUSTOMER_LEASER_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CUSTOMER_LEASER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_BRAND_ENTITY {

		public static final boolean CAR_BRAND_ID_NULLABLE = false;

		public static final boolean CAR_BRAND_CODE_NULLABLE = false;
		public static final int CAR_BRAND_CODE_LENGTH = 30;

		public static final boolean CAR_BRAND_NAME_NULLABLE = false;
		public static final int CAR_BRAND_NAME_LENGTH = 50;

		public static final boolean EXTERNAL_CAR_BRAND_CODE_NULLABLE = true;
		public static final int EXTERNAL_CAR_BRAND_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_DEALER_PERSON_ENTITY {

		public static final boolean PROTOCOL_REQUEST_DEALER_PERSON_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean DEALER_PERSON_IDENT_NULLABLE = false;
		public static final int DEALER_PERSON_IDENT_LENGTH = 30;

		public static final boolean FIRST_NAME_NULLABLE = true;
		public static final int FIRST_NAME_LENGTH = 100;

		public static final boolean LAST_NAME_NULLABLE = true;
		public static final int LAST_NAME_LENGTH = 100;

		public static final boolean PHONE_NULLABLE = true;
		public static final int PHONE_LENGTH = 20;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean TOTAL_CAR_COUNT_NULLABLE = true;

		public static final boolean ZERO_TOTAL_COUNT_REASON_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_POOL_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_POOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE = false;

		public static final boolean CAR_BRAND_ID_NULLABLE = true;

		public static final boolean CAR_BRAND_NAME_NULLABLE = true;
		public static final int CAR_BRAND_NAME_LENGTH = 50;

		public static final boolean PASSENGER_CAR_COUNT_NULLABLE = true;

		public static final boolean COMMERCIAL_CAR_COUNT_NULLABLE = true;

		public static final boolean TOTAL_CAR_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY {

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean COUNTRY_ISO2_CODE_NULLABLE = false;
		public static final int COUNTRY_ISO2_CODE_LENGTH = 2;

		public static final boolean PSA_BRAND_CODE_NULLABLE = false;
		public static final int PSA_BRAND_CODE_LENGTH = 30;

		public static final boolean CURRENCY_NAME_NULLABLE = false;
		public static final int CURRENCY_NAME_LENGTH = 30;

		public static final boolean FINANCING_MODE_NAME_NULLABLE = true;
		public static final int FINANCING_MODE_NAME_LENGTH = 30;

		public static final boolean IS_STELLANTIS_FINANCING_NULLABLE = false;

		public static final boolean FINANCING_TYPE_NULLABLE = false;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean PROMO_CODE_NULLABLE = true;
		public static final int PROMO_CODE_LENGTH = 30;

		public static final boolean ORIGINAL_CAR_POOL_TOTAL_COUNT_NULLABLE = true;

		public static final boolean CAR_POOL_TOTAL_COUNT_NULLABLE = true;

		public static final boolean ORIGINAL_OTHER_CAR_MODELS_COUNT_NULLABLE = true;

		public static final boolean OTHER_CAR_MODELS_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_SEGMENT_ENTITY {

		public static final boolean CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CAR_SEGMENT_CODE_NULLABLE = false;
		public static final int CAR_SEGMENT_CODE_LENGTH = 30;

		public static final boolean CAR_SEGMENT_NAME_NULLABLE = false;
		public static final int CAR_SEGMENT_NAME_LENGTH = 100;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = true;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean IS_ESTIMATED_TOTAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_SEGMENT_CONFIGURATION_ENTITY {

		public static final boolean CAR_SEGMENT_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BRAND_CONFIGURATION_ENTITY {

		public static final boolean CAR_BRAND_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CAR_BRAND_ID_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY {

		public static final boolean CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean PASSENGER_CAR_LIFETIME_NULLABLE = true;

		public static final boolean ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE = true;

		public static final boolean COMMERCIAL_CAR_LIFETIME_NULLABLE = true;

		public static final boolean ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE = true;

		public static final boolean TOTAL_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean PEUGEOT_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean CITROEN_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean DS_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean OPEL_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean ELECTRIC_THERMIC_SHARE_NULLABLE = true;

		public static final boolean FINANCING_TYPE_ID_NULLABLE = true;

		public static final boolean LEASER_PASSENGER_CAR_LIFETIME_NULLABLE = true;

		public static final boolean LEASER_ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE = true;

		public static final boolean LEASER_COMMERCIAL_CAR_LIFETIME_NULLABLE = true;

		public static final boolean LEASER_ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE = true;

		public static final boolean LEASER_TOTAL_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean LEASER_PEUGEOT_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean LEASER_CITROEN_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean LEASER_DS_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean LEASER_OPEL_ANNUAL_DEMAND_NULLABLE = true;

		public static final boolean LEASER_ELECTRIC_THERMIC_SHARE_NULLABLE = true;

		public static final boolean CONVERTERS_NULLABLE = true;

		public static final boolean CAR_POOL_CAR_COUNT_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_CAR_POOL_ENTITY {

		public static final boolean CUSTOMER_CAR_POOL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE = false;

		public static final boolean CAR_BRAND_ID_NULLABLE = true;

		public static final boolean IS_TOTAL_NULLABLE = false;

		public static final boolean IS_OTHER_CAR_BRANDS_NULLABLE = false;

		public static final boolean CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_AF1X_ENTITY {

		public static final boolean CRONOS_AF1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean NUM_AFF_NULLABLE = false;
		public static final int NUM_AFF_LENGTH = 10;

		public static final boolean DATE_BDC_NULLABLE = true;

		public static final boolean REF_CLI_NULLABLE = true;
		public static final int REF_CLI_LENGTH = 20;

		public static final boolean REF_INT_NULLABLE = true;
		public static final int REF_INT_LENGTH = 20;

		public static final boolean VIP_TAXI_AMB_NULLABLE = true;
		public static final int VIP_TAXI_AMB_LENGTH = 1;

		public static final boolean CLIENT_NULLABLE = true;
		public static final int CLIENT_LENGTH = 7;

		public static final boolean CODE_PROTO_NULLABLE = true;
		public static final int CODE_PROTO_LENGTH = 30;

		public static final boolean URL_PROTO_NULLABLE = true;
		public static final int URL_PROTO_LENGTH = 200;

		public static final boolean CANAL_NULLABLE = true;
		public static final int CANAL_LENGTH = 30;

		public static final boolean SS_CANAL_NULLABLE = true;
		public static final int SS_CANAL_LENGTH = 30;

		public static final boolean SS_SS_CANAL_NULLABLE = true;
		public static final int SS_SS_CANAL_LENGTH = 30;

		public static final boolean USER_CREATION_NULLABLE = true;
		public static final int USER_CREATION_LENGTH = 8;

		public static final boolean DATE_CREATION_NULLABLE = true;

		public static final boolean DATE_MODIF_NULLABLE = true;

		public static final boolean USER_MODIF_NULLABLE = true;
		public static final int USER_MODIF_LENGTH = 8;

		public static final boolean DATE_ANNULATION_NULLABLE = true;

		public static final boolean USER_ANNULATION_NULLABLE = true;
		public static final int USER_ANNULATION_LENGTH = 8;

		public static final boolean DATE_LIV_SOUH_NULLABLE = true;

		public static final boolean CONTACT_NULLABLE = true;
		public static final int CONTACT_LENGTH = 20;

		public static final boolean MODE_ACQ_NULLABLE = true;
		public static final int MODE_ACQ_LENGTH = 30;

		public static final boolean TYPE_SERVI_NULLABLE = true;
		public static final int TYPE_SERVI_LENGTH = 1;

		public static final boolean DATE_LIV_ANN_NULLABLE = true;

		public static final boolean AFF_FAC_NULLABLE = true;
		public static final int AFF_FAC_LENGTH = 1;

		public static final boolean EOTP_REMISE_PRINC_NULLABLE = true;
		public static final int EOTP_REMISE_PRINC_LENGTH = 30;

		public static final boolean EOTP_REMISE_EXCEP_NULLABLE = true;
		public static final int EOTP_REMISE_EXCEP_LENGTH = 30;

		public static final boolean OPE_PROMO1_NULLABLE = true;
		public static final int OPE_PROMO1_LENGTH = 2;

		public static final boolean OPE_PROMO2_NULLABLE = true;
		public static final int OPE_PROMO2_LENGTH = 2;

		public static final boolean COMMENTAIRE_PF_NULLABLE = true;
		public static final int COMMENTAIRE_PF_LENGTH = 140;

		public static final boolean COMMENTAIRE_CLIENT_NULLABLE = true;
		public static final int COMMENTAIRE_CLIENT_LENGTH = 140;

		public static final boolean COMMENTAIRE_DISTRI_NULLABLE = true;
		public static final int COMMENTAIRE_DISTRI_LENGTH = 140;

		public static final boolean NB_VHL_NULLABLE = true;
		public static final int NB_VHL_LENGTH = 5;

		public static final boolean CODE_FLOTTE_NULLABLE = true;
		public static final int CODE_FLOTTE_LENGTH = 6;

		public static final boolean STATUT_NULLABLE = true;
		public static final int STATUT_LENGTH = 1;

		public static final boolean PSV_SOUSCRIP_PROTO_NULLABLE = true;
		public static final int PSV_SOUSCRIP_PROTO_LENGTH = 7;

		public static final boolean RD_LABEL_NULLABLE = true;
		public static final int RD_LABEL_LENGTH = 12;

		public static final boolean OD_ADM_PROJECT_CODE_NULLABLE = true;
		public static final int OD_ADM_PROJECT_CODE_LENGTH = 15;

		public static final boolean OD_ADM_OFFER_IDENT_NULLABLE = true;
		public static final int OD_ADM_OFFER_IDENT_LENGTH = 15;

		public static final boolean OD_LEASER_EN_CODE_NULLABLE = true;
		public static final int OD_LEASER_EN_CODE_LENGTH = 7;

		public static final boolean PT_BUYBACK_TYPE_NULLABLE = true;
		public static final int PT_BUYBACK_TYPE_LENGTH = 1;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_DT1X_ENTITY {

		public static final boolean CRONOS_DT1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean DT_ID_NULLABLE = false;
		public static final int DT_ID_LENGTH = 20;

		public static final boolean DT_CODE_NULLABLE = true;
		public static final int DT_CODE_LENGTH = 16;

		public static final boolean DT_LABEL_NULLABLE = true;
		public static final int DT_LABEL_LENGTH = 256;

		public static final boolean DT_PRICE_NULLABLE = true;

		public static final boolean DT_DISCOUNT_NULLABLE = true;

		public static final boolean DT_OD_NUMBER_NULLABLE = true;
		public static final int DT_OD_NUMBER_LENGTH = 10;

		public static final boolean DT_DL_NUMBER_NULLABLE = true;
		public static final int DT_DL_NUMBER_LENGTH = 5;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_DP1X_ENTITY {

		public static final boolean CRONOS_DP1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean DP_ID_NULLABLE = false;
		public static final int DP_ID_LENGTH = 20;

		public static final boolean DP_RD_CODE_NULLABLE = true;
		public static final int DP_RD_CODE_LENGTH = 16;

		public static final boolean DP_LD_VALUE_NULLABLE = true;
		public static final int DP_LD_VALUE_LENGTH = 256;

		public static final boolean DP_PURCHASING_PRICE_NULLABLE = true;

		public static final boolean DP_SELLING_PRICE_NULLABLE = true;

		public static final boolean DP_OUTGOINGS_NULLABLE = true;
		public static final int DP_OUTGOINGS_LENGTH = 10;

		public static final boolean DP_EOTP_NULLABLE = true;
		public static final int DP_EOTP_LENGTH = 30;

		public static final boolean DP_OD_NUMBER_NULLABLE = true;
		public static final int DP_OD_NUMBER_LENGTH = 10;

		public static final boolean DP_DL_NUMBER_NULLABLE = true;
		public static final int DP_DL_NUMBER_LENGTH = 5;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_LA1X_ENTITY {

		public static final boolean CRONOS_LA1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean NUM_AFF_NULLABLE = false;
		public static final int NUM_AFF_LENGTH = 10;

		public static final boolean NUM_LIG_AFF_NULLABLE = false;
		public static final int NUM_LIG_AFF_LENGTH = 5;

		public static final boolean ID_TITRE_NULLABLE = true;
		public static final int ID_TITRE_LENGTH = 15;

		public static final boolean NB_VEH_NULLABLE = true;
		public static final int NB_VEH_LENGTH = 5;

		public static final boolean COMMENTAIRE_NULLABLE = true;
		public static final int COMMENTAIRE_LENGTH = 140;

		public static final boolean TYPE_FICHE_PRIX_NULLABLE = true;
		public static final int TYPE_FICHE_PRIX_LENGTH = 1;

		public static final boolean DELAI_PAIEMENT_NULLABLE = true;
		public static final int DELAI_PAIEMENT_LENGTH = 5;

		public static final boolean MONTANT_REMISE_EX_NULLABLE = true;
		public static final int MONTANT_REMISE_EX_LENGTH = 11;

		public static final boolean LIBELLE_REMISE_EX_NULLABLE = true;
		public static final int LIBELLE_REMISE_EX_LENGTH = 256;

		public static final boolean TEXTE_BAS_FAC_NULLABLE = true;
		public static final int TEXTE_BAS_FAC_LENGTH = 420;

		public static final boolean MONTANT_VALO_NULLABLE = true;
		public static final int MONTANT_VALO_LENGTH = 11;

		public static final boolean STATUT_VALO_NULLABLE = true;
		public static final int STATUT_VALO_LENGTH = 1;

		public static final boolean DATE_MAJ_VALO_NULLABLE = true;

		public static final boolean USER_CREATION_NULLABLE = true;
		public static final int USER_CREATION_LENGTH = 8;

		public static final boolean DATE_CREATION_NULLABLE = true;

		public static final boolean DATE_MODIF_NULLABLE = true;

		public static final boolean USER_MODIF_NULLABLE = true;
		public static final int USER_MODIF_LENGTH = 8;

		public static final boolean PSV_DEMANDEUR_NULLABLE = true;
		public static final int PSV_DEMANDEUR_LENGTH = 7;

		public static final boolean PSV_FACTURE_NULLABLE = true;
		public static final int PSV_FACTURE_LENGTH = 7;

		public static final boolean PSV_BENE_VENTE_NULLABLE = true;
		public static final int PSV_BENE_VENTE_LENGTH = 7;

		public static final boolean DATE_ANNULATION_AFF_NULLABLE = true;

		public static final boolean USER_ANNULATION_NULLABLE = true;
		public static final int USER_ANNULATION_LENGTH = 8;

		public static final boolean OPTIONS_CREATION_NULLABLE = true;
		public static final int OPTIONS_CREATION_LENGTH = 1000;

		public static final boolean STATUT_NULLABLE = true;
		public static final int STATUT_LENGTH = 1;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_EN1X_ENTITY {

		public static final boolean CRONOS_EN1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean CODE_ENTI_NULLABLE = false;
		public static final int CODE_ENTI_LENGTH = 7;

		public static final boolean RAISON_SOCIALE_NULLABLE = true;
		public static final int RAISON_SOCIALE_LENGTH = 128;

		public static final boolean ID_FISCAL_NULLABLE = true;
		public static final int ID_FISCAL_LENGTH = 16;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_CF1X_ENTITY {

		public static final boolean CRONOS_CF1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean CCF_NULLABLE = false;
		public static final int CCF_LENGTH = 8;

		public static final boolean TYPE_NULLABLE = true;
		public static final int TYPE_LENGTH = 2;

		public static final boolean CAR_NULLABLE = true;
		public static final int CAR_LENGTH = 6;

		public static final boolean USER_CREATION_NULLABLE = true;
		public static final int USER_CREATION_LENGTH = 8;

		public static final boolean DATE_CREATION_NULLABLE = true;

		public static final boolean USER_MODIF_NULLABLE = true;
		public static final int USER_MODIF_LENGTH = 8;

		public static final boolean DATE_MODIF_NULLABLE = true;

		public static final boolean USER_MODIF_SERVI_NULLABLE = true;
		public static final int USER_MODIF_SERVI_LENGTH = 8;

		public static final boolean DATE_MODIF_SERVI_NULLABLE = true;

		public static final boolean DATE_ANNUL_NULLABLE = true;

		public static final boolean MOTIF_ANNUL_NULLABLE = true;
		public static final int MOTIF_ANNUL_LENGTH = 10;

		public static final boolean BDC_NULLABLE = true;
		public static final int BDC_LENGTH = 8;

		public static final boolean NUM_DOSSIER_NULLABLE = true;
		public static final int NUM_DOSSIER_LENGTH = 20;

		public static final boolean PSV_NULLABLE = true;
		public static final int PSV_LENGTH = 7;

		public static final boolean APPORTEUR_AFFAIRES_NULLABLE = true;
		public static final int APPORTEUR_AFFAIRES_LENGTH = 7;

		public static final boolean CODE_VENDEUR_NULLABLE = true;
		public static final int CODE_VENDEUR_LENGTH = 12;

		public static final boolean CANAL_NULLABLE = true;
		public static final int CANAL_LENGTH = 30;

		public static final boolean SS_CANAL_NULLABLE = true;
		public static final int SS_CANAL_LENGTH = 30;

		public static final boolean SS_SS_CANAL_NULLABLE = true;
		public static final int SS_SS_CANAL_LENGTH = 30;

		public static final boolean DATE_LIV_ANNONCEE_NULLABLE = true;

		public static final boolean IND_FLAG_TOT_NULLABLE = true;
		public static final int IND_FLAG_TOT_LENGTH = 1;

		public static final boolean ORIGINE_NULLABLE = true;
		public static final int ORIGINE_LENGTH = 30;

		public static final boolean OBSERVATIONS_NULLABLE = true;
		public static final int OBSERVATIONS_LENGTH = 10;

		public static final boolean TYPE_CLIENT_NULLABLE = true;
		public static final int TYPE_CLIENT_LENGTH = 1;

		public static final boolean FILLER_NULLABLE = true;
		public static final int FILLER_LENGTH = 1;

		public static final boolean NUM_AFF_NULLABLE = true;
		public static final int NUM_AFF_LENGTH = 10;

		public static final boolean NUM_LIGNE_AFF_NULLABLE = true;
		public static final int NUM_LIGNE_AFF_LENGTH = 5;

		public static final boolean INSTRUCTION_NULLABLE = true;
		public static final int INSTRUCTION_LENGTH = 1;

		public static final boolean NUM_CONTRAT_FIN_NULLABLE = true;
		public static final int NUM_CONTRAT_FIN_LENGTH = 20;

		public static final boolean DATE_CONTRAT_FIN_NULLABLE = true;

		public static final boolean MODE_PAIEMENT_NULLABLE = true;
		public static final int MODE_PAIEMENT_LENGTH = 30;

		public static final boolean DATE_CREATION_BDC_NULLABLE = true;

		public static final boolean DATE_ANN_SYS_RDS_NULLABLE = true;

		public static final boolean DATE_ANN_SAISIE_BDC_NULLABLE = true;

		public static final boolean DATE_ANN_SYS_CCF_NULLABLE = true;

		public static final boolean DATE_ANN_SAISIE_CCF1_NULLABLE = true;

		public static final boolean DATE_ANN_SAISIE_CCF_NULLABLE = true;

		public static final boolean TITRE_NULLABLE = true;
		public static final int TITRE_LENGTH = 15;

		public static final boolean DATE_ANN_SERVI3_NULLABLE = true;

		public static final boolean PROMO1_NULLABLE = true;
		public static final int PROMO1_LENGTH = 2;

		public static final boolean PROMO2_NULLABLE = true;
		public static final int PROMO2_LENGTH = 2;

		public static final boolean FLOTTE_NULLABLE = true;
		public static final int FLOTTE_LENGTH = 6;

		public static final boolean REMISE_NULLABLE = true;
		public static final int REMISE_LENGTH = 13;

		public static final boolean ANCIEN_VHL_NULLABLE = true;
		public static final int ANCIEN_VHL_LENGTH = 1;

		public static final boolean REPRISE_ANCIEN_VHL_NULLABLE = true;
		public static final int REPRISE_ANCIEN_VHL_LENGTH = 1;

		public static final boolean VIN_REPRIS_NULLABLE = true;
		public static final int VIN_REPRIS_LENGTH = 17;

		public static final boolean MARQUE_REPRIS_NULLABLE = true;
		public static final int MARQUE_REPRIS_LENGTH = 30;

		public static final boolean MODELE_NULLABLE = true;
		public static final int MODELE_LENGTH = 200;

		public static final boolean AM_NULLABLE = true;
		public static final int AM_LENGTH = 6;

		public static final boolean TYPUTIL_CCF_NULLABLE = true;
		public static final int TYPUTIL_CCF_LENGTH = 1;

		public static final boolean NUM_LOT_NULLABLE = true;
		public static final int NUM_LOT_LENGTH = 5;

		public static final boolean CCF_VS_NULLABLE = true;

		public static final boolean CO_VS_OCVS_NULLABLE = true;
		public static final int CO_VS_OCVS_LENGTH = 10;

		public static final boolean CO_VS_PARK_NULLABLE = true;
		public static final int CO_VS_PARK_LENGTH = 4;

		public static final boolean CO_VS_MANAGER_CODE_NULLABLE = true;
		public static final int CO_VS_MANAGER_CODE_LENGTH = 2;

		public static final boolean CO_VS_CENTRE_ANIM_NULLABLE = true;
		public static final int CO_VS_CENTRE_ANIM_LENGTH = 5;

		public static final boolean CO_VS_USE_MODE_NULLABLE = true;
		public static final int CO_VS_USE_MODE_LENGTH = 2;

		public static final boolean INDICATEUR_VCG_NULLABLE = true;

		public static final boolean CO_FUNDED_BATTERY_NULLABLE = true;

		public static final boolean CO_RENTER_CUST_TYPE_NULLABLE = true;
		public static final int CO_RENTER_CUST_TYPE_LENGTH = 1;

		public static final boolean CO_TRN_CODIGO_OUT_NULLABLE = true;
		public static final int CO_TRN_CODIGO_OUT_LENGTH = 8;

		public static final boolean CO_CLI_C1ST_ID_NULLABLE = true;
		public static final int CO_CLI_C1ST_ID_LENGTH = 18;

		public static final boolean CO_OXC_AVANTAGE_NULLABLE = true;

		public static final boolean CO_PAI_PRIXCATALOHT_NULLABLE = true;

		public static final boolean CO_PAI_PRIXCATALOTTC_NULLABLE = true;

		public static final boolean CO_PAI_PRIXNETHT_NULLABLE = true;

		public static final boolean CO_PAI_PRIXNETTTC_NULLABLE = true;

		public static final boolean CO_CDC_REM_POR_GLOB_NULLABLE = true;

		public static final boolean CO_CDC_REM_POR_B2B_NULLABLE = true;

		public static final boolean CO_CDC_MONT_HT_B2B_NULLABLE = true;

		public static final boolean CO_CDC_MONT_TTC_B2B_NULLABLE = true;

		public static final boolean CO_CDC_MONT_HT_GLOB_NULLABLE = true;

		public static final boolean CO_CDC_MONT_TTC_GLOB_NULLABLE = true;

		public static final boolean CO_CDC_PROTO_ID_PRT_NULLABLE = true;
		public static final int CO_CDC_PROTO_ID_PRT_LENGTH = 30;

		public static final boolean CO_OXC_TYPEACQUIS_NULLABLE = true;

		public static final boolean CO_SFI_CODSOCFINAN_NULLABLE = true;
		public static final int CO_SFI_CODSOCFINAN_LENGTH = 3;

		public static final boolean CO_CLI_NUMERO_RA_NULLABLE = true;
		public static final int CO_CLI_NUMERO_RA_LENGTH = 6;

		public static final boolean CO_CDC_COMMDE_LEASER_NULLABLE = true;
		public static final int CO_CDC_COMMDE_LEASER_LENGTH = 30;

		public static final boolean CO_CDC_CONTREMARQUE_NULLABLE = true;
		public static final int CO_CDC_CONTREMARQUE_LENGTH = 64;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_CF2X_ENTITY {

		public static final boolean CRONOS_CF2X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean CCF_NULLABLE = false;
		public static final int CCF_LENGTH = 8;

		public static final boolean TYPE_NULLABLE = false;
		public static final int TYPE_LENGTH = 10;

		public static final boolean CIVIL_NULLABLE = true;
		public static final int CIVIL_LENGTH = 30;

		public static final boolean NOM_NULLABLE = true;
		public static final int NOM_LENGTH = 120;

		public static final boolean PRENOM_NULLABLE = true;
		public static final int PRENOM_LENGTH = 60;

		public static final boolean ENTREPRISE_NULLABLE = true;
		public static final int ENTREPRISE_LENGTH = 60;

		public static final boolean SOCIETE_MERE_NULLABLE = true;
		public static final int SOCIETE_MERE_LENGTH = 200;

		public static final boolean SECTEUR_NULLABLE = true;
		public static final int SECTEUR_LENGTH = 30;

		public static final boolean TVA_NULLABLE = true;
		public static final int TVA_LENGTH = 15;

		public static final boolean AD_NULLABLE = true;
		public static final int AD_LENGTH = 38;

		public static final boolean COMPLEMENT_AD_NULLABLE = true;
		public static final int COMPLEMENT_AD_LENGTH = 280;

		public static final boolean PROVINCE_AD_NULLABLE = true;
		public static final int PROVINCE_AD_LENGTH = 128;

		public static final boolean CP_AD_NULLABLE = true;
		public static final int CP_AD_LENGTH = 24;

		public static final boolean VILLE_AD_NULLABLE = true;
		public static final int VILLE_AD_LENGTH = 128;

		public static final boolean PAYS_AD_NULLABLE = true;
		public static final int PAYS_AD_LENGTH = 32;

		public static final boolean PROFESSION_NULLABLE = true;
		public static final int PROFESSION_LENGTH = 30;

		public static final boolean LANGUE_NULLABLE = true;
		public static final int LANGUE_LENGTH = 30;

		public static final boolean DATE_NAISSANCE_NULLABLE = true;

		public static final boolean NUM_SECU_NULLABLE = true;
		public static final int NUM_SECU_LENGTH = 64;

		public static final boolean PROG_FIDEL_NULLABLE = true;
		public static final int PROG_FIDEL_LENGTH = 30;

		public static final boolean TEL_PORT_PERSO_NULLABLE = true;
		public static final int TEL_PORT_PERSO_LENGTH = 80;

		public static final boolean TEL_FIXE_PRO_NULLABLE = true;
		public static final int TEL_FIXE_PRO_LENGTH = 80;

		public static final boolean TEL_FIXE_PERSO_NULLABLE = true;
		public static final int TEL_FIXE_PERSO_LENGTH = 80;

		public static final boolean MAIL_PERSO_NULLABLE = true;
		public static final int MAIL_PERSO_LENGTH = 160;

		public static final boolean MAIL_PRO_NULLABLE = true;
		public static final int MAIL_PRO_LENGTH = 160;

		public static final boolean TYPE_CCF_NULLABLE = true;
		public static final int TYPE_CCF_LENGTH = 2;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_TI1X_ENTITY {

		public static final boolean CRONOS_TI1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean ID_NULLABLE = false;
		public static final int ID_LENGTH = 15;

		public static final boolean VERSION_NULLABLE = true;
		public static final int VERSION_LENGTH = 16;

		public static final boolean HAB_EXT_NULLABLE = true;
		public static final int HAB_EXT_LENGTH = 4;

		public static final boolean HAB_INT_NULLABLE = true;
		public static final int HAB_INT_LENGTH = 4;

		public static final boolean OPTION_NULLABLE = true;
		public static final int OPTION_LENGTH = 7;

		public static final boolean GROUPANTE_NULLABLE = true;
		public static final int GROUPANTE_LENGTH = 7;

		public static final boolean IND_CONFID_NULLABLE = true;
		public static final int IND_CONFID_LENGTH = 1;

		public static final boolean IND_VISI_RESEAU_NULLABLE = true;
		public static final int IND_VISI_RESEAU_LENGTH = 1;

		public static final boolean IND_GV_NULLABLE = true;
		public static final int IND_GV_LENGTH = 1;

		public static final boolean IND_SSL_NULLABLE = true;
		public static final int IND_SSL_LENGTH = 1;

		public static final boolean IND_VPVU_NULLABLE = true;
		public static final int IND_VPVU_LENGTH = 1;

		public static final boolean IND_ETRANGER_NULLABLE = true;
		public static final int IND_ETRANGER_LENGTH = 1;

		public static final boolean IND_MODIF_RESEAU_NULLABLE = true;
		public static final int IND_MODIF_RESEAU_LENGTH = 1;

		public static final boolean IND_VISI_FLOTTE_NULLABLE = true;
		public static final int IND_VISI_FLOTTE_LENGTH = 1;

		public static final boolean STATUT_TIT_GROUPANTE_NULLABLE = true;
		public static final int STATUT_TIT_GROUPANTE_LENGTH = 1;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_VE1X_ENTITY {

		public static final boolean CRONOS_VE1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean CAF_NULLABLE = true;
		public static final int CAF_LENGTH = 8;

		public static final boolean DATE_ANNULATION_NULLABLE = true;

		public static final boolean CAR_NULLABLE = false;
		public static final int CAR_LENGTH = 6;

		public static final boolean VIN_NULLABLE = true;
		public static final int VIN_LENGTH = 17;

		public static final boolean POS_LOG_NULLABLE = true;
		public static final int POS_LOG_LENGTH = 3;

		public static final boolean POS_LOG_SIMPL_NULLABLE = true;
		public static final int POS_LOG_SIMPL_LENGTH = 2;

		public static final boolean TITRE_NULLABLE = true;
		public static final int TITRE_LENGTH = 15;

		public static final boolean TITRE_EC_MODIF_NULLABLE = true;
		public static final int TITRE_EC_MODIF_LENGTH = 1;

		public static final boolean REF_LOC_NULLABLE = true;
		public static final int REF_LOC_LENGTH = 10;

		public static final boolean NRE_NULLABLE = true;
		public static final int NRE_LENGTH = 20;

		public static final boolean ATTRIBUTS_GESTION_NULLABLE = true;
		public static final int ATTRIBUTS_GESTION_LENGTH = 350;

		public static final boolean NUM_MOTEUR_NULLABLE = true;
		public static final int NUM_MOTEUR_LENGTH = 11;

		public static final boolean HOMOLOGUE_NULLABLE = true;
		public static final int HOMOLOGUE_LENGTH = 1;

		public static final boolean CONTREMARQUE_NULLABLE = true;
		public static final int CONTREMARQUE_LENGTH = 5;

		public static final boolean SERVICE_RESP_NULLABLE = true;
		public static final int SERVICE_RESP_LENGTH = 7;

		public static final boolean PERIODE_IMPUTATION_NULLABLE = true;
		public static final int PERIODE_IMPUTATION_LENGTH = 8;

		public static final boolean UP_NULLABLE = true;
		public static final int UP_LENGTH = 2;

		public static final boolean CRISE_NULLABLE = true;
		public static final int CRISE_LENGTH = 1;

		public static final boolean DATE_PREV_EXTR_NULLABLE = true;

		public static final boolean DATE_EXTR_NULLABLE = true;

		public static final boolean DATE_PREV_REP_NULLABLE = true;

		public static final boolean DATE_REP_NULLABLE = true;

		public static final boolean DATE_EFER_NULLABLE = true;

		public static final boolean DATE_SMON_NULLABLE = true;

		public static final boolean DATE_PROD_NULLABLE = true;

		public static final boolean ANO_CARTER_NULLABLE = true;
		public static final int ANO_CARTER_LENGTH = 5;

		public static final boolean DATE_ECOM_PREV_NULLABLE = true;

		public static final boolean DATE_ECOM_NULLABLE = true;

		public static final boolean DATE_PREV_MAD_PAYS_NULLABLE = true;

		public static final boolean DATE_MAD_PAYS_NULLABLE = true;

		public static final boolean EXP_DIRECTE_NULLABLE = true;
		public static final int EXP_DIRECTE_LENGTH = 1;

		public static final boolean DATE_ARRIVEE_PARC_NULLABLE = true;

		public static final boolean PARC_NULLABLE = true;
		public static final int PARC_LENGTH = 9;

		public static final boolean AVARIE_NULLABLE = true;
		public static final int AVARIE_LENGTH = 1;

		public static final boolean DATE_SORTIE_PARC_NULLABLE = true;

		public static final boolean TRANSPORT_HORS_ZONE_NULLABLE = true;
		public static final int TRANSPORT_HORS_ZONE_LENGTH = 1;

		public static final boolean DATE_AAD_PREV_NULLABLE = true;

		public static final boolean DATE_AAD_T_NULLABLE = true;

		public static final boolean LIEU_AAD_T_PSV_NULLABLE = true;
		public static final int LIEU_AAD_T_PSV_LENGTH = 7;

		public static final boolean LIEU_AAD_T_OCCU_NULLABLE = true;
		public static final int LIEU_AAD_T_OCCU_LENGTH = 2;

		public static final boolean AVARIE_AAD_T_NULLABLE = true;
		public static final int AVARIE_AAD_T_LENGTH = 1;

		public static final boolean RESERVE_AAD_T_NULLABLE = true;
		public static final int RESERVE_AAD_T_LENGTH = 1;

		public static final boolean DATE_AAD_C_NULLABLE = true;

		public static final boolean LIEU_AAD_C_PSV_NULLABLE = true;
		public static final int LIEU_AAD_C_PSV_LENGTH = 7;

		public static final boolean LIEU_AAD_C_OCCU_NULLABLE = true;
		public static final int LIEU_AAD_C_OCCU_LENGTH = 2;

		public static final boolean AVARIE_AAD_C_NULLABLE = true;
		public static final int AVARIE_AAD_C_LENGTH = 1;

		public static final boolean RESERVE_AAD_C_NULLABLE = true;
		public static final int RESERVE_AAD_C_LENGTH = 1;

		public static final boolean CODE_AGIOS_NULLABLE = true;
		public static final int CODE_AGIOS_LENGTH = 20;

		public static final boolean SD_NULLABLE = true;
		public static final int SD_LENGTH = 10;

		public static final boolean DATE_ENTREE_SD_NULLABLE = true;

		public static final boolean CODE_RESERVE_NULLABLE = true;
		public static final int CODE_RESERVE_LENGTH = 3;

		public static final boolean DATE_MODIF_RESERVE_NULLABLE = true;

		public static final boolean DESC_MISE_EN_SD_NULLABLE = true;
		public static final int DESC_MISE_EN_SD_LENGTH = 50;

		public static final boolean BLC_QUAL_NULLABLE = true;
		public static final int BLC_QUAL_LENGTH = 1;

		public static final boolean NUM_DOSSIER_QUAL_NULLABLE = true;
		public static final int NUM_DOSSIER_QUAL_LENGTH = 5;

		public static final boolean DATE_PREV_DEBLC_QUAL_NULLABLE = true;

		public static final boolean DATE_DEBLC_QUAL_NULLABLE = true;

		public static final boolean DATE_OE2_NULLABLE = true;

		public static final boolean OE1_FIGE_NULLABLE = true;
		public static final int OE1_FIGE_LENGTH = 1;

		public static final boolean OE2_FIGE_NULLABLE = true;
		public static final int OE2_FIGE_LENGTH = 1;

		public static final boolean DATE_MAD_PDV_NULLABLE = true;

		public static final boolean IND_AD_OE2_NON_VN_NULLABLE = true;
		public static final int IND_AD_OE2_NON_VN_LENGTH = 1;

		public static final boolean DATE_PREV_PK_STOCK_NULLABLE = true;

		public static final boolean PARC_STOCK_NULLABLE = true;
		public static final int PARC_STOCK_LENGTH = 9;

		public static final boolean DATE_ARR_PK_STOCK_NULLABLE = true;

		public static final boolean DATE_CALL_OFF_NULLABLE = true;

		public static final boolean USER_CALL_OFF_NULLABLE = true;
		public static final int USER_CALL_OFF_LENGTH = 8;

		public static final boolean OE3_FIGE_NULLABLE = true;
		public static final int OE3_FIGE_LENGTH = 1;

		public static final boolean DATE_MODIF_CALL_OFF_NULLABLE = true;

		public static final boolean USER_MODIF_CALL_OFF_NULLABLE = true;
		public static final int USER_MODIF_CALL_OFF_LENGTH = 8;

		public static final boolean DATE_ARRIVEE_SOUH_NULLABLE = true;

		public static final boolean DATE_SORTIE_PK_STOCK_NULLABLE = true;

		public static final boolean AD_LIV_SOUH_PSV_NULLABLE = true;
		public static final int AD_LIV_SOUH_PSV_LENGTH = 7;

		public static final boolean AD_LIV_SOUH_OCCU_NULLABLE = true;
		public static final int AD_LIV_SOUH_OCCU_LENGTH = 2;

		public static final boolean IND_AD_OE3_NON_VN_NULLABLE = true;
		public static final int IND_AD_OE3_NON_VN_LENGTH = 1;

		public static final boolean DATE_VENTE_NULLABLE = true;

		public static final boolean DATE_ANNUL_VENTE_NULLABLE = true;

		public static final boolean DDG_NULLABLE = true;

		public static final boolean DATE_IMMAT_NULLABLE = true;

		public static final boolean NUM_IMMAT_NULLABLE = true;
		public static final int NUM_IMMAT_LENGTH = 10;

		public static final boolean DATE_DECLA_REVENTE_NULLABLE = true;

		public static final boolean DATE_REVENTE_NULLABLE = true;

		public static final boolean NUM_IMMAT_VO_NULLABLE = true;
		public static final int NUM_IMMAT_VO_LENGTH = 10;

		public static final boolean DATE_IMMAT_VO_NULLABLE = true;

		public static final boolean DATE_ANNUL_REVENTE_NULLABLE = true;

		public static final boolean STATUT_CAF_NULLABLE = true;
		public static final int STATUT_CAF_LENGTH = 1;

		public static final boolean STATUT_VIN_NULLABLE = true;
		public static final int STATUT_VIN_LENGTH = 1;

		public static final boolean INDDEMO_NULLABLE = true;
		public static final int INDDEMO_LENGTH = 1;

		public static final boolean TOPVEAD_NULLABLE = true;
		public static final int TOPVEAD_LENGTH = 2;

		public static final boolean VE_SALE_REG_DATE_NULLABLE = true;

		public static final boolean VE_SALE_REG_NUMBER_NULLABLE = true;
		public static final int VE_SALE_REG_NUMBER_LENGTH = 10;

		public static final boolean WTY_START_DT_AUTO_NULLABLE = true;
		public static final int WTY_START_DT_AUTO_LENGTH = 1;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_CR1X_ENTITY {

		public static final boolean CRONOS_CR1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean NUMCAR_NULLABLE = false;
		public static final int NUMCAR_LENGTH = 6;

		public static final boolean PSV_DEMANDEUR_NULLABLE = true;
		public static final int PSV_DEMANDEUR_LENGTH = 7;

		public static final boolean PSV_LIVREUR_NULLABLE = true;
		public static final int PSV_LIVREUR_LENGTH = 7;

		public static final boolean PSV_BENE_VENE_NULLABLE = true;
		public static final int PSV_BENE_VENE_LENGTH = 7;

		public static final boolean ADLIV_PSV_NULLABLE = true;
		public static final int ADLIV_PSV_LENGTH = 7;

		public static final boolean ADLIV_OCCU_NULLABLE = true;
		public static final int ADLIV_OCCU_LENGTH = 2;

		public static final boolean DATE_LIV_ACCEPTEE_NULLABLE = true;

		public static final boolean DATE_LIV_PREVUE_NULLABLE = true;

		public static final boolean DATE_LIV_ANNONCEE_NULLABLE = true;

		public static final boolean USER_CREATION_NULLABLE = true;
		public static final int USER_CREATION_LENGTH = 8;

		public static final boolean DATE_CREATION_NULLABLE = true;

		public static final boolean USER_MODIF_NULLABLE = true;
		public static final int USER_MODIF_LENGTH = 8;

		public static final boolean DATE_MODIF_NULLABLE = true;

		public static final boolean USER_MODIF_TITRE_NULLABLE = true;
		public static final int USER_MODIF_TITRE_LENGTH = 8;

		public static final boolean DATE_MODIF_TITRE_NULLABLE = true;

		public static final boolean USER_ANNULATION_NULLABLE = true;
		public static final int USER_ANNULATION_LENGTH = 8;

		public static final boolean DATE_ANNULATION_NULLABLE = true;

		public static final boolean MOTIF_ANNULATION_NULLABLE = true;
		public static final int MOTIF_ANNULATION_LENGTH = 30;

		public static final boolean OBSERVATIONS_NULLABLE = true;
		public static final int OBSERVATIONS_LENGTH = 50;

		public static final boolean IND_VE_NULLABLE = true;
		public static final int IND_VE_LENGTH = 1;

		public static final boolean IND_EXCLU_HISTO_NULLABLE = true;
		public static final int IND_EXCLU_HISTO_LENGTH = 1;

		public static final boolean NUMCCF_NULLABLE = true;
		public static final int NUMCCF_LENGTH = 8;

		public static final boolean DATE_LIV_ANN_SERVI_NULLABLE = true;

		public static final boolean DATE_SERVI_CAR_CCF_NULLABLE = true;

		public static final boolean IND_CAR_RESERVEE_NULLABLE = true;
		public static final int IND_CAR_RESERVEE_LENGTH = 1;

		public static final boolean TITRE_COMMANDE_NULLABLE = true;
		public static final int TITRE_COMMANDE_LENGTH = 15;

		public static final boolean TITRE_SERVI_NULLABLE = true;
		public static final int TITRE_SERVI_LENGTH = 15;

		public static final boolean GV_CREATION_NULLABLE = true;
		public static final int GV_CREATION_LENGTH = 1;

		public static final boolean ALERTE_NONGV_PROD_NULLABLE = true;
		public static final int ALERTE_NONGV_PROD_LENGTH = 1;

		public static final boolean TITRE_EC_MODIF_NULLABLE = true;
		public static final int TITRE_EC_MODIF_LENGTH = 1;

		public static final boolean DATE_SERVI_CAR_VEH_NULLABLE = true;

		public static final boolean CAF_SERVIE_NULLABLE = true;
		public static final int CAF_SERVIE_LENGTH = 8;

		public static final boolean USER_MODIF_SERVI_NULLABLE = true;
		public static final int USER_MODIF_SERVI_LENGTH = 8;

		public static final boolean DATE_MODIF_SERVI_NULLABLE = true;

		public static final boolean MODE_SERVI_NULLABLE = true;
		public static final int MODE_SERVI_LENGTH = 1;

		public static final boolean STOCK_SOLU_SERVI_NULLABLE = true;
		public static final int STOCK_SOLU_SERVI_LENGTH = 30;

		public static final boolean SERVI_EQ_SECRETE_NULLABLE = true;
		public static final int SERVI_EQ_SECRETE_LENGTH = 1;

		public static final boolean IND_IMPOSER_TITRE_NULLABLE = true;
		public static final int IND_IMPOSER_TITRE_LENGTH = 1;

		public static final boolean IND_DERIVE_SERVI_NULLABLE = true;
		public static final int IND_DERIVE_SERVI_LENGTH = 1;

		public static final boolean IND_EN_BOURSE_NULLABLE = true;
		public static final int IND_EN_BOURSE_LENGTH = 1;

		public static final boolean IND_BOURSE_AUTO_NULLABLE = true;
		public static final int IND_BOURSE_AUTO_LENGTH = 1;

		public static final boolean USER_MISE_BOURSE_NULLABLE = true;
		public static final int USER_MISE_BOURSE_LENGTH = 8;

		public static final boolean USER_SORTIE_BOURSE_NULLABLE = true;
		public static final int USER_SORTIE_BOURSE_LENGTH = 8;

		public static final boolean DATE_ENTREE_BOURSE_NULLABLE = true;

		public static final boolean DATE_SORTIE_BOURSE_NULLABLE = true;

		public static final boolean CEDANT_NULLABLE = true;
		public static final int CEDANT_LENGTH = 7;

		public static final boolean PRENEUR_NULLABLE = true;
		public static final int PRENEUR_LENGTH = 7;

		public static final boolean COMMENT_CEDANT_NULLABLE = true;
		public static final int COMMENT_CEDANT_LENGTH = 50;

		public static final boolean NB_DEMANDES_NULLABLE = true;
		public static final int NB_DEMANDES_LENGTH = 4;

		public static final boolean STATUT_BLC_FIN_NULLABLE = true;
		public static final int STATUT_BLC_FIN_LENGTH = 1;

		public static final boolean DATE_BLC_FIN_NULLABLE = true;

		public static final boolean DATE_DEBLC_FIN_NULLABLE = true;

		public static final boolean USER_DEBLC_FIN_NULLABLE = true;
		public static final int USER_DEBLC_FIN_LENGTH = 8;

		public static final boolean MOTIF_DEBLC_FIN_NULLABLE = true;
		public static final int MOTIF_DEBLC_FIN_LENGTH = 30;

		public static final boolean COMMENT_DEBLC_FIN_NULLABLE = true;
		public static final int COMMENT_DEBLC_FIN_LENGTH = 50;

		public static final boolean VALO_NULLABLE = true;
		public static final int VALO_LENGTH = 11;

		public static final boolean DATE_VALO_NULLABLE = true;

		public static final boolean STATUT_VALO_NULLABLE = true;
		public static final int STATUT_VALO_LENGTH = 1;

		public static final boolean LIGNE_FIN_NULLABLE = true;
		public static final int LIGNE_FIN_LENGTH = 8;

		public static final boolean CODE_AGIOS_NULLABLE = true;
		public static final int CODE_AGIOS_LENGTH = 20;

		public static final boolean NBJ_AGIOS_SERVI_NULLABLE = true;
		public static final int NBJ_AGIOS_SERVI_LENGTH = 3;

		public static final boolean NBJ_AGIOS_FACTURE_NULLABLE = true;
		public static final int NBJ_AGIOS_FACTURE_LENGTH = 3;

		public static final boolean BLC_COMM_NULLABLE = true;
		public static final int BLC_COMM_LENGTH = 1;

		public static final boolean DATE_BLC_COMM_NULLABLE = true;

		public static final boolean USER_BLC_COMM_NULLABLE = true;
		public static final int USER_BLC_COMM_LENGTH = 8;

		public static final boolean MOTIF_BLC_COMM_NULLABLE = true;
		public static final int MOTIF_BLC_COMM_LENGTH = 30;

		public static final boolean COMMENT_BLC_COMM_NULLABLE = true;
		public static final int COMMENT_BLC_COMM_LENGTH = 50;

		public static final boolean DATE_PREV_DEBLC_COMM_NULLABLE = true;

		public static final boolean DATE_DEBLC_COMM_NULLABLE = true;

		public static final boolean USER_DEBLC_COMM_NULLABLE = true;
		public static final int USER_DEBLC_COMM_LENGTH = 8;

		public static final boolean DUREE_DEBLC_COMM_NULLABLE = true;
		public static final int DUREE_DEBLC_COMM_LENGTH = 4;

		public static final boolean BLC_LA_NULLABLE = true;
		public static final int BLC_LA_LENGTH = 1;

		public static final boolean DATE_BLC_LA_NULLABLE = true;

		public static final boolean DATE_DEBLC_LA_NULLABLE = true;

		public static final boolean USER_DEBLC_LA_NULLABLE = true;
		public static final int USER_DEBLC_LA_LENGTH = 8;

		public static final boolean BLC_EQ_NULLABLE = true;
		public static final int BLC_EQ_LENGTH = 1;

		public static final boolean DATE_BLC_EQ_NULLABLE = true;

		public static final boolean TYPUTIL_CAR_NULLABLE = true;
		public static final int TYPUTIL_CAR_LENGTH = 1;

		public static final boolean SEMLACC_NULLABLE = true;
		public static final int SEMLACC_LENGTH = 6;

		public static final boolean SEMLANN_NULLABLE = true;
		public static final int SEMLANN_LENGTH = 6;

		public static final boolean SEMLPRE_NULLABLE = true;
		public static final int SEMLPRE_LENGTH = 6;

		public static final boolean MOIS_IMPUT_NULLABLE = true;
		public static final int MOIS_IMPUT_LENGTH = 6;

		public static final boolean DATE_FACTURE_NULLABLE = true;

		public static final boolean NUM_FACTURE_NULLABLE = true;
		public static final int NUM_FACTURE_LENGTH = 50;

		public static final boolean MONTANT_FACTURE_NULLABLE = true;
		public static final int MONTANT_FACTURE_LENGTH = 11;

		public static final boolean DATE_REGLEMENT_NULLABLE = true;

		public static final boolean CLIENT_SOUSCRIPTEUR_NULLABLE = true;
		public static final int CLIENT_SOUSCRIPTEUR_LENGTH = 7;

		public static final boolean DATE_FIXE_AGIOS_NULLABLE = true;

		public static final boolean OR_CUST_INT_REF_NULLABLE = true;
		public static final int OR_CUST_INT_REF_LENGTH = 22;

		public static final boolean BK_LABEL_NULLABLE = true;
		public static final int BK_LABEL_LENGTH = 50;

		public static final boolean BK_IBAN_NULLABLE = true;
		public static final int BK_IBAN_LENGTH = 34;

		public static final boolean OR_TBV_NULLABLE = true;

		public static final boolean OR_IN_PROG_NULLABLE = true;

		public static final boolean OR_TBV_STATUS_NULLABLE = true;
		public static final int OR_TBV_STATUS_LENGTH = 1;

		public static final boolean OR_TBV_TYP_QUOTA_NULLABLE = true;

		public static final boolean OR_TBV_TYP_GAM_ANT_NULLABLE = true;

		public static final boolean OR_TBV_TYP_HORS_PDP_NULLABLE = true;

		public static final boolean OR_CAF_QUOTA_NULLABLE = true;

		public static final boolean OR_TO_DATE_NULLABLE = true;

		public static final boolean OR_TO_DATE_MIN_DATE_NULLABLE = true;

		public static final boolean OR_TO_DATE_MIN_SEM_NULLABLE = true;

		public static final boolean OR_TO_DATE_MAX_SEM_NULLABLE = true;

		public static final boolean QC_QD_ID_NULLABLE = true;
		public static final int QC_QD_ID_LENGTH = 1000;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_ECDC_ENTITY {

		public static final boolean CRONOS_ECDC_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CO_EN_CODE_NULLABLE = true;
		public static final int CO_EN_CODE_LENGTH = 6;

		public static final boolean FECC_NUMLIVIA_NULLABLE = true;
		public static final int FECC_NUMLIVIA_LENGTH = 7;

		public static final boolean CO_NUMBER_NULLABLE = false;
		public static final int CO_NUMBER_LENGTH = 8;

		public static final boolean FECC_NUMSVP_NULLABLE = true;
		public static final int FECC_NUMSVP_LENGTH = 6;

		public static final boolean CN_LAST_NAME_NULLABLE = true;
		public static final int CN_LAST_NAME_LENGTH = 32;

		public static final boolean VT_FAMILY_CODE_NULLABLE = true;
		public static final int VT_FAMILY_CODE_LENGTH = 4;

		public static final boolean VT_BODY_CODE_NULLABLE = true;
		public static final int VT_BODY_CODE_LENGTH = 2;

		public static final boolean VT_BADGE_CODE_NULLABLE = true;
		public static final int VT_BADGE_CODE_LENGTH = 1;

		public static final boolean VT_ENGINE_CODE_NULLABLE = true;
		public static final int VT_ENGINE_CODE_LENGTH = 2;

		public static final boolean VT_GEARBOX_CODE_NULLABLE = true;
		public static final int VT_GEARBOX_CODE_LENGTH = 1;

		public static final boolean VT_BASE_CODE_NULLABLE = true;
		public static final int VT_BASE_CODE_LENGTH = 2;

		public static final boolean VT_CUSTOMER_CODE_NULLABLE = true;
		public static final int VT_CUSTOMER_CODE_LENGTH = 2;

		public static final boolean VT_YEAR_CODE_NULLABLE = true;
		public static final int VT_YEAR_CODE_LENGTH = 2;

		public static final boolean VT_PAINT_CODE_NULLABLE = true;
		public static final int VT_PAINT_CODE_LENGTH = 4;

		public static final boolean VT_TRIM_CODE_NULLABLE = true;
		public static final int VT_TRIM_CODE_LENGTH = 4;

		public static final boolean CO_CREATION_DATE_NULLABLE = true;

		public static final boolean CO_TRADE_IN_NULLABLE = true;
		public static final int CO_TRADE_IN_LENGTH = 1;

		public static final boolean CODE_VENDEUR_NULLABLE = true;
		public static final int CODE_VENDEUR_LENGTH = 3;

		public static final boolean CO_BROKER_NULLABLE = true;
		public static final int CO_BROKER_LENGTH = 6;

		public static final boolean CO_ORIGIN_NULLABLE = true;
		public static final int CO_ORIGIN_LENGTH = 1;

		public static final boolean TYPUTIL_NULLABLE = true;
		public static final int TYPUTIL_LENGTH = 1;

		public static final boolean VT_EQUIPMENTS_FLAT4_NULLABLE = true;
		public static final int VT_EQUIPMENTS_FLAT4_LENGTH = 100;

		public static final boolean VT_COMMERCIAL_NULLABLE = true;
		public static final int VT_COMMERCIAL_LENGTH = 1;

		public static final boolean FECC_LIBMOTEUR_NULLABLE = true;
		public static final int FECC_LIBMOTEUR_LENGTH = 4;

		public static final boolean FECC_CODOP1_NULLABLE = true;
		public static final int FECC_CODOP1_LENGTH = 10;

		public static final boolean FECC_CODOP2_NULLABLE = true;
		public static final int FECC_CODOP2_LENGTH = 10;

		public static final boolean FECC_CODOP3_NULLABLE = true;
		public static final int FECC_CODOP3_LENGTH = 10;

		public static final boolean FECC_CODOP4_NULLABLE = true;
		public static final int FECC_CODOP4_LENGTH = 10;

		public static final boolean FECC_CODOP5_NULLABLE = true;
		public static final int FECC_CODOP5_LENGTH = 10;

		public static final boolean FECC_ORIGOP1_NULLABLE = true;
		public static final int FECC_ORIGOP1_LENGTH = 1;

		public static final boolean FECC_ORIGOP2_NULLABLE = true;
		public static final int FECC_ORIGOP2_LENGTH = 1;

		public static final boolean FECC_ORIGOP3_NULLABLE = true;
		public static final int FECC_ORIGOP3_LENGTH = 1;

		public static final boolean FECC_ORIGOP4_NULLABLE = true;
		public static final int FECC_ORIGOP4_LENGTH = 1;

		public static final boolean FECC_ORIGOP5_NULLABLE = true;
		public static final int FECC_ORIGOP5_LENGTH = 1;

		public static final boolean REMISE_POURCEN_NULLABLE = true;
		public static final int REMISE_POURCEN_LENGTH = 5;

		public static final boolean CO_DISCOUNT_NULLABLE = true;
		public static final int CO_DISCOUNT_LENGTH = 12;

		public static final boolean CO_PROMOTION_CODE1_NULLABLE = true;
		public static final int CO_PROMOTION_CODE1_LENGTH = 2;

		public static final boolean CO_PROMOTION_CODE2_NULLABLE = true;
		public static final int CO_PROMOTION_CODE2_LENGTH = 2;

		public static final boolean CO_DIS_CHANNEL_NULLABLE = true;
		public static final int CO_DIS_CHANNEL_LENGTH = 30;

		public static final boolean DIS_LIBELLE_NULLABLE = true;
		public static final int DIS_LIBELLE_LENGTH = 30;

		public static final boolean CO_SUB_DIS_CHANNEL_NULLABLE = true;
		public static final int CO_SUB_DIS_CHANNEL_LENGTH = 30;

		public static final boolean SUBDIS_LIBELLE_NULLABLE = true;
		public static final int SUBDIS_LIBELLE_LENGTH = 30;

		public static final boolean CO_SSUB_DIS_CHAN_NULLABLE = true;
		public static final int CO_SSUB_DIS_CHAN_LENGTH = 30;

		public static final boolean SSUBDIS_LIBELLE_NULLABLE = true;
		public static final int SSUBDIS_LIBELLE_LENGTH = 30;

		public static final boolean VT_EQUIPMENTS4_NULLABLE = true;
		public static final int VT_EQUIPMENTS4_LENGTH = 100;

		public static final boolean FECC_NUMPROT_NULLABLE = true;
		public static final int FECC_NUMPROT_LENGTH = 30;

		public static final boolean FECC_NUMLIGPROT_NULLABLE = true;
		public static final int FECC_NUMLIGPROT_LENGTH = 30;

		public static final boolean CO_ACQUISITION_TYPE_NULLABLE = true;
		public static final int CO_ACQUISITION_TYPE_LENGTH = 1;

		public static final boolean IS_DELETED_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY {

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_LINE_CODE_NULLABLE = true;
		public static final int CAR_LINE_CODE_LENGTH = 4;

		public static final boolean CAR_LINE_NAME_NULLABLE = true;
		public static final int CAR_LINE_NAME_LENGTH = 50;

		public static final boolean BODY_CONDITION_NULLABLE = true;
		public static final int BODY_CONDITION_LENGTH = 100;

		public static final boolean IS_BODY_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean DESIGN_CONDITION_NULLABLE = true;
		public static final int DESIGN_CONDITION_LENGTH = 100;

		public static final boolean IS_DESIGN_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean ENGINE_CONDITION_NULLABLE = true;
		public static final int ENGINE_CONDITION_LENGTH = 100;

		public static final boolean IS_ENGINE_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean GEAR_BOX_CONDITION_NULLABLE = true;
		public static final int GEAR_BOX_CONDITION_LENGTH = 100;

		public static final boolean IS_GEAR_BOX_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean COUNTRY_CONDITION_NULLABLE = true;
		public static final int COUNTRY_CONDITION_LENGTH = 100;

		public static final boolean IS_COUNTRY_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean CUSTOMER_SEGMENT_CONDITION_NULLABLE = true;
		public static final int CUSTOMER_SEGMENT_CONDITION_LENGTH = 100;

		public static final boolean IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean MODEL_YEAR_CONDITION_NULLABLE = true;
		public static final int MODEL_YEAR_CONDITION_LENGTH = 100;

		public static final boolean IS_MODEL_YEAR_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean FUEL_TYPE_CONDITION_NULLABLE = true;
		public static final int FUEL_TYPE_CONDITION_LENGTH = 100;

		public static final boolean IS_FUEL_TYPE_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean UTILIZATION_TYPE_CONDITION_NULLABLE = true;
		public static final int UTILIZATION_TYPE_CONDITION_LENGTH = 100;

		public static final boolean IS_UTILIZATION_TYPE_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean COMMERCIAL_CAR_MODEL_CONDITION_NULLABLE = true;
		public static final int COMMERCIAL_CAR_MODEL_CONDITION_LENGTH = 100;

		public static final boolean IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean COMMERCIAL_CAR_MODEL_VERSION_CONDITION_NULLABLE = true;
		public static final int COMMERCIAL_CAR_MODEL_VERSION_CONDITION_LENGTH = 100;

		public static final boolean IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean LOGISTIC_CAR_MODEL_VERSION_CONDITION_NULLABLE = true;
		public static final int LOGISTIC_CAR_MODEL_VERSION_CONDITION_LENGTH = 100;

		public static final boolean IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean SERIE_CONDITION_NULLABLE = true;
		public static final int SERIE_CONDITION_LENGTH = 100;

		public static final boolean IS_SERIE_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean SPECIAL_SERIE_CONDITION_NULLABLE = true;
		public static final int SPECIAL_SERIE_CONDITION_LENGTH = 100;

		public static final boolean IS_SPECIAL_SERIE_CONDITION_INCLUDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_LO1X_ENTITY {

		public static final boolean CRONOS_LO1X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean NUM_AFF_NULLABLE = false;
		public static final int NUM_AFF_LENGTH = 10;

		public static final boolean NUM_LOT_AFF_NULLABLE = false;
		public static final int NUM_LOT_AFF_LENGTH = 5;

		public static final boolean DATE_LIV_LOT_NULLABLE = true;

		public static final boolean MODIF_TVA_NULLABLE = true;
		public static final int MODIF_TVA_LENGTH = 1;

		public static final boolean ADLIV_PSV_NULLABLE = true;
		public static final int ADLIV_PSV_LENGTH = 7;

		public static final boolean ADLIV_OCCU_NULLABLE = true;
		public static final int ADLIV_OCCU_LENGTH = 2;

		public static final boolean ADLIV_TYPE_NULLABLE = true;
		public static final int ADLIV_TYPE_LENGTH = 1;

		public static final boolean LOT_BLOQUE_NULLABLE = true;
		public static final int LOT_BLOQUE_LENGTH = 1;

		public static final boolean DATE_PREV_DEBLC_NULLABLE = true;

		public static final boolean AD_PAYS_NULLABLE = true;
		public static final int AD_PAYS_LENGTH = 2;

		public static final boolean AD_RUE_NULLABLE = true;
		public static final int AD_RUE_LENGTH = 128;

		public static final boolean AD_LIEU_NULLABLE = true;
		public static final int AD_LIEU_LENGTH = 128;

		public static final boolean AD_CP_NULLABLE = true;
		public static final int AD_CP_LENGTH = 32;

		public static final boolean AD_VILLE_NULLABLE = true;
		public static final int AD_VILLE_LENGTH = 128;

		public static final boolean USER_CREATION_NULLABLE = true;
		public static final int USER_CREATION_LENGTH = 8;

		public static final boolean DATE_CREATION_NULLABLE = true;

		public static final boolean DATE_MODIF_NULLABLE = true;

		public static final boolean USER_MODIF_NULLABLE = true;
		public static final int USER_MODIF_LENGTH = 8;

		public static final boolean AD_NULLABLE = true;
		public static final int AD_LENGTH = 9;

		public static final boolean AD_LIBELLE_NULLABLE = true;
		public static final int AD_LIBELLE_LENGTH = 128;

		public static final boolean QUANTITE_NULLABLE = true;
		public static final int QUANTITE_LENGTH = 5;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY {

		public static final boolean CUSTOMER_PROTOCOL_STATISTICS_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean LAST_PROTOCOL_ID_NULLABLE = false;

		public static final boolean LAST_PROTOCOL_REMAINING_DAYS_NULLABLE = true;

		public static final boolean SUGGESTED_CUSTOMER_TYPE_NULLABLE = false;
		public static final int SUGGESTED_CUSTOMER_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSA_SALE_ENTITY {

		public static final boolean PRODUCTION_DATE_NULLABLE = true;

		public static final boolean SALE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final boolean LEASER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean ORDER_NUMBER_NULLABLE = false;
		public static final int ORDER_NUMBER_LENGTH = 8;

		public static final boolean LEASER_ORDER_NUMBER_NULLABLE = true;
		public static final int LEASER_ORDER_NUMBER_LENGTH = 30;

		public static final boolean ORDER_DATE_NULLABLE = true;

		public static final boolean PROTOCOL_CODE_NULLABLE = true;
		public static final int PROTOCOL_CODE_LENGTH = 30;

		public static final boolean DEALER_NUMBER_NULLABLE = true;
		public static final int DEALER_NUMBER_LENGTH = 10;

		public static final boolean PROMO_CODE_1_NULLABLE = true;
		public static final int PROMO_CODE_1_LENGTH = 2;

		public static final boolean PROMO_CODE_2_NULLABLE = true;
		public static final int PROMO_CODE_2_LENGTH = 2;

		public static final boolean C1ST_CHANNEL_NULLABLE = true;
		public static final int C1ST_CHANNEL_LENGTH = 30;

		public static final boolean CHANNEL_NULLABLE = true;
		public static final int CHANNEL_LENGTH = 30;

		public static final boolean SUB_CHANNEL_NULLABLE = true;
		public static final int SUB_CHANNEL_LENGTH = 30;

		public static final boolean SUB_SUB_CHANNEL_NULLABLE = true;
		public static final int SUB_SUB_CHANNEL_LENGTH = 30;

		public static final boolean DEAL_NUMBER_NULLABLE = true;
		public static final int DEAL_NUMBER_LENGTH = 10;

		public static final boolean DEAL_LINE_NUMBER_NULLABLE = true;
		public static final int DEAL_LINE_NUMBER_LENGTH = 5;

		public static final boolean DEAL_LINE_IDENT_NULLABLE = true;
		public static final int DEAL_LINE_IDENT_LENGTH = 5;

		public static final boolean BUYBACK_TYPE_NULLABLE = true;
		public static final int BUYBACK_TYPE_LENGTH = 1;

		public static final boolean BUYBACK_TYPE_NAME_NULLABLE = true;
		public static final int BUYBACK_TYPE_NAME_LENGTH = 20;

		public static final boolean FLEET_CODE_NULLABLE = true;
		public static final int FLEET_CODE_LENGTH = 6;

		public static final boolean PAYMENT_METHOD_CODE_NULLABLE = true;
		public static final int PAYMENT_METHOD_CODE_LENGTH = 30;

		public static final boolean PROMOTIONAL_OPERATION_1_NULLABLE = true;
		public static final int PROMOTIONAL_OPERATION_1_LENGTH = 10;

		public static final boolean PROMOTIONAL_OPERATION_2_NULLABLE = true;
		public static final int PROMOTIONAL_OPERATION_2_LENGTH = 10;

		public static final boolean PROMOTIONAL_OPERATION_3_NULLABLE = true;
		public static final int PROMOTIONAL_OPERATION_3_LENGTH = 10;

		public static final boolean PROMOTIONAL_OPERATION_4_NULLABLE = true;
		public static final int PROMOTIONAL_OPERATION_4_LENGTH = 10;

		public static final boolean PROMOTIONAL_OPERATION_5_NULLABLE = true;
		public static final int PROMOTIONAL_OPERATION_5_LENGTH = 10;

		public static final boolean FINANCING_COMPANY_CODE_NULLABLE = true;
		public static final int FINANCING_COMPANY_CODE_LENGTH = 3;

		public static final boolean NET_PRICE_WITHOUT_TAXES_NULLABLE = true;

		public static final boolean NET_PRICE_INCLUDING_TAXES_NULLABLE = true;

		public static final boolean PRICE_WITHOUT_TAXES_NULLABLE = true;

		public static final boolean PRICE_INCLUDING_TAXES_NULLABLE = true;

		public static final boolean B2B_DISCOUNT_NULLABLE = true;

		public static final boolean B2B_DISCOUNT_WITHOUT_TAXES_NULLABLE = true;

		public static final boolean B2B_DISCOUNT_INCLUDING_TAXES_NULLABLE = true;

		public static final boolean GLOBAL_DISCOUNT_NULLABLE = true;

		public static final boolean GLOBAL_DISCOUNT_WITHOUT_TAXES_NULLABLE = true;

		public static final boolean GLOBAL_DISCOUNT_INCLUDING_TAXES_NULLABLE = true;

		public static final boolean BENEFITS_NULLABLE = true;

		public static final boolean CAR_DISCOUNT_NULLABLE = true;

		public static final boolean CATALOGUE_PRICE_NULLABLE = true;

		public static final boolean CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE = true;

		public static final boolean INVOICE_AMOUNT_NULLABLE = true;

		public static final boolean INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE = true;

		public static final boolean CAR_NULLABLE = true;
		public static final int CAR_LENGTH = 6;

		public static final boolean CAF_NULLABLE = true;
		public static final int CAF_LENGTH = 8;

		public static final boolean VIN_NULLABLE = true;
		public static final int VIN_LENGTH = 17;

		public static final boolean VEHICLE_STATUS_NULLABLE = true;
		public static final int VEHICLE_STATUS_LENGTH = 1;

		public static final boolean CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean REGISTRATION_NUMBER_NULLABLE = true;
		public static final int REGISTRATION_NUMBER_LENGTH = 10;

		public static final boolean REGISTRATION_DATE_NULLABLE = true;

		public static final boolean SALES_DATE_NULLABLE = true;

		public static final boolean SALES_CANCELLATION_DATE_NULLABLE = true;

		public static final boolean ANNOUNCED_DELIVERY_DATE_NULLABLE = true;

		public static final boolean EXPECTED_DELIVERY_DATE_NULLABLE = true;

		public static final boolean DEAL_CREATE_DATE_NULLABLE = true;

		public static final boolean WARRANTY_VALID_SINCE_NULLABLE = true;

		public static final boolean ARCAD_ACTOR_CODE_NULLABLE = true;
		public static final int ARCAD_ACTOR_CODE_LENGTH = 7;

		public static final boolean C1ST_CUSTOMER_IDENT_NULLABLE = true;
		public static final int C1ST_CUSTOMER_IDENT_LENGTH = 30;

		public static final boolean BUSINESS_CUSTOMER_NUMBER_NULLABLE = true;
		public static final int BUSINESS_CUSTOMER_NUMBER_LENGTH = 6;

		public static final boolean SALESMAN_IDENT_NULLABLE = true;
		public static final int SALESMAN_IDENT_LENGTH = 30;

		public static final boolean COUNTERMARK_NULLABLE = true;
		public static final int COUNTERMARK_LENGTH = 100;

		public static final boolean TENANT_TYPE_NULLABLE = true;
		public static final int TENANT_TYPE_LENGTH = 1;

		public static final boolean CONTACT_COMPANY_NAME_NULLABLE = true;
		public static final int CONTACT_COMPANY_NAME_LENGTH = 60;

		public static final boolean CONTACT_TVA_NULLABLE = true;
		public static final int CONTACT_TVA_LENGTH = 15;

		public static final boolean CONTACT_CUSTOMER_ID_NULLABLE = true;

		public static final boolean CONTACT_PROTOCOL_ID_NULLABLE = true;

		public static final boolean CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean R_CONTACT_COMPANY_NAME_NULLABLE = true;
		public static final int R_CONTACT_COMPANY_NAME_LENGTH = 60;

		public static final boolean R_CONTACT_TVA_NULLABLE = true;
		public static final int R_CONTACT_TVA_LENGTH = 15;

		public static final boolean R_CONTACT_CUSTOMER_ID_NULLABLE = true;

		public static final boolean R_CONTACT_PROTOCOL_ID_NULLABLE = true;

		public static final boolean R_CONTACT_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean DIRECT_CUSTOMER_RRDI_NULLABLE = true;
		public static final int DIRECT_CUSTOMER_RRDI_LENGTH = 7;

		public static final boolean DIRECT_CUSTOMER_ID_NULLABLE = true;

		public static final boolean DIRECT_PROTOCOL_ID_NULLABLE = true;

		public static final boolean DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean DIRECT_LEASER_CUSTOMER_RRDI_NULLABLE = true;
		public static final int DIRECT_LEASER_CUSTOMER_RRDI_LENGTH = 7;

		public static final boolean DIRECT_LEASER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean DIRECT_LEASER_PROTOCOL_ID_NULLABLE = true;

		public static final boolean DIRECT_LEASER_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean SUBSCRIBER_DIRECT_CUSTOMER_RRDI_NULLABLE = true;
		public static final int SUBSCRIBER_DIRECT_CUSTOMER_RRDI_LENGTH = 7;

		public static final boolean SUBSCRIBER_DIRECT_CUSTOMER_ID_NULLABLE = true;

		public static final boolean SUBSCRIBER_DIRECT_PROTOCOL_ID_NULLABLE = true;

		public static final boolean SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean EFFECTIVE_CUSTOMER_ID_NULLABLE = true;

		public static final boolean EFFECTIVE_LEASER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean EFFECTIVE_PROTOCOL_ID_NULLABLE = true;

		public static final boolean EFFECTIVE_PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean EFFECTIVE_DELIVERY_DATE_NULLABLE = true;

		public static final boolean EFFECTIVE_CATALOGUE_PRICE_NULLABLE = true;

		public static final boolean EFFECTIVE_INVOICE_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_RELATION_ENTITY {

		public static final boolean CUSTOMER_RELATION_ID_NULLABLE = false;

		public static final boolean MASTER_CUSTOMER_ID_NULLABLE = false;

		public static final boolean SLAVE_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_RELATION_KIND_NULLABLE = false;
		public static final int CUSTOMER_RELATION_KIND_LENGTH = 1;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_REFERENCE_DATE_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_TYPE_NULLABLE = false;
		public static final int DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final boolean PREMIUM_COMMENT_NULLABLE = true;

		public static final boolean IS_FLEET_SALES_INCONSISTENCY_NULLABLE = false;

		public static final boolean IS_PROFLEETS_INCONSISTENCY_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean DELETED_IN_PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROMO_CODE_HISTORY_ENTITY {

		public static final boolean PROMO_CODE_HISTORY_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_GROUP_ID_NULLABLE = true;

		public static final boolean PROMO_CODE_NULLABLE = false;
		public static final int PROMO_CODE_LENGTH = 2;

		public static final boolean PROMO_CODE_NAME_NULLABLE = false;
		public static final int PROMO_CODE_NAME_LENGTH = 100;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_NAME_NULLABLE = false;
		public static final int PROTOCOL_BASE_CONDITION_NAME_LENGTH = 100;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean DEFAULT_DISCOUNT_TYPE_NULLABLE = false;
		public static final int DEFAULT_DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY {

		public static final boolean PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY {

		public static final boolean PROTOCOL_PROMO_CODE_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_LEASER_HISTORY_ENTITY {

		public static final boolean PROTOCOL_LEASER_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_LEASER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY {

		public static final boolean PROTOCOL_DEALER_ACCESS_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_DEALER_ACCESS_ID_NULLABLE = true;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_HISTORY_ENTITY {

		public static final boolean CAR_MODEL_HISTORY_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_NAME_NULLABLE = false;
		public static final int CAR_MODEL_NAME_LENGTH = 255;

		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ATTRIBUTE_HISTORY_ENTITY {

		public static final boolean CAR_MODEL_ATTRIBUTE_HISTORY_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_HISTORY_ID_NULLABLE = false;

		public static final boolean ATTRIBUTE_TYPE_NULLABLE = false;
		public static final int ATTRIBUTE_TYPE_LENGTH = 1;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final boolean VALUE_NULLABLE = false;
		public static final int VALUE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_BENEFIT_ENTITY {

		public static final boolean BENEFIT_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean BENEFIT_CODE_NULLABLE = false;
		public static final int BENEFIT_CODE_LENGTH = 30;

		public static final boolean BENEFIT_NAME_NULLABLE = false;
		public static final int BENEFIT_NAME_LENGTH = 100;

		public static final boolean DEFAULT_DESCRIPTION_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BENEFIT_ENTITY {

		public static final boolean PROTOCOL_BENEFIT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean BENEFIT_ID_NULLABLE = true;

		public static final boolean BENEFIT_NAME_NULLABLE = true;
		public static final int BENEFIT_NAME_LENGTH = 100;

		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY {

		public static final boolean CUSTOMER_BUSINESS_TYPE_CONVERSION_ID_NULLABLE = false;

		public static final boolean SOURCE_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE = false;

		public static final boolean SOURCE_CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int SOURCE_CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean TARGET_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE = false;

		public static final boolean TARGET_CUSTOMER_CARE_TYPE_NULLABLE = false;
		public static final int TARGET_CUSTOMER_CARE_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_SEGMENT_DESCRIPTION_ENTITY {

		public static final boolean CAR_SEGMENT_DESCRIPTION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CAR_SEGMENT_DESCRIPTION_NULLABLE = true;
		public static final int CAR_SEGMENT_DESCRIPTION_LENGTH = 100;

		public static final boolean CAR_MODELS_NULLABLE = true;
		public static final int CAR_MODELS_LENGTH = 500;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY {

		public static final boolean CUSTOMER_CAR_POOL_PROFILE_LEASER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_REPORT_DOCUMENT_ENTITY {

		public static final boolean CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_REPORT_TYPE_NULLABLE = false;
		public static final int CUSTOMER_REPORT_TYPE_LENGTH = 1;

		public static final boolean LEASER_CUSTOMER_ID_NULLABLE = true;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_REPORT_DOCUMENT_ITEM_ENTITY {

		public static final boolean CUSTOMER_REPORT_DOCUMENT_ITEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_REPORT_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_REPORT_PART_NULLABLE = false;
		public static final int CUSTOMER_REPORT_PART_LENGTH = 1;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean BONUS_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BENEFIT_HISTORY_ENTITY {

		public static final boolean PROTOCOL_BENEFIT_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BENEFIT_ID_NULLABLE = true;

		public static final boolean PROTOCOL_REQUEST_BENEFIT_ID_NULLABLE = true;

		public static final boolean BENEFIT_ID_NULLABLE = true;

		public static final boolean BENEFIT_NAME_NULLABLE = true;
		public static final int BENEFIT_NAME_LENGTH = 100;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_ENTITY {

		public static final boolean PROFITABILITY_STUDY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean PROFITABILITY_STUDY_CODE_NULLABLE = true;
		public static final int PROFITABILITY_STUDY_CODE_LENGTH = 30;

		public static final boolean PROFITABILITY_STUDY_TYPE_NULLABLE = false;
		public static final int PROFITABILITY_STUDY_TYPE_LENGTH = 1;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean EXPIRED_AT_NULLABLE = true;

		public static final boolean IS_HISTORICAL_PROTOCOL_PROFITABILITY_STUDY_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CALCULATED_AT_NULLABLE = true;

		public static final boolean ANNUAL_POTENTIAL_CAR_COUNT_NULLABLE = true;

		public static final boolean ESTIMATED_RBCV_PERCENTAGE_NULLABLE = true;

		public static final boolean ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE = true;

		public static final boolean TARGETED_RBCV_AMOUNT_NULLABLE = true;

		public static final boolean FINANCING_TYPE_NULLABLE = true;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean EXCHANGE_RATE_NULLABLE = true;

		public static final boolean CURRENCY_ID_NULLABLE = true;

		public static final boolean BUYBACK_PROVISION_PERCENTAGE_NULLABLE = true;

		public static final boolean BUYBACK_PROVISION_AMOUNT_NULLABLE = true;

		public static final boolean IS_VOLUME_BONUS_CONSIDERED_NULLABLE = false;

		public static final boolean IS_SPECIAL_BONUS_CONSIDERED_NULLABLE = false;

		public static final boolean IS_RANGE_BONUS_CONSIDERED_NULLABLE = false;

		public static final boolean DEAL_SHEET_DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_CAR_MODEL_ENTITY {

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean DISCOUNT_TYPE_NULLABLE = true;
		public static final int DISCOUNT_TYPE_LENGTH = 1;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean ESTIMATED_RBCV_PER_CAR_PERCENTAGE_NULLABLE = true;

		public static final boolean ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE = true;

		public static final boolean TARGETED_RBCV_PER_CAR_AMOUNT_NULLABLE = true;

		public static final boolean F2M_REST_MARGIN_NULLABLE = true;

		public static final boolean F2M_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean MINIMAL_RETENTION_IN_MONTHS_NULLABLE = true;

		public static final boolean MAXIMAL_MILEAGE_NULLABLE = true;

		public static final boolean RESIDUAL_VALUE_PERCENTAGE_NULLABLE = true;

		public static final boolean SPECIFIC_DEGRADATION_PERCENTAGE_NULLABLE = true;

		public static final boolean ORIGINALLY_FORECASTED_PRICE_NULLABLE = true;

		public static final boolean PROVISION_PERCENTAGE_NULLABLE = true;

		public static final boolean PROVISION_AMOUNT_NULLABLE = true;

		public static final boolean SUBSIDING_OF_FINANCING_RATE_NULLABLE = true;

		public static final boolean SERVICE_CONTRACT_MAINTENANCE_AMOUNT_NULLABLE = true;

		public static final boolean WARRANTY_CONDITIONS_AMOUNT_NULLABLE = true;

		public static final boolean OTHER_SUBSIDIARY_BONUS_PERCENTAGE_NULLABLE = true;

		public static final boolean OTHER_SUBSIDIARY_BONUS_AMOUNT_NULLABLE = true;

		public static final boolean PERFORMANCE_PRIME_PERCENTAGE_NULLABLE = true;

		public static final boolean PERFORMANCE_PRIME_AMOUNT_NULLABLE = true;

		public static final boolean TRANSPORTATION_COST_NULLABLE = true;

		public static final boolean VARIED_PRICE_NULLABLE = true;

		public static final boolean VARIED_PRICE_DISCOUNT_NULLABLE = true;

		public static final boolean VARIED_PRICE_DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_ENTITY {

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean BONUS_PERIMETER_NULLABLE = false;
		public static final int BONUS_PERIMETER_LENGTH = 1;

		public static final boolean BONUS_CODE_NULLABLE = false;
		public static final int BONUS_CODE_LENGTH = 30;

		public static final boolean BONUS_NAME_NULLABLE = false;
		public static final int BONUS_NAME_LENGTH = 100;

		public static final boolean BONUS_SHORT_NAME_NULLABLE = false;
		public static final int BONUS_SHORT_NAME_LENGTH = 50;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean BONUS_TYPE_NULLABLE = false;
		public static final int BONUS_TYPE_LENGTH = 1;

		public static final boolean BONUS_STATE_NULLABLE = false;
		public static final int BONUS_STATE_LENGTH = 1;

		public static final boolean BONUS_RECIPIENT_TYPE_NULLABLE = false;
		public static final int BONUS_RECIPIENT_TYPE_LENGTH = 1;

		public static final boolean TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE = true;
		public static final int TRIPARTITE_SALES_INCLUSION_TYPE_LENGTH = 1;

		public static final boolean REFERENCE_DATE_TYPE_NULLABLE = false;
		public static final int REFERENCE_DATE_TYPE_LENGTH = 1;

		public static final boolean PRODUCTION_YEAR_NULLABLE = true;

		public static final boolean PAYMENT_DATE_NULLABLE = true;

		public static final boolean TOTAL_AMOUNT_NULLABLE = true;

		public static final boolean BONUS_CALCULATION_TYPE_NULLABLE = true;
		public static final int BONUS_CALCULATION_TYPE_LENGTH = 1;

		public static final boolean TOTAL_TARGET_VOLUME_NULLABLE = true;

		public static final boolean PRICE_PER_CAR_NULLABLE = true;

		public static final boolean BONUS_PAYMENT_SCHEDULE_TYPE_NULLABLE = true;
		public static final int BONUS_PAYMENT_SCHEDULE_TYPE_LENGTH = 1;

		public static final boolean BONUS_PAYMENT_RECIPIENT_TYPE_NULLABLE = true;
		public static final int BONUS_PAYMENT_RECIPIENT_TYPE_LENGTH = 1;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final boolean IS_BONUS_SALE_EVALUATION_UPDATE_REQUIRED_NULLABLE = false;

		public static final boolean IS_BONUS_PAYMENT_UPDATE_REQUIRED_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_NUMBER_SEQUENCE_ENTITY {

		public static final boolean BONUS_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_BONUS_NUMBER_NULLABLE = false;

		public static final boolean NEXT_BONUS_CUSTOMER_NUMBER_NULLABLE = false;

		public static final boolean NEXT_BONUS_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_CUSTOMER_ENTITY {

		public static final boolean BONUS_CUSTOMER_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean IS_BONUS_RECIPIENT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_PROTOCOL_ENTITY {

		public static final boolean BONUS_PROTOCOL_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_LEVEL_ENTITY {

		public static final boolean BONUS_LEVEL_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean VOLUME_FROM_NULLABLE = false;

		public static final boolean VOLUME_TO_NULLABLE = false;

		public static final boolean BONUS_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_CAR_MODEL_ENTITY {

		public static final boolean BONUS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean BONUS_CAR_MODEL_CODE_NULLABLE = false;
		public static final int BONUS_CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean TARGET_VOLUME_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_ENTITY {

		public static final boolean EXTERNAL_BONUS_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_LOG_ENTITY {

		public static final boolean EXTERNAL_BONUS_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BONUS_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_EXCLUSION_ENTITY {

		public static final boolean BONUS_EXCLUSION_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUSION_CONDITION_TYPE_NULLABLE = false;
		public static final int BONUS_EXCLUSION_CONDITION_TYPE_LENGTH = 1;

		public static final boolean BONUS_EXCLUSION_TYPE_NULLABLE = false;
		public static final int BONUS_EXCLUSION_TYPE_LENGTH = 1;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY {

		public static final boolean BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUSION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUDED_CUSTOMER_CODE_NULLABLE = false;
		public static final int BONUS_EXCLUDED_CUSTOMER_CODE_LENGTH = 30;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_EXCLUDED_CAR_MODEL_ENTITY {

		public static final boolean BONUS_EXCLUDED_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUSION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUDED_CAR_MODEL_CODE_NULLABLE = false;
		public static final int BONUS_EXCLUDED_CAR_MODEL_CODE_LENGTH = 30;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_CAR_UTILIZATION_EXCLUSION_ENTITY {

		public static final boolean BONUS_EXCLUSION_ID_NULLABLE = false;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = false;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_PROTOCOL_ENTITY {

		public static final boolean EXTERNAL_BONUS_PROTOCOL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean BONUS_PROTOCOL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_PROTOCOL_LOG_ENTITY {

		public static final boolean EXTERNAL_BONUS_PROTOCOL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BONUS_PROTOCOL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_CAR_MODEL_LOG_ENTITY {

		public static final boolean EXTERNAL_BONUS_CAR_MODEL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BONUS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_CAR_MODEL_ENTITY {

		public static final boolean EXTERNAL_BONUS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean BONUS_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean BONUS_EXCLUDED_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ENTITY {

		public static final boolean EXTERNAL_BONUS_EXCLUDED_CUSTOMER_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ENTITY {

		public static final boolean EXTERNAL_BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_MESSAGE_ENTITY {

		public static final boolean PROFITABILITY_STUDY_MESSAGE_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_ID_NULLABLE = false;

		public static final boolean MESSAGE_TYPE_NULLABLE = false;
		public static final int MESSAGE_TYPE_LENGTH = 1;

		public static final boolean MESSAGE_CODE_NULLABLE = true;
		public static final int MESSAGE_CODE_LENGTH = 30;

		public static final boolean RESOURCE_KEY_NULLABLE = false;
		public static final int RESOURCE_KEY_LENGTH = 500;

		public static final boolean DEFAULT_MESSAGE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_MESSAGE_PARAMETER_ENTITY {

		public static final boolean PROFITABILITY_STUDY_MESSAGE_PARAMETER_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_MESSAGE_ID_NULLABLE = false;

		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean DATE_VALUE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_AUTHORIZATION_ENTITY {

		public static final boolean PROTOCOL_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_AUTHORIZATION_TYPE_NULLABLE = false;
		public static final int PROTOCOL_AUTHORIZATION_TYPE_LENGTH = 1;

		public static final boolean PROTOCOL_AUTHORIZATION_LEVEL_NULLABLE = false;
		public static final int PROTOCOL_AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean PROTOCOL_BEHAVIOR_NULLABLE = false;
		public static final int PROTOCOL_BEHAVIOR_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_TYPE_LENGTH = 1;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_UTILIZATION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY {

		public static final boolean PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean RESTRICTION_VALUE_TYPE_NULLABLE = false;
		public static final int RESTRICTION_VALUE_TYPE_LENGTH = 1;

		public static final boolean RESTRICTION_VALUE_NULLABLE = true;

		public static final boolean IS_CONFLICT_NULLABLE = false;

		public static final boolean IS_IMPORT_ERROR_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY {

		public static final boolean PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE = false;

		public static final boolean RESTRICTION_VALUE_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALES_AREA_RELATION_ENTITY {

		public static final boolean SALES_AREA_RELATION_ID_NULLABLE = false;

		public static final boolean MASTER_SALES_AREA_ID_NULLABLE = false;

		public static final boolean MASTER_SALES_AREA_TYPE_NULLABLE = false;
		public static final int MASTER_SALES_AREA_TYPE_LENGTH = 1;

		public static final boolean SLAVE_SALES_AREA_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_OPTION_ENTITY {

		public static final boolean CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean MINIMAL_PRICE_NULLABLE = true;

		public static final boolean MAXIMAL_PRICE_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_OPTION_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_OPTION_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean IS_CURRENT_SELECTED_NULLABLE = true;

		public static final boolean CURRENT_DISCOUNT_NULLABLE = true;

		public static final boolean CURRENT_DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_OPTION_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_VERSION_ENTITY {

		public static final boolean CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CAR_MODEL_VERSION_TRN_ENTITY {

		public static final boolean PROTOCOL_CAR_MODEL_VERSION_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean IS_CURRENT_SELECTED_NULLABLE = true;

		public static final boolean CURRENT_CAR_COUNT_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY {

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DVLA_ENTITY {

		public static final boolean CUSTOMER_DVLA_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean DVLA_CODE_NULLABLE = false;
		public static final int DVLA_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_OPTION_CATEGORY_CODE_NULLABLE = false;
		public static final int CAR_MODEL_OPTION_CATEGORY_CODE_LENGTH = 4;

		public static final boolean CAR_MODEL_OPTION_CATEGORY_NAME_NULLABLE = false;
		public static final int CAR_MODEL_OPTION_CATEGORY_NAME_LENGTH = 300;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean INCOMPLETE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_OPTION_CODE_NULLABLE = false;
		public static final int CAR_MODEL_OPTION_CODE_LENGTH = 4;

		public static final boolean CAR_MODEL_OPTION_NAME_NULLABLE = false;
		public static final int CAR_MODEL_OPTION_NAME_LENGTH = 300;

		public static final boolean CAR_MODEL_OPTION_TYPE_NULLABLE = false;
		public static final int CAR_MODEL_OPTION_TYPE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean IS_IMPORTED_MANUALLY_NULLABLE = false;

		public static final boolean INCOMPLETE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_OPTION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean MINIMAL_PRICE_NULLABLE = true;

		public static final boolean MAXIMAL_PRICE_NULLABLE = true;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean IS_SIGNIFICANT_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean INCOMPLETE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAP_REFERENCE_ENTITY {

		public static final boolean EXTERNAL_CAP_REFERENCE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CAP_IDENT_NULLABLE = false;
		public static final int CAP_IDENT_LENGTH = 30;

		public static final boolean CAP_CODE_NULLABLE = false;
		public static final int CAP_CODE_LENGTH = 30;

		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = false;
		public static final int CAR_MODEL_DESCRIPTION_LENGTH = 300;

		public static final boolean MANUFACTURER_NULLABLE = false;
		public static final int MANUFACTURER_LENGTH = 50;

		public static final boolean DERIVATE_DESCRIPTION_NULLABLE = true;
		public static final int DERIVATE_DESCRIPTION_LENGTH = 300;

		public static final boolean LATEST_CAR_MODEL_YEAR_NULLABLE = true;
		public static final int LATEST_CAR_MODEL_YEAR_LENGTH = 300;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_ENTITY {

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_VERSION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_VERSION_CODE_LENGTH = 16;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ENTITY {

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_VERSION_OPTION_ID_NULLABLE = false;

		public static final boolean PROFITABILITY_STUDY_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_OPTION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_OPTION_CODE_LENGTH = 4;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_PROPERTIES_ENTITY {

		public static final boolean USER_ROLE_PROPERTIES_ID_NULLABLE = false;

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean IS_LKAM_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_CRONOS_CF5X_ENTITY {

		public static final boolean CRONOS_CF5X_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean TOP_APPLI_NULLABLE = true;
		public static final int TOP_APPLI_LENGTH = 50;

		public static final boolean DATE_EXTRACTION_NULLABLE = true;

		public static final boolean MODE_NULLABLE = true;
		public static final int MODE_LENGTH = 1;

		public static final boolean ACTION_NULLABLE = true;
		public static final int ACTION_LENGTH = 1;

		public static final boolean CCF_NULLABLE = false;
		public static final int CCF_LENGTH = 8;

		public static final boolean LCDV_CODE_NULLABLE = false;
		public static final int LCDV_CODE_LENGTH = 30;

		public static final boolean DISCOUNT_PERCENTAGE_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_WITH_VAT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_WITHOUT_VAT_NULLABLE = true;

		public static final boolean ORIGINAL_PRICE_WITH_VAT_NULLABLE = true;

		public static final boolean ORIGINAL_PRICE_WITHOUT_VAT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ISIS_EFFT_ENTITY {

		public static final boolean ISIS_EFFT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean IND_APPLI_NULLABLE = true;
		public static final int IND_APPLI_LENGTH = 40;

		public static final boolean DO_TYPE_NULLABLE = true;
		public static final int DO_TYPE_LENGTH = 1;

		public static final boolean DO_NUMBER_NULLABLE = false;
		public static final int DO_NUMBER_LENGTH = 50;

		public static final boolean VIN_NULLABLE = false;
		public static final int VIN_LENGTH = 17;

		public static final boolean CE_ELEMENT_CODE_NULLABLE = false;
		public static final int CE_ELEMENT_CODE_LENGTH = 16;

		public static final boolean CE_ELEMENT_TYPE_NULLABLE = true;
		public static final int CE_ELEMENT_TYPE_LENGTH = 1;

		public static final boolean CE_ELEMENT_TYPE_DET_NULLABLE = true;
		public static final int CE_ELEMENT_TYPE_DET_LENGTH = 1;

		public static final boolean CE_BT_CATALOG_AMOUNT_NULLABLE = true;

		public static final boolean CE_BT_AMOUNT_NULLABLE = true;

		public static final boolean CE_DISCOUNT_PERCENTAGE_NULLABLE = true;

		public static final boolean CE_DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ISIS_COFT_ENTITY {

		public static final boolean ISIS_COFT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean INDI_APPLI_NULLABLE = true;
		public static final int INDI_APPLI_LENGTH = 40;

		public static final boolean DO_TYPE_NULLABLE = true;
		public static final int DO_TYPE_LENGTH = 1;

		public static final boolean DO_NUMBER_NULLABLE = false;
		public static final int DO_NUMBER_LENGTH = 50;

		public static final boolean VIN_NULLABLE = false;
		public static final int VIN_LENGTH = 17;

		public static final boolean OR_NUMBER_NULLABLE = true;
		public static final int OR_NUMBER_LENGTH = 15;

		public static final boolean OR_CUSTOMER_CODE_NULLABLE = true;
		public static final int OR_CUSTOMER_CODE_LENGTH = 10;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_SALE_EVALUATION_ENTITY {

		public static final boolean BONUS_SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean SALE_ID_NULLABLE = false;

		public static final boolean EVALUATION_TYPE_NULLABLE = false;
		public static final int EVALUATION_TYPE_LENGTH = 1;

		public static final boolean EVALUATED_AT_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_PAYMENT_ENTITY {

		public static final boolean BONUS_PAYMENT_ID_NULLABLE = false;

		public static final boolean BONUS_ID_NULLABLE = false;

		public static final boolean BONUS_SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean BONUS_LEVEL_ID_NULLABLE = false;

		public static final boolean EVALUATED_SALE_COUNT_NULLABLE = false;

		public static final boolean PAYMENT_TYPE_NULLABLE = true;
		public static final int PAYMENT_TYPE_LENGTH = 1;

		public static final boolean BONUS_CALCULATION_BASE_AMOUNT_NULLABLE = true;

		public static final boolean BONUS_CALCULATION_BASE_PERCENTAGE_NULLABLE = true;

		public static final boolean AMOUNT_NULLABLE = true;

		public static final boolean IS_PAID_NULLABLE = false;

		public static final boolean PAID_BY_NULLABLE = true;

		public static final boolean PAID_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSA_SALE_CAR_MODEL_OPTION_ENTITY {

		public static final boolean SALE_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean SALE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_OPTION_CODE_NULLABLE = true;
		public static final int CAR_MODEL_OPTION_CODE_LENGTH = 4;

		public static final boolean CATALOGUE_PRICE_NULLABLE = true;

		public static final boolean CATALOGUE_PRICE_INCLUDING_VAT_NULLABLE = true;

		public static final boolean INVOICE_AMOUNT_NULLABLE = true;

		public static final boolean INVOICE_AMOUNT_INCLUDING_VAT_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_INCLUDING_VAT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_PAYMENT_ENTITY {

		public static final boolean EXTERNAL_BONUS_PAYMENT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean BONUS_PAYMENT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EBO_EXTERNAL_BONUS_PAYMENT_LOG_ENTITY {

		public static final boolean EXTERNAL_BONUS_PAYMENT_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_BONUS_PAYMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBO_BONUS_PAYMENT_TRN_ENTITY {

		public static final boolean BONUS_PAYMENT_TRN_ID_NULLABLE = false;

		public static final boolean BONUS_PAYMENT_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_MARKET_MANDANT_CODE_NULLABLE = true;
		public static final int EXTERNAL_MARKET_MANDANT_CODE_LENGTH = 30;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean PROFITABILITY_STUDY_ID_NULLABLE = true;

		public static final boolean PROFITABILITY_STUDY_CODE_NULLABLE = true;
		public static final int PROFITABILITY_STUDY_CODE_LENGTH = 45;

		public static final boolean FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = true;

		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_CODE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_CODE_LENGTH = 30;

		public static final boolean FINANCIAL_APPROVAL_STATE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_STATE_LENGTH = 1;

		public static final boolean CANCELLATION_REASON_NULLABLE = true;
		public static final int CANCELLATION_REASON_LENGTH = 1;

		public static final boolean CURRENCY_ID_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean IS_CONFIDENTIAL_NULLABLE = true;

		public static final boolean TOTAL_CAR_COUNT_NULLABLE = true;

		public static final boolean REQUESTED_TOTAL_CAR_COUNT_NULLABLE = true;

		public static final boolean ICE_CAR_COUNT_NULLABLE = true;

		public static final boolean BEV_PERCENTAGE_NULLABLE = true;

		public static final boolean BEV_CAR_COUNT_NULLABLE = true;

		public static final boolean PHEV_PERCENTAGE_NULLABLE = true;

		public static final boolean PHEV_CAR_COUNT_NULLABLE = true;

		public static final boolean GROSS_PROFIT_PER_CAR_NULLABLE = true;

		public static final boolean GROSS_PROFIT_RATIO_NULLABLE = true;

		public static final boolean GROSS_PROFIT_GAP_NULLABLE = true;

		public static final boolean EXCHANGE_RATE_NULLABLE = true;

		public static final boolean CO2_ICE_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean SALES_TYPE_NULLABLE = true;
		public static final int SALES_TYPE_LENGTH = 1;

		public static final boolean FINANCING_TYPE_NULLABLE = true;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean ADDITIONAL_F2M_MARGIN_NULLABLE = true;

		public static final boolean IS_FORCED_INTERNATIONAL_VALIDATION_NULLABLE = false;

		public static final boolean IS_INTERNATIONAL_VALIDATION_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE = true;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE = true;
		public static final int PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH = 100;

		public static final boolean PAYMENT_TERM_LEAD_TIME_ID_NULLABLE = true;

		public static final boolean PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE = true;

		public static final boolean PRICE_GUARANTEE_IN_MONTHS_NULLABLE = true;

		public static final boolean DISCOUNT_GUARANTEE_IN_MONTHS_NULLABLE = true;

		public static final boolean ENVISAGED_RETURN_SINCE_NULLABLE = true;

		public static final boolean ENVISAGED_RETURN_UNTIL_NULLABLE = true;

		public static final boolean IS_INTERNATIONAL_CORPORATE_CUSTOMER_NULLABLE = false;

		public static final boolean IS_INTERNATIONAL_LONG_TERM_LEASER_NULLABLE = false;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = true;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean BUYBACK_TYPE_NULLABLE = true;
		public static final int BUYBACK_TYPE_LENGTH = 1;

		public static final boolean AVERAGE_MONTHLY_HOLDING_COST_NULLABLE = true;

		public static final boolean IS_LATE_PAYMENT_PENALTY_NULLABLE = false;

		public static final boolean IS_PAYMENT_TERMS_NULLABLE = false;

		public static final boolean SCHEDULED_DELIVERY_SINCE_NULLABLE = true;

		public static final boolean SCHEDULED_DELIVERY_UNTIL_NULLABLE = true;

		public static final boolean MAXIMAL_MILEAGE_NULLABLE = true;

		public static final boolean MINIMAL_RETENTION_IN_MONTHS_NULLABLE = true;

		public static final boolean MARKET_TYPE_NULLABLE = true;
		public static final int MARKET_TYPE_LENGTH = 1;

		public static final boolean TOTAL_CUSTOMER_INVENTORY_NULLABLE = true;

		public static final boolean SHARE_PER_BRAND_IN_PERCENTAGE_NULLABLE = true;

		public static final boolean IS_DELIVERED_FROM_INVENTORY_NULLABLE = false;

		public static final boolean IS_DECREASE_OF_CARS_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean LAST_FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_CODE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_TYPE_CODE_LENGTH = 30;

		public static final boolean FINANCIAL_APPROVAL_TYPE_NAME_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_TYPE_NAME_LENGTH = 100;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = false;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CURRENT_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean AUTHORIZATION_GROUP_NAME_NULLABLE = false;
		public static final int AUTHORIZATION_GROUP_NAME_LENGTH = 100;

		public static final boolean AUTHORIZATION_GROUP_TYPE_NULLABLE = false;
		public static final int AUTHORIZATION_GROUP_TYPE_LENGTH = 1;

		public static final boolean AUTHORIZATION_LEVEL_NULLABLE = false;
		public static final int AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE = false;

		public static final boolean REQUEST_TYPE_NAME_NULLABLE = false;
		public static final int REQUEST_TYPE_NAME_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE = false;

		public static final boolean SUBJECT_NULLABLE = false;
		public static final int SUBJECT_LENGTH = 200;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE = false;

		public static final boolean MESSAGE_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATED_BY_AUTHORIZATION_GROUP_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean IS_CREATOR_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;

		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = false;
		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CAR_SEGMENT_CODE_NULLABLE = false;
		public static final int CAR_SEGMENT_CODE_LENGTH = 30;

		public static final boolean CAR_SEGMENT_NAME_NULLABLE = false;
		public static final int CAR_SEGMENT_NAME_LENGTH = 50;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = false;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_DOCUMENT_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE = false;

		public static final boolean ORIGIN_TYPE_NULLABLE = false;
		public static final int ORIGIN_TYPE_LENGTH = 1;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE = false;

		public static final boolean DOCUMENT_TYPE_NAME_NULLABLE = false;
		public static final int DOCUMENT_TYPE_NAME_LENGTH = 100;

		public static final boolean IS_DEAL_SHEET_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_CODE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_AUTHORIZATION_CODE_LENGTH = 30;

		public static final boolean AUTHORIZATION_TYPE_NULLABLE = false;
		public static final int AUTHORIZATION_TYPE_LENGTH = 1;

		public static final boolean AUTHORIZATION_STATE_NULLABLE = false;
		public static final int AUTHORIZATION_STATE_LENGTH = 1;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_RELATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_BUSINESS_TYPE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean RANKING_NULLABLE = false;

		public static final boolean AUTHORIZATION_LEVEL_NULLABLE = false;
		public static final int AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean AUTHORIZATION_STATE_NULLABLE = false;
		public static final int AUTHORIZATION_STATE_LENGTH = 1;

		public static final boolean VALIDATION_STARTED_AT_NULLABLE = true;

		public static final boolean VALIDATION_FINISHED_AT_NULLABLE = true;

		public static final boolean NOTIFICATION_SENT_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean AUTHORIZATION_RULE_TYPE_NULLABLE = false;
		public static final int AUTHORIZATION_RULE_TYPE_LENGTH = 1;

		public static final boolean AUTHORIZATION_RULE_NAME_NULLABLE = false;
		public static final int AUTHORIZATION_RULE_NAME_LENGTH = 100;

		public static final boolean AUTHORIZATION_LEVEL_NULLABLE = false;
		public static final int AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean RANKING_NULLABLE = false;

		public static final boolean AUTHORIZATION_LEVEL_NULLABLE = false;
		public static final int AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean AUTHORIZATION_TYPE_NULLABLE = false;
		public static final int AUTHORIZATION_TYPE_LENGTH = 1;

		public static final boolean IS_BUYBACK_NULLABLE = false;

		public static final boolean IS_F2M_NULLABLE = false;

		public static final boolean IS_MANDATORY_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE = true;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean INCLUDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE = true;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean VOLUME_THRESHOLD_NULLABLE = true;

		public static final boolean MARGIN_THRESHOLD_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_ID_NULLABLE = false;

		public static final boolean ORIGINAL_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_TYPE_STATE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_TYPE_STATE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = true;

		public static final boolean RANKING_NULLABLE = true;

		public static final boolean AUTHORIZATION_LEVEL_NULLABLE = true;
		public static final int AUTHORIZATION_LEVEL_LENGTH = 1;

		public static final boolean AUTHORIZATION_TYPE_NULLABLE = true;
		public static final int AUTHORIZATION_TYPE_LENGTH = 1;

		public static final boolean IS_BUYBACK_NULLABLE = true;

		public static final boolean IS_F2M_NULLABLE = true;

		public static final boolean IS_MANDATORY_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE = false;

		public static final boolean AUTHORIZATION_RULE_STATE_NULLABLE = false;
		public static final int AUTHORIZATION_RULE_STATE_LENGTH = 1;

		public static final boolean FINANCING_TYPE_NULLABLE = false;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = false;

		public static final boolean MANDANT_ID_NULLABLE = false;

		public static final boolean CAR_UTILIZATION_TYPE_NULLABLE = false;
		public static final int CAR_UTILIZATION_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE = true;

		public static final boolean RESTRICTION_TYPE_NULLABLE = false;
		public static final int RESTRICTION_TYPE_LENGTH = 2;

		public static final boolean OPERATOR_NULLABLE = false;
		public static final int OPERATOR_LENGTH = 2;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean DECIMAL_VALUE_NULLABLE = true;

		public static final boolean STRING_VALUE_NULLABLE = true;
		public static final int STRING_VALUE_LENGTH = 500;

		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_FINANCIAL_APPROVAL_TYPE_NUMBER_NULLABLE = false;

		public static final boolean NEXT_FINANCIAL_APPROVAL_NUMBER_NULLABLE = false;

		public static final boolean NEXT_FINANCIAL_APPROVAL_AUTHORIZATION_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean MANDANT_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE = true;

		public static final boolean IS_BUYBACK_NULLABLE = true;

		public static final boolean IS_F2M_NULLABLE = true;

		public static final boolean IS_CONFIDENTIAL_NULLABLE = true;

		public static final boolean EMAIL_NULLABLE = false;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_AUTHORIZATION_NOTIFICATION_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final boolean SENT_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY {

		public static final boolean EMAIL_TEMPLATE_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean EMAIL_TEMPLATE_TYPE_NULLABLE = false;
		public static final int EMAIL_TEMPLATE_TYPE_LENGTH = 10;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean LANGUAGE_ID_NULLABLE = false;

		public static final boolean SUBJECT_NULLABLE = false;
		public static final int SUBJECT_LENGTH = 200;

		public static final boolean BODY_NULLABLE = false;

		public static final boolean BODY_PLAIN_TEXT_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_OPTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE = false;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean DISCOUNT_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_OPPORTUNITY_ENTITY {

		public static final boolean OPPORTUNITY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean OPPORTUNITY_CODE_NULLABLE = false;
		public static final int OPPORTUNITY_CODE_LENGTH = 30;

		public static final boolean OPPORTUNITY_NAME_NULLABLE = true;
		public static final int OPPORTUNITY_NAME_LENGTH = 100;

		public static final boolean OPPORTUNITY_TYPE_NULLABLE = false;
		public static final int OPPORTUNITY_TYPE_LENGTH = 1;

		public static final boolean OPPORTUNITY_STATE_NULLABLE = false;
		public static final int OPPORTUNITY_STATE_LENGTH = 1;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_OPPORTUNITY_PROTOCOL_ENTITY {

		public static final boolean OPPORTUNITY_PROTOCOL_ID_NULLABLE = false;

		public static final boolean OPPORTUNITY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = true;

		public static final boolean CONFIRMED_BY_NULLABLE = false;

		public static final boolean CONFIRMED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_TOOLTIP_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_FIELD_TYPE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_FIELD_TYPE_LENGTH = 30;

		public static final boolean TOOLTIP_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_BENEFIT_ENTITY {

		public static final boolean PROTOCOL_REQUEST_BENEFIT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean BENEFIT_ID_NULLABLE = true;

		public static final boolean BENEFIT_NAME_NULLABLE = true;
		public static final int BENEFIT_NAME_LENGTH = 100;

		public static final boolean IS_CURRENT_SELECTED_NULLABLE = true;

		public static final boolean CURRENT_DESCRIPTION_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY {

		public static final boolean PROTOCOL_REQUEST_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean IS_CURRENT_SELECTED_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_DEFAULT_CAR_MODEL_VERSION_DEFINED_NULLABLE = true;

		public static final boolean DEFAULT_CAR_MODEL_VERSION_ID_NULLABLE = true;

		public static final boolean DEFAULT_DISCOUNT_NULLABLE = true;

		public static final boolean DEFAULT_DEALER_REST_MARGIN_NULLABLE = true;

		public static final boolean DEFAULT_DEALER_REST_MARGIN_AMOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_TECHNICAL_DATA_ENTITY {

		public static final boolean FPC_TECHNICAL_DATA_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean TECHNICAL_DATA_TYPE_CODE_NULLABLE = false;
		public static final int TECHNICAL_DATA_TYPE_CODE_LENGTH = 4;

		public static final boolean TECHNICAL_DATA_CODE_NULLABLE = false;
		public static final int TECHNICAL_DATA_CODE_LENGTH = 10;

		public static final boolean TECHNICAL_DATA_DESCRIPTION_NULLABLE = true;
		public static final int TECHNICAL_DATA_DESCRIPTION_LENGTH = 101;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_TYPE_ENTITY {

		public static final boolean FPC_VEHICLE_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean VEHICLE_TYPE_CODE_NULLABLE = false;
		public static final int VEHICLE_TYPE_CODE_LENGTH = 2;

		public static final boolean VEHICLE_TYPE_DESCRIPTION_NULLABLE = true;
		public static final int VEHICLE_TYPE_DESCRIPTION_LENGTH = 101;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_COMMERCIAL_VERSION_ENTITY {

		public static final boolean FPC_COMMERCIAL_VERSION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean COMMERCIAL_MODEL_CODE_NULLABLE = false;
		public static final int COMMERCIAL_MODEL_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_VERSION_CODE_NULLABLE = false;
		public static final int COMMERCIAL_VERSION_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_VERSION_DESCRIPTION_NULLABLE = true;
		public static final int COMMERCIAL_VERSION_DESCRIPTION_LENGTH = 101;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_COMMERCIAL_MODEL_ENTITY {

		public static final boolean FPC_COMMERCIAL_MODEL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean COMMERCIAL_MODEL_CODE_NULLABLE = false;
		public static final int COMMERCIAL_MODEL_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_MODEL_DESCRIPTION_NULLABLE = true;
		public static final int COMMERCIAL_MODEL_DESCRIPTION_LENGTH = 101;

		public static final boolean VEHICLE_TYPE_CODE_NULLABLE = true;
		public static final int VEHICLE_TYPE_CODE_LENGTH = 2;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean LIMITED_SERIES_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_ENTITY {

		public static final boolean FPC_VEHICLE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean MODEL_CODE_NULLABLE = false;
		public static final int MODEL_CODE_LENGTH = 3;

		public static final boolean VERSION_CODE_NULLABLE = false;
		public static final int VERSION_CODE_LENGTH = 3;

		public static final boolean SERIE_CODE_NULLABLE = false;
		public static final int SERIE_CODE_LENGTH = 1;

		public static final boolean SPECIAL_SERIE_CODE_NULLABLE = false;
		public static final int SPECIAL_SERIE_CODE_LENGTH = 3;

		public static final boolean DESCR_VEHICLE_NULLABLE = true;
		public static final int DESCR_VEHICLE_LENGTH = 201;

		public static final boolean COMMERCIAL_MODEL_CODE_NULLABLE = true;
		public static final int COMMERCIAL_MODEL_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_VERSION_CODE_NULLABLE = true;
		public static final int COMMERCIAL_VERSION_CODE_LENGTH = 6;

		public static final boolean VEHICLE_TYPE_CODE_NULLABLE = true;
		public static final int VEHICLE_TYPE_CODE_LENGTH = 2;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean HIDDEN_NULLABLE = false;

		public static final boolean START_DATE_ORDER_NULLABLE = true;

		public static final boolean END_DATE_ORDER_NULLABLE = true;

		public static final boolean START_DATE_SALES_NULLABLE = true;

		public static final boolean END_DATE_SALES_NULLABLE = true;

		public static final boolean FAM_PROG_NULLABLE = true;
		public static final int FAM_PROG_LENGTH = 3;

		public static final boolean FAM_BUDGET_NULLABLE = true;
		public static final int FAM_BUDGET_LENGTH = 1;

		public static final boolean FOCUS_NULLABLE = false;

		public static final boolean BODY_CAR_NULLABLE = false;

		public static final boolean END_DATE_VALSTK_NULLABLE = true;

		public static final boolean START_DATE_VISIBILITY_NULLABLE = true;

		public static final boolean END_DATE_VISIBILITY_NULLABLE = true;

		public static final boolean STOCK_NULLABLE = false;

		public static final boolean TABLET_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_TECHNICAL_SHEET_CODE_ENTITY {

		public static final boolean FPC_VEHICLE_TECHNICAL_SHEET_CODE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean TECHNICAL_DATA_TYPE_CODE_NULLABLE = false;
		public static final int TECHNICAL_DATA_TYPE_CODE_LENGTH = 4;

		public static final boolean TECHNICAL_DATA_CODE_NULLABLE = false;
		public static final int TECHNICAL_DATA_CODE_LENGTH = 10;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_OPT_ENTITY {

		public static final boolean FPC_VEHICLE_OPT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean OPTIONAL_CODE_NULLABLE = false;
		public static final int OPTIONAL_CODE_LENGTH = 3;

		public static final boolean AVAILABILITY_TYPE_NULLABLE = true;
		public static final int AVAILABILITY_TYPE_LENGTH = 2;

		public static final boolean MANDATORY_NULLABLE = false;

		public static final boolean OPTIONAL_DESCRIPTION_NULLABLE = true;
		public static final int OPTIONAL_DESCRIPTION_LENGTH = 201;

		public static final boolean OPTIONAL_CATEGORY_CODE_NULLABLE = true;
		public static final int OPTIONAL_CATEGORY_CODE_LENGTH = 1;

		public static final boolean START_DATE_ORDER_NULLABLE = true;

		public static final boolean END_DATE_ORDER_NULLABLE = true;

		public static final boolean START_DATE_SALES_NULLABLE = true;

		public static final boolean END_DATE_SALES_NULLABLE = true;

		public static final boolean VISIBILITY_ONLY_DEALER_NULLABLE = false;

		public static final boolean FAM_ALTERNATIVITY_NULLABLE = true;
		public static final int FAM_ALTERNATIVITY_LENGTH = 2;

		public static final boolean GRIDS_NULLABLE = false;

		public static final boolean SS_NULLABLE = false;

		public static final boolean START_DATE_VISIBILITY_NULLABLE = true;

		public static final boolean END_DATE_VISIBILITY_NULLABLE = true;

		public static final boolean SPECIFIC_OPT_NULLABLE = false;

		public static final boolean LONG_DESCR_NULLABLE = true;
		public static final int LONG_DESCR_LENGTH = 1;

		public static final boolean OPT_RELEVANT_CO2_NDEC2_NULLABLE = false;

		public static final boolean LOCAL_MANDATORY_NULLABLE = false;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_OPT_PRICE_ENTITY {

		public static final boolean FPC_VEHICLE_OPT_PRICE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean OPTIONAL_CODE_NULLABLE = false;
		public static final int OPTIONAL_CODE_LENGTH = 3;

		public static final boolean PRICE_LISTS_CATEGORIES_CODE_NULLABLE = false;
		public static final int PRICE_LISTS_CATEGORIES_CODE_LENGTH = 2;

		public static final boolean BASE_PRICE_NULLABLE = true;

		public static final boolean PRICE_TURNKEY_NULLABLE = true;

		public static final boolean DEFINE_1_NULLABLE = true;

		public static final boolean DEFINE_2_NULLABLE = true;

		public static final boolean DEFINE_3_NULLABLE = true;

		public static final boolean DEFINE_4_NULLABLE = true;

		public static final boolean DEFINE_5_NULLABLE = true;

		public static final boolean DEFINE_6_NULLABLE = true;

		public static final boolean DEFINE_7_NULLABLE = true;

		public static final boolean DEFINE_8_NULLABLE = true;

		public static final boolean DEALER_CONTRIBUTION_MARGIN_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY {

		public static final boolean FPC_OPT_LINKED_EXTERIOR_COLOR_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean OPTIONAL_LINKED_CODE_NULLABLE = false;
		public static final int OPTIONAL_LINKED_CODE_LENGTH = 3;

		public static final boolean EXTERIOR_COLOR_CODE_NULLABLE = true;
		public static final int EXTERIOR_COLOR_CODE_LENGTH = 3;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY {

		public static final boolean FPC_VEHICLE_EXTERIOR_COLOR_CODE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean BMVSS_CODE_NULLABLE = false;
		public static final int BMVSS_CODE_LENGTH = 12;

		public static final boolean EXTERIOR_COLOR_CODE_NULLABLE = false;
		public static final int EXTERIOR_COLOR_CODE_LENGTH = 3;

		public static final boolean EXTERIOR_COLOR_DESCRIPTION_NULLABLE = true;
		public static final int EXTERIOR_COLOR_DESCRIPTION_LENGTH = 201;

		public static final boolean COLOR_TYPE_CODE_NULLABLE = true;
		public static final int COLOR_TYPE_CODE_LENGTH = 1;

		public static final boolean CODE_CATEGORY_EXT_COLOR_NULLABLE = true;
		public static final int CODE_CATEGORY_EXT_COLOR_LENGTH = 3;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_EXTERNAL_COLOR_TYPE_ENTITY {

		public static final boolean FPC_EXTERNAL_COLOR_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean EXTERNAL_COLOR_TYPE_CODE_NULLABLE = false;
		public static final int EXTERNAL_COLOR_TYPE_CODE_LENGTH = 3;

		public static final boolean EXTERNAL_COLOR_TYPE_DESCRIPTION_NULLABLE = true;
		public static final int EXTERNAL_COLOR_TYPE_DESCRIPTION_LENGTH = 50;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_ENTITY {

		public static final boolean EXTERNAL_COMMERCIAL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean COMMERCIAL_CAR_MODEL_CODE_NULLABLE = false;
		public static final int COMMERCIAL_CAR_MODEL_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_CAR_MODEL_NAME_NULLABLE = false;
		public static final int COMMERCIAL_CAR_MODEL_NAME_LENGTH = 100;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ENTITY {

		public static final boolean EXTERNAL_COMMERCIAL_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE = false;
		public static final int COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH = 6;

		public static final boolean COMMERCIAL_CAR_MODEL_VERSION_NAME_NULLABLE = false;
		public static final int COMMERCIAL_CAR_MODEL_VERSION_NAME_LENGTH = 100;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_SERIE_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_SERIE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SERIE_CODE_NULLABLE = false;
		public static final int CAR_MODEL_SERIE_CODE_LENGTH = 1;

		public static final boolean CAR_MODEL_SERIE_NAME_NULLABLE = false;
		public static final int CAR_MODEL_SERIE_NAME_LENGTH = 100;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_SPECIAL_SERIE_ENTITY {

		public static final boolean EXTERNAL_CAR_MODEL_SPECIAL_SERIE_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SPECIAL_SERIE_CODE_NULLABLE = false;
		public static final int CAR_MODEL_SPECIAL_SERIE_CODE_LENGTH = 3;

		public static final boolean CAR_MODEL_SPECIAL_SERIE_NAME_NULLABLE = false;
		public static final int CAR_MODEL_SPECIAL_SERIE_NAME_LENGTH = 100;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_FPC_OPTIONAL_CATEGORY_ENTITY {

		public static final boolean FPC_OPTIONAL_CATEGORY_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean OPTIONAL_CATEGORY_CODE_NULLABLE = false;
		public static final int OPTIONAL_CATEGORY_CODE_LENGTH = 1;

		public static final boolean OPTIONAL_CATEGORY_DESCRIPTION_NULLABLE = true;
		public static final int OPTIONAL_CATEGORY_DESCRIPTION_LENGTH = 50;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_ARCAD_WEBDAC_REFERENCE_ENTITY {

		public static final boolean ARCAD_WEBDAC_REFERENCE_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean WEBDAC_NUMBER_NULLABLE = false;
		public static final int WEBDAC_NUMBER_LENGTH = 10;

		public static final boolean OIC_NULLABLE = false;
		public static final int OIC_LENGTH = 30;

		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_APPLICATION_VERSION_ENTITY {

		public static final boolean APPLICATION_VERSION_ID_NULLABLE = false;

		public static final boolean VERSION_NUMBER_NULLABLE = false;
		public static final int VERSION_NUMBER_LENGTH = 30;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SECURITY_ACTION_ENTITY {

		public static final boolean SECURITY_ACTION_ID_NULLABLE = false;

		public static final boolean APPLICATION_VERSION_ID_NULLABLE = false;

		public static final boolean SECURITY_ACTION_CLASS_NULLABLE = false;
		public static final int SECURITY_ACTION_CLASS_LENGTH = 200;

		public static final boolean SECURITY_ACTION_CODE_NULLABLE = false;
		public static final int SECURITY_ACTION_CODE_LENGTH = 100;

		public static final boolean SECURITY_ACTION_NAME_NULLABLE = false;
		public static final int SECURITY_ACTION_NAME_LENGTH = 200;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SECURITY_ACTION_USER_ROLE_ENTITY {

		public static final boolean SECURITY_ACTION_USER_ROLE_ID_NULLABLE = false;

		public static final boolean SECURITY_ACTION_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean IS_ENABLED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY {

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY {

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EFA_EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_LOG_ENTITY {

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EFA_EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_ENTITY {

		public static final boolean EXTERNAL_FINANCIAL_APPROVAL_DOCUMENT_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_DOCUMENT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 50;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_PROPERTY_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_PROPERTY_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean PROPERTY_CODE_NULLABLE = false;
		public static final int PROPERTY_CODE_LENGTH = 30;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean DECIMAL_VALUE_NULLABLE = true;

		public static final boolean STRING_VALUE_NULLABLE = true;
		public static final int STRING_VALUE_LENGTH = 500;

		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean DEALER_PERSON_ID_NULLABLE = true;

		public static final boolean IS_GENERATED_PROTOCOL_SOLICITATION_NULLABLE = false;

		public static final boolean ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_SOLICITATION_TYPE_NULLABLE = false;
		public static final int PROTOCOL_SOLICITATION_TYPE_LENGTH = 1;

		public static final boolean SCORING_GROUP_ID_NULLABLE = true;

		public static final boolean PROMO_CODE_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean CAR_POOL_TYPE_NULLABLE = false;
		public static final int CAR_POOL_TYPE_LENGTH = 1;

		public static final boolean REFERENCE_DATE_NULLABLE = false;

		public static final boolean IS_MANUAL_SOLICITATION_NULLABLE = false;

		public static final boolean IS_FORCED_MANUAL_SOLICITATION_NULLABLE = false;

		public static final boolean SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_POOL_TOTAL_COUNT_NULLABLE = true;

		public static final boolean SCORING_LEVEL_NULLABLE = true;

		public static final boolean IS_STELLANTIS_FINANCING_NULLABLE = false;

		public static final boolean FINANCING_TYPE_NULLABLE = true;
		public static final int FINANCING_TYPE_LENGTH = 1;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean IS_EXCLUDED_FROM_ANALYSIS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_TRN_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = true;

		public static final boolean ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE = true;

		public static final boolean IS_CAR_POOL_COMMITTED_NULLABLE = false;

		public static final boolean IS_CAR_MODEL_DATA_COMMITTED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_DOCUMENT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean IS_OTHER_CAR_MODELS_NULLABLE = false;

		public static final boolean CURRENT_CAR_COUNT_NULLABLE = true;

		public static final boolean CURRENT_DISCOUNT_NULLABLE = true;

		public static final boolean REQUESTED_CAR_COUNT_NULLABLE = true;

		public static final boolean REQUESTED_DISCOUNT_NULLABLE = true;

		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_CAR_POOL_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_CAR_POOL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = false;

		public static final boolean CAR_POOL_TYPE_NULLABLE = false;
		public static final int CAR_POOL_TYPE_LENGTH = 1;

		public static final boolean CAR_BRAND_ID_NULLABLE = true;

		public static final boolean CAR_BRAND_NAME_NULLABLE = true;
		public static final int CAR_BRAND_NAME_LENGTH = 50;

		public static final boolean IS_TOTAL_NULLABLE = false;

		public static final boolean IS_OTHER_CAR_BRANDS_NULLABLE = false;

		public static final boolean CAR_SEGMENT_ID_NULLABLE = false;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_PAYMENT_TERM_LEAD_TIME_ENTITY {

		public static final boolean PAYMENT_TERM_LEAD_TIME_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_CODE_NULLABLE = false;
		public static final int PAYMENT_TERM_LEAD_TIME_CODE_LENGTH = 3;

		public static final boolean LEAD_TIME_IN_DAYS_NULLABLE = false;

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

	public static final class LSY_PAYMENT_TERM_LEAD_TIME_RESTRICTION_ENTITY {

		public static final boolean PAYMENT_TERM_LEAD_TIME_RESTRICTION_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY {

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_CODE_NULLABLE = false;
		public static final int PAYMENT_TERM_LEAD_TIME_TYPE_CODE_LENGTH = 3;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE = false;
		public static final int PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH = 50;

		public static final boolean RESOURCE_KEY_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY {

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_LEAD_TIME_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = true;
		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;

		public static final boolean CUSTOMER_VAT_IDENT_NULLABLE = true;
		public static final int CUSTOMER_VAT_IDENT_LENGTH = 30;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_LOGISTIC_CAR_MODEL_VERSION_ENTITY {

		public static final boolean EXTERNAL_LOGISTIC_CAR_MODEL_VERSION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;

		public static final boolean LOGISTIC_CAR_MODEL_VERSION_CODE_NULLABLE = false;
		public static final int LOGISTIC_CAR_MODEL_VERSION_CODE_LENGTH = 3;

		public static final boolean LOGISTIC_CAR_MODEL_VERSION_NAME_NULLABLE = false;
		public static final int LOGISTIC_CAR_MODEL_VERSION_NAME_LENGTH = 100;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY {

		public static final boolean PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean AUTHORIZATION_GROUP_NAME_NULLABLE = false;
		public static final int AUTHORIZATION_GROUP_NAME_LENGTH = 100;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY {

		public static final boolean PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CURRENT_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY {

		public static final boolean PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHNAGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY {

		public static final boolean PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean RANKING_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_NULLABLE = false;
		public static final int CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_LENGTH = 30;

		public static final boolean PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PAYMENT_TERM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_RELATION_TYPE_NULLABLE = false;
		public static final int CUSTOMER_RELATION_TYPE_LENGTH = 1;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_NULLABLE = false;

		public static final boolean RANKING_NULLABLE = false;

		public static final boolean AUTHORIZATION_STATE_NULLABLE = false;
		public static final int AUTHORIZATION_STATE_LENGTH = 1;

		public static final boolean VALIDATION_STARTED_AT_NULLABLE = true;

		public static final boolean VALIDATION_FINISHED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PAYMENT_TERM_APPROVAL_AUTH_RANKING_GROUP_ID_NULLABLE = false;

		public static final boolean PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE = false;

		public static final boolean AUTHORIZATION_STATE_NULLABLE = false;
		public static final int AUTHORIZATION_STATE_LENGTH = 1;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY {

		public static final boolean CUSTOMER_PAYMENT_TERM_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean NEXT_CUSTOMER_PAYMENT_TERM_APPROVAL_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SUB_SUB_CHANNEL_ENTITY {

		public static final boolean SUB_SUB_CHANNEL_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean SUB_SUB_CHANNEL_CODE_NULLABLE = false;
		public static final int SUB_SUB_CHANNEL_CODE_LENGTH = 30;

		public static final boolean SUB_SUB_CHANNEL_NAME_NULLABLE = false;
		public static final int SUB_SUB_CHANNEL_NAME_LENGTH = 2;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY {

		public static final boolean PROMO_CODE_SUB_SUB_CHANNEL_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean SUB_SUB_CHANNEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY {

		public static final boolean SUB_SUB_CHANNEL_SEQUENCE_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean NEXT_SUB_SUB_CHANNEL_NUMBER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY {

		public static final boolean PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean SUB_SUB_CHANNEL_ID_NULLABLE = false;

		public static final boolean OPE_CODE_NULLABLE = false;
		public static final int OPE_CODE_LENGTH = 10;

		public static final boolean EOTP_CODE_NULLABLE = false;
		public static final int EOTP_CODE_LENGTH = 24;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_TCO_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean TCO_CODE_NULLABLE = false;
		public static final int TCO_CODE_LENGTH = 2;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_LEASER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean LEASER_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_LOCALE_ENTITY {

		public static final boolean LOCALE_ID_NULLABLE = false;

		public static final boolean LANGUAGE_ID_NULLABLE = false;

		public static final boolean COUNTRY_ID_NULLABLE = true;

		public static final boolean VARIANT_NULLABLE = true;
		public static final int VARIANT_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESOURCE_BUNDLE_ENTITY {

		public static final boolean RESOURCE_BUNDLE_ID_NULLABLE = false;

		public static final boolean RESOURCE_BUNDLE_CODE_NULLABLE = false;
		public static final int RESOURCE_BUNDLE_CODE_LENGTH = 30;

		public static final boolean RESOURCE_BUNDLE_NAME_NULLABLE = false;
		public static final int RESOURCE_BUNDLE_NAME_LENGTH = 100;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESOURCE_KEY_ENTITY {

		public static final boolean RESOURCE_KEY_ID_NULLABLE = false;

		public static final boolean RESOURCE_BUNDLE_ID_NULLABLE = false;

		public static final boolean RESOURCE_KEY_CODE_NULLABLE = false;
		public static final int RESOURCE_KEY_CODE_LENGTH = 200;

		public static final boolean RESOURCE_KEY_NAME_NULLABLE = false;
		public static final int RESOURCE_KEY_NAME_LENGTH = 300;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_LOCALIZED_VALUE_ENTITY {

		public static final boolean LOCALIZED_VALUE_ID_NULLABLE = false;

		public static final boolean LOCALE_ID_NULLABLE = false;

		public static final boolean RESOURCE_KEY_ID_NULLABLE = false;

		public static final boolean VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_REQUEST_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean IS_EXPORT_REQUIRED_NULLABLE = false;

		public static final boolean LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class EPR_EXTERNAL_PROTOCOL_REQUEST_LOG_ENTITY {

		public static final boolean EXTERNAL_PROTOCOL_REQUEST_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_MARKET_ENTITY {

		public static final boolean EXTERNAL_MARKET_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY {

		public static final boolean EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = true;

		public static final boolean EMAIL_NULLABLE = true;
		public static final int EMAIL_LENGTH = 100;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_NOTIFICATION_EVENT_TYPE_ENTITY {

		public static final boolean EMAIL_NOTIFICATION_EVENT_TYPE_ID_NULLABLE = false;

		public static final boolean EMAIL_NOTIFICATION_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean EVENT_TYPE_NULLABLE = false;
		public static final int EVENT_TYPE_LENGTH = 10;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_OPERATION_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = true;

		public static final boolean OPERATION_NAME_NULLABLE = false;
		public static final int OPERATION_NAME_LENGTH = 100;

		public static final boolean OPERATION_TYPE_NULLABLE = false;
		public static final int OPERATION_TYPE_LENGTH = 5;

		public static final boolean OPERATION_STATE_NULLABLE = false;
		public static final int OPERATION_STATE_LENGTH = 1;

		public static final boolean OPERATION_STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean OPERATION_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean SCHEDULED_BY_USER_SESSION_NULLABLE = true;

		public static final boolean SCHEDULED_AT_NULLABLE = true;

		public static final boolean EXECUTED_BY_NULLABLE = true;

		public static final boolean EXECUTED_AT_NULLABLE = true;

		public static final boolean DEFINITION_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY {

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean ADDED_BY_NULLABLE = false;

		public static final boolean ADDED_AT_NULLABLE = false;

		public static final boolean EXECUTION_STATE_NULLABLE = false;
		public static final int EXECUTION_STATE_LENGTH = 1;

		public static final boolean EXECUTION_RESULT_NULLABLE = true;

		public static final boolean OPERATION_TYPE_NULLABLE = false;
		public static final int OPERATION_TYPE_LENGTH = 1;

		public static final boolean DATA_CONSISTENCY_STATE_NULLABLE = false;
		public static final int DATA_CONSISTENCY_STATE_LENGTH = 1;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = true;
		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;

		public static final boolean CUSTOMER_NAME_NULLABLE = true;
		public static final int CUSTOMER_NAME_LENGTH = 100;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean PROTOCOL_VALID_SINCE_NULLABLE = true;

		public static final boolean PROTOCOL_VALID_UNTIL_NULLABLE = true;

		public static final boolean PROTOCOL_STATE_NULLABLE = true;
		public static final int PROTOCOL_STATE_LENGTH = 1;

		public static final boolean KAM_DISTRICT_ID_NULLABLE = true;

		public static final boolean SALES_AREA_ID_NULLABLE = true;

		public static final boolean OWNER_AREA_NAME_NULLABLE = true;
		public static final int OWNER_AREA_NAME_LENGTH = 100;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_DEALER_ACCESS_TYPE_NULLABLE = true;
		public static final int PROTOCOL_DEALER_ACCESS_TYPE_LENGTH = 1;

		public static final boolean TCO_CODE_NULLABLE = true;
		public static final int TCO_CODE_LENGTH = 30;

		public static final boolean CASH_CCB_CODE_NULLABLE = true;
		public static final int CASH_CCB_CODE_LENGTH = 30;

		public static final boolean LEASER_CCB_CODE_NULLABLE = true;
		public static final int LEASER_CCB_CODE_LENGTH = 30;

		public static final boolean FOLLOW_UP_PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CHANGE_DATE_NULLABLE = true;

		public static final boolean PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY {

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_NULLABLE = false;
		public static final int PROMO_CODE_LENGTH = 30;

		public static final boolean PROMO_CODE_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY {

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_DEALER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean DEALER_NUMBER_NULLABLE = false;
		public static final int DEALER_NUMBER_LENGTH = 10;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY {

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_LEASER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = false;
		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;

		public static final boolean CUSTOMER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY {

		public static final boolean PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE = true;

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE = true;

		public static final boolean MESSAGE_TYPE_NULLABLE = false;
		public static final int MESSAGE_TYPE_LENGTH = 1;

		public static final boolean MESSAGE_CODE_NULLABLE = true;
		public static final int MESSAGE_CODE_LENGTH = 30;

		public static final boolean RESOURCE_KEY_NULLABLE = true;
		public static final int RESOURCE_KEY_LENGTH = 500;

		public static final boolean RESOURCE_KEY_ID_NULLABLE = true;

		public static final boolean DEFAULT_MESSAGE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ENTITY {

		public static final boolean PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE = false;

		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean DATE_VALUE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY {

		public static final boolean PROTOCOL_BASE_CONDITION_CCB_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean CCB_TYPE_NULLABLE = false;
		public static final int CCB_TYPE_LENGTH = 1;

		public static final boolean CCB_CODE_NULLABLE = false;
		public static final int CCB_CODE_LENGTH = 7;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_ENTITY {

		public static final boolean SCORING_GROUP_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_CODE_NULLABLE = false;
		public static final int SCORING_GROUP_CODE_LENGTH = 30;

		public static final boolean SCORING_GROUP_NAME_NULLABLE = false;
		public static final int SCORING_GROUP_NAME_LENGTH = 100;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SOLICITATION_ORDER_NULLABLE = false;

		public static final boolean IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE = false;

		public static final boolean IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE = false;

		public static final boolean MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE = true;

		public static final boolean PROMO_CODE_SELECTION_TYPE_NULLABLE = false;
		public static final int PROMO_CODE_SELECTION_TYPE_LENGTH = 1;

		public static final boolean DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE = false;
		public static final int DEFAULT_PROTOCOL_VALIDITY_TYPE_LENGTH = 3;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY {

		public static final boolean SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_ID_NULLABLE = false;

		public static final boolean SCORING_LEVEL_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean POINTS_FROM_NULLABLE = false;

		public static final boolean POINTS_TO_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY {

		public static final boolean SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_KPI_ENTITY {

		public static final boolean SCORING_KPI_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = false;

		public static final boolean SCORING_KPI_TYPE_NULLABLE = false;
		public static final int SCORING_KPI_TYPE_LENGTH = 2;

		public static final boolean CURRENT_SCORING_KPI_VERSION_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_KPI_VERSION_ENTITY {

		public static final boolean SCORING_KPI_VERSION_ID_NULLABLE = false;

		public static final boolean SCORING_KPI_ID_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_KPI_VALUE_ENTITY {

		public static final boolean SCORING_KPI_VALUE_ID_NULLABLE = false;

		public static final boolean SCORING_KPI_VERSION_ID_NULLABLE = false;

		public static final boolean VOLUME_FROM_NULLABLE = false;

		public static final boolean VOLUME_TO_NULLABLE = false;

		public static final boolean POINTS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SYSTEM_SHARED_LOCK_ENTITY {

		public static final boolean SYSTEM_SHARED_LOCK_ID_NULLABLE = false;

		public static final boolean SYSTEM_SHARED_LOCK_CODE_NULLABLE = false;
		public static final int SYSTEM_SHARED_LOCK_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_SCORING_KPI_VALUE_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_SCORING_KPI_VALUE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ID_NULLABLE = false;

		public static final boolean SCORING_KPI_VALUE_ID_NULLABLE = false;

		public static final boolean VOLUME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_BRAND_ENTITY {

		public static final boolean EXTERNAL_CAR_BRAND_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CAR_BRAND_ID_NULLABLE = false;

		public static final boolean MARKET_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_IDENT_NULLABLE = true;
		public static final int EXTERNAL_DATA_IDENT_LENGTH = 30;

		public static final boolean EXTERNAL_DATA_CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean ZM_SALES_AREA_ID_NULLABLE = true;

		public static final boolean DEALER_SALES_AREA_ID_NULLABLE = true;

		public static final boolean DEALER_ID_NULLABLE = true;

		public static final boolean DEALER_PERSON_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_ANALYSIS_DATA_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SOLICITATION_COUNT_NULLABLE = false;

		public static final boolean MANUAL_PROTOCOL_SOLICITATION_COUNT_NULLABLE = false;

		public static final boolean AVERAGE_REQUESTED_DISCOUNT_NULLABLE = true;

		public static final boolean AVERAGE_APPROVED_DISCOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY {

		public static final boolean PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_ID_NULLABLE = false;

		public static final boolean ANALYSIS_PERIOD_IN_DAYS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY {

		public static final boolean SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ENTITY {

		public static final boolean SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean DISCOUNT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY {

		public static final boolean PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean SCORING_KPI_VALUE_ID_NULLABLE = false;

		public static final boolean VOLUME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_SALES_AREA_ENTITY {

		public static final boolean DEALER_SALES_AREA_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean SALES_AREA_ID_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_HISTORY_ENTITY {

		public static final boolean SCORING_GROUP_HISTORY_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_NAME_NULLABLE = false;
		public static final int SCORING_GROUP_NAME_LENGTH = 100;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean STATE_NULLABLE = false;
		public static final int STATE_LENGTH = 1;

		public static final boolean SOLICITATION_ORDER_NULLABLE = false;

		public static final boolean IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE = false;

		public static final boolean IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE = false;

		public static final boolean MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE = true;

		public static final boolean PROMO_CODE_SELECTION_TYPE_NULLABLE = false;
		public static final int PROMO_CODE_SELECTION_TYPE_LENGTH = 1;

		public static final boolean DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE = false;
		public static final int DEFAULT_PROTOCOL_VALIDITY_TYPE_LENGTH = 3;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY {

		public static final boolean SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ID_NULLABLE = false;

		public static final boolean SCORING_GROUP_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean SCORING_LEVEL_NULLABLE = false;

		public static final boolean POINTS_FROM_NULLABLE = false;

		public static final boolean POINTS_TO_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TASK_ENTITY {

		public static final boolean TASK_ID_NULLABLE = false;

		public static final boolean TASK_TYPE_CODE_NULLABLE = false;
		public static final int TASK_TYPE_CODE_LENGTH = 30;

		public static final boolean TASK_STATE_NULLABLE = false;
		public static final int TASK_STATE_LENGTH = 1;

		public static final boolean TASK_EXECUTOR_ID_NULLABLE = true;

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final boolean ENCODED_PARAMETERS_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean SCHEDULED_AT_NULLABLE = true;

		public static final boolean STARTED_AT_NULLABLE = true;

		public static final boolean PERFORMED_AT_NULLABLE = true;

		public static final boolean TASK_RESULT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TASK_EXECUTOR_ENTITY {

		public static final boolean TASK_EXECUTOR_ID_NULLABLE = false;

		public static final boolean EXECUTOR_NAME_NULLABLE = true;
		public static final int EXECUTOR_NAME_LENGTH = 100;

		public static final boolean LAST_CHECKIN_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY {

		public static final boolean TASK_HAZELCAST_QUEUE_ITEM_ID_NULLABLE = false;

		public static final boolean TASK_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY {

		public static final boolean FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_ID_NULLABLE = false;

		public static final boolean FINANCIAL_APPROVAL_STATE_NULLABLE = false;
		public static final int FINANCIAL_APPROVAL_STATE_LENGTH = 1;

		public static final boolean CANCELLATION_REASON_NULLABLE = true;
		public static final int CANCELLATION_REASON_LENGTH = 1;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY {

		public static final boolean PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_ID_NULLABLE = false;

		public static final boolean PROTOCOL_REQUEST_STATE_NULLABLE = false;
		public static final int PROTOCOL_REQUEST_STATE_LENGTH = 1;

		public static final boolean FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY {

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean PROTOCOL_ID_NULLABLE = false;

		public static final boolean ADDED_BY_NULLABLE = false;

		public static final boolean ADDED_AT_NULLABLE = false;

		public static final boolean EXECUTION_STATE_NULLABLE = false;
		public static final int EXECUTION_STATE_LENGTH = 1;

		public static final boolean EXECUTION_RESULT_NULLABLE = true;

		public static final boolean PROTOCOL_VALIDITY_CHANGE_TYPE_NULLABLE = true;
		public static final int PROTOCOL_VALIDITY_CHANGE_TYPE_LENGTH = 1;

		public static final boolean IS_CAR_MODEL_OVERLAPPING_NULLABLE = false;

		public static final boolean DATA_CONSISTENCY_STATE_NULLABLE = false;
		public static final int DATA_CONSISTENCY_STATE_LENGTH = 1;

		public static final boolean PROTOCOL_CHANGE_DATE_NULLABLE = true;

		public static final boolean PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE = true;

		public static final boolean IS_REJECTED_NULLABLE = false;

		public static final boolean REJECTION_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ENTITY {

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE = true;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = true;

		public static final boolean PROTOCOL_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY {

		public static final boolean PROTOCOL_MASS_MODIFICATION_LEASER_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean LEASER_CUSTOMER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean ORIGINAL_VALID_SINCE_NULLABLE = false;

		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_UPDATE_RULE_NULLABLE = false;
		public static final int CAR_MODEL_UPDATE_RULE_LENGTH = 1;

		public static final boolean DISCOUNT_BASIS_TYPE_NULLABLE = true;
		public static final int DISCOUNT_BASIS_TYPE_LENGTH = 1;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY {

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_UPDATE_RULE_NULLABLE = true;
		public static final int CAR_MODEL_UPDATE_RULE_LENGTH = 1;

		public static final boolean DISCOUNT_BASIS_TYPE_NULLABLE = true;
		public static final int DISCOUNT_BASIS_TYPE_LENGTH = 1;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY {

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE = false;

		public static final boolean ORIGINAL_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean REPLACING_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_UPDATE_RULE_NULLABLE = false;
		public static final int CAR_MODEL_UPDATE_RULE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ENTITY {

		public static final boolean CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean ACTOR_TYPE_NULLABLE = false;
		public static final int ACTOR_TYPE_LENGTH = 3;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_CENTRAL_ACCOUNT_ENTITY {

		public static final boolean CENTRAL_ACCOUNT_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean RRDI_NUMBER_NULLABLE = false;
		public static final int RRDI_NUMBER_LENGTH = 10;

		public static final boolean WEBDAC_NUMBER_NULLABLE = true;
		public static final int WEBDAC_NUMBER_LENGTH = 10;

		public static final boolean ACCOUNT_NAME_NULLABLE = false;
		public static final int ACCOUNT_NAME_LENGTH = 100;

		public static final boolean ACTOR_TYPE_NULLABLE = false;
		public static final int ACTOR_TYPE_LENGTH = 3;

		public static final boolean CITY_NULLABLE = true;
		public static final int CITY_LENGTH = 100;

		public static final boolean ZIP_NULLABLE = true;
		public static final int ZIP_LENGTH = 10;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY {

		public static final boolean CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ID_NULLABLE = false;

		public static final boolean CENTRAL_ACCOUNT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_SALES_TYPE_NULLABLE = false;
		public static final int PROTOCOL_SALES_TYPE_LENGTH = 1;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_EXTERNAL_SYSTEM_DATA_CONFIGURATION_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_DATA_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean DATA_CONTEXT_CODE_NULLABLE = false;
		public static final int DATA_CONTEXT_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_MANDANT_CODE_NULLABLE = true;
		public static final int EXTERNAL_MANDANT_CODE_LENGTH = 30;

		public static final boolean EXTERNAL_MANDANT_SUBSIDIARY_CODE_NULLABLE = true;
		public static final int EXTERNAL_MANDANT_SUBSIDIARY_CODE_LENGTH = 30;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY {

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY {

		public static final boolean CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_OPERATION_ID_NULLABLE = false;

		public static final boolean MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROTOCOL_TYPE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY {

		public static final boolean CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE = false;

		public static final boolean PROMO_CODE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_ENTITY {

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean REFERENCE_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean REFERENCE_TYPE_NULLABLE = false;
		public static final int REFERENCE_TYPE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean PRIORITY_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY {

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ID_NULLABLE = false;

		public static final boolean PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean REFERENCE_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean REFERENCE_TYPE_NULLABLE = false;
		public static final int REFERENCE_TYPE_LENGTH = 1;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean PRIORITY_NULLABLE = true;

		public static final boolean DISCOUNT_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	/* ** END OF GENERATED CODE ** */

}
