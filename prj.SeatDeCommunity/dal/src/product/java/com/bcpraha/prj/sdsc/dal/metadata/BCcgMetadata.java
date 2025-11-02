package com.bcpraha.prj.sdsc.dal.metadata;

/**
 * <p>
 * Title: {@link BCcgMetadata}
 * </p>
 * <p>
 * Description: Metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision: 1599 $
 */

public final class BCcgMetadata {

	public static final String SCHEMA_VERSION = "2.6.36.0";

	/**
	 * Constructs {@link BCcgMetadata}
	 */
	private BCcgMetadata() {
	}

	/* ** GENERATED CODE FROM THE TOAD DATA MODELER ** */

	public static final class DSY_USER_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER";

		public static final String SEQUENCE_NAME = "S_DSY_USER";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String PORTAL_USER_ID_FIELD_NAME = "PORTAL_USER_ID";
		public static final boolean PORTAL_USER_ID_NULLABLE = false;

		public static final String LOGIN_NAME_FIELD_NAME = "LOGIN_NAME";
		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final String FIRST_NAME_FIELD_NAME = "FIRST_NAME";
		public static final int FIRST_NAME_LENGTH = 50;
		public static final boolean FIRST_NAME_NULLABLE = true;

		public static final String LAST_NAME_FIELD_NAME = "LAST_NAME";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = true;

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final String SC_EMAIL_FIELD_NAME = "SC_EMAIL";
		public static final int SC_EMAIL_LENGTH = 100;
		public static final boolean SC_EMAIL_NULLABLE = true;

		public static final String DA_EMAIL_FIELD_NAME = "DA_EMAIL";
		public static final int DA_EMAIL_LENGTH = 100;
		public static final boolean DA_EMAIL_NULLABLE = true;

		public static final String SALUTATION_TYPE_FIELD_NAME = "SALUTATION_TYPE";
		public static final int SALUTATION_TYPE_LENGTH = 1;
		public static final boolean SALUTATION_TYPE_NULLABLE = true;

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String STATE_CHANGED_AT_FIELD_NAME = "STATE_CHANGED_AT";
		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_ENTITY {

		public static final String ENTITY_NAME = "DSY_DEALER";

		public static final String SEQUENCE_NAME = "S_DSY_DEALER";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String PARENT_DEALER_ID_FIELD_NAME = "PARENT_DEALER_ID";
		public static final boolean PARENT_DEALER_ID_NULLABLE = true;
		public static final String PARENT_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final String DEALER_NAME_FIELD_NAME = "DEALER_NAME";
		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = true;

		public static final String DEALER_SHORT_NAME_FIELD_NAME = "DEALER_SHORT_NAME";
		public static final int DEALER_SHORT_NAME_LENGTH = 50;
		public static final boolean DEALER_SHORT_NAME_NULLABLE = true;

		public static final String STREET_FIELD_NAME = "STREET";
		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final String CITY_FIELD_NAME = "CITY";
		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final String ZIP_FIELD_NAME = "ZIP";
		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";
		public static final boolean DISTRICT_ID_NULLABLE = true;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "DSY_DISTRICT.DISTRICT_ID";

		public static final String IS_A_DEALER_FIELD_NAME = "IS_A_DEALER";
		public static final boolean IS_A_DEALER_NULLABLE = true;

		public static final String IS_SERVICE_DEALER_FIELD_NAME = "IS_SERVICE_DEALER";
		public static final boolean IS_SERVICE_DEALER_NULLABLE = true;

		public static final String IS_MAJOR_CUSTOMER_DEALER_FIELD_NAME = "IS_MAJOR_CUSTOMER_DEALER";
		public static final boolean IS_MAJOR_CUSTOMER_DEALER_NULLABLE = true;

		public static final String EXTERNAL_DEALER_ID_FIELD_NAME = "EXTERNAL_DEALER_ID";
		public static final boolean EXTERNAL_DEALER_ID_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_REGISTRATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALE_REGISTRATION";

		public static final String SEQUENCE_NAME = "S_DSC_SALE_REGISTRATION";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";
		public static final boolean SALE_REGISTRATION_ID_NULLABLE = false;
		public static final String SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_REGISTRATION.SALE_REGISTRATION_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";
		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";
		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final String REGISTRATION_DATE_FIELD_NAME = "REGISTRATION_DATE";
		public static final boolean REGISTRATION_DATE_NULLABLE = false;

		public static final String REGISTRATION_TYPE_FIELD_NAME = "REGISTRATION_TYPE";
		public static final int REGISTRATION_TYPE_LENGTH = 1;
		public static final boolean REGISTRATION_TYPE_NULLABLE = false;

		public static final String REGISTRATION_STATE_FIELD_NAME = "REGISTRATION_STATE";
		public static final int REGISTRATION_STATE_LENGTH = 1;
		public static final boolean REGISTRATION_STATE_NULLABLE = false;

		public static final String REGISTRATION_STATE_CHANGED_AT_FIELD_NAME = "REGISTRATION_STATE_CHANGED_AT";
		public static final boolean REGISTRATION_STATE_CHANGED_AT_NULLABLE = false;

		public static final String REGISTRATION_INDEX_FIELD_NAME = "REGISTRATION_INDEX";
		public static final boolean REGISTRATION_INDEX_NULLABLE = false;

		public static final String CUSTOMER_NAME1_FIELD_NAME = "CUSTOMER_NAME1";
		public static final int CUSTOMER_NAME1_LENGTH = 50;
		public static final boolean CUSTOMER_NAME1_NULLABLE = true;

		public static final String CUSTOMER_NAME2_FIELD_NAME = "CUSTOMER_NAME2";
		public static final int CUSTOMER_NAME2_LENGTH = 50;
		public static final boolean CUSTOMER_NAME2_NULLABLE = true;

		public static final String CUSTOMER_CATEGORY_FIELD_NAME = "CUSTOMER_CATEGORY";
		public static final int CUSTOMER_CATEGORY_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NULLABLE = true;

		public static final String WHOLESALE_CONTRACT_NUMBER_FIELD_NAME = "WHOLESALE_CONTRACT_NUMBER";
		public static final int WHOLESALE_CONTRACT_NUMBER_LENGTH = 10;
		public static final boolean WHOLESALE_CONTRACT_NUMBER_NULLABLE = true;

		public static final String VIN_FIELD_NAME = "VIN";
		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";
		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = true;

		public static final String SALE_DEALER_ID_FIELD_NAME = "SALE_DEALER_ID";
		public static final boolean SALE_DEALER_ID_NULLABLE = true;
		public static final String SALE_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String SALESMAN_NUMBER_FIELD_NAME = "SALESMAN_NUMBER";
		public static final int SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean SALESMAN_NUMBER_NULLABLE = true;

		public static final String CAR_TYPE_FIELD_NAME = "CAR_TYPE";
		public static final int CAR_TYPE_LENGTH = 1;
		public static final boolean CAR_TYPE_NULLABLE = true;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = true;

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";
		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = true;

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";
		public static final int CAR_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final String CAR_MODEL_EQUIPMENT_FIELD_NAME = "CAR_MODEL_EQUIPMENT";
		public static final int CAR_MODEL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_MODEL_EQUIPMENT_NULLABLE = true;

		public static final String CAR_FUEL_TYPE_FIELD_NAME = "CAR_FUEL_TYPE";
		public static final int CAR_FUEL_TYPE_LENGTH = 1;
		public static final boolean CAR_FUEL_TYPE_NULLABLE = true;

		public static final String CAR_PR_CODES_FIELD_NAME = "CAR_PR_CODES";
		public static final int CAR_PR_CODES_LENGTH = 500;
		public static final boolean CAR_PR_CODES_NULLABLE = true;

		public static final String CAR_ACTION_CODES_FIELD_NAME = "CAR_ACTION_CODES";
		public static final int CAR_ACTION_CODES_LENGTH = 1000;
		public static final boolean CAR_ACTION_CODES_NULLABLE = true;

		public static final String IS_CAR_DELIVERED_DIRECTLY_FIELD_NAME = "IS_CAR_DELIVERED_DIRECTLY";
		public static final boolean IS_CAR_DELIVERED_DIRECTLY_NULLABLE = true;

		public static final String SELLING_DATE_FIELD_NAME = "SELLING_DATE";
		public static final boolean SELLING_DATE_NULLABLE = true;

		public static final String CUST_SALE_REPORTING_DATE_FIELD_NAME = "CUST_SALE_REPORTING_DATE";
		public static final boolean CUST_SALE_REPORTING_DATE_NULLABLE = true;

		public static final String SALE_REPORTING_DATE_FIELD_NAME = "SALE_REPORTING_DATE";
		public static final boolean SALE_REPORTING_DATE_NULLABLE = true;

		public static final String FIRST_REGISTRATION_DATE_FIELD_NAME = "FIRST_REGISTRATION_DATE";
		public static final boolean FIRST_REGISTRATION_DATE_NULLABLE = true;

		public static final String INVOICE_UPE_FIELD_NAME = "INVOICE_UPE";
		public static final boolean INVOICE_UPE_NULLABLE = true;

		public static final String CATALOG_UPE_FIELD_NAME = "CATALOG_UPE";
		public static final boolean CATALOG_UPE_NULLABLE = true;

		public static final String CANCELED_FIELD_NAME = "CANCELED";
		public static final boolean CANCELED_NULLABLE = false;

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";
		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final String UPDATE_ENABLED_FIELD_NAME = "UPDATE_ENABLED";
		public static final boolean UPDATE_ENABLED_NULLABLE = false;

		public static final String PRESALE_REGISTRATION_ID_FIELD_NAME = "PRESALE_REGISTRATION_ID";
		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = true;
		public static final String PRESALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_PRESALE_REGISTRATION.PRESALE_REGISTRATION_ID";

		public static final String SERVICE_CLERK_ID_FIELD_NAME = "SERVICE_CLERK_ID";
		public static final boolean SERVICE_CLERK_ID_NULLABLE = true;
		public static final String SERVICE_CLERK_ID_ROOT_PRIMARY_KEY = "DSY_SERVICE_CLERK.SERVICE_CLERK_ID";

		public static final String CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME = "CAR_BONUS_APPLICATION_NUMBER";
		public static final boolean CAR_BONUS_APPLICATION_NUMBER_NULLABLE = true;

		public static final String EXTERNAL_CAR_CHANGED_AT_FIELD_NAME = "EXTERNAL_CAR_CHANGED_AT";
		public static final boolean EXTERNAL_CAR_CHANGED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_GROUP_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALESMAN_GROUP_DEF";

		public static final String SEQUENCE_NAME = "S_DSC_SALESMAN_GROUP_DEF";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";
		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = false;
		public static final String SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY = "DSC_SALESMAN_GROUP_DEF.SALESMAN_GROUP_DEF_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String SALESMAN_GROUP_NAME_FIELD_NAME = "SALESMAN_GROUP_NAME";
		public static final int SALESMAN_GROUP_NAME_LENGTH = 100;
		public static final boolean SALESMAN_GROUP_NAME_NULLABLE = false;

		public static final String SALESMAN_GROUP_SHORT_NAME_FIELD_NAME = "SALESMAN_GROUP_SHORT_NAME";
		public static final int SALESMAN_GROUP_SHORT_NAME_LENGTH = 50;
		public static final boolean SALESMAN_GROUP_SHORT_NAME_NULLABLE = false;

		public static final String SALESMAN_TYPE_FIELD_NAME = "SALESMAN_TYPE";
		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = true;

		public static final String MIN_SALES_TARGET_FIELD_NAME = "MIN_SALES_TARGET";
		public static final boolean MIN_SALES_TARGET_NULLABLE = true;

		public static final String MAX_SALES_TARGET_FIELD_NAME = "MAX_SALES_TARGET";
		public static final boolean MAX_SALES_TARGET_NULLABLE = true;

		public static final String TOP_SALESMEN_COUNT_FIELD_NAME = "TOP_SALESMEN_COUNT";
		public static final boolean TOP_SALESMEN_COUNT_NULLABLE = false;

		public static final String TOP_SALESMEN_MIN_POINTS_FIELD_NAME = "TOP_SALESMEN_MIN_POINTS";
		public static final boolean TOP_SALESMEN_MIN_POINTS_NULLABLE = false;

		public static final String TOP_SALESMEN_HIGHLIGHT_POINTS_FIELD_NAME = "TOP_SALESMEN_HIGHLIGHT_POINTS";
		public static final boolean TOP_SALESMEN_HIGHLIGHT_POINTS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PARTNERSHIP_ENTITY {

		public static final String ENTITY_NAME = "DSY_DEALER_PARTNERSHIP";

		public static final String SEQUENCE_NAME = "S_DSY_DEALER_PARTNERSHIP";

		public static final String DEALER_PARTNERSHIP_ID_FIELD_NAME = "DEALER_PARTNERSHIP_ID";
		public static final boolean DEALER_PARTNERSHIP_ID_NULLABLE = false;
		public static final String DEALER_PARTNERSHIP_ID_ROOT_PRIMARY_KEY = "DSY_DEALER_PARTNERSHIP.DEALER_PARTNERSHIP_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String EXTERNAL_DEALER_PARTNERSHIP_ID_FIELD_NAME = "EXTERNAL_DEALER_PARTNERSHIP_ID";
		public static final boolean EXTERNAL_DEALER_PARTNERSHIP_ID_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PARTNERSHIP_REL_ENTITY {

		public static final String ENTITY_NAME = "DSY_DEALER_PARTNERSHIP_REL";

		public static final String DEALER_PARTNERSHIP_ID_FIELD_NAME = "DEALER_PARTNERSHIP_ID";
		public static final boolean DEALER_PARTNERSHIP_ID_NULLABLE = false;
		public static final String DEALER_PARTNERSHIP_ID_ROOT_PRIMARY_KEY = "DSY_DEALER_PARTNERSHIP.DEALER_PARTNERSHIP_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALES_COMPETITION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALES_COMPETITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION.COMPETITION_ID";

		public static final String SALESMAN_REG_START_DATE_FIELD_NAME = "SALESMAN_REG_START_DATE";
		public static final boolean SALESMAN_REG_START_DATE_NULLABLE = false;

		public static final String SALESMAN_REG_END_DATE_FIELD_NAME = "SALESMAN_REG_END_DATE";
		public static final boolean SALESMAN_REG_END_DATE_NULLABLE = false;

		public static final String SALE_REGISTRATION_START_DATE_FIELD_NAME = "SALE_REGISTRATION_START_DATE";
		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = false;

		public static final String SALE_REGISTRATION_END_DATE_FIELD_NAME = "SALE_REGISTRATION_END_DATE";
		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = false;

		public static final String SELLING_START_DATE_FIELD_NAME = "SELLING_START_DATE";
		public static final boolean SELLING_START_DATE_NULLABLE = false;

		public static final String SELLING_END_DATE_FIELD_NAME = "SELLING_END_DATE";
		public static final boolean SELLING_END_DATE_NULLABLE = false;

		public static final String SALE_REPORTING_START_DATE_FIELD_NAME = "SALE_REPORTING_START_DATE";
		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = true;

		public static final String SALE_REPORTING_END_DATE_FIELD_NAME = "SALE_REPORTING_END_DATE";
		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = true;

		public static final String IS_PRIZE_GENERATION_EXECUTED_FIELD_NAME = "IS_PRIZE_GENERATION_EXECUTED";
		public static final boolean IS_PRIZE_GENERATION_EXECUTED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SALESMAN_ENTITY {

		public static final String ENTITY_NAME = "DSY_SALESMAN";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String SALESMAN_TYPE_FIELD_NAME = "SALESMAN_TYPE";
		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final String SALESMAN_STATUS_FIELD_NAME = "SALESMAN_STATUS";
		public static final int SALESMAN_STATUS_LENGTH = 1;
		public static final boolean SALESMAN_STATUS_NULLABLE = false;

		public static final String EXTERNAL_SALESMAN_NUMBER_FIELD_NAME = "EXTERNAL_SALESMAN_NUMBER";
		public static final int EXTERNAL_SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean EXTERNAL_SALESMAN_NUMBER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_USER_AGREEMENT_ENTITY {

		public static final String ENTITY_NAME = "DSC_USER_AGREEMENT";

		public static final String SEQUENCE_NAME = "S_DSC_USER_AGREEMENT";

		public static final String USER_AGREEMENT_ID_FIELD_NAME = "USER_AGREEMENT_ID";
		public static final boolean USER_AGREEMENT_ID_NULLABLE = false;
		public static final String USER_AGREEMENT_ID_ROOT_PRIMARY_KEY = "DSC_USER_AGREEMENT.USER_AGREEMENT_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String AGREEMENT_ID_FIELD_NAME = "AGREEMENT_ID";
		public static final boolean AGREEMENT_ID_NULLABLE = false;
		public static final String AGREEMENT_ID_ROOT_PRIMARY_KEY = "LSC_AGREEMENT.AGREEMENT_ID";

		public static final String AGREEMENT_DATE_FIELD_NAME = "AGREEMENT_DATE";
		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSC_AGREEMENT_ENTITY {

		public static final String ENTITY_NAME = "LSC_AGREEMENT";

		public static final String SEQUENCE_NAME = "S_LSC_AGREEMENT";

		public static final String AGREEMENT_ID_FIELD_NAME = "AGREEMENT_ID";
		public static final boolean AGREEMENT_ID_NULLABLE = false;
		public static final String AGREEMENT_ID_ROOT_PRIMARY_KEY = "LSC_AGREEMENT.AGREEMENT_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String AGREEMENT_CODE_FIELD_NAME = "AGREEMENT_CODE";
		public static final int AGREEMENT_CODE_LENGTH = 30;
		public static final boolean AGREEMENT_CODE_NULLABLE = false;

		public static final String AGREEMENT_TYPE_FIELD_NAME = "AGREEMENT_TYPE";
		public static final int AGREEMENT_TYPE_LENGTH = 1;
		public static final boolean AGREEMENT_TYPE_NULLABLE = false;

		public static final String COMPETITION_GROUP_TYPE_FIELD_NAME = "COMPETITION_GROUP_TYPE";
		public static final int COMPETITION_GROUP_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_GROUP_TYPE_NULLABLE = false;

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "SYSTEM_MESSAGE_ID";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = true;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "LSY_SYSTEM_MESSAGE.SYSTEM_MESSAGE_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALE_EVALUATION_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_SALE_EVALUATION_GROUP";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_SALES_COMPETITION.COMPETITION_ID";

		public static final String SALE_EVALUATION_CODE_FIELD_NAME = "SALE_EVALUATION_CODE";
		public static final int SALE_EVALUATION_CODE_LENGTH = 30;
		public static final boolean SALE_EVALUATION_CODE_NULLABLE = false;

		public static final String SALE_EVALUATION_TYPE_FIELD_NAME = "SALE_EVALUATION_TYPE";
		public static final int SALE_EVALUATION_TYPE_LENGTH = 1;
		public static final boolean SALE_EVALUATION_TYPE_NULLABLE = false;

		public static final String SALE_BRAND_FIELD_NAME = "SALE_BRAND";
		public static final int SALE_BRAND_LENGTH = 1;
		public static final boolean SALE_BRAND_NULLABLE = false;

		public static final String SALESMAN_REG_START_DATE_FIELD_NAME = "SALESMAN_REG_START_DATE";
		public static final boolean SALESMAN_REG_START_DATE_NULLABLE = true;

		public static final String SALESMAN_REG_END_DATE_FIELD_NAME = "SALESMAN_REG_END_DATE";
		public static final boolean SALESMAN_REG_END_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALE_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_SALE_EVALUATION";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";
		public static final boolean SALE_EVALUATION_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION.SALE_EVALUATION_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";
		public static final boolean SALE_REGISTRATION_ID_NULLABLE = true;
		public static final String SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_REGISTRATION.SALE_REGISTRATION_ID";

		public static final String PRESALE_REGISTRATION_ID_FIELD_NAME = "PRESALE_REGISTRATION_ID";
		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = true;
		public static final String PRESALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_PRESALE_REGISTRATION.PRESALE_REGISTRATION_ID";

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = true;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String CANCELED_FIELD_NAME = "CANCELED";
		public static final boolean CANCELED_NULLABLE = false;

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";
		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALESMAN_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_SALESMAN_GROUP";

		public static final String SALESMAN_GROUP_ID_FIELD_NAME = "SALESMAN_GROUP_ID";
		public static final boolean SALESMAN_GROUP_ID_NULLABLE = false;
		public static final String SALESMAN_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALESMAN_GROUP.SALESMAN_GROUP_ID";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";
		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = false;
		public static final String SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY = "DSC_SALESMAN_GROUP_DEF.SALESMAN_GROUP_DEF_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SYSTEM_MESSAGE_ENTITY {

		public static final String ENTITY_NAME = "LSY_SYSTEM_MESSAGE";

		public static final String SEQUENCE_NAME = "S_LSY_SYSTEM_MESSAGE";

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "SYSTEM_MESSAGE_ID";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "LSY_SYSTEM_MESSAGE.SYSTEM_MESSAGE_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String SYSTEM_MESSAGE_CODE_FIELD_NAME = "SYSTEM_MESSAGE_CODE";
		public static final int SYSTEM_MESSAGE_CODE_LENGTH = 30;
		public static final boolean SYSTEM_MESSAGE_CODE_NULLABLE = false;

		public static final String COMPETITION_GROUP_TYPE_FIELD_NAME = "COMPETITION_GROUP_TYPE";
		public static final int COMPETITION_GROUP_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_GROUP_TYPE_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SYSTEM_MESSAGE_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_SYSTEM_MESSAGE";

		public static final String SEQUENCE_NAME = "S_DSY_USER_SYSTEM_MESSAGE";

		public static final String USER_SYSTEM_MESSAGE_ID_FIELD_NAME = "USER_SYSTEM_MESSAGE_ID";
		public static final boolean USER_SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String USER_SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "DSY_USER_SYSTEM_MESSAGE.USER_SYSTEM_MESSAGE_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String SYSTEM_MESSAGE_ID_FIELD_NAME = "SYSTEM_MESSAGE_ID";
		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;
		public static final String SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY = "LSY_SYSTEM_MESSAGE.SYSTEM_MESSAGE_ID";

		public static final String CONFIRM_DATE_FIELD_NAME = "CONFIRM_DATE";
		public static final boolean CONFIRM_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String TROPHY_TYPE_FIELD_NAME = "TROPHY_TYPE";
		public static final int TROPHY_TYPE_LENGTH = 1;
		public static final boolean TROPHY_TYPE_NULLABLE = false;

		public static final String TROPHY_IMAGE_CODE_FIELD_NAME = "TROPHY_IMAGE_CODE";
		public static final int TROPHY_IMAGE_CODE_LENGTH = 30;
		public static final boolean TROPHY_IMAGE_CODE_NULLABLE = true;

		public static final String TROPHY_NAME_FIELD_NAME = "TROPHY_NAME";
		public static final int TROPHY_NAME_LENGTH = 50;
		public static final boolean TROPHY_NAME_NULLABLE = true;

		public static final String TROPHY_CODE_FIELD_NAME = "TROPHY_CODE";
		public static final int TROPHY_CODE_LENGTH = 50;
		public static final boolean TROPHY_CODE_NULLABLE = true;

		public static final String TROPHY_CONDITION_MODE_FIELD_NAME = "TROPHY_CONDITION_MODE";
		public static final int TROPHY_CONDITION_MODE_LENGTH = 1;
		public static final boolean TROPHY_CONDITION_MODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_STEP_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY_STEP";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY_STEP";

		public static final String TROPHY_STEP_ID_FIELD_NAME = "TROPHY_STEP_ID";
		public static final boolean TROPHY_STEP_ID_NULLABLE = false;
		public static final String TROPHY_STEP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_STEP.TROPHY_STEP_ID";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String TROPHY_STEP_NAME_FORMATTED_FIELD_NAME = "TROPHY_STEP_NAME_FORMATTED";
		public static final int TROPHY_STEP_NAME_FORMATTED_LENGTH = 50;
		public static final boolean TROPHY_STEP_NAME_FORMATTED_NULLABLE = true;

		public static final String TROPHY_STEP_NAME_FIELD_NAME = "TROPHY_STEP_NAME";
		public static final int TROPHY_STEP_NAME_LENGTH = 50;
		public static final boolean TROPHY_STEP_NAME_NULLABLE = false;

		public static final String TROPHY_STEP_AWARD_FIELD_NAME = "TROPHY_STEP_AWARD";
		public static final int TROPHY_STEP_AWARD_LENGTH = 50;
		public static final boolean TROPHY_STEP_AWARD_NULLABLE = true;

		public static final String TROPHY_TYPE_IMAGE_CODE_FIELD_NAME = "TROPHY_TYPE_IMAGE_CODE";
		public static final int TROPHY_TYPE_IMAGE_CODE_LENGTH = 50;
		public static final boolean TROPHY_TYPE_IMAGE_CODE_NULLABLE = true;

		public static final String TROPHY_OVERLAY_IMAGE_CODE_FIELD_NAME = "TROPHY_OVERLAY_IMAGE_CODE";
		public static final int TROPHY_OVERLAY_IMAGE_CODE_LENGTH = 50;
		public static final boolean TROPHY_OVERLAY_IMAGE_CODE_NULLABLE = true;

		public static final String TROPHY_IMAGE_ID_FIELD_NAME = "TROPHY_IMAGE_ID";
		public static final boolean TROPHY_IMAGE_ID_NULLABLE = true;
		public static final String TROPHY_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String TROPHY_AWARD_DESCRIPTION_FIELD_NAME = "TROPHY_AWARD_DESCRIPTION";
		public static final int TROPHY_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean TROPHY_AWARD_DESCRIPTION_NULLABLE = true;

		public static final String TROPHY_LIMIT_FIELD_NAME = "TROPHY_LIMIT";
		public static final boolean TROPHY_LIMIT_NULLABLE = true;

		public static final String COUNT_FIELD_NAME = "COUNT";
		public static final boolean COUNT_NULLABLE = true;

		public static final String PERCENTAGE_FIELD_NAME = "PERCENTAGE";
		public static final boolean PERCENTAGE_NULLABLE = true;

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = true;

		public static final String POINT_AWARD_DESCRIPTION_FIELD_NAME = "POINT_AWARD_DESCRIPTION";
		public static final int POINT_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean POINT_AWARD_DESCRIPTION_NULLABLE = true;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String COIN_AWARD_DESCRIPTION_FIELD_NAME = "COIN_AWARD_DESCRIPTION";
		public static final int COIN_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean COIN_AWARD_DESCRIPTION_NULLABLE = true;

		public static final String BONUS_FIELD_NAME = "BONUS";
		public static final boolean BONUS_NULLABLE = true;

		public static final String BONUS_TYPE_FIELD_NAME = "BONUS_TYPE";
		public static final int BONUS_TYPE_LENGTH = 1;
		public static final boolean BONUS_TYPE_NULLABLE = true;

		public static final String BONUS_AWARD_DESCRIPTION_FIELD_NAME = "BONUS_AWARD_DESCRIPTION";
		public static final int BONUS_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean BONUS_AWARD_DESCRIPTION_NULLABLE = true;

		public static final String PRESENT_NAME_FIELD_NAME = "PRESENT_NAME";
		public static final int PRESENT_NAME_LENGTH = 50;
		public static final boolean PRESENT_NAME_NULLABLE = true;

		public static final String LOTTERY_PRIZES_FIELD_NAME = "LOTTERY_PRIZES";
		public static final boolean LOTTERY_PRIZES_NULLABLE = true;

		public static final String LOTTERY_PRIZE_NAME_FIELD_NAME = "LOTTERY_PRIZE_NAME";
		public static final int LOTTERY_PRIZE_NAME_LENGTH = 100;
		public static final boolean LOTTERY_PRIZE_NAME_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_SE_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY_SE_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY_SE_GROUP";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";
		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;
		public static final String TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_SE_GROUP.TROPHY_SE_GROUP_ID";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String LOTTERY_SE_GROUP_ID_FIELD_NAME = "LOTTERY_SE_GROUP_ID";
		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = true;
		public static final String LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SE_GROUP.LOTTERY_SE_GROUP_ID";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";
		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = true;
		public static final String SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY = "DSC_SALESMAN_GROUP_DEF.SALESMAN_GROUP_DEF_ID";

		public static final String TROPHY_GROUP_NUMBER_FIELD_NAME = "TROPHY_GROUP_NUMBER";
		public static final boolean TROPHY_GROUP_NUMBER_NULLABLE = false;

		public static final String TROPHY_ACTIVE_SINCE_FIELD_NAME = "TROPHY_ACTIVE_SINCE";
		public static final boolean TROPHY_ACTIVE_SINCE_NULLABLE = false;

		public static final String TROPHY_ACTIVE_UNTIL_FIELD_NAME = "TROPHY_ACTIVE_UNTIL";
		public static final boolean TROPHY_ACTIVE_UNTIL_NULLABLE = false;

		public static final String TROPHY_EVALUATION_START_DATE_FIELD_NAME = "TROPHY_EVALUATION_START_DATE";
		public static final boolean TROPHY_EVALUATION_START_DATE_NULLABLE = false;

		public static final String TROPHY_EVALUATION_END_DATE_FIELD_NAME = "TROPHY_EVALUATION_END_DATE";
		public static final boolean TROPHY_EVALUATION_END_DATE_NULLABLE = false;

		public static final String SALE_REGISTRATION_START_DATE_FIELD_NAME = "SALE_REGISTRATION_START_DATE";
		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = true;

		public static final String SALE_REGISTRATION_END_DATE_FIELD_NAME = "SALE_REGISTRATION_END_DATE";
		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = true;

		public static final String FIRST_REGISTRATION_START_DATE_FIELD_NAME = "FIRST_REGISTRATION_START_DATE";
		public static final boolean FIRST_REGISTRATION_START_DATE_NULLABLE = true;

		public static final String FIRST_REGISTRATION_END_DATE_FIELD_NAME = "FIRST_REGISTRATION_END_DATE";
		public static final boolean FIRST_REGISTRATION_END_DATE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String ONLY_WON_TROPHY_VISIBLE_FIELD_NAME = "ONLY_WON_TROPHY_VISIBLE";
		public static final boolean ONLY_WON_TROPHY_VISIBLE_NULLABLE = false;

		public static final String IS_PRIZE_GENERATION_EXECUTED_FIELD_NAME = "IS_PRIZE_GENERATION_EXECUTED";
		public static final boolean IS_PRIZE_GENERATION_EXECUTED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY_SALE_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY_SALE_EVALUATION";

		public static final String TROPHY_SALE_EVALUATION_ID_FIELD_NAME = "TROPHY_SALE_EVALUATION_ID";
		public static final boolean TROPHY_SALE_EVALUATION_ID_NULLABLE = false;
		public static final String TROPHY_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_SALE_EVALUATION.TROPHY_SALE_EVALUATION_ID";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";
		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;
		public static final String TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_SE_GROUP.TROPHY_SE_GROUP_ID";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";
		public static final boolean SALE_EVALUATION_ID_NULLABLE = true;
		public static final String SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION.SALE_EVALUATION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = true;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String ORIGINAL_COMMISSION_NUMBER_FIELD_NAME = "ORIGINAL_COMMISSION_NUMBER";
		public static final int ORIGINAL_COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean ORIGINAL_COMMISSION_NUMBER_NULLABLE = true;

		public static final String ORIGINAL_COMMISSION_YEAR_FIELD_NAME = "ORIGINAL_COMMISSION_YEAR";
		public static final boolean ORIGINAL_COMMISSION_YEAR_NULLABLE = true;

		public static final String ORIGINAL_REGISTRATION_DATE_FIELD_NAME = "ORIGINAL_REGISTRATION_DATE";
		public static final boolean ORIGINAL_REGISTRATION_DATE_NULLABLE = true;

		public static final String TROPHY_SALE_EVALUATION_STATE_FIELD_NAME = "TROPHY_SALE_EVALUATION_STATE";
		public static final int TROPHY_SALE_EVALUATION_STATE_LENGTH = 1;
		public static final boolean TROPHY_SALE_EVALUATION_STATE_NULLABLE = false;

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = true;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY_EVALUATION";

		public static final String TROPHY_EVALUATION_ID_FIELD_NAME = "TROPHY_EVALUATION_ID";
		public static final boolean TROPHY_EVALUATION_ID_NULLABLE = false;
		public static final String TROPHY_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_EVALUATION.TROPHY_EVALUATION_ID";

		public static final String TROPHY_STEP_ID_FIELD_NAME = "TROPHY_STEP_ID";
		public static final boolean TROPHY_STEP_ID_NULLABLE = false;
		public static final String TROPHY_STEP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_STEP.TROPHY_STEP_ID";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";
		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;
		public static final String TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_SE_GROUP.TROPHY_SE_GROUP_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = true;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String BONUS_FIELD_NAME = "BONUS";
		public static final boolean BONUS_NULLABLE = true;

		public static final String PRESENT_AWARDED_FIELD_NAME = "PRESENT_AWARDED";
		public static final boolean PRESENT_AWARDED_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_CAR_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_CAR_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_MULTIPLIER_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_MULTIPLIER_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String MULTIPLIER_FIELD_NAME = "MULTIPLIER";
		public static final boolean MULTIPLIER_NULLABLE = false;

		public static final String MULTIPLY_POINTS_FIELD_NAME = "MULTIPLY_POINTS";
		public static final boolean MULTIPLY_POINTS_NULLABLE = false;

		public static final String MULTIPLY_COINS_FIELD_NAME = "MULTIPLY_COINS";
		public static final boolean MULTIPLY_COINS_NULLABLE = false;

		public static final String MULTIPLY_LOTTERY_TICKETS_FIELD_NAME = "MULTIPLY_LOTTERY_TICKETS";
		public static final boolean MULTIPLY_LOTTERY_TICKETS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_CUSTOM_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_CUSTOM_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String CUSTOM_TROPHY_CODE_FIELD_NAME = "CUSTOM_TROPHY_CODE";
		public static final int CUSTOM_TROPHY_CODE_LENGTH = 30;
		public static final boolean CUSTOM_TROPHY_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPETITION_ENTITY {

		public static final String ENTITY_NAME = "DSC_COMPETITION";

		public static final String SEQUENCE_NAME = "S_DSC_COMPETITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION.COMPETITION_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String MASTER_COMPETITION_ID_FIELD_NAME = "MASTER_COMPETITION_ID";
		public static final boolean MASTER_COMPETITION_ID_NULLABLE = true;
		public static final String MASTER_COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION.COMPETITION_ID";

		public static final String COMPETITION_NAME_FIELD_NAME = "COMPETITION_NAME";
		public static final int COMPETITION_NAME_LENGTH = 100;
		public static final boolean COMPETITION_NAME_NULLABLE = false;

		public static final String COMPETITION_SHORT_NAME_FIELD_NAME = "COMPETITION_SHORT_NAME";
		public static final int COMPETITION_SHORT_NAME_LENGTH = 50;
		public static final boolean COMPETITION_SHORT_NAME_NULLABLE = false;

		public static final String COMPETITION_CODE_FIELD_NAME = "COMPETITION_CODE";
		public static final int COMPETITION_CODE_LENGTH = 30;
		public static final boolean COMPETITION_CODE_NULLABLE = false;

		public static final String COMPETITION_COMMENT_FIELD_NAME = "COMPETITION_COMMENT";
		public static final boolean COMPETITION_COMMENT_NULLABLE = true;

		public static final String COMPETITION_TYPE_FIELD_NAME = "COMPETITION_TYPE";
		public static final int COMPETITION_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_TYPE_NULLABLE = false;

		public static final String DISPLAY_START_DATE_FIELD_NAME = "DISPLAY_START_DATE";
		public static final boolean DISPLAY_START_DATE_NULLABLE = false;

		public static final String DISPLAY_END_DATE_FIELD_NAME = "DISPLAY_END_DATE";
		public static final boolean DISPLAY_END_DATE_NULLABLE = false;

		public static final String EVALUATION_START_DATE_FIELD_NAME = "EVALUATION_START_DATE";
		public static final boolean EVALUATION_START_DATE_NULLABLE = false;

		public static final String EVALUATION_END_DATE_FIELD_NAME = "EVALUATION_END_DATE";
		public static final boolean EVALUATION_END_DATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_COMPETITION_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_COMPETITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION.COMPETITION_ID";

		public static final String SALE_REPORTING_START_DATE_FIELD_NAME = "SALE_REPORTING_START_DATE";
		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = false;

		public static final String SALE_REPORTING_END_DATE_FIELD_NAME = "SALE_REPORTING_END_DATE";
		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_GROUP_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_GROUP_DEF";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_GROUP_DEF";

		public static final String DEALER_GROUP_DEF_ID_FIELD_NAME = "DEALER_GROUP_DEF_ID";
		public static final boolean DEALER_GROUP_DEF_ID_NULLABLE = false;
		public static final String DEALER_GROUP_DEF_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_GROUP_DEF.DEALER_GROUP_DEF_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_COMPETITION.COMPETITION_ID";

		public static final String DEALER_GROUP_NAME_FIELD_NAME = "DEALER_GROUP_NAME";
		public static final int DEALER_GROUP_NAME_LENGTH = 100;
		public static final boolean DEALER_GROUP_NAME_NULLABLE = false;

		public static final String DEALER_GROUP_SHORT_NAME_FIELD_NAME = "DEALER_GROUP_SHORT_NAME";
		public static final int DEALER_GROUP_SHORT_NAME_LENGTH = 50;
		public static final boolean DEALER_GROUP_SHORT_NAME_NULLABLE = false;

		public static final String DEALER_GROUP_CODE_FIELD_NAME = "DEALER_GROUP_CODE";
		public static final int DEALER_GROUP_CODE_LENGTH = 30;
		public static final boolean DEALER_GROUP_CODE_NULLABLE = false;

		public static final String MIN_SALES_TARGET_FIELD_NAME = "MIN_SALES_TARGET";
		public static final boolean MIN_SALES_TARGET_NULLABLE = true;

		public static final String MAX_SALES_TARGET_FIELD_NAME = "MAX_SALES_TARGET";
		public static final boolean MAX_SALES_TARGET_NULLABLE = true;

		public static final String TOP_DEALER_COUNT_FIELD_NAME = "TOP_DEALER_COUNT";
		public static final boolean TOP_DEALER_COUNT_NULLABLE = false;

		public static final String TOP_DEALER_MIN_POINTS_FIELD_NAME = "TOP_DEALER_MIN_POINTS";
		public static final boolean TOP_DEALER_MIN_POINTS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_GROUP";

		public static final String DEALER_GROUP_ID_FIELD_NAME = "DEALER_GROUP_ID";
		public static final boolean DEALER_GROUP_ID_NULLABLE = false;
		public static final String DEALER_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_GROUP.DEALER_GROUP_ID";

		public static final String DEALER_GROUP_DEF_ID_FIELD_NAME = "DEALER_GROUP_DEF_ID";
		public static final boolean DEALER_GROUP_DEF_ID_NULLABLE = false;
		public static final String DEALER_GROUP_DEF_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_GROUP_DEF.DEALER_GROUP_DEF_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_SALE_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_SALE_EVALUATION";

		public static final String DEALER_SALE_EVALUATION_ID_FIELD_NAME = "DEALER_SALE_EVALUATION_ID";
		public static final boolean DEALER_SALE_EVALUATION_ID_NULLABLE = false;
		public static final String DEALER_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_SALE_EVALUATION.DEALER_SALE_EVALUATION_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_COMPETITION.COMPETITION_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CURRENT_SALE_COUNT_FIELD_NAME = "CURRENT_SALE_COUNT";
		public static final boolean CURRENT_SALE_COUNT_NULLABLE = true;

		public static final String COMPARED_SALE_COUNT_FIELD_NAME = "COMPARED_SALE_COUNT";
		public static final boolean COMPARED_SALE_COUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_AGREEMENT_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_AGREEMENT";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_AGREEMENT";

		public static final String DEALER_AGREEMENT_ID_FIELD_NAME = "DEALER_AGREEMENT_ID";
		public static final boolean DEALER_AGREEMENT_ID_NULLABLE = false;
		public static final String DEALER_AGREEMENT_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_AGREEMENT.DEALER_AGREEMENT_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String AGREEMENT_ID_FIELD_NAME = "AGREEMENT_ID";
		public static final boolean AGREEMENT_ID_NULLABLE = false;
		public static final String AGREEMENT_ID_ROOT_PRIMARY_KEY = "LSC_AGREEMENT.AGREEMENT_ID";

		public static final String AGREEMENT_DATE_FIELD_NAME = "AGREEMENT_DATE";
		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final String ACCEPTED_BY_USER_ID_FIELD_NAME = "ACCEPTED_BY_USER_ID";
		public static final boolean ACCEPTED_BY_USER_ID_NULLABLE = false;
		public static final String ACCEPTED_BY_USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String ACCEPTED_BY_DEALER_ID_FIELD_NAME = "ACCEPTED_BY_DEALER_ID";
		public static final boolean ACCEPTED_BY_DEALER_ID_NULLABLE = false;
		public static final String ACCEPTED_BY_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYSTEM_CONFIGURATION_ENTITY {

		public static final String ENTITY_NAME = "DSY_SYSTEM_CONFIGURATION";

		public static final String SEQUENCE_NAME = "S_DSY_SYSTEM_CONFIGURATION";

		public static final String SYSTEM_CONFIGURATION_ID_FIELD_NAME = "SYSTEM_CONFIGURATION_ID";
		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;
		public static final String SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY = "DSY_SYSTEM_CONFIGURATION.SYSTEM_CONFIGURATION_ID";

		public static final String NEXT_USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME = "NEXT_USER_ACCOUNT_GROUP_NUMBER";
		public static final boolean NEXT_USER_ACCOUNT_GROUP_NUMBER_NULLABLE = false;

		public static final String MAX_AGE_OF_OFFER_SALES_IN_DAYS_FIELD_NAME = "MAX_AGE_OF_OFFER_SALES_IN_DAYS";
		public static final boolean MAX_AGE_OF_OFFER_SALES_IN_DAYS_NULLABLE = true;

		public static final String OFFER_SALES_SINCE_FIELD_NAME = "OFFER_SALES_SINCE";
		public static final boolean OFFER_SALES_SINCE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESC_SALESMAN_MEETING_ENTITY {

		public static final String ENTITY_NAME = "ESC_SALESMAN_MEETING";

		public static final String SEQUENCE_NAME = "S_ESC_SALESMAN_MEETING";

		public static final String SALESMAN_MEETING_ID_FIELD_NAME = "SALESMAN_MEETING_ID";
		public static final boolean SALESMAN_MEETING_ID_NULLABLE = false;
		public static final String SALESMAN_MEETING_ID_ROOT_PRIMARY_KEY = "ESC_SALESMAN_MEETING.SALESMAN_MEETING_ID";

		public static final String PORTAL_USER_ID_FIELD_NAME = "PORTAL_USER_ID";
		public static final boolean PORTAL_USER_ID_NULLABLE = false;

		public static final String PARTICIPATION_DATE_FIELD_NAME = "PARTICIPATION_DATE";
		public static final boolean PARTICIPATION_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_REGION_ENTITY {

		public static final String ENTITY_NAME = "DSY_REGION";

		public static final String SEQUENCE_NAME = "S_DSY_REGION";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "DSY_REGION.REGION_ID";

		public static final String REGION_CODE_FIELD_NAME = "REGION_CODE";
		public static final int REGION_CODE_LENGTH = 20;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";
		public static final int REGION_NAME_LENGTH = 30;
		public static final boolean REGION_NAME_NULLABLE = false;

		public static final String EXTERNAL_REGION_ID_FIELD_NAME = "EXTERNAL_REGION_ID";
		public static final boolean EXTERNAL_REGION_ID_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DISTRICT_ENTITY {

		public static final String ENTITY_NAME = "DSY_DISTRICT";

		public static final String SEQUENCE_NAME = "S_DSY_DISTRICT";

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";
		public static final boolean DISTRICT_ID_NULLABLE = false;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "DSY_DISTRICT.DISTRICT_ID";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "DSY_REGION.REGION_ID";

		public static final String DISTRICT_CODE_FIELD_NAME = "DISTRICT_CODE";
		public static final int DISTRICT_CODE_LENGTH = 20;
		public static final boolean DISTRICT_CODE_NULLABLE = false;

		public static final String DISTRICT_NAME_FIELD_NAME = "DISTRICT_NAME";
		public static final int DISTRICT_NAME_LENGTH = 30;
		public static final boolean DISTRICT_NAME_NULLABLE = false;

		public static final String EXTERNAL_DISTRICT_ID_FIELD_NAME = "EXTERNAL_DISTRICT_ID";
		public static final boolean EXTERNAL_DISTRICT_ID_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_PARTICIPATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALESMAN_PARTICIPATION";

		public static final String SEQUENCE_NAME = "S_DSC_SALESMAN_PARTICIPATION";

		public static final String SALESMAN_PARTICIPATION_ID_FIELD_NAME = "SALESMAN_PARTICIPATION_ID";
		public static final boolean SALESMAN_PARTICIPATION_ID_NULLABLE = false;
		public static final String SALESMAN_PARTICIPATION_ID_ROOT_PRIMARY_KEY = "DSC_SALESMAN_PARTICIPATION.SALESMAN_PARTICIPATION_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_SALES_COMPETITION.COMPETITION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String SALESMAN_TYPE_FIELD_NAME = "SALESMAN_TYPE";
		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final String CANCELED_FIELD_NAME = "CANCELED";
		public static final boolean CANCELED_NULLABLE = false;

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";
		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALE_EVALUATION_PERIOD";

		public static final String SEQUENCE_NAME = "S_DSC_SALE_EVALUATION_PERIOD";

		public static final String SALE_EVALUATION_PERIOD_ID_FIELD_NAME = "SALE_EVALUATION_PERIOD_ID";
		public static final boolean SALE_EVALUATION_PERIOD_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_PERIOD.SALE_EVALUATION_PERIOD_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String SALE_REGISTRATION_START_DATE_FIELD_NAME = "SALE_REGISTRATION_START_DATE";
		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = true;

		public static final String SALE_REGISTRATION_END_DATE_FIELD_NAME = "SALE_REGISTRATION_END_DATE";
		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = true;

		public static final String SELLING_START_DATE_FIELD_NAME = "SELLING_START_DATE";
		public static final boolean SELLING_START_DATE_NULLABLE = true;

		public static final String SELLING_END_DATE_FIELD_NAME = "SELLING_END_DATE";
		public static final boolean SELLING_END_DATE_NULLABLE = true;

		public static final String SALE_REPORTING_START_DATE_FIELD_NAME = "SALE_REPORTING_START_DATE";
		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = true;

		public static final String SALE_REPORTING_END_DATE_FIELD_NAME = "SALE_REPORTING_END_DATE";
		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = true;

		public static final String MAX_SALE_REGISTRATION_DELAY_FIELD_NAME = "MAX_SALE_REGISTRATION_DELAY";
		public static final boolean MAX_SALE_REGISTRATION_DELAY_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_EVALUATION_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_EVALUATION_GROUP";

		public static final String DEALER_EVALUATION_GROUP_ID_FIELD_NAME = "DEALER_EVALUATION_GROUP_ID";
		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION_GROUP.DEALER_EVALUATION_GROUP_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_COMPETITION.COMPETITION_ID";

		public static final String GROUP_NAME_FIELD_NAME = "GROUP_NAME";
		public static final int GROUP_NAME_LENGTH = 100;
		public static final boolean GROUP_NAME_NULLABLE = false;

		public static final String GROUP_CODE_FIELD_NAME = "GROUP_CODE";
		public static final int GROUP_CODE_LENGTH = 30;
		public static final boolean GROUP_CODE_NULLABLE = false;

		public static final String GROUP_DESCRIPTION_FIELD_NAME = "GROUP_DESCRIPTION";
		public static final boolean GROUP_DESCRIPTION_NULLABLE = true;

		public static final String NORMALIZED_REFERENCE_VALUE_FIELD_NAME = "NORMALIZED_REFERENCE_VALUE";
		public static final boolean NORMALIZED_REFERENCE_VALUE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_EVALUATION";

		public static final String DEALER_EVALUATION_ID_FIELD_NAME = "DEALER_EVALUATION_ID";
		public static final boolean DEALER_EVALUATION_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION.DEALER_EVALUATION_ID";

		public static final String DEALER_EVALUATION_GROUP_ID_FIELD_NAME = "DEALER_EVALUATION_GROUP_ID";
		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION_GROUP.DEALER_EVALUATION_GROUP_ID";

		public static final String DEALER_EVALUATION_PERIOD_ID_FIELD_NAME = "DEALER_EVALUATION_PERIOD_ID";
		public static final boolean DEALER_EVALUATION_PERIOD_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION_PERIOD.DEALER_EVALUATION_PERIOD_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String REFERENCE_VALUE_FIELD_NAME = "REFERENCE_VALUE";
		public static final boolean REFERENCE_VALUE_NULLABLE = false;

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = false;

		public static final String EXTRA_POINTS_FIELD_NAME = "EXTRA_POINTS";
		public static final boolean EXTRA_POINTS_NULLABLE = true;

		public static final String EVALUABLE_FIELD_NAME = "EVALUABLE";
		public static final boolean EVALUABLE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_EVALUATION_PERIOD";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_EVALUATION_PERIOD";

		public static final String DEALER_EVALUATION_PERIOD_ID_FIELD_NAME = "DEALER_EVALUATION_PERIOD_ID";
		public static final boolean DEALER_EVALUATION_PERIOD_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION_PERIOD.DEALER_EVALUATION_PERIOD_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_COMPETITION.COMPETITION_ID";

		public static final String PERIOD_NAME_FIELD_NAME = "PERIOD_NAME";
		public static final int PERIOD_NAME_LENGTH = 100;
		public static final boolean PERIOD_NAME_NULLABLE = false;

		public static final String PERIOD_SHORT_NAME_FIELD_NAME = "PERIOD_SHORT_NAME";
		public static final int PERIOD_SHORT_NAME_LENGTH = 50;
		public static final boolean PERIOD_SHORT_NAME_NULLABLE = false;

		public static final String PERIOD_START_DATE_FIELD_NAME = "PERIOD_START_DATE";
		public static final boolean PERIOD_START_DATE_NULLABLE = false;

		public static final String PERIOD_END_DATE_FIELD_NAME = "PERIOD_END_DATE";
		public static final boolean PERIOD_END_DATE_NULLABLE = false;

		public static final String EVALUABLE_FIELD_NAME = "EVALUABLE";
		public static final boolean EVALUABLE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_REFERENCE_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_REFERENCE_VALUE";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_REFERENCE_VALUE";

		public static final String DEALER_REFERENCE_VALUE_ID_FIELD_NAME = "DEALER_REFERENCE_VALUE_ID";
		public static final boolean DEALER_REFERENCE_VALUE_ID_NULLABLE = false;
		public static final String DEALER_REFERENCE_VALUE_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_REFERENCE_VALUE.DEALER_REFERENCE_VALUE_ID";

		public static final String DEALER_EVALUATION_GROUP_ID_FIELD_NAME = "DEALER_EVALUATION_GROUP_ID";
		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String DEALER_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_EVALUATION_GROUP.DEALER_EVALUATION_GROUP_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String NORMALIZED_REFERENCE_VALUE_FIELD_NAME = "NORMALIZED_REFERENCE_VALUE";
		public static final boolean NORMALIZED_REFERENCE_VALUE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SALESMAN_STATUS_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DSY_SALESMAN_STATUS_HISTORY";

		public static final String SEQUENCE_NAME = "S_DSY_SALESMAN_STATUS_HISTORY";

		public static final String SALESMAN_STATUS_HISTORY_ID_FIELD_NAME = "SALESMAN_STATUS_HISTORY_ID";
		public static final boolean SALESMAN_STATUS_HISTORY_ID_NULLABLE = false;
		public static final String SALESMAN_STATUS_HISTORY_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN_STATUS_HISTORY.SALESMAN_STATUS_HISTORY_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String STATUS_CHANGE_DATE_FIELD_NAME = "STATUS_CHANGE_DATE";
		public static final boolean STATUS_CHANGE_DATE_NULLABLE = false;

		public static final String SALESMAN_TYPE_FIELD_NAME = "SALESMAN_TYPE";
		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final String SALESMAN_STATUS_FIELD_NAME = "SALESMAN_STATUS";
		public static final int SALESMAN_STATUS_LENGTH = 1;
		public static final boolean SALESMAN_STATUS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY";

		public static final String LOTTERY_ID_FIELD_NAME = "LOTTERY_ID";
		public static final boolean LOTTERY_ID_NULLABLE = false;
		public static final String LOTTERY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY.LOTTERY_ID";

		public static final String LOTTERY_NAME_FIELD_NAME = "LOTTERY_NAME";
		public static final int LOTTERY_NAME_LENGTH = 50;
		public static final boolean LOTTERY_NAME_NULLABLE = false;

		public static final String LOTTERY_CODE_FIELD_NAME = "LOTTERY_CODE";
		public static final int LOTTERY_CODE_LENGTH = 30;
		public static final boolean LOTTERY_CODE_NULLABLE = false;

		public static final String LOTTERY_TYPE_FIELD_NAME = "LOTTERY_TYPE";
		public static final int LOTTERY_TYPE_LENGTH = 1;
		public static final boolean LOTTERY_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_SE_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_SE_GROUP";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_SE_GROUP";

		public static final String LOTTERY_SE_GROUP_ID_FIELD_NAME = "LOTTERY_SE_GROUP_ID";
		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;
		public static final String LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SE_GROUP.LOTTERY_SE_GROUP_ID";

		public static final String LOTTERY_ID_FIELD_NAME = "LOTTERY_ID";
		public static final boolean LOTTERY_ID_NULLABLE = false;
		public static final String LOTTERY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY.LOTTERY_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";
		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION_GROUP.SALE_EVALUATION_GROUP_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_SALE_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_SALE_EVALUATION";

		public static final String LOTTERY_SALE_EVALUATION_ID_FIELD_NAME = "LOTTERY_SALE_EVALUATION_ID";
		public static final boolean LOTTERY_SALE_EVALUATION_ID_NULLABLE = false;
		public static final String LOTTERY_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SALE_EVALUATION.LOTTERY_SALE_EVALUATION_ID";

		public static final String LOTTERY_SE_GROUP_ID_FIELD_NAME = "LOTTERY_SE_GROUP_ID";
		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;
		public static final String LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SE_GROUP.LOTTERY_SE_GROUP_ID";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";
		public static final boolean SALE_EVALUATION_ID_NULLABLE = false;
		public static final String SALE_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_EVALUATION.SALE_EVALUATION_ID";

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_LT_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_EXTRA_LT_DEF";

		public static final String SEQUENCE_NAME = "S_DSC_EXTRA_LT_DEF";

		public static final String EXTRA_LT_DEF_ID_FIELD_NAME = "EXTRA_LT_DEF_ID";
		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;
		public static final String EXTRA_LT_DEF_ID_ROOT_PRIMARY_KEY = "DSC_EXTRA_LT_DEF.EXTRA_LT_DEF_ID";

		public static final String LOTTERY_SE_GROUP_ID_FIELD_NAME = "LOTTERY_SE_GROUP_ID";
		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;
		public static final String LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SE_GROUP.LOTTERY_SE_GROUP_ID";

		public static final String EXTRA_LOTTERY_TICKET_TYPE_FIELD_NAME = "EXTRA_LOTTERY_TICKET_TYPE";
		public static final int EXTRA_LOTTERY_TICKET_TYPE_LENGTH = 1;
		public static final boolean EXTRA_LOTTERY_TICKET_TYPE_NULLABLE = false;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = false;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_LT_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_EXTRA_LT_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_EXTRA_LT_EVALUATION";

		public static final String EXTRA_LT_EVALUATION_ID_FIELD_NAME = "EXTRA_LT_EVALUATION_ID";
		public static final boolean EXTRA_LT_EVALUATION_ID_NULLABLE = false;
		public static final String EXTRA_LT_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_EXTRA_LT_EVALUATION.EXTRA_LT_EVALUATION_ID";

		public static final String EXTRA_LT_DEF_ID_FIELD_NAME = "EXTRA_LT_DEF_ID";
		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;
		public static final String EXTRA_LT_DEF_ID_ROOT_PRIMARY_KEY = "DSC_EXTRA_LT_DEF.EXTRA_LT_DEF_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String EVALUATION_COMMENT_FIELD_NAME = "EVALUATION_COMMENT";
		public static final boolean EVALUATION_COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_RANKING_LT_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_EXTRA_RANKING_LT_DEF";

		public static final String EXTRA_LT_DEF_ID_FIELD_NAME = "EXTRA_LT_DEF_ID";
		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;
		public static final String EXTRA_LT_DEF_ID_ROOT_PRIMARY_KEY = "DSC_EXTRA_LT_DEF.EXTRA_LT_DEF_ID";

		public static final String TOP_SALESMEN_COUNT_FIELD_NAME = "TOP_SALESMEN_COUNT";
		public static final boolean TOP_SALESMEN_COUNT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_CUSTOM_LT_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_EXTRA_CUSTOM_LT_DEF";

		public static final String EXTRA_LT_DEF_ID_FIELD_NAME = "EXTRA_LT_DEF_ID";
		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;
		public static final String EXTRA_LT_DEF_ID_ROOT_PRIMARY_KEY = "DSC_EXTRA_LT_DEF.EXTRA_LT_DEF_ID";

		public static final String CUSTOM_EXTRA_LT_CODE_FIELD_NAME = "CUSTOM_EXTRA_LT_CODE";
		public static final int CUSTOM_EXTRA_LT_CODE_LENGTH = 30;
		public static final boolean CUSTOM_EXTRA_LT_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_EVALUATION";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_EVALUATION";

		public static final String LOTTERY_EVALUATION_ID_FIELD_NAME = "LOTTERY_EVALUATION_ID";
		public static final boolean LOTTERY_EVALUATION_ID_NULLABLE = false;
		public static final String LOTTERY_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_EVALUATION.LOTTERY_EVALUATION_ID";

		public static final String LOTTERY_SE_GROUP_ID_FIELD_NAME = "LOTTERY_SE_GROUP_ID";
		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;
		public static final String LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_SE_GROUP.LOTTERY_SE_GROUP_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String EXTRA_COINS_FIELD_NAME = "EXTRA_COINS";
		public static final boolean EXTRA_COINS_NULLABLE = true;

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";
		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final String EXTRA_LOTTERY_TICKETS_FIELD_NAME = "EXTRA_LOTTERY_TICKETS";
		public static final boolean EXTRA_LOTTERY_TICKETS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_PRIZE_CATEGORY";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_PRIZE_CATEGORY";

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String PRIZE_CATEGORY_NAME_FIELD_NAME = "PRIZE_CATEGORY_NAME";
		public static final int PRIZE_CATEGORY_NAME_LENGTH = 50;
		public static final boolean PRIZE_CATEGORY_NAME_NULLABLE = false;

		public static final String PRIZE_CATEGORY_CODE_FIELD_NAME = "PRIZE_CATEGORY_CODE";
		public static final int PRIZE_CATEGORY_CODE_LENGTH = 30;
		public static final boolean PRIZE_CATEGORY_CODE_NULLABLE = false;

		public static final String PRIZE_CATEGORY_IMAGE_ID_FIELD_NAME = "PRIZE_CATEGORY_IMAGE_ID";
		public static final boolean PRIZE_CATEGORY_IMAGE_ID_NULLABLE = true;
		public static final String PRIZE_CATEGORY_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String WON_PRIZE_CATEGORY_IMAGE_ID_FIELD_NAME = "WON_PRIZE_CATEGORY_IMAGE_ID";
		public static final boolean WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE = true;
		public static final String WON_PRIZE_CATEGORY_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String PRIZE_CATEGORY_IMAGE_X_FIELD_NAME = "PRIZE_CATEGORY_IMAGE_X";
		public static final boolean PRIZE_CATEGORY_IMAGE_X_NULLABLE = true;

		public static final String PRIZE_CATEGORY_IMAGE_Y_FIELD_NAME = "PRIZE_CATEGORY_IMAGE_Y";
		public static final boolean PRIZE_CATEGORY_IMAGE_Y_NULLABLE = true;

		public static final String PRIZE_CATEGORY_DESCRIPTION_FIELD_NAME = "PRIZE_CATEGORY_DESCRIPTION";
		public static final int PRIZE_CATEGORY_DESCRIPTION_LENGTH = 500;
		public static final boolean PRIZE_CATEGORY_DESCRIPTION_NULLABLE = true;

		public static final String PRIZE_WINNER_TITLE_FIELD_NAME = "PRIZE_WINNER_TITLE";
		public static final int PRIZE_WINNER_TITLE_LENGTH = 100;
		public static final boolean PRIZE_WINNER_TITLE_NULLABLE = true;

		public static final String PRIZE_WINNER_DESCRIPTION_FIELD_NAME = "PRIZE_WINNER_DESCRIPTION";
		public static final int PRIZE_WINNER_DESCRIPTION_LENGTH = 500;
		public static final boolean PRIZE_WINNER_DESCRIPTION_NULLABLE = true;

		public static final String IS_EXTRA_DRAW_PRIZE_FIELD_NAME = "IS_EXTRA_DRAW_PRIZE";
		public static final boolean IS_EXTRA_DRAW_PRIZE_NULLABLE = false;

		public static final String IS_FIRST_WIN_FIELD_NAME = "IS_FIRST_WIN";
		public static final boolean IS_FIRST_WIN_NULLABLE = false;

		public static final String PRIZE_TOTAL_COUNT_FIELD_NAME = "PRIZE_TOTAL_COUNT";
		public static final boolean PRIZE_TOTAL_COUNT_NULLABLE = false;

		public static final String BUSINESS_SALESMAN_PRIZE_COUNT_FIELD_NAME = "BUSINESS_SALESMAN_PRIZE_COUNT";
		public static final boolean BUSINESS_SALESMAN_PRIZE_COUNT_NULLABLE = false;

		public static final String SALESMAN_POSSIBLE_WINS_FIELD_NAME = "SALESMAN_POSSIBLE_WINS";
		public static final boolean SALESMAN_POSSIBLE_WINS_NULLABLE = false;

		public static final String MINIMAL_COINS_FOR_WIN_FIELD_NAME = "MINIMAL_COINS_FOR_WIN";
		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final String MINIMAL_NO_WINNING_DRAWS_FIELD_NAME = "MINIMAL_NO_WINNING_DRAWS";
		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String PRIZE_CATEGORY_NUMBER_FIELD_NAME = "PRIZE_CATEGORY_NUMBER";
		public static final boolean PRIZE_CATEGORY_NUMBER_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_PRIZE";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_PRIZE";

		public static final String LOTTERY_PRIZE_ID_FIELD_NAME = "LOTTERY_PRIZE_ID";
		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE.LOTTERY_PRIZE_ID";

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";
		public static final int PRIZE_NAME_LENGTH = 50;
		public static final boolean PRIZE_NAME_NULLABLE = false;

		public static final String PRIZE_CODE_FIELD_NAME = "PRIZE_CODE";
		public static final int PRIZE_CODE_LENGTH = 30;
		public static final boolean PRIZE_CODE_NULLABLE = false;

		public static final String PRIZE_DESCRIPTION_FIELD_NAME = "PRIZE_DESCRIPTION";
		public static final boolean PRIZE_DESCRIPTION_NULLABLE = true;

		public static final String PRIZE_IMAGE_ID_FIELD_NAME = "PRIZE_IMAGE_ID";
		public static final boolean PRIZE_IMAGE_ID_NULLABLE = true;
		public static final String PRIZE_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String WON_PRIZE_IMAGE_ID_FIELD_NAME = "WON_PRIZE_IMAGE_ID";
		public static final boolean WON_PRIZE_IMAGE_ID_NULLABLE = true;
		public static final String WON_PRIZE_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";
		public static final boolean PRIZE_COUNT_NULLABLE = true;

		public static final String SALESMAN_POSSIBLE_WINS_FIELD_NAME = "SALESMAN_POSSIBLE_WINS";
		public static final boolean SALESMAN_POSSIBLE_WINS_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_DRAW_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_DRAW";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_DRAW";

		public static final String LOTTERY_DRAW_ID_FIELD_NAME = "LOTTERY_DRAW_ID";
		public static final boolean LOTTERY_DRAW_ID_NULLABLE = false;
		public static final String LOTTERY_DRAW_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_DRAW.LOTTERY_DRAW_ID";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String LOTTERY_PRIZE_ID_FIELD_NAME = "LOTTERY_PRIZE_ID";
		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE.LOTTERY_PRIZE_ID";

		public static final String LOTTERY_PRIZE_COMMENT_FIELD_NAME = "LOTTERY_PRIZE_COMMENT";
		public static final int LOTTERY_PRIZE_COMMENT_LENGTH = 100;
		public static final boolean LOTTERY_PRIZE_COMMENT_NULLABLE = true;

		public static final String NO_PRIZE_FIELD_NAME = "NO_PRIZE";
		public static final boolean NO_PRIZE_NULLABLE = false;

		public static final String DRAW_STATE_FIELD_NAME = "DRAW_STATE";
		public static final int DRAW_STATE_LENGTH = 1;
		public static final boolean DRAW_STATE_NULLABLE = false;

		public static final String DRAW_DATE_FIELD_NAME = "DRAW_DATE";
		public static final boolean DRAW_DATE_NULLABLE = true;

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = true;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String USED_COINS_FIELD_NAME = "USED_COINS";
		public static final boolean USED_COINS_NULLABLE = true;

		public static final String EXTRA_COINS_FIELD_NAME = "EXTRA_COINS";
		public static final boolean EXTRA_COINS_NULLABLE = true;

		public static final String USED_LOTTERY_TICKETS_FIELD_NAME = "USED_LOTTERY_TICKETS";
		public static final boolean USED_LOTTERY_TICKETS_NULLABLE = true;

		public static final String EXTRA_LOTTERY_TICKETS_FIELD_NAME = "EXTRA_LOTTERY_TICKETS";
		public static final boolean EXTRA_LOTTERY_TICKETS_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPETITION_SHORTCUT_ENTITY {

		public static final String ENTITY_NAME = "DSC_COMPETITION_SHORTCUT";

		public static final String SEQUENCE_NAME = "S_DSC_COMPETITION_SHORTCUT";

		public static final String COMPETITION_SHORTCUT_ID_FIELD_NAME = "COMPETITION_SHORTCUT_ID";
		public static final boolean COMPETITION_SHORTCUT_ID_NULLABLE = false;
		public static final String COMPETITION_SHORTCUT_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION_SHORTCUT.COMPETITION_SHORTCUT_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_COMPETITION.COMPETITION_ID";

		public static final String COMPETITION_VIEW_TYPE_FIELD_NAME = "COMPETITION_VIEW_TYPE";
		public static final int COMPETITION_VIEW_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_VIEW_TYPE_NULLABLE = false;

		public static final String COMPETITION_SHORTCUT_NAME_FIELD_NAME = "COMPETITION_SHORTCUT_NAME";
		public static final int COMPETITION_SHORTCUT_NAME_LENGTH = 50;
		public static final boolean COMPETITION_SHORTCUT_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_CONDITION_ENTITY {

		public static final String ENTITY_NAME = "DSC_TROPHY_CONDITION";

		public static final String SEQUENCE_NAME = "S_DSC_TROPHY_CONDITION";

		public static final String TROPHY_CONDITION_ID_FIELD_NAME = "TROPHY_CONDITION_ID";
		public static final boolean TROPHY_CONDITION_ID_NULLABLE = false;
		public static final String TROPHY_CONDITION_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_CONDITION.TROPHY_CONDITION_ID";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String TROPHY_CONDITION_TYPE_FIELD_NAME = "TROPHY_CONDITION_TYPE";
		public static final int TROPHY_CONDITION_TYPE_LENGTH = 2;
		public static final boolean TROPHY_CONDITION_TYPE_NULLABLE = false;

		public static final String STRING_VALUE_FIELD_NAME = "STRING_VALUE";
		public static final int STRING_VALUE_LENGTH = 50;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final String INTEGER_VALUE_FIELD_NAME = "INTEGER_VALUE";
		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final String LOGICAL_VALUE_FIELD_NAME = "LOGICAL_VALUE";
		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final String ALLOWED_FIELD_NAME = "ALLOWED";
		public static final boolean ALLOWED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPARATIVE_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_COMPARATIVE_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String TROPHY_COMPARISON_TYPE_FIELD_NAME = "TROPHY_COMPARISON_TYPE";
		public static final int TROPHY_COMPARISON_TYPE_LENGTH = 1;
		public static final boolean TROPHY_COMPARISON_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_PARTICIPATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_DEALER_PARTICIPATION";

		public static final String SEQUENCE_NAME = "S_DSC_DEALER_PARTICIPATION";

		public static final String DEALER_PARTICIPATION_ID_FIELD_NAME = "DEALER_PARTICIPATION_ID";
		public static final boolean DEALER_PARTICIPATION_ID_NULLABLE = false;
		public static final String DEALER_PARTICIPATION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_PARTICIPATION.DEALER_PARTICIPATION_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_DEALER_COMPETITION.COMPETITION_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CANCELED_FIELD_NAME = "CANCELED";
		public static final boolean CANCELED_NULLABLE = false;

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";
		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_DRAW_STRATEGY_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_DRAW_STRATEGY";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_DRAW_STRATEGY";

		public static final String LOTTERY_DRAW_STRATEGY_ID_FIELD_NAME = "LOTTERY_DRAW_STRATEGY_ID";
		public static final boolean LOTTERY_DRAW_STRATEGY_ID_NULLABLE = false;
		public static final String LOTTERY_DRAW_STRATEGY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_DRAW_STRATEGY.LOTTERY_DRAW_STRATEGY_ID";

		public static final String LOTTERY_ID_FIELD_NAME = "LOTTERY_ID";
		public static final boolean LOTTERY_ID_NULLABLE = false;
		public static final String LOTTERY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY.LOTTERY_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String LOTTERY_DRAW_STRATEGY_CODE_FIELD_NAME = "LOTTERY_DRAW_STRATEGY_CODE";
		public static final int LOTTERY_DRAW_STRATEGY_CODE_LENGTH = 30;
		public static final boolean LOTTERY_DRAW_STRATEGY_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRESALE_REGISTRATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_PRESALE_REGISTRATION";

		public static final String SEQUENCE_NAME = "S_DSC_PRESALE_REGISTRATION";

		public static final String PRESALE_REGISTRATION_ID_FIELD_NAME = "PRESALE_REGISTRATION_ID";
		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = false;
		public static final String PRESALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_PRESALE_REGISTRATION.PRESALE_REGISTRATION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String REGISTRATION_DATE_FIELD_NAME = "REGISTRATION_DATE";
		public static final boolean REGISTRATION_DATE_NULLABLE = false;

		public static final String CUSTOMER_NAME_FIELD_NAME = "CUSTOMER_NAME";
		public static final int CUSTOMER_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_NULLABLE = true;

		public static final String CUSTOMER_CATEGORY_FIELD_NAME = "CUSTOMER_CATEGORY";
		public static final int CUSTOMER_CATEGORY_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NULLABLE = false;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";
		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final String CAR_EQUIPMENT_LINE_NAME_FIELD_NAME = "CAR_EQUIPMENT_LINE_NAME";
		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final String CAR_GEARBOX_NAME_FIELD_NAME = "CAR_GEARBOX_NAME";
		public static final int CAR_GEARBOX_NAME_LENGTH = 100;
		public static final boolean CAR_GEARBOX_NAME_NULLABLE = true;

		public static final String CAR_ENGINE_NAME_FIELD_NAME = "CAR_ENGINE_NAME";
		public static final int CAR_ENGINE_NAME_LENGTH = 100;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = true;

		public static final String ORDER_DATE_FIELD_NAME = "ORDER_DATE";
		public static final boolean ORDER_DATE_NULLABLE = false;

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "LCA_CAR_MODEL";

		public static final String SEQUENCE_NAME = "S_LCA_CAR_MODEL";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";
		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final String CAR_EQUIPMENT_LINE_NAME_FIELD_NAME = "CAR_EQUIPMENT_LINE_NAME";
		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final String CAR_GEARBOX_NAME_FIELD_NAME = "CAR_GEARBOX_NAME";
		public static final int CAR_GEARBOX_NAME_LENGTH = 100;
		public static final boolean CAR_GEARBOX_NAME_NULLABLE = true;

		public static final String CAR_ENGINE_NAME_FIELD_NAME = "CAR_ENGINE_NAME";
		public static final int CAR_ENGINE_NAME_LENGTH = 100;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = true;

		public static final String CAR_ENGINE_POWER_DESCRIPTION_FIELD_NAME = "CAR_ENGINE_POWER_DESCRIPTION";
		public static final int CAR_ENGINE_POWER_DESCRIPTION_LENGTH = 100;
		public static final boolean CAR_ENGINE_POWER_DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "LCU_CUSTOMER_CATEGORY";

		public static final String SEQUENCE_NAME = "S_LCU_CUSTOMER_CATEGORY";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;

		public static final String SALESMAN_TYPE_FIELD_NAME = "SALESMAN_TYPE";
		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESC_UNASSIGNED_DESY_CAR_ENTITY {

		public static final String ENTITY_NAME = "ESC_UNASSIGNED_DESY_CAR";

		public static final String SEQUENCE_NAME = "S_ESC_UNASSIGNED_DESY_CAR";

		public static final String UNASSIGNED_DESY_CAR_ID_FIELD_NAME = "UNASSIGNED_DESY_CAR_ID";
		public static final boolean UNASSIGNED_DESY_CAR_ID_NULLABLE = false;
		public static final String UNASSIGNED_DESY_CAR_ID_ROOT_PRIMARY_KEY = "ESC_UNASSIGNED_DESY_CAR.UNASSIGNED_DESY_CAR_ID";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";
		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";
		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_INCREMENT_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_INCREMENT_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String INCREMENT_VALUE_FIELD_NAME = "INCREMENT_VALUE";
		public static final boolean INCREMENT_VALUE_NULLABLE = false;

		public static final String INCREMENT_POINTS_FIELD_NAME = "INCREMENT_POINTS";
		public static final boolean INCREMENT_POINTS_NULLABLE = false;

		public static final String INCREMENT_COINS_FIELD_NAME = "INCREMENT_COINS";
		public static final boolean INCREMENT_COINS_NULLABLE = false;

		public static final String INCREMENT_LOTTERY_TICKETS_FIELD_NAME = "INCREMENT_LOTTERY_TICKETS";
		public static final boolean INCREMENT_LOTTERY_TICKETS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SERVICE_CLERK_ENTITY {

		public static final String ENTITY_NAME = "DSY_SERVICE_CLERK";

		public static final String SERVICE_CLERK_ID_FIELD_NAME = "SERVICE_CLERK_ID";
		public static final boolean SERVICE_CLERK_ID_NULLABLE = false;
		public static final String SERVICE_CLERK_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SERVICE_PARTICIPATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SERVICE_PARTICIPATION";

		public static final String SEQUENCE_NAME = "S_DSC_SERVICE_PARTICIPATION";

		public static final String SERVICE_PARTICIPATION_ID_FIELD_NAME = "SERVICE_PARTICIPATION_ID";
		public static final boolean SERVICE_PARTICIPATION_ID_NULLABLE = false;
		public static final String SERVICE_PARTICIPATION_ID_ROOT_PRIMARY_KEY = "DSC_SERVICE_PARTICIPATION.SERVICE_PARTICIPATION_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_SALES_COMPETITION.COMPETITION_ID";

		public static final String SERVICE_CLERK_ID_FIELD_NAME = "SERVICE_CLERK_ID";
		public static final boolean SERVICE_CLERK_ID_NULLABLE = false;
		public static final String SERVICE_CLERK_ID_ROOT_PRIMARY_KEY = "DSY_SERVICE_CLERK.SERVICE_CLERK_ID";

		public static final String CANCELED_FIELD_NAME = "CANCELED";
		public static final boolean CANCELED_NULLABLE = false;

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";
		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SESSION_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_SESSION";

		public static final String SEQUENCE_NAME = "S_DSY_USER_SESSION";

		public static final String USER_SESSION_ID_FIELD_NAME = "USER_SESSION_ID";
		public static final boolean USER_SESSION_ID_NULLABLE = false;
		public static final String USER_SESSION_ID_ROOT_PRIMARY_KEY = "DSY_USER_SESSION.USER_SESSION_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "USER_ROLE_DEF_ID";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "LSY_USER_ROLE_DEF.USER_ROLE_DEF_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String APPLICATION_MODULE_FIELD_NAME = "APPLICATION_MODULE";
		public static final int APPLICATION_MODULE_LENGTH = 1;
		public static final boolean APPLICATION_MODULE_NULLABLE = false;

		public static final String LOGIN_DATE_FIELD_NAME = "LOGIN_DATE";
		public static final boolean LOGIN_DATE_NULLABLE = false;

		public static final String LAST_ACTIVITY_AT_FIELD_NAME = "LAST_ACTIVITY_AT";
		public static final boolean LAST_ACTIVITY_AT_NULLABLE = false;

		public static final String LOGOUT_DATE_FIELD_NAME = "LOGOUT_DATE";
		public static final boolean LOGOUT_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_ROLE";

		public static final String SEQUENCE_NAME = "S_DSY_USER_ROLE";

		public static final String USER_ROLE_ID_FIELD_NAME = "USER_ROLE_ID";
		public static final boolean USER_ROLE_ID_NULLABLE = false;
		public static final String USER_ROLE_ID_ROOT_PRIMARY_KEY = "DSY_USER_ROLE.USER_ROLE_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "USER_ROLE_DEF_ID";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "LSY_USER_ROLE_DEF.USER_ROLE_DEF_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_USER_ROLE_DEF_ENTITY {

		public static final String ENTITY_NAME = "LSY_USER_ROLE_DEF";

		public static final String SEQUENCE_NAME = "S_LSY_USER_ROLE_DEF";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "USER_ROLE_DEF_ID";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "LSY_USER_ROLE_DEF.USER_ROLE_DEF_ID";

		public static final String USER_ROLE_CODE_FIELD_NAME = "USER_ROLE_CODE";
		public static final int USER_ROLE_CODE_LENGTH = 30;
		public static final boolean USER_ROLE_CODE_NULLABLE = false;

		public static final String USER_ROLE_NAME_FIELD_NAME = "USER_ROLE_NAME";
		public static final int USER_ROLE_NAME_LENGTH = 50;
		public static final boolean USER_ROLE_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESOURCE_DATA_ENTITY {

		public static final String ENTITY_NAME = "DRE_RESOURCE_DATA";

		public static final String SEQUENCE_NAME = "S_DRE_RESOURCE_DATA";

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "RESOURCE_DATA_ID";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "DRE_RESOURCE_DATA.RESOURCE_DATA_ID";

		public static final String BIN_RESOURCE_DATA_FIELD_NAME = "BIN_RESOURCE_DATA";
		public static final boolean BIN_RESOURCE_DATA_NULLABLE = true;

		public static final String TEXT_RESOURCE_DATA_FIELD_NAME = "TEXT_RESOURCE_DATA";
		public static final boolean TEXT_RESOURCE_DATA_NULLABLE = true;

		public static final String RESOURCE_DATA_FORMAT_TYPE_FIELD_NAME = "RESOURCE_DATA_FORMAT_TYPE";
		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 1;
		public static final boolean RESOURCE_DATA_FORMAT_TYPE_NULLABLE = false;

		public static final String DATA_SIZE_FIELD_NAME = "DATA_SIZE";
		public static final boolean DATA_SIZE_NULLABLE = false;

		public static final String STORED_DATA_SIZE_FIELD_NAME = "STORED_DATA_SIZE";
		public static final boolean STORED_DATA_SIZE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "DRE_DOCUMENT";

		public static final String SEQUENCE_NAME = "S_DRE_DOCUMENT";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "DRE_DOCUMENT.DOCUMENT_ID";

		public static final String NAME_FIELD_NAME = "NAME";
		public static final int NAME_LENGTH = 100;
		public static final boolean NAME_NULLABLE = false;

		public static final String FILE_NAME_FIELD_NAME = "FILE_NAME";
		public static final int FILE_NAME_LENGTH = 255;
		public static final boolean FILE_NAME_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "RESOURCE_DATA_ID";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "DRE_RESOURCE_DATA.RESOURCE_DATA_ID";

		public static final String TEMPORAL_FIELD_NAME = "TEMPORAL";
		public static final boolean TEMPORAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DRE_IMAGE";

		public static final String SEQUENCE_NAME = "S_DRE_IMAGE";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String FILE_NAME_FIELD_NAME = "FILE_NAME";
		public static final int FILE_NAME_LENGTH = 255;
		public static final boolean FILE_NAME_NULLABLE = false;

		public static final String TEMPORAL_FIELD_NAME = "TEMPORAL";
		public static final boolean TEMPORAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESPONSIVE_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DRE_RESPONSIVE_IMAGE";

		public static final String SEQUENCE_NAME = "S_DRE_RESPONSIVE_IMAGE";

		public static final String RESPONSIVE_IMAGE_ID_FIELD_NAME = "RESPONSIVE_IMAGE_ID";
		public static final boolean RESPONSIVE_IMAGE_ID_NULLABLE = false;
		public static final String RESPONSIVE_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_RESPONSIVE_IMAGE.RESPONSIVE_IMAGE_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "RESOURCE_DATA_ID";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "DRE_RESOURCE_DATA.RESOURCE_DATA_ID";

		public static final String IMAGE_TYPE_FIELD_NAME = "IMAGE_TYPE";
		public static final int IMAGE_TYPE_LENGTH = 1;
		public static final boolean IMAGE_TYPE_NULLABLE = false;

		public static final String WIDTH_FIELD_NAME = "WIDTH";
		public static final boolean WIDTH_NULLABLE = true;

		public static final String HEIGHT_FIELD_NAME = "HEIGHT";
		public static final boolean HEIGHT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_ENTITY {

		public static final String ENTITY_NAME = "DCM_MEMBER";

		public static final String SEQUENCE_NAME = "S_DCM_MEMBER";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = true;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String MEMBER_NAME_FIELD_NAME = "MEMBER_NAME";
		public static final int MEMBER_NAME_LENGTH = 200;
		public static final boolean MEMBER_NAME_NULLABLE = false;

		public static final String SIGNATURE_FIELD_NAME = "SIGNATURE";
		public static final int SIGNATURE_LENGTH = 100;
		public static final boolean SIGNATURE_NULLABLE = true;

		public static final String HOBBY_DESCRIPTION_FIELD_NAME = "HOBBY_DESCRIPTION";
		public static final int HOBBY_DESCRIPTION_LENGTH = 200;
		public static final boolean HOBBY_DESCRIPTION_NULLABLE = true;

		public static final String EMAIL_NOTIFICATION_TYPE_FIELD_NAME = "EMAIL_NOTIFICATION_TYPE";
		public static final int EMAIL_NOTIFICATION_TYPE_LENGTH = 1;
		public static final boolean EMAIL_NOTIFICATION_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_ENTITY {

		public static final String ENTITY_NAME = "DCM_ARTICLE";

		public static final String SEQUENCE_NAME = "S_DCM_ARTICLE";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String ARTICLE_TITLE_FIELD_NAME = "ARTICLE_TITLE";
		public static final int ARTICLE_TITLE_LENGTH = 100;
		public static final boolean ARTICLE_TITLE_NULLABLE = false;

		public static final String ARTICLE_TEXT_FIELD_NAME = "ARTICLE_TEXT";
		public static final boolean ARTICLE_TEXT_NULLABLE = false;

		public static final String ARTICLE_ABSTRACT_FIELD_NAME = "ARTICLE_ABSTRACT";
		public static final boolean ARTICLE_ABSTRACT_NULLABLE = true;

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_LIKE_ENTITY {

		public static final String ENTITY_NAME = "DCM_ARTICLE_LIKE";

		public static final String SEQUENCE_NAME = "S_DCM_ARTICLE_LIKE";

		public static final String ARTICLE_LIKE_ID_FIELD_NAME = "ARTICLE_LIKE_ID";
		public static final boolean ARTICLE_LIKE_ID_NULLABLE = false;
		public static final String ARTICLE_LIKE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE_LIKE.ARTICLE_LIKE_ID";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM";

		public static final String FORUM_ID_FIELD_NAME = "FORUM_ID";
		public static final boolean FORUM_ID_NULLABLE = false;
		public static final String FORUM_ID_ROOT_PRIMARY_KEY = "DCM_FORUM.FORUM_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String FORUM_NAME_FIELD_NAME = "FORUM_NAME";
		public static final int FORUM_NAME_LENGTH = 100;
		public static final boolean FORUM_NAME_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM_CATEGORY";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM_CATEGORY";

		public static final String FORUM_CATEGORY_ID_FIELD_NAME = "FORUM_CATEGORY_ID";
		public static final boolean FORUM_CATEGORY_ID_NULLABLE = false;
		public static final String FORUM_CATEGORY_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_CATEGORY.FORUM_CATEGORY_ID";

		public static final String FORUM_ID_FIELD_NAME = "FORUM_ID";
		public static final boolean FORUM_ID_NULLABLE = false;
		public static final String FORUM_ID_ROOT_PRIMARY_KEY = "DCM_FORUM.FORUM_ID";

		public static final String FORUM_CATEGORY_NAME_FIELD_NAME = "FORUM_CATEGORY_NAME";
		public static final int FORUM_CATEGORY_NAME_LENGTH = 100;
		public static final boolean FORUM_CATEGORY_NAME_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String IS_PINNED_FIELD_NAME = "IS_PINNED";
		public static final boolean IS_PINNED_NULLABLE = false;

		public static final String PIN_CHANGED_AT_FIELD_NAME = "PIN_CHANGED_AT";
		public static final boolean PIN_CHANGED_AT_NULLABLE = false;

		public static final String LAST_ARTICLE_CREATED_AT_FIELD_NAME = "LAST_ARTICLE_CREATED_AT";
		public static final boolean LAST_ARTICLE_CREATED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM_TOPIC";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM_TOPIC";

		public static final String FORUM_TOPIC_ID_FIELD_NAME = "FORUM_TOPIC_ID";
		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC.FORUM_TOPIC_ID";

		public static final String FORUM_CATEGORY_ID_FIELD_NAME = "FORUM_CATEGORY_ID";
		public static final boolean FORUM_CATEGORY_ID_NULLABLE = false;
		public static final String FORUM_CATEGORY_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_CATEGORY.FORUM_CATEGORY_ID";

		public static final String FORUM_TOPIC_NAME_FIELD_NAME = "FORUM_TOPIC_NAME";
		public static final int FORUM_TOPIC_NAME_LENGTH = 100;
		public static final boolean FORUM_TOPIC_NAME_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String VISIBLE_SINCE_FIELD_NAME = "VISIBLE_SINCE";
		public static final boolean VISIBLE_SINCE_NULLABLE = true;

		public static final String IS_RESPONSE_ALLOWED_FIELD_NAME = "IS_RESPONSE_ALLOWED";
		public static final boolean IS_RESPONSE_ALLOWED_NULLABLE = false;

		public static final String IS_PINNED_FIELD_NAME = "IS_PINNED";
		public static final boolean IS_PINNED_NULLABLE = false;

		public static final String PIN_CHANGED_AT_FIELD_NAME = "PIN_CHANGED_AT";
		public static final boolean PIN_CHANGED_AT_NULLABLE = false;

		public static final String LAST_ARTICLE_CREATED_AT_FIELD_NAME = "LAST_ARTICLE_CREATED_AT";
		public static final boolean LAST_ARTICLE_CREATED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_ARTICLE_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM_TOPIC_ARTICLE";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM_TOPIC_ARTICLE";

		public static final String FORUM_TOPIC_ARTICLE_ID_FIELD_NAME = "FORUM_TOPIC_ARTICLE_ID";
		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC_ARTICLE.FORUM_TOPIC_ARTICLE_ID";

		public static final String FORUM_TOPIC_ID_FIELD_NAME = "FORUM_TOPIC_ID";
		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC.FORUM_TOPIC_ID";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String IS_MAIN_ARTICLE_FIELD_NAME = "IS_MAIN_ARTICLE";
		public static final boolean IS_MAIN_ARTICLE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_SETTING_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM_TOPIC_SETTING";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM_TOPIC_SETTING";

		public static final String FORUM_TOPIC_SETTING_ID_FIELD_NAME = "FORUM_TOPIC_SETTING_ID";
		public static final boolean FORUM_TOPIC_SETTING_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_SETTING_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC_SETTING.FORUM_TOPIC_SETTING_ID";

		public static final String FORUM_TOPIC_ID_FIELD_NAME = "FORUM_TOPIC_ID";
		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC.FORUM_TOPIC_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String IS_FAVOURITE_FIELD_NAME = "IS_FAVOURITE";
		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final String IS_NOTIFIED_FIELD_NAME = "IS_NOTIFIED";
		public static final boolean IS_NOTIFIED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_CONTACT_ENTITY {

		public static final String ENTITY_NAME = "DCM_MEMBER_CONTACT";

		public static final String SEQUENCE_NAME = "S_DCM_MEMBER_CONTACT";

		public static final String MEMBER_CONTACT_ID_FIELD_NAME = "MEMBER_CONTACT_ID";
		public static final boolean MEMBER_CONTACT_ID_NULLABLE = false;
		public static final String MEMBER_CONTACT_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER_CONTACT.MEMBER_CONTACT_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CONTACT_ID_FIELD_NAME = "CONTACT_ID";
		public static final boolean CONTACT_ID_NULLABLE = false;
		public static final String CONTACT_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CONTACT_STATE_FIELD_NAME = "CONTACT_STATE";
		public static final int CONTACT_STATE_LENGTH = 1;
		public static final boolean CONTACT_STATE_NULLABLE = false;

		public static final String CONTACT_STATE_CHANGED_BY_FIELD_NAME = "CONTACT_STATE_CHANGED_BY";
		public static final boolean CONTACT_STATE_CHANGED_BY_NULLABLE = false;
		public static final String CONTACT_STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CONTACT_STATE_CHANGED_AT_FIELD_NAME = "CONTACT_STATE_CHANGED_AT";
		public static final boolean CONTACT_STATE_CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_SYSTEM_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DRE_SYSTEM_IMAGE";

		public static final String SEQUENCE_NAME = "S_DRE_SYSTEM_IMAGE";

		public static final String SYSTEM_IMAGE_ID_FIELD_NAME = "SYSTEM_IMAGE_ID";
		public static final boolean SYSTEM_IMAGE_ID_NULLABLE = false;
		public static final String SYSTEM_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_SYSTEM_IMAGE.SYSTEM_IMAGE_ID";

		public static final String SYSTEM_IMAGE_TYPE_FIELD_NAME = "SYSTEM_IMAGE_TYPE";
		public static final int SYSTEM_IMAGE_TYPE_LENGTH = 1;
		public static final boolean SYSTEM_IMAGE_TYPE_NULLABLE = false;

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_ACTIVITY";

		public static final String SEQUENCE_NAME = "S_DCM_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String ACTIVITY_TYPE_FIELD_NAME = "ACTIVITY_TYPE";
		public static final int ACTIVITY_TYPE_LENGTH = 1;
		public static final boolean ACTIVITY_TYPE_NULLABLE = false;

		public static final String ACTIVITY_BY_FIELD_NAME = "ACTIVITY_BY";
		public static final boolean ACTIVITY_BY_NULLABLE = false;
		public static final String ACTIVITY_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String ACTIVITY_AT_FIELD_NAME = "ACTIVITY_AT";
		public static final boolean ACTIVITY_AT_NULLABLE = false;

		public static final String ACTIVITY_DESCRIPTION_FIELD_NAME = "ACTIVITY_DESCRIPTION";
		public static final int ACTIVITY_DESCRIPTION_LENGTH = 200;
		public static final boolean ACTIVITY_DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_MEMBER_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = true;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FTA_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_FTA_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String FORUM_TOPIC_ARTICLE_ID_FIELD_NAME = "FORUM_TOPIC_ARTICLE_ID";
		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC_ARTICLE.FORUM_TOPIC_ARTICLE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_VISIT_ENTITY {

		public static final String ENTITY_NAME = "DCM_FORUM_TOPIC_VISIT";

		public static final String SEQUENCE_NAME = "S_DCM_FORUM_TOPIC_VISIT";

		public static final String FORUM_TOPIC_VISIT_ID_FIELD_NAME = "FORUM_TOPIC_VISIT_ID";
		public static final boolean FORUM_TOPIC_VISIT_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_VISIT_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC_VISIT.FORUM_TOPIC_VISIT_ID";

		public static final String FORUM_TOPIC_ID_FIELD_NAME = "FORUM_TOPIC_ID";
		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC.FORUM_TOPIC_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String VISITED_AT_FIELD_NAME = "VISITED_AT";
		public static final boolean VISITED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DCM_MEMBER_IMAGE";

		public static final String SEQUENCE_NAME = "S_DCM_MEMBER_IMAGE";

		public static final String MEMBER_IMAGE_ID_FIELD_NAME = "MEMBER_IMAGE_ID";
		public static final boolean MEMBER_IMAGE_ID_NULLABLE = false;
		public static final String MEMBER_IMAGE_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER_IMAGE.MEMBER_IMAGE_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FTA_SEARCH_INDEX_ENTITY {

		public static final String ENTITY_NAME = "DCM_FTA_SEARCH_INDEX";

		public static final String FORUM_TOPIC_ARTICLE_ID_FIELD_NAME = "FORUM_TOPIC_ARTICLE_ID";
		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;
		public static final String FORUM_TOPIC_ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_FORUM_TOPIC_ARTICLE.FORUM_TOPIC_ARTICLE_ID";

		public static final String FORUM_TOPIC_NAME_FIELD_NAME = "FORUM_TOPIC_NAME";
		public static final int FORUM_TOPIC_NAME_LENGTH = 100;
		public static final boolean FORUM_TOPIC_NAME_NULLABLE = true;

		public static final String ARTICLE_TEXT_FIELD_NAME = "ARTICLE_TEXT";
		public static final boolean ARTICLE_TEXT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_SEARCH_QUERY_ENTITY {

		public static final String ENTITY_NAME = "DCM_MEMBER_SEARCH_QUERY";

		public static final String SEQUENCE_NAME = "S_DCM_MEMBER_SEARCH_QUERY";

		public static final String MEMBER_SEARCH_QUERY_ID_FIELD_NAME = "MEMBER_SEARCH_QUERY_ID";
		public static final boolean MEMBER_SEARCH_QUERY_ID_NULLABLE = false;
		public static final String MEMBER_SEARCH_QUERY_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER_SEARCH_QUERY.MEMBER_SEARCH_QUERY_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String SEARCH_QUERY_FIELD_NAME = "SEARCH_QUERY";
		public static final int SEARCH_QUERY_LENGTH = 200;
		public static final boolean SEARCH_QUERY_NULLABLE = false;

		public static final String LAST_USAGE_AT_FIELD_NAME = "LAST_USAGE_AT";
		public static final boolean LAST_USAGE_AT_NULLABLE = false;

		public static final String USAGE_COUNT_FIELD_NAME = "USAGE_COUNT";
		public static final boolean USAGE_COUNT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_PERIOD";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_PERIOD";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String LOTTERY_ID_FIELD_NAME = "LOTTERY_ID";
		public static final boolean LOTTERY_ID_NULLABLE = false;
		public static final String LOTTERY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY.LOTTERY_ID";

		public static final String LOTTERY_PERIOD_NAME_FIELD_NAME = "LOTTERY_PERIOD_NAME";
		public static final int LOTTERY_PERIOD_NAME_LENGTH = 100;
		public static final boolean LOTTERY_PERIOD_NAME_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String NO_PRIZE_COUNT_FIELD_NAME = "NO_PRIZE_COUNT";
		public static final boolean NO_PRIZE_COUNT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_PERIOD";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String SLOT_MACHINE_INFO_ID_FIELD_NAME = "SLOT_MACHINE_INFO_ID";
		public static final boolean SLOT_MACHINE_INFO_ID_NULLABLE = true;
		public static final String SLOT_MACHINE_INFO_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_INFO.SLOT_MACHINE_INFO_ID";

		public static final String SLOT_MACHINE_PANEL_ID_FIELD_NAME = "SLOT_MACHINE_PANEL_ID";
		public static final boolean SLOT_MACHINE_PANEL_ID_NULLABLE = true;
		public static final String SLOT_MACHINE_PANEL_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PANEL.SLOT_MACHINE_PANEL_ID";

		public static final String SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME = "SLOT_MACHINE_OVERVIEW_ID";
		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = true;
		public static final String SLOT_MACHINE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_OVERVIEW.SLOT_MACHINE_OVERVIEW_ID";

		public static final String CURRENT_PRIZE_OVERVIEW_ID_FIELD_NAME = "CURRENT_PRIZE_OVERVIEW_ID";
		public static final boolean CURRENT_PRIZE_OVERVIEW_ID_NULLABLE = true;
		public static final String CURRENT_PRIZE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SM_PRIZE_OVERVIEW.SLOT_MACHINE_PRIZE_OVERVIEW_ID";

		public static final String WON_PRIZE_OVERVIEW_ID_FIELD_NAME = "WON_PRIZE_OVERVIEW_ID";
		public static final boolean WON_PRIZE_OVERVIEW_ID_NULLABLE = true;
		public static final String WON_PRIZE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SM_PRIZE_OVERVIEW.SLOT_MACHINE_PRIZE_OVERVIEW_ID";

		public static final String IS_WON_PRIZE_OVERVIEW_ACTIVE_FIELD_NAME = "IS_WON_PRIZE_OVERVIEW_ACTIVE";
		public static final boolean IS_WON_PRIZE_OVERVIEW_ACTIVE_NULLABLE = false;

		public static final String SLOT_MACHINE_PERIOD_STATE_FIELD_NAME = "SLOT_MACHINE_PERIOD_STATE";
		public static final int SLOT_MACHINE_PERIOD_STATE_LENGTH = 1;
		public static final boolean SLOT_MACHINE_PERIOD_STATE_NULLABLE = false;

		public static final String SLOT_MACHINE_MODE_FIELD_NAME = "SLOT_MACHINE_MODE";
		public static final int SLOT_MACHINE_MODE_LENGTH = 1;
		public static final boolean SLOT_MACHINE_MODE_NULLABLE = false;

		public static final String SLOT_MACHINE_THEME_FIELD_NAME = "SLOT_MACHINE_THEME";
		public static final int SLOT_MACHINE_THEME_LENGTH = 1;
		public static final boolean SLOT_MACHINE_THEME_NULLABLE = false;

		public static final String COINS_PER_ATTEMPT_FIELD_NAME = "COINS_PER_ATTEMPT";
		public static final boolean COINS_PER_ATTEMPT_NULLABLE = false;

		public static final String EXTRA_COINS_PER_EXTRA_ATTEMPT_FIELD_NAME = "EXTRA_COINS_PER_EXTRA_ATTEMPT";
		public static final boolean EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE = false;

		public static final String MINIMAL_COINS_FOR_WIN_FIELD_NAME = "MINIMAL_COINS_FOR_WIN";
		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final String MINIMAL_NO_WINNING_DRAWS_FIELD_NAME = "MINIMAL_NO_WINNING_DRAWS";
		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final String MAXIMAL_DRAWS_PER_DAY_FIELD_NAME = "MAXIMAL_DRAWS_PER_DAY";
		public static final boolean MAXIMAL_DRAWS_PER_DAY_NULLABLE = true;

		public static final String MAXIMAL_WON_PRIZES_FIELD_NAME = "MAXIMAL_WON_PRIZES";
		public static final boolean MAXIMAL_WON_PRIZES_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_BUTTON_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_BUTTON";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_BUTTON";

		public static final String SLOT_MACHINE_BUTTON_ID_FIELD_NAME = "SLOT_MACHINE_BUTTON_ID";
		public static final boolean SLOT_MACHINE_BUTTON_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_BUTTON_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BUTTON.SLOT_MACHINE_BUTTON_ID";

		public static final String X_FIELD_NAME = "X";
		public static final boolean X_NULLABLE = false;

		public static final String Y_FIELD_NAME = "Y";
		public static final boolean Y_NULLABLE = false;

		public static final String ENABLED_BUTTON_IMAGE_ID_FIELD_NAME = "ENABLED_BUTTON_IMAGE_ID";
		public static final boolean ENABLED_BUTTON_IMAGE_ID_NULLABLE = false;
		public static final String ENABLED_BUTTON_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String DISABLED_BUTTON_IMAGE_ID_FIELD_NAME = "DISABLED_BUTTON_IMAGE_ID";
		public static final boolean DISABLED_BUTTON_IMAGE_ID_NULLABLE = false;
		public static final String DISABLED_BUTTON_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String PRESSED_BUTTON_IMAGE_ID_FIELD_NAME = "PRESSED_BUTTON_IMAGE_ID";
		public static final boolean PRESSED_BUTTON_IMAGE_ID_NULLABLE = false;
		public static final String PRESSED_BUTTON_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_BOX_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_BOX";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_BOX";

		public static final String SLOT_MACHINE_BOX_ID_FIELD_NAME = "SLOT_MACHINE_BOX_ID";
		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_BOX_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BOX.SLOT_MACHINE_BOX_ID";

		public static final String X_FIELD_NAME = "X";
		public static final boolean X_NULLABLE = false;

		public static final String Y_FIELD_NAME = "Y";
		public static final boolean Y_NULLABLE = false;

		public static final String BACKGROUND_IMAGE_ID_FIELD_NAME = "BACKGROUND_IMAGE_ID";
		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;
		public static final String BACKGROUND_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String START_DELAY_FIELD_NAME = "START_DELAY";
		public static final boolean START_DELAY_NULLABLE = false;

		public static final String LEVER_X_FIELD_NAME = "LEVER_X";
		public static final boolean LEVER_X_NULLABLE = true;

		public static final String LEVER_Y_FIELD_NAME = "LEVER_Y";
		public static final boolean LEVER_Y_NULLABLE = true;

		public static final String LEVER_IMAGE_ID_FIELD_NAME = "LEVER_IMAGE_ID";
		public static final boolean LEVER_IMAGE_ID_NULLABLE = true;
		public static final String LEVER_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String LEVER_ANIMATION_ID_FIELD_NAME = "LEVER_ANIMATION_ID";
		public static final boolean LEVER_ANIMATION_ID_NULLABLE = true;
		public static final String LEVER_ANIMATION_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_IMAGE";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_IMAGE";

		public static final String SLOT_MACHINE_IMAGE_ID_FIELD_NAME = "SLOT_MACHINE_IMAGE_ID";
		public static final boolean SLOT_MACHINE_IMAGE_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_IMAGE_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_IMAGE.SLOT_MACHINE_IMAGE_ID";

		public static final String SLOT_MACHINE_BOX_ID_FIELD_NAME = "SLOT_MACHINE_BOX_ID";
		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_BOX_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BOX.SLOT_MACHINE_BOX_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = false;

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PANEL_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_PANEL";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_PANEL";

		public static final String SLOT_MACHINE_PANEL_ID_FIELD_NAME = "SLOT_MACHINE_PANEL_ID";
		public static final boolean SLOT_MACHINE_PANEL_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PANEL_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PANEL.SLOT_MACHINE_PANEL_ID";

		public static final String SLOT_MACHINE_BOX_ID_FIELD_NAME = "SLOT_MACHINE_BOX_ID";
		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_BOX_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BOX.SLOT_MACHINE_BOX_ID";

		public static final String BACKGROUND_IMAGE_ID_FIELD_NAME = "BACKGROUND_IMAGE_ID";
		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;
		public static final String BACKGROUND_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_INFO_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_INFO";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_INFO";

		public static final String SLOT_MACHINE_INFO_ID_FIELD_NAME = "SLOT_MACHINE_INFO_ID";
		public static final boolean SLOT_MACHINE_INFO_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_INFO_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_INFO.SLOT_MACHINE_INFO_ID";

		public static final String TOP_LINE_FIELD_NAME = "TOP_LINE";
		public static final int TOP_LINE_LENGTH = 100;
		public static final boolean TOP_LINE_NULLABLE = true;

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String CURRENT_PRIZE_LABEL_FIELD_NAME = "CURRENT_PRIZE_LABEL";
		public static final int CURRENT_PRIZE_LABEL_LENGTH = 100;
		public static final boolean CURRENT_PRIZE_LABEL_NULLABLE = true;

		public static final String CURRENT_PRIZE_TEXT_FIELD_NAME = "CURRENT_PRIZE_TEXT";
		public static final int CURRENT_PRIZE_TEXT_LENGTH = 100;
		public static final boolean CURRENT_PRIZE_TEXT_NULLABLE = true;

		public static final String WINNING_SM_IMAGE_LABEL_FIELD_NAME = "WINNING_SM_IMAGE_LABEL";
		public static final int WINNING_SM_IMAGE_LABEL_LENGTH = 100;
		public static final boolean WINNING_SM_IMAGE_LABEL_NULLABLE = true;

		public static final String WINNING_SM_IMAGE_ID_FIELD_NAME = "WINNING_SM_IMAGE_ID";
		public static final boolean WINNING_SM_IMAGE_ID_NULLABLE = true;
		public static final String WINNING_SM_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String COINS_PER_ATTEMPT_LABEL_FIELD_NAME = "COINS_PER_ATTEMPT_LABEL";
		public static final int COINS_PER_ATTEMPT_LABEL_LENGTH = 100;
		public static final boolean COINS_PER_ATTEMPT_LABEL_NULLABLE = true;

		public static final String AVAILABLE_COINS_LABEL_FIELD_NAME = "AVAILABLE_COINS_LABEL";
		public static final int AVAILABLE_COINS_LABEL_LENGTH = 100;
		public static final boolean AVAILABLE_COINS_LABEL_NULLABLE = true;

		public static final String AVAILABLE_EXTRA_COINS_LABEL_FIELD_NAME = "AVAILABLE_EXTRA_COINS_LABEL";
		public static final int AVAILABLE_EXTRA_COINS_LABEL_LENGTH = 100;
		public static final boolean AVAILABLE_EXTRA_COINS_LABEL_NULLABLE = true;

		public static final String START_BUTTON_ID_FIELD_NAME = "START_BUTTON_ID";
		public static final boolean START_BUTTON_ID_NULLABLE = true;
		public static final String START_BUTTON_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BUTTON.SLOT_MACHINE_BUTTON_ID";

		public static final String EXTRA_START_BUTTON_ID_FIELD_NAME = "EXTRA_START_BUTTON_ID";
		public static final boolean EXTRA_START_BUTTON_ID_NULLABLE = true;
		public static final String EXTRA_START_BUTTON_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BUTTON.SLOT_MACHINE_BUTTON_ID";

		public static final String STOP_BUTTON_ID_FIELD_NAME = "STOP_BUTTON_ID";
		public static final boolean STOP_BUTTON_ID_NULLABLE = true;
		public static final String STOP_BUTTON_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_BUTTON.SLOT_MACHINE_BUTTON_ID";

		public static final String BACKGROUND_COLOR_CODE_FIELD_NAME = "BACKGROUND_COLOR_CODE";
		public static final int BACKGROUND_COLOR_CODE_LENGTH = 20;
		public static final boolean BACKGROUND_COLOR_CODE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_OVERVIEW_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_OVERVIEW";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_OVERVIEW";

		public static final String SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME = "SLOT_MACHINE_OVERVIEW_ID";
		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_OVERVIEW.SLOT_MACHINE_OVERVIEW_ID";

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final String BACKGROUND_IMAGE_ID_FIELD_NAME = "BACKGROUND_IMAGE_ID";
		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;
		public static final String BACKGROUND_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String IS_PUZZLE_ACTIVE_FIELD_NAME = "IS_PUZZLE_ACTIVE";
		public static final boolean IS_PUZZLE_ACTIVE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PUZZLE_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_PUZZLE";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_PUZZLE";

		public static final String SLOT_MACHINE_PUZZLE_ID_FIELD_NAME = "SLOT_MACHINE_PUZZLE_ID";
		public static final boolean SLOT_MACHINE_PUZZLE_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PUZZLE_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PUZZLE.SLOT_MACHINE_PUZZLE_ID";

		public static final String SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME = "SLOT_MACHINE_OVERVIEW_ID";
		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_OVERVIEW.SLOT_MACHINE_OVERVIEW_ID";

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final String ACTIVE_SINCE_FIELD_NAME = "ACTIVE_SINCE";
		public static final boolean ACTIVE_SINCE_NULLABLE = false;

		public static final String ACTIVE_IMAGE_ID_FIELD_NAME = "ACTIVE_IMAGE_ID";
		public static final boolean ACTIVE_IMAGE_ID_NULLABLE = false;
		public static final String ACTIVE_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String DEFAULT_IMAGE_ID_FIELD_NAME = "DEFAULT_IMAGE_ID";
		public static final boolean DEFAULT_IMAGE_ID_NULLABLE = true;
		public static final String DEFAULT_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String PUZZLE_POSITION_FIELD_NAME = "PUZZLE_POSITION";
		public static final boolean PUZZLE_POSITION_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SM_PRIZE_OVERVIEW_ENTITY {

		public static final String ENTITY_NAME = "DSC_SM_PRIZE_OVERVIEW";

		public static final String SEQUENCE_NAME = "S_DSC_SM_PRIZE_OVERVIEW";

		public static final String SLOT_MACHINE_PRIZE_OVERVIEW_ID_FIELD_NAME = "SLOT_MACHINE_PRIZE_OVERVIEW_ID";
		public static final boolean SLOT_MACHINE_PRIZE_OVERVIEW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PRIZE_OVERVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SM_PRIZE_OVERVIEW.SLOT_MACHINE_PRIZE_OVERVIEW_ID";

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final String SUBTITLE_FIELD_NAME = "SUBTITLE";
		public static final int SUBTITLE_LENGTH = 100;
		public static final boolean SUBTITLE_NULLABLE = true;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 500;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String BACKGROUND_IMAGE_ID_FIELD_NAME = "BACKGROUND_IMAGE_ID";
		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = true;
		public static final String BACKGROUND_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_PRIZE_PARAM_DEF";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_PRIZE_PARAM_DEF";

		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME = "LOTTERY_PRIZE_PARAM_DEF_ID";
		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_PARAM_DEF.LOTTERY_PRIZE_PARAM_DEF_ID";

		public static final String LOTTERY_PRIZE_ID_FIELD_NAME = "LOTTERY_PRIZE_ID";
		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE.LOTTERY_PRIZE_ID";

		public static final String PARAMETER_NAME_FIELD_NAME = "PARAMETER_NAME";
		public static final int PARAMETER_NAME_LENGTH = 200;
		public static final boolean PARAMETER_NAME_NULLABLE = false;

		public static final String PARAMETER_TYPE_FIELD_NAME = "PARAMETER_TYPE";
		public static final int PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PARAMETER_TYPE_NULLABLE = false;

		public static final String IS_MANDATORY_FIELD_NAME = "IS_MANDATORY";
		public static final boolean IS_MANDATORY_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LP_PARAM_DEF_OPTION_ENTITY {

		public static final String ENTITY_NAME = "DSC_LP_PARAM_DEF_OPTION";

		public static final String SEQUENCE_NAME = "S_DSC_LP_PARAM_DEF_OPTION";

		public static final String LP_PARAM_DEF_OPTION_ID_FIELD_NAME = "LP_PARAM_DEF_OPTION_ID";
		public static final boolean LP_PARAM_DEF_OPTION_ID_NULLABLE = false;
		public static final String LP_PARAM_DEF_OPTION_ID_ROOT_PRIMARY_KEY = "DSC_LP_PARAM_DEF_OPTION.LP_PARAM_DEF_OPTION_ID";

		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME = "LOTTERY_PRIZE_PARAM_DEF_ID";
		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_PARAM_DEF.LOTTERY_PRIZE_PARAM_DEF_ID";

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final int VALUE_LENGTH = 200;
		public static final boolean VALUE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LP_PARAM_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DSC_LP_PARAM_VALUE";

		public static final String SEQUENCE_NAME = "S_DSC_LP_PARAM_VALUE";

		public static final String LOTTERY_PRIZE_PARAM_VALUE_ID_FIELD_NAME = "LOTTERY_PRIZE_PARAM_VALUE_ID";
		public static final boolean LOTTERY_PRIZE_PARAM_VALUE_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_PARAM_VALUE_ID_ROOT_PRIMARY_KEY = "DSC_LP_PARAM_VALUE.LOTTERY_PRIZE_PARAM_VALUE_ID";

		public static final String LOTTERY_DRAW_ID_FIELD_NAME = "LOTTERY_DRAW_ID";
		public static final boolean LOTTERY_DRAW_ID_NULLABLE = false;
		public static final String LOTTERY_DRAW_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_DRAW.LOTTERY_DRAW_ID";

		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME = "LOTTERY_PRIZE_PARAM_DEF_ID";
		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;
		public static final String LOTTERY_PRIZE_PARAM_DEF_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_PARAM_DEF.LOTTERY_PRIZE_PARAM_DEF_ID";

		public static final String LP_PARAM_DEF_OPTION_ID_FIELD_NAME = "LP_PARAM_DEF_OPTION_ID";
		public static final boolean LP_PARAM_DEF_OPTION_ID_NULLABLE = true;
		public static final String LP_PARAM_DEF_OPTION_ID_ROOT_PRIMARY_KEY = "DSC_LP_PARAM_DEF_OPTION.LP_PARAM_DEF_OPTION_ID";

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final int VALUE_LENGTH = 200;
		public static final boolean VALUE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PREVIEW_ENTITY {

		public static final String ENTITY_NAME = "DSC_SLOT_MACHINE_PREVIEW";

		public static final String SEQUENCE_NAME = "S_DSC_SLOT_MACHINE_PREVIEW";

		public static final String SLOT_MACHINE_PREVIEW_ID_FIELD_NAME = "SLOT_MACHINE_PREVIEW_ID";
		public static final boolean SLOT_MACHINE_PREVIEW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PREVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PREVIEW.SLOT_MACHINE_PREVIEW_ID";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PERIOD.LOTTERY_PERIOD_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String NEXT_SLOT_MACHINE_IMAGE_ID_FIELD_NAME = "NEXT_SLOT_MACHINE_IMAGE_ID";
		public static final boolean NEXT_SLOT_MACHINE_IMAGE_ID_NULLABLE = true;
		public static final String NEXT_SLOT_MACHINE_IMAGE_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_IMAGE.SLOT_MACHINE_IMAGE_ID";

		public static final String CURRENT_DATE_FIELD_NAME = "CURRENT_DATE";
		public static final boolean CURRENT_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SM_PREVIEW_DRAW_ENTITY {

		public static final String ENTITY_NAME = "DSC_SM_PREVIEW_DRAW";

		public static final String SEQUENCE_NAME = "S_DSC_SM_PREVIEW_DRAW";

		public static final String SLOT_MACHINE_PREVIEW_DRAW_ID_FIELD_NAME = "SLOT_MACHINE_PREVIEW_DRAW_ID";
		public static final boolean SLOT_MACHINE_PREVIEW_DRAW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PREVIEW_DRAW_ID_ROOT_PRIMARY_KEY = "DSC_SM_PREVIEW_DRAW.SLOT_MACHINE_PREVIEW_DRAW_ID";

		public static final String SLOT_MACHINE_PREVIEW_ID_FIELD_NAME = "SLOT_MACHINE_PREVIEW_ID";
		public static final boolean SLOT_MACHINE_PREVIEW_ID_NULLABLE = false;
		public static final String SLOT_MACHINE_PREVIEW_ID_ROOT_PRIMARY_KEY = "DSC_SLOT_MACHINE_PREVIEW.SLOT_MACHINE_PREVIEW_ID";

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String LOTTERY_PRIZE_ID_FIELD_NAME = "LOTTERY_PRIZE_ID";
		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE.LOTTERY_PRIZE_ID";

		public static final String NO_PRIZE_FIELD_NAME = "NO_PRIZE";
		public static final boolean NO_PRIZE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_RESTRICTION_ENTITY {

		public static final String ENTITY_NAME = "DSC_LOTTERY_RESTRICTION";

		public static final String SEQUENCE_NAME = "S_DSC_LOTTERY_RESTRICTION";

		public static final String LOTTERY_RESTRICTION_ID_FIELD_NAME = "LOTTERY_RESTRICTION_ID";
		public static final boolean LOTTERY_RESTRICTION_ID_NULLABLE = false;
		public static final String LOTTERY_RESTRICTION_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_RESTRICTION.LOTTERY_RESTRICTION_ID";

		public static final String LOTTERY_ID_FIELD_NAME = "LOTTERY_ID";
		public static final boolean LOTTERY_ID_NULLABLE = false;
		public static final String LOTTERY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY.LOTTERY_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String RESTRICTION_TYPE_FIELD_NAME = "RESTRICTION_TYPE";
		public static final int RESTRICTION_TYPE_LENGTH = 1;
		public static final boolean RESTRICTION_TYPE_NULLABLE = false;

		public static final String RESTRICTION_MODE_FIELD_NAME = "RESTRICTION_MODE";
		public static final int RESTRICTION_MODE_LENGTH = 1;
		public static final boolean RESTRICTION_MODE_NULLABLE = false;

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = true;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME = "LOTTERY_PRIZE_CATEGORY_ID";
		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE_CATEGORY.LOTTERY_PRIZE_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_AGREEMENT_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_AGREEMENT_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String AGREEMENT_ID_FIELD_NAME = "AGREEMENT_ID";
		public static final boolean AGREEMENT_ID_NULLABLE = false;
		public static final String AGREEMENT_ID_ROOT_PRIMARY_KEY = "LSC_AGREEMENT.AGREEMENT_ID";

		public static final String AGREEMENT_DATE_FIELD_NAME = "AGREEMENT_DATE";
		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_REPLICA_TROPHY_ENTITY {

		public static final String ENTITY_NAME = "DSC_REPLICA_TROPHY";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY.TROPHY_ID";

		public static final String REPLICATE_POINTS_FIELD_NAME = "REPLICATE_POINTS";
		public static final boolean REPLICATE_POINTS_NULLABLE = false;

		public static final String REPLICATE_COINS_FIELD_NAME = "REPLICATE_COINS";
		public static final boolean REPLICATE_COINS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_REPLICA_TROPHY_STEP_ENTITY {

		public static final String ENTITY_NAME = "DSC_REPLICA_TROPHY_STEP";

		public static final String SEQUENCE_NAME = "S_DSC_REPLICA_TROPHY_STEP";

		public static final String REPLICA_TROPHY_STEP_ID_FIELD_NAME = "REPLICA_TROPHY_STEP_ID";
		public static final boolean REPLICA_TROPHY_STEP_ID_NULLABLE = false;
		public static final String REPLICA_TROPHY_STEP_ID_ROOT_PRIMARY_KEY = "DSC_REPLICA_TROPHY_STEP.REPLICA_TROPHY_STEP_ID";

		public static final String TROPHY_ID_FIELD_NAME = "TROPHY_ID";
		public static final boolean TROPHY_ID_NULLABLE = false;
		public static final String TROPHY_ID_ROOT_PRIMARY_KEY = "DSC_REPLICA_TROPHY.TROPHY_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = false;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String POINTS_FIELD_NAME = "POINTS";
		public static final boolean POINTS_NULLABLE = true;

		public static final String COINS_FIELD_NAME = "COINS";
		public static final boolean COINS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_JOB_DETAILS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_JOB_DETAILS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.SCHED_NAME";

		public static final String JOB_NAME_FIELD_NAME = "JOB_NAME";
		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = false;
		public static final String JOB_NAME_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.JOB_NAME";

		public static final String JOB_GROUP_FIELD_NAME = "JOB_GROUP";
		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = false;
		public static final String JOB_GROUP_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.JOB_GROUP";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 250;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String JOB_CLASS_NAME_FIELD_NAME = "JOB_CLASS_NAME";
		public static final int JOB_CLASS_NAME_LENGTH = 250;
		public static final boolean JOB_CLASS_NAME_NULLABLE = false;

		public static final String IS_DURABLE_FIELD_NAME = "IS_DURABLE";
		public static final int IS_DURABLE_LENGTH = 1;
		public static final boolean IS_DURABLE_NULLABLE = false;

		public static final String IS_NONCONCURRENT_FIELD_NAME = "IS_NONCONCURRENT";
		public static final int IS_NONCONCURRENT_LENGTH = 1;
		public static final boolean IS_NONCONCURRENT_NULLABLE = false;

		public static final String IS_UPDATE_DATA_FIELD_NAME = "IS_UPDATE_DATA";
		public static final int IS_UPDATE_DATA_LENGTH = 1;
		public static final boolean IS_UPDATE_DATA_NULLABLE = false;

		public static final String REQUESTS_RECOVERY_FIELD_NAME = "REQUESTS_RECOVERY";
		public static final int REQUESTS_RECOVERY_LENGTH = 1;
		public static final boolean REQUESTS_RECOVERY_NULLABLE = false;

		public static final String JOB_DATA_FIELD_NAME = "JOB_DATA";
		public static final boolean JOB_DATA_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.SCHED_NAME";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final String TRIGGER_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_GROUP";

		public static final String JOB_NAME_FIELD_NAME = "JOB_NAME";
		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = false;
		public static final String JOB_NAME_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.JOB_NAME";

		public static final String JOB_GROUP_FIELD_NAME = "JOB_GROUP";
		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = false;
		public static final String JOB_GROUP_ROOT_PRIMARY_KEY = "QRZ_JOB_DETAILS.JOB_GROUP";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 250;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String NEXT_FIRE_TIME_FIELD_NAME = "NEXT_FIRE_TIME";
		public static final boolean NEXT_FIRE_TIME_NULLABLE = true;

		public static final String PREV_FIRE_TIME_FIELD_NAME = "PREV_FIRE_TIME";
		public static final boolean PREV_FIRE_TIME_NULLABLE = true;

		public static final String PRIORITY_FIELD_NAME = "PRIORITY";
		public static final boolean PRIORITY_NULLABLE = true;

		public static final String TRIGGER_STATE_FIELD_NAME = "TRIGGER_STATE";
		public static final int TRIGGER_STATE_LENGTH = 16;
		public static final boolean TRIGGER_STATE_NULLABLE = true;

		public static final String TRIGGER_TYPE_FIELD_NAME = "TRIGGER_TYPE";
		public static final int TRIGGER_TYPE_LENGTH = 8;
		public static final boolean TRIGGER_TYPE_NULLABLE = true;

		public static final String START_TIME_FIELD_NAME = "START_TIME";
		public static final boolean START_TIME_NULLABLE = true;

		public static final String END_TIME_FIELD_NAME = "END_TIME";
		public static final boolean END_TIME_NULLABLE = true;

		public static final String CALENDAR_NAME_FIELD_NAME = "CALENDAR_NAME";
		public static final int CALENDAR_NAME_LENGTH = 200;
		public static final boolean CALENDAR_NAME_NULLABLE = true;

		public static final String MISFIRE_INSTR_FIELD_NAME = "MISFIRE_INSTR";
		public static final boolean MISFIRE_INSTR_NULLABLE = true;

		public static final String JOB_DATA_FIELD_NAME = "JOB_DATA";
		public static final boolean JOB_DATA_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPLE_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_SIMPLE_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.SCHED_NAME";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final String TRIGGER_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_GROUP";

		public static final String REPEAT_COUNT_FIELD_NAME = "REPEAT_COUNT";
		public static final boolean REPEAT_COUNT_NULLABLE = false;

		public static final String REPEAT_INTERVAL_FIELD_NAME = "REPEAT_INTERVAL";
		public static final boolean REPEAT_INTERVAL_NULLABLE = false;

		public static final String TIMES_TRIGGERED_FIELD_NAME = "TIMES_TRIGGERED";
		public static final boolean TIMES_TRIGGERED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CRON_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_CRON_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.SCHED_NAME";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final String TRIGGER_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_GROUP";

		public static final String CRON_EXPRESSION_FIELD_NAME = "CRON_EXPRESSION";
		public static final int CRON_EXPRESSION_LENGTH = 120;
		public static final boolean CRON_EXPRESSION_NULLABLE = false;

		public static final String TIME_ZONE_ID_FIELD_NAME = "TIME_ZONE_ID";
		public static final int TIME_ZONE_ID_LENGTH = 80;
		public static final boolean TIME_ZONE_ID_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CALENDARS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_CALENDARS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_CALENDARS.SCHED_NAME";

		public static final String CALENDAR_NAME_FIELD_NAME = "CALENDAR_NAME";
		public static final int CALENDAR_NAME_LENGTH = 200;
		public static final boolean CALENDAR_NAME_NULLABLE = false;
		public static final String CALENDAR_NAME_ROOT_PRIMARY_KEY = "QRZ_CALENDARS.CALENDAR_NAME";

		public static final String CALENDAR_FIELD_NAME = "CALENDAR";
		public static final boolean CALENDAR_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_PAUSED_TRIGGER_GRPS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_PAUSED_TRIGGER_GRPS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_PAUSED_TRIGGER_GRPS.SCHED_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_PAUSED_TRIGGER_GRPS.TRIGGER_GROUP";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPROP_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_SIMPROP_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.SCHED_NAME";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final String TRIGGER_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_GROUP";

		public static final String STR_PROP_1_FIELD_NAME = "STR_PROP_1";
		public static final int STR_PROP_1_LENGTH = 512;
		public static final boolean STR_PROP_1_NULLABLE = true;

		public static final String STR_PROP_2_FIELD_NAME = "STR_PROP_2";
		public static final int STR_PROP_2_LENGTH = 512;
		public static final boolean STR_PROP_2_NULLABLE = true;

		public static final String STR_PROP_3_FIELD_NAME = "STR_PROP_3";
		public static final int STR_PROP_3_LENGTH = 512;
		public static final boolean STR_PROP_3_NULLABLE = true;

		public static final String INT_PROP_1_FIELD_NAME = "INT_PROP_1";
		public static final boolean INT_PROP_1_NULLABLE = true;

		public static final String INT_PROP_2_FIELD_NAME = "INT_PROP_2";
		public static final boolean INT_PROP_2_NULLABLE = true;

		public static final String LONG_PROP_1_FIELD_NAME = "LONG_PROP_1";
		public static final boolean LONG_PROP_1_NULLABLE = true;

		public static final String LONG_PROP_2_FIELD_NAME = "LONG_PROP_2";
		public static final boolean LONG_PROP_2_NULLABLE = true;

		public static final String DEC_PROP_1_FIELD_NAME = "DEC_PROP_1";
		public static final boolean DEC_PROP_1_NULLABLE = true;

		public static final String DEC_PROP_2_FIELD_NAME = "DEC_PROP_2";
		public static final boolean DEC_PROP_2_NULLABLE = true;

		public static final String BOOL_PROP_1_FIELD_NAME = "BOOL_PROP_1";
		public static final int BOOL_PROP_1_LENGTH = 1;
		public static final boolean BOOL_PROP_1_NULLABLE = true;

		public static final String BOOL_PROP_2_FIELD_NAME = "BOOL_PROP_2";
		public static final int BOOL_PROP_2_LENGTH = 1;
		public static final boolean BOOL_PROP_2_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_BLOB_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_BLOB_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.SCHED_NAME";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;
		public static final String TRIGGER_NAME_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_NAME";

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;
		public static final String TRIGGER_GROUP_ROOT_PRIMARY_KEY = "QRZ_TRIGGERS.TRIGGER_GROUP";

		public static final String BLOB_DATA_FIELD_NAME = "BLOB_DATA";
		public static final boolean BLOB_DATA_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_FIRED_TRIGGERS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_FIRED_TRIGGERS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 512;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_FIRED_TRIGGERS.SCHED_NAME";

		public static final String ENTRY_ID_FIELD_NAME = "ENTRY_ID";
		public static final int ENTRY_ID_LENGTH = 95;
		public static final boolean ENTRY_ID_NULLABLE = false;
		public static final String ENTRY_ID_ROOT_PRIMARY_KEY = "QRZ_FIRED_TRIGGERS.ENTRY_ID";

		public static final String TRIGGER_NAME_FIELD_NAME = "TRIGGER_NAME";
		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final String TRIGGER_GROUP_FIELD_NAME = "TRIGGER_GROUP";
		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final String INSTANCE_NAME_FIELD_NAME = "INSTANCE_NAME";
		public static final int INSTANCE_NAME_LENGTH = 200;
		public static final boolean INSTANCE_NAME_NULLABLE = false;

		public static final String FIRED_TIME_FIELD_NAME = "FIRED_TIME";
		public static final boolean FIRED_TIME_NULLABLE = false;

		public static final String SCHED_TIME_FIELD_NAME = "SCHED_TIME";
		public static final boolean SCHED_TIME_NULLABLE = false;

		public static final String PRIORITY_FIELD_NAME = "PRIORITY";
		public static final boolean PRIORITY_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 16;
		public static final boolean STATE_NULLABLE = false;

		public static final String JOB_NAME_FIELD_NAME = "JOB_NAME";
		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final String JOB_GROUP_FIELD_NAME = "JOB_GROUP";
		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = true;

		public static final String IS_NONCONCURRENT_FIELD_NAME = "IS_NONCONCURRENT";
		public static final int IS_NONCONCURRENT_LENGTH = 1;
		public static final boolean IS_NONCONCURRENT_NULLABLE = true;

		public static final String REQUESTS_RECOVERY_FIELD_NAME = "REQUESTS_RECOVERY";
		public static final int REQUESTS_RECOVERY_LENGTH = 1;
		public static final boolean REQUESTS_RECOVERY_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SCHEDULER_STATE_ENTITY {

		public static final String ENTITY_NAME = "QRZ_SCHEDULER_STATE";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_SCHEDULER_STATE.SCHED_NAME";

		public static final String INSTANCE_NAME_FIELD_NAME = "INSTANCE_NAME";
		public static final int INSTANCE_NAME_LENGTH = 200;
		public static final boolean INSTANCE_NAME_NULLABLE = false;
		public static final String INSTANCE_NAME_ROOT_PRIMARY_KEY = "QRZ_SCHEDULER_STATE.INSTANCE_NAME";

		public static final String LAST_CHECKIN_TIME_FIELD_NAME = "LAST_CHECKIN_TIME";
		public static final boolean LAST_CHECKIN_TIME_NULLABLE = false;

		public static final String CHECKIN_INTERVAL_FIELD_NAME = "CHECKIN_INTERVAL";
		public static final boolean CHECKIN_INTERVAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_LOCKS_ENTITY {

		public static final String ENTITY_NAME = "QRZ_LOCKS";

		public static final String SCHED_NAME_FIELD_NAME = "SCHED_NAME";
		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;
		public static final String SCHED_NAME_ROOT_PRIMARY_KEY = "QRZ_LOCKS.SCHED_NAME";

		public static final String LOCK_NAME_FIELD_NAME = "LOCK_NAME";
		public static final int LOCK_NAME_LENGTH = 200;
		public static final boolean LOCK_NAME_NULLABLE = false;
		public static final String LOCK_NAME_ROOT_PRIMARY_KEY = "QRZ_LOCKS.LOCK_NAME";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_STATE_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_STATE_HISTORY";

		public static final String SEQUENCE_NAME = "S_DSY_USER_STATE_HISTORY";

		public static final String USER_STATE_HISTORY_ID_FIELD_NAME = "USER_STATE_HISTORY_ID";
		public static final boolean USER_STATE_HISTORY_ID_NULLABLE = false;
		public static final String USER_STATE_HISTORY_ID_ROOT_PRIMARY_KEY = "DSY_USER_STATE_HISTORY.USER_STATE_HISTORY_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = false;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_DEFINITION_ENTITY {

		public static final String ENTITY_NAME = "DSC_PRIZE_DEFINITION";

		public static final String SEQUENCE_NAME = "S_DSC_PRIZE_DEFINITION";

		public static final String PRIZE_DEFINITION_ID_FIELD_NAME = "PRIZE_DEFINITION_ID";
		public static final boolean PRIZE_DEFINITION_ID_NULLABLE = false;
		public static final String PRIZE_DEFINITION_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE_DEFINITION.PRIZE_DEFINITION_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String PRIZE_CODE_FIELD_NAME = "PRIZE_CODE";
		public static final int PRIZE_CODE_LENGTH = 30;
		public static final boolean PRIZE_CODE_NULLABLE = false;

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";
		public static final int PRIZE_NAME_LENGTH = 100;
		public static final boolean PRIZE_NAME_NULLABLE = false;

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";
		public static final boolean PRIZE_COUNT_NULLABLE = false;

		public static final String PRICE_FIELD_NAME = "PRICE";
		public static final boolean PRICE_NULLABLE = false;

		public static final String IS_PRIZE_SPLIT_POSSIBLE_FIELD_NAME = "IS_PRIZE_SPLIT_POSSIBLE";
		public static final boolean IS_PRIZE_SPLIT_POSSIBLE_NULLABLE = false;

		public static final String PRIZE_TYPE_FIELD_NAME = "PRIZE_TYPE";
		public static final int PRIZE_TYPE_LENGTH = 1;
		public static final boolean PRIZE_TYPE_NULLABLE = false;

		public static final String LOTTERY_PRIZE_ID_FIELD_NAME = "LOTTERY_PRIZE_ID";
		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;
		public static final String LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PRIZE.LOTTERY_PRIZE_ID";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";
		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = true;
		public static final String TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_SE_GROUP.TROPHY_SE_GROUP_ID";

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";
		public static final boolean PRIZE_AVAILABLE_AT_NULLABLE = false;

		public static final String PRIZE_REFUSAL_DEADLINE_TYPE_FIELD_NAME = "PRIZE_REFUSAL_DEADLINE_TYPE";
		public static final int PRIZE_REFUSAL_DEADLINE_TYPE_LENGTH = 1;
		public static final boolean PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE = false;

		public static final String REFUSAL_DEADLINE_FIELD_NAME = "REFUSAL_DEADLINE";
		public static final boolean REFUSAL_DEADLINE_NULLABLE = true;

		public static final String REFUSAL_DECISION_PERIOD_FIELD_NAME = "REFUSAL_DECISION_PERIOD";
		public static final boolean REFUSAL_DECISION_PERIOD_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

	}

	public static final class DSC_PRIZE_ENTITY {

		public static final String ENTITY_NAME = "DSC_PRIZE";

		public static final String SEQUENCE_NAME = "S_DSC_PRIZE";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";
		public static final boolean PRIZE_ID_NULLABLE = false;
		public static final String PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE.PRIZE_ID";

		public static final String PRIZE_DEFINITION_ID_FIELD_NAME = "PRIZE_DEFINITION_ID";
		public static final boolean PRIZE_DEFINITION_ID_NULLABLE = false;
		public static final String PRIZE_DEFINITION_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE_DEFINITION.PRIZE_DEFINITION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";
		public static final boolean SALESMAN_ID_NULLABLE = true;
		public static final String SALESMAN_ID_ROOT_PRIMARY_KEY = "DSY_SALESMAN.SALESMAN_ID";

		public static final String WON_AT_FIELD_NAME = "WON_AT";
		public static final boolean WON_AT_NULLABLE = true;

		public static final String PRIZE_STATE_FIELD_NAME = "PRIZE_STATE";
		public static final int PRIZE_STATE_LENGTH = 1;
		public static final boolean PRIZE_STATE_NULLABLE = false;

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";
		public static final boolean PRIZE_COUNT_NULLABLE = false;

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";
		public static final boolean PRIZE_AVAILABLE_AT_NULLABLE = false;

		public static final String ACCEPTED_BY_FIELD_NAME = "ACCEPTED_BY";
		public static final boolean ACCEPTED_BY_NULLABLE = true;
		public static final String ACCEPTED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String ACCEPTED_AT_FIELD_NAME = "ACCEPTED_AT";
		public static final boolean ACCEPTED_AT_NULLABLE = true;

		public static final String REFUSAL_DEADLINE_FIELD_NAME = "REFUSAL_DEADLINE";
		public static final boolean REFUSAL_DEADLINE_NULLABLE = true;

		public static final String REFUSED_BY_FIELD_NAME = "REFUSED_BY";
		public static final boolean REFUSED_BY_NULLABLE = true;
		public static final String REFUSED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String REFUSED_AT_FIELD_NAME = "REFUSED_AT";
		public static final boolean REFUSED_AT_NULLABLE = true;

		public static final String REFUSED_PRIZE_COUNT_FIELD_NAME = "REFUSED_PRIZE_COUNT";
		public static final boolean REFUSED_PRIZE_COUNT_NULLABLE = true;

		public static final String IS_TAX_PAID_BY_SEAT_FIELD_NAME = "IS_TAX_PAID_BY_SEAT";
		public static final boolean IS_TAX_PAID_BY_SEAT_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String ORIGINAL_PRIZE_ID_FIELD_NAME = "ORIGINAL_PRIZE_ID";
		public static final boolean ORIGINAL_PRIZE_ID_NULLABLE = true;
		public static final String ORIGINAL_PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE.PRIZE_ID";

		public static final String LOTTERY_DRAW_ID_FIELD_NAME = "LOTTERY_DRAW_ID";
		public static final boolean LOTTERY_DRAW_ID_NULLABLE = true;
		public static final String LOTTERY_DRAW_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_DRAW.LOTTERY_DRAW_ID";

		public static final String TROPHY_EVALUATION_ID_FIELD_NAME = "TROPHY_EVALUATION_ID";
		public static final boolean TROPHY_EVALUATION_ID_NULLABLE = true;
		public static final String TROPHY_EVALUATION_ID_ROOT_PRIMARY_KEY = "DSC_TROPHY_EVALUATION.TROPHY_EVALUATION_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_COMMUNITY_HIGHLIGHT_ENTITY {

		public static final String ENTITY_NAME = "DCM_COMMUNITY_HIGHLIGHT";

		public static final String SEQUENCE_NAME = "S_DCM_COMMUNITY_HIGHLIGHT";

		public static final String COMMUNITY_HIGHLIGHT_ID_FIELD_NAME = "COMMUNITY_HIGHLIGHT_ID";
		public static final boolean COMMUNITY_HIGHLIGHT_ID_NULLABLE = false;
		public static final String COMMUNITY_HIGHLIGHT_ID_ROOT_PRIMARY_KEY = "DCM_COMMUNITY_HIGHLIGHT.COMMUNITY_HIGHLIGHT_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String LINK_URL_FIELD_NAME = "LINK_URL";
		public static final int LINK_URL_LENGTH = 300;
		public static final boolean LINK_URL_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = false;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_MAILING_LIST_ENTITY {

		public static final String ENTITY_NAME = "DSY_MAILING_LIST";

		public static final String SEQUENCE_NAME = "S_DSY_MAILING_LIST";

		public static final String MAILING_LIST_ID_FIELD_NAME = "MAILING_LIST_ID";
		public static final boolean MAILING_LIST_ID_NULLABLE = false;
		public static final String MAILING_LIST_ID_ROOT_PRIMARY_KEY = "DSY_MAILING_LIST.MAILING_LIST_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String MAILING_LIST_CODE_FIELD_NAME = "MAILING_LIST_CODE";
		public static final int MAILING_LIST_CODE_LENGTH = 30;
		public static final boolean MAILING_LIST_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_MAILING_LIST_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DSY_MAILING_LIST_ITEM";

		public static final String SEQUENCE_NAME = "S_DSY_MAILING_LIST_ITEM";

		public static final String MAILING_LIST_ITEM_ID_FIELD_NAME = "MAILING_LIST_ITEM_ID";
		public static final boolean MAILING_LIST_ITEM_ID_NULLABLE = false;
		public static final String MAILING_LIST_ITEM_ID_ROOT_PRIMARY_KEY = "DSY_MAILING_LIST_ITEM.MAILING_LIST_ITEM_ID";

		public static final String MAILING_LIST_ID_FIELD_NAME = "MAILING_LIST_ID";
		public static final boolean MAILING_LIST_ID_NULLABLE = false;
		public static final String MAILING_LIST_ID_ROOT_PRIMARY_KEY = "DSY_MAILING_LIST.MAILING_LIST_ID";

		public static final String EMAIL_FIELD_NAME = "EMAIL";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY";

		public static final String GALLERY_ID_FIELD_NAME = "GALLERY_ID";
		public static final boolean GALLERY_ID_NULLABLE = false;
		public static final String GALLERY_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY.GALLERY_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String GALLERY_NAME_FIELD_NAME = "GALLERY_NAME";
		public static final int GALLERY_NAME_LENGTH = 100;
		public static final boolean GALLERY_NAME_NULLABLE = false;

		public static final String GALLERY_DESCRIPTION_FIELD_NAME = "GALLERY_DESCRIPTION";
		public static final int GALLERY_DESCRIPTION_LENGTH = 100;
		public static final boolean GALLERY_DESCRIPTION_NULLABLE = true;

		public static final String THUMBNAIL_IMAGE_ID_FIELD_NAME = "THUMBNAIL_IMAGE_ID";
		public static final boolean THUMBNAIL_IMAGE_ID_NULLABLE = true;
		public static final String THUMBNAIL_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_KEYWORD_ENTITY {

		public static final String ENTITY_NAME = "DCM_KEYWORD";

		public static final String SEQUENCE_NAME = "S_DCM_KEYWORD";

		public static final String KEYWORD_ID_FIELD_NAME = "KEYWORD_ID";
		public static final boolean KEYWORD_ID_NULLABLE = false;
		public static final String KEYWORD_ID_ROOT_PRIMARY_KEY = "DCM_KEYWORD.KEYWORD_ID";

		public static final String KEYWORD_FIELD_NAME = "KEYWORD";
		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_KEYWORD_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_KEYWORD";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_KEYWORD";

		public static final String GALLERY_KEYWORD_ID_FIELD_NAME = "GALLERY_KEYWORD_ID";
		public static final boolean GALLERY_KEYWORD_ID_NULLABLE = false;
		public static final String GALLERY_KEYWORD_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_KEYWORD.GALLERY_KEYWORD_ID";

		public static final String GALLERY_ID_FIELD_NAME = "GALLERY_ID";
		public static final boolean GALLERY_ID_NULLABLE = false;
		public static final String GALLERY_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY.GALLERY_ID";

		public static final String KEYWORD_ID_FIELD_NAME = "KEYWORD_ID";
		public static final boolean KEYWORD_ID_NULLABLE = false;
		public static final String KEYWORD_ID_ROOT_PRIMARY_KEY = "DCM_KEYWORD.KEYWORD_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_MEDIA";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_MEDIA";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String GALLERY_ID_FIELD_NAME = "GALLERY_ID";
		public static final boolean GALLERY_ID_NULLABLE = false;
		public static final String GALLERY_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY.GALLERY_ID";

		public static final String MEDIA_NAME_FIELD_NAME = "MEDIA_NAME";
		public static final int MEDIA_NAME_LENGTH = 100;
		public static final boolean MEDIA_NAME_NULLABLE = true;

		public static final String MEDIA_DESCRIPTION_FIELD_NAME = "MEDIA_DESCRIPTION";
		public static final int MEDIA_DESCRIPTION_LENGTH = 100;
		public static final boolean MEDIA_DESCRIPTION_NULLABLE = true;

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String THUMBNAIL_IMAGE_ID_FIELD_NAME = "THUMBNAIL_IMAGE_ID";
		public static final boolean THUMBNAIL_IMAGE_ID_NULLABLE = false;
		public static final String THUMBNAIL_IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String VISIBLE_FIELD_NAME = "VISIBLE";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String IS_MAIN_MEDIA_FIELD_NAME = "IS_MAIN_MEDIA";
		public static final boolean IS_MAIN_MEDIA_NULLABLE = false;

		public static final String IS_DOWNLOAD_ALLOWED_FIELD_NAME = "IS_DOWNLOAD_ALLOWED";
		public static final boolean IS_DOWNLOAD_ALLOWED_NULLABLE = false;

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_KEYWORD_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_MEDIA_KEYWORD";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_MEDIA_KEYWORD";

		public static final String GALLERY_MEDIA_KEYWORD_ID_FIELD_NAME = "GALLERY_MEDIA_KEYWORD_ID";
		public static final boolean GALLERY_MEDIA_KEYWORD_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_KEYWORD_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA_KEYWORD.GALLERY_MEDIA_KEYWORD_ID";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String KEYWORD_ID_FIELD_NAME = "KEYWORD_ID";
		public static final boolean KEYWORD_ID_NULLABLE = false;
		public static final String KEYWORD_ID_ROOT_PRIMARY_KEY = "DCM_KEYWORD.KEYWORD_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_LIKE_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_MEDIA_LIKE";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_MEDIA_LIKE";

		public static final String GALLERY_MEDIA_LIKE_ID_FIELD_NAME = "GALLERY_MEDIA_LIKE_ID";
		public static final boolean GALLERY_MEDIA_LIKE_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_LIKE_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA_LIKE.GALLERY_MEDIA_LIKE_ID";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ARTICLE_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_MEDIA_ARTICLE";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_MEDIA_ARTICLE";

		public static final String GALLERY_MEDIA_ARTICLE_ID_FIELD_NAME = "GALLERY_MEDIA_ARTICLE_ID";
		public static final boolean GALLERY_MEDIA_ARTICLE_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA_ARTICLE.GALLERY_MEDIA_ARTICLE_ID";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GM_SEARCH_INDEX_ENTITY {

		public static final String ENTITY_NAME = "DCM_GM_SEARCH_INDEX";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String MEDIA_NAME_FIELD_NAME = "MEDIA_NAME";
		public static final int MEDIA_NAME_LENGTH = 100;
		public static final boolean MEDIA_NAME_NULLABLE = true;

		public static final String MEDIA_DESCRIPTION_FIELD_NAME = "MEDIA_DESCRIPTION";
		public static final int MEDIA_DESCRIPTION_LENGTH = 100;
		public static final boolean MEDIA_DESCRIPTION_NULLABLE = true;

		public static final String KEYWORDS_FIELD_NAME = "KEYWORDS";
		public static final int KEYWORDS_LENGTH = 200;
		public static final boolean KEYWORDS_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_MEDIA_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String GALLERY_MEDIA_ID_FIELD_NAME = "GALLERY_MEDIA_ID";
		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;
		public static final String GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA.GALLERY_MEDIA_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_IMAGE_ENTITY {

		public static final String ENTITY_NAME = "DCM_ARTICLE_IMAGE";

		public static final String SEQUENCE_NAME = "S_DCM_ARTICLE_IMAGE";

		public static final String ARTICLE_IMAGE_ID_FIELD_NAME = "ARTICLE_IMAGE_ID";
		public static final boolean ARTICLE_IMAGE_ID_NULLABLE = false;
		public static final String ARTICLE_IMAGE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE_IMAGE.ARTICLE_IMAGE_ID";

		public static final String ARTICLE_ID_FIELD_NAME = "ARTICLE_ID";
		public static final boolean ARTICLE_ID_NULLABLE = false;
		public static final String ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_ARTICLE.ARTICLE_ID";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";
		public static final boolean IMAGE_ID_NULLABLE = false;
		public static final String IMAGE_ID_ROOT_PRIMARY_KEY = "DRE_IMAGE.IMAGE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String GALLERY_ID_FIELD_NAME = "GALLERY_ID";
		public static final boolean GALLERY_ID_NULLABLE = false;
		public static final String GALLERY_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY.GALLERY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GMA_ACTIVITY_ENTITY {

		public static final String ENTITY_NAME = "DCM_GMA_ACTIVITY";

		public static final String ACTIVITY_ID_FIELD_NAME = "ACTIVITY_ID";
		public static final boolean ACTIVITY_ID_NULLABLE = false;
		public static final String ACTIVITY_ID_ROOT_PRIMARY_KEY = "DCM_ACTIVITY.ACTIVITY_ID";

		public static final String GALLERY_MEDIA_ARTICLE_ID_FIELD_NAME = "GALLERY_MEDIA_ARTICLE_ID";
		public static final boolean GALLERY_MEDIA_ARTICLE_ID_NULLABLE = true;
		public static final String GALLERY_MEDIA_ARTICLE_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_MEDIA_ARTICLE.GALLERY_MEDIA_ARTICLE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_SETTING_ENTITY {

		public static final String ENTITY_NAME = "DCM_GALLERY_SETTING";

		public static final String SEQUENCE_NAME = "S_DCM_GALLERY_SETTING";

		public static final String GALLERY_SETTING_ID_FIELD_NAME = "GALLERY_SETTING_ID";
		public static final boolean GALLERY_SETTING_ID_NULLABLE = false;
		public static final String GALLERY_SETTING_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY_SETTING.GALLERY_SETTING_ID";

		public static final String GALLERY_ID_FIELD_NAME = "GALLERY_ID";
		public static final boolean GALLERY_ID_NULLABLE = false;
		public static final String GALLERY_ID_ROOT_PRIMARY_KEY = "DCM_GALLERY.GALLERY_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";
		public static final boolean MEMBER_ID_NULLABLE = false;
		public static final String MEMBER_ID_ROOT_PRIMARY_KEY = "DCM_MEMBER.MEMBER_ID";

		public static final String IS_FAVOURITE_FIELD_NAME = "IS_FAVOURITE";
		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "DSC_PRIZE_DOCUMENT";

		public static final String SEQUENCE_NAME = "S_DSC_PRIZE_DOCUMENT";

		public static final String PRIZE_DOCUMENT_ID_FIELD_NAME = "PRIZE_DOCUMENT_ID";
		public static final boolean PRIZE_DOCUMENT_ID_NULLABLE = false;
		public static final String PRIZE_DOCUMENT_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE_DOCUMENT.PRIZE_DOCUMENT_ID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";
		public static final boolean PRIZE_ID_NULLABLE = false;
		public static final String PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE.PRIZE_ID";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "DRE_DOCUMENT.DOCUMENT_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_ENTITY {

		public static final String ENTITY_NAME = "DSY_EMAIL";

		public static final String SEQUENCE_NAME = "S_DSY_EMAIL";

		public static final String EMAIL_ID_FIELD_NAME = "EMAIL_ID";
		public static final boolean EMAIL_ID_NULLABLE = false;
		public static final String EMAIL_ID_ROOT_PRIMARY_KEY = "DSY_EMAIL.EMAIL_ID";

		public static final String EMAIL_FROM_FIELD_NAME = "EMAIL_FROM";
		public static final int EMAIL_FROM_LENGTH = 1000;
		public static final boolean EMAIL_FROM_NULLABLE = false;

		public static final String EMAIL_TO_FIELD_NAME = "EMAIL_TO";
		public static final int EMAIL_TO_LENGTH = 1000;
		public static final boolean EMAIL_TO_NULLABLE = true;

		public static final String EMAIL_CC_FIELD_NAME = "EMAIL_CC";
		public static final int EMAIL_CC_LENGTH = 1000;
		public static final boolean EMAIL_CC_NULLABLE = true;

		public static final String EMAIL_BCC_FIELD_NAME = "EMAIL_BCC";
		public static final int EMAIL_BCC_LENGTH = 1000;
		public static final boolean EMAIL_BCC_NULLABLE = true;

		public static final String SUBJECT_FIELD_NAME = "SUBJECT";
		public static final int SUBJECT_LENGTH = 300;
		public static final boolean SUBJECT_NULLABLE = false;

		public static final String BODY_FIELD_NAME = "BODY";
		public static final boolean BODY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_NOTIFICATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_PRIZE_NOTIFICATION";

		public static final String SEQUENCE_NAME = "S_DSC_PRIZE_NOTIFICATION";

		public static final String PRIZE_NOTIFICATION_ID_FIELD_NAME = "PRIZE_NOTIFICATION_ID";
		public static final boolean PRIZE_NOTIFICATION_ID_NULLABLE = false;
		public static final String PRIZE_NOTIFICATION_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE_NOTIFICATION.PRIZE_NOTIFICATION_ID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";
		public static final boolean PRIZE_ID_NULLABLE = false;
		public static final String PRIZE_ID_ROOT_PRIMARY_KEY = "DSC_PRIZE.PRIZE_ID";

		public static final String EMAIL_NOTIFICATION_TYPE_FIELD_NAME = "EMAIL_NOTIFICATION_TYPE";
		public static final int EMAIL_NOTIFICATION_TYPE_LENGTH = 1;
		public static final boolean EMAIL_NOTIFICATION_TYPE_NULLABLE = false;

		public static final String EMAIL_ID_FIELD_NAME = "EMAIL_ID";
		public static final boolean EMAIL_ID_NULLABLE = false;
		public static final String EMAIL_ID_ROOT_PRIMARY_KEY = "DSY_EMAIL.EMAIL_ID";

		public static final String SENT_BY_FIELD_NAME = "SENT_BY";
		public static final boolean SENT_BY_NULLABLE = false;
		public static final String SENT_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String SENT_AT_FIELD_NAME = "SENT_AT";
		public static final boolean SENT_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_DISTRICT_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_DISTRICT";

		public static final String SEQUENCE_NAME = "S_DSY_USER_DISTRICT";

		public static final String USER_DISTRICT_ID_FIELD_NAME = "USER_DISTRICT_ID";
		public static final boolean USER_DISTRICT_ID_NULLABLE = false;
		public static final String USER_DISTRICT_ID_ROOT_PRIMARY_KEY = "DSY_USER_DISTRICT.USER_DISTRICT_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";
		public static final boolean DISTRICT_ID_NULLABLE = false;
		public static final String DISTRICT_ID_ROOT_PRIMARY_KEY = "DSY_DISTRICT.DISTRICT_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_REGION_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_REGION";

		public static final String SEQUENCE_NAME = "S_DSY_USER_REGION";

		public static final String USER_REGION_ID_FIELD_NAME = "USER_REGION_ID";
		public static final boolean USER_REGION_ID_NULLABLE = false;
		public static final String USER_REGION_ID_ROOT_PRIMARY_KEY = "DSY_USER_REGION.USER_REGION_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "DSY_REGION.REGION_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ACCOUNT_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_ACCOUNT_GROUP";

		public static final String SEQUENCE_NAME = "S_DSY_USER_ACCOUNT_GROUP";

		public static final String USER_ACCOUNT_GROUP_ID_FIELD_NAME = "USER_ACCOUNT_GROUP_ID";
		public static final boolean USER_ACCOUNT_GROUP_ID_NULLABLE = false;
		public static final String USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP.USER_ACCOUNT_GROUP_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME = "USER_ACCOUNT_GROUP_NUMBER";
		public static final int USER_ACCOUNT_GROUP_NUMBER_LENGTH = 30;
		public static final boolean USER_ACCOUNT_GROUP_NUMBER_NULLABLE = false;

		public static final String PARENT_USER_ACCOUNT_GROUP_ID_FIELD_NAME = "PARENT_USER_ACCOUNT_GROUP_ID";
		public static final boolean PARENT_USER_ACCOUNT_GROUP_ID_NULLABLE = true;
		public static final String PARENT_USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP.USER_ACCOUNT_GROUP_ID";

		public static final String CREATED_BY_FIELD_NAME = "CREATED_BY";
		public static final boolean CREATED_BY_NULLABLE = false;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String MASTER_UA_GROUP_ITEM_ID_FIELD_NAME = "MASTER_UA_GROUP_ITEM_ID";
		public static final boolean MASTER_UA_GROUP_ITEM_ID_NULLABLE = true;
		public static final String MASTER_UA_GROUP_ITEM_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP_ITEM.USER_ACCOUNT_GROUP_ITEM_ID";

		public static final String SLAVE_UA_GROUP_ITEM_ID_FIELD_NAME = "SLAVE_UA_GROUP_ITEM_ID";
		public static final boolean SLAVE_UA_GROUP_ITEM_ID_NULLABLE = true;
		public static final String SLAVE_UA_GROUP_ITEM_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP_ITEM.USER_ACCOUNT_GROUP_ITEM_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_ACCOUNT_GROUP_ITEM";

		public static final String SEQUENCE_NAME = "S_DSY_USER_ACCOUNT_GROUP_ITEM";

		public static final String USER_ACCOUNT_GROUP_ITEM_ID_FIELD_NAME = "USER_ACCOUNT_GROUP_ITEM_ID";
		public static final boolean USER_ACCOUNT_GROUP_ITEM_ID_NULLABLE = false;
		public static final String USER_ACCOUNT_GROUP_ITEM_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP_ITEM.USER_ACCOUNT_GROUP_ITEM_ID";

		public static final String USER_ACCOUNT_GROUP_ID_FIELD_NAME = "USER_ACCOUNT_GROUP_ID";
		public static final boolean USER_ACCOUNT_GROUP_ID_NULLABLE = false;
		public static final String USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY = "DSY_USER_ACCOUNT_GROUP.USER_ACCOUNT_GROUP_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_DEPARTMENT_ENTITY {

		public static final String ENTITY_NAME = "LSY_DEPARTMENT";

		public static final String SEQUENCE_NAME = "S_LSY_DEPARTMENT";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";
		public static final boolean DEPARTMENT_ID_NULLABLE = false;
		public static final String DEPARTMENT_ID_ROOT_PRIMARY_KEY = "LSY_DEPARTMENT.DEPARTMENT_ID";

		public static final String DEPARTMENT_CODE_FIELD_NAME = "DEPARTMENT_CODE";
		public static final int DEPARTMENT_CODE_LENGTH = 30;
		public static final boolean DEPARTMENT_CODE_NULLABLE = false;

		public static final String DEPARTMENT_NAME_FIELD_NAME = "DEPARTMENT_NAME";
		public static final int DEPARTMENT_NAME_LENGTH = 50;
		public static final boolean DEPARTMENT_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_FORCE_VALIDATION_ENTITY {

		public static final String ENTITY_NAME = "DSC_SALE_FORCE_VALIDATION";

		public static final String SEQUENCE_NAME = "S_DSC_SALE_FORCE_VALIDATION";

		public static final String SALE_FORCE_VALIDATION_ID_FIELD_NAME = "SALE_FORCE_VALIDATION_ID";
		public static final boolean SALE_FORCE_VALIDATION_ID_NULLABLE = false;
		public static final String SALE_FORCE_VALIDATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_FORCE_VALIDATION.SALE_FORCE_VALIDATION_ID";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";
		public static final boolean SALE_REGISTRATION_ID_NULLABLE = false;
		public static final String SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY = "DSC_SALE_REGISTRATION.SALE_REGISTRATION_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";
		public static final boolean COMPETITION_ID_NULLABLE = false;
		public static final String COMPETITION_ID_ROOT_PRIMARY_KEY = "DSC_SALES_COMPETITION.COMPETITION_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 500;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String CREATED_BY_FIELD_NAME = "CREATED_BY";
		public static final boolean CREATED_BY_NULLABLE = false;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = false;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SPINNING_WHEEL_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "DSC_SPINNING_WHEEL_PERIOD";

		public static final String LOTTERY_PERIOD_ID_FIELD_NAME = "LOTTERY_PERIOD_ID";
		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;
		public static final String LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY = "DSC_LOTTERY_PERIOD.LOTTERY_PERIOD_ID";

		public static final String SPINNING_WHEEL_PERIOD_STATE_FIELD_NAME = "SPINNING_WHEEL_PERIOD_STATE";
		public static final int SPINNING_WHEEL_PERIOD_STATE_LENGTH = 1;
		public static final boolean SPINNING_WHEEL_PERIOD_STATE_NULLABLE = false;

		public static final String SPINNING_WHEEL_THEME_FIELD_NAME = "SPINNING_WHEEL_THEME";
		public static final int SPINNING_WHEEL_THEME_LENGTH = 1;
		public static final boolean SPINNING_WHEEL_THEME_NULLABLE = false;

		public static final String COINS_PER_ATTEMPT_FIELD_NAME = "COINS_PER_ATTEMPT";
		public static final boolean COINS_PER_ATTEMPT_NULLABLE = false;

		public static final String EXTRA_COINS_PER_EXTRA_ATTEMPT_FIELD_NAME = "EXTRA_COINS_PER_EXTRA_ATTEMPT";
		public static final boolean EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE = false;

		public static final String MINIMAL_COINS_FOR_WIN_FIELD_NAME = "MINIMAL_COINS_FOR_WIN";
		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final String MINIMAL_NO_WINNING_DRAWS_FIELD_NAME = "MINIMAL_NO_WINNING_DRAWS";
		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final String MAXIMAL_DRAWS_PER_DAY_FIELD_NAME = "MAXIMAL_DRAWS_PER_DAY";
		public static final boolean MAXIMAL_DRAWS_PER_DAY_NULLABLE = true;

		public static final String MAXIMAL_WON_PRIZES_FIELD_NAME = "MAXIMAL_WON_PRIZES";
		public static final boolean MAXIMAL_WON_PRIZES_NULLABLE = true;

		public static final String TOP_LINE_FIELD_NAME = "TOP_LINE";
		public static final int TOP_LINE_LENGTH = 100;
		public static final boolean TOP_LINE_NULLABLE = true;

		public static final String TITLE_FIELD_NAME = "TITLE";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final String SUBTITLE_FIELD_NAME = "SUBTITLE";
		public static final int SUBTITLE_LENGTH = 100;
		public static final boolean SUBTITLE_NULLABLE = true;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class V_ESR_GS_DEALER_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_DEALER";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String DEALER_NAME_FIELD_NAME = "DEALER_NAME";

		public static final String DEALER_SHORT_NAME_FIELD_NAME = "DEALER_SHORT_NAME";

		public static final String PARENT_DEALER_ID_FIELD_NAME = "PARENT_DEALER_ID";

		public static final String STREET_FIELD_NAME = "STREET";

		public static final String CITY_FIELD_NAME = "CITY";

		public static final String ZIP_FIELD_NAME = "ZIP";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";

		public static final String REGION_CODE_FIELD_NAME = "REGION_CODE";

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";

		public static final String DISTRICT_CODE_FIELD_NAME = "DISTRICT_CODE";

		public static final String DISTRICT_NAME_FIELD_NAME = "DISTRICT_NAME";

		public static final String IS_A_DEALER_FIELD_NAME = "IS_A_DEALER";

		public static final String IS_SERVICE_DEALER_FIELD_NAME = "IS_SERVICE_DEALER";

		public static final String IS_MAJOR_CUSTOMER_DEALER_FIELD_NAME = "IS_MAJOR_CUSTOMER_DEALER";

	}

	public static final class V_ESR_GS_DEALER_SALES_TARGET_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_DEALER_SALES_TARGET";

		public static final String DEALER_SALES_TARGET_ID_FIELD_NAME = "DEALER_SALES_TARGET_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String SALE_BRAND_FIELD_NAME = "SALE_BRAND";

		public static final String ANNUAL_SALES_TARGET_FIELD_NAME = "ANNUAL_SALES_TARGET";

	}

	public static final class V_ESR_GS_CAR_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_CAR";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String CAR_MODEL_EQUIPMENT_FIELD_NAME = "CAR_MODEL_EQUIPMENT";

		public static final String CAR_FUEL_TYPE_FIELD_NAME = "CAR_FUEL_TYPE";

		public static final String CAR_PR_CODES_FIELD_NAME = "CAR_PR_CODES";

		public static final String CAR_ACTION_CODES_FIELD_NAME = "CAR_ACTION_CODES";

		public static final String IS_CAR_DELIVERED_DIRECTLY_FIELD_NAME = "IS_CAR_DELIVERED_DIRECTLY";

		public static final String CUSTOMER_NAME1_FIELD_NAME = "CUSTOMER_NAME1";

		public static final String CUSTOMER_NAME2_FIELD_NAME = "CUSTOMER_NAME2";

		public static final String CUSTOMER_CATEGORY_FIELD_NAME = "CUSTOMER_CATEGORY";

		public static final String WHOLESALE_CONTRACT_NUMBER_FIELD_NAME = "WHOLESALE_CONTRACT_NUMBER";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String SALESMAN_NUMBER_FIELD_NAME = "SALESMAN_NUMBER";

		public static final String SELLING_DATE_FIELD_NAME = "SELLING_DATE";

		public static final String CUST_SALE_REPORTING_DATE_FIELD_NAME = "CUST_SALE_REPORTING_DATE";

		public static final String SALE_REPORTING_DATE_FIELD_NAME = "SALE_REPORTING_DATE";

		public static final String FIRST_REGISTRATION_DATE_FIELD_NAME = "FIRST_REGISTRATION_DATE";

		public static final String INVOICE_UPE_FIELD_NAME = "INVOICE_UPE";

		public static final String CATALOG_UPE_FIELD_NAME = "CATALOG_UPE";

		public static final String IS_USED_CAR_FIELD_NAME = "IS_USED_CAR";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";

	}

	public static final class V_ESR_DWH_DEALER_KPI_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_DEALER_KPI";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String DEALER_KPI_TYPE_FIELD_NAME = "DEALER_KPI_TYPE";

		public static final String WAVE_START_DATE_FIELD_NAME = "WAVE_START_DATE";

		public static final String WAVE_END_DATE_FIELD_NAME = "WAVE_END_DATE";

		public static final String WAVE_MONTH_FIELD_NAME = "WAVE_MONTH";

		public static final String WAVE_QUARTER_FIELD_NAME = "WAVE_QUARTER";

		public static final String WAVE_DESCRIPTION_FIELD_NAME = "WAVE_DESCRIPTION";

		public static final String RESULT_INPUT_DATE_FIELD_NAME = "RESULT_INPUT_DATE";

		public static final String ROLLING_MONTHS_FIELD_NAME = "ROLLING_MONTHS";

		public static final String RESPONDENT_COUNT_FIELD_NAME = "RESPONDENT_COUNT";

		public static final String REFERENCE_VALUE_FIELD_NAME = "REFERENCE_VALUE";

	}

	public static final class V_ESR_DWH_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_USER_ROLE";

		public static final String PORTAL_USER_ID_FIELD_NAME = "PORTAL_USER_ID";

		public static final String USER_ROLE_CODE_FIELD_NAME = "USER_ROLE_CODE";

	}

	public static final class V_ESR_DWH_USER_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_USER";

		public static final String PORTAL_USER_ID_FIELD_NAME = "PORTAL_USER_ID";

		public static final String USER_SESSION_ID_FIELD_NAME = "USER_SESSION_ID";

		public static final String LOGIN_NAME_FIELD_NAME = "LOGIN_NAME";

		public static final String FIRST_NAME_FIELD_NAME = "FIRST_NAME";

		public static final String LAST_NAME_FIELD_NAME = "LAST_NAME";

		public static final String SALUTATION_TYPE_FIELD_NAME = "SALUTATION_TYPE";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String SALESMAN_NUMBER_FIELD_NAME = "SALESMAN_NUMBER";

		public static final String REGION_CODES_FIELD_NAME = "REGION_CODES";

		public static final String DISTRICT_CODES_FIELD_NAME = "DISTRICT_CODES";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

	}

	public static final class V_ESR_GS_CAR_BONUS_APPLICATION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_CAR_BONUS_APPLICATION";

		public static final String APPLICATION_NUMBER_FIELD_NAME = "APPLICATION_NUMBER";

		public static final String APPLICATION_STATE_FIELD_NAME = "APPLICATION_STATE";

		public static final String ACTION_CODE_FIELD_NAME = "ACTION_CODE";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String IS_EA189_FIELD_NAME = "IS_EA189";

	}

	public static final class V_ESR_GS_DEALER_GROUP_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_DEALER_GROUP";

		public static final String DEALER_GROUP_ID_FIELD_NAME = "DEALER_GROUP_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

	}

	public static final class V_SALESMAN_RANKING_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_SALESMAN_RANKING_FOR_GRID";

		public static final String POSITION_FIELD_NAME = "POSITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";

		public static final String COMPETITION_NAME_FIELD_NAME = "COMPETITION_NAME";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";

		public static final String SALESMAN_GROUP_NAME_FIELD_NAME = "SALESMAN_GROUP_NAME";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";

		public static final String PORTAL_USER_ID_FIELD_NAME = "PORTAL_USER_ID";

		public static final String FIRST_NAME_FIELD_NAME = "FIRST_NAME";

		public static final String LAST_NAME_FIELD_NAME = "LAST_NAME";

		public static final String USER_STATE_FIELD_NAME = "USER_STATE";

		public static final String SALESMAN_STATUS_FIELD_NAME = "SALESMAN_STATUS";

		public static final String IS_AGREEMENT_ACCEPTED_FIELD_NAME = "IS_AGREEMENT_ACCEPTED";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String DEALER_NAME_FIELD_NAME = "DEALER_NAME";

		public static final String DEALER_STREET_FIELD_NAME = "DEALER_STREET";

		public static final String DEALER_CITY_FIELD_NAME = "DEALER_CITY";

		public static final String DEALER_ZIP_FIELD_NAME = "DEALER_ZIP";

		public static final String IS_A_DEALER_FIELD_NAME = "IS_A_DEALER";

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";

		public static final String DISTRICT_NAME_FIELD_NAME = "DISTRICT_NAME";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";

		public static final String SALES_COUNT_FIELD_NAME = "SALES_COUNT";

		public static final String SALES_POINTS_FIELD_NAME = "SALES_POINTS";

		public static final String SALES_COINS_FIELD_NAME = "SALES_COINS";

		public static final String TOTAL_UPE_FIELD_NAME = "TOTAL_UPE";

		public static final String TROPHY_POINTS_FIELD_NAME = "TROPHY_POINTS";

		public static final String TROPHY_COINS_FIELD_NAME = "TROPHY_COINS";

		public static final String TOTAL_POINTS_FIELD_NAME = "TOTAL_POINTS";

		public static final String TOTAL_COINS_FIELD_NAME = "TOTAL_COINS";

	}

	public static final class V_DISTRICT_RANKING_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_DISTRICT_RANKING_FOR_GRID";

		public static final String POSITION_FIELD_NAME = "POSITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";

		public static final String COMPETITION_NAME_FIELD_NAME = "COMPETITION_NAME";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";

		public static final String SALESMAN_GROUP_NAME_FIELD_NAME = "SALESMAN_GROUP_NAME";

		public static final String DISTRICT_ID_FIELD_NAME = "DISTRICT_ID";

		public static final String DISTRICT_NAME_FIELD_NAME = "DISTRICT_NAME";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";

		public static final String SALESMAN_COUNT_FIELD_NAME = "SALESMAN_COUNT";

		public static final String SALES_COUNT_FIELD_NAME = "SALES_COUNT";

		public static final String SALES_POINTS_FIELD_NAME = "SALES_POINTS";

		public static final String SALES_COINS_FIELD_NAME = "SALES_COINS";

		public static final String TOTAL_UPE_FIELD_NAME = "TOTAL_UPE";

		public static final String TROPHY_POINTS_FIELD_NAME = "TROPHY_POINTS";

		public static final String TROPHY_COINS_FIELD_NAME = "TROPHY_COINS";

		public static final String TOTAL_POINTS_FIELD_NAME = "TOTAL_POINTS";

		public static final String TOTAL_COINS_FIELD_NAME = "TOTAL_COINS";

	}

	public static final class V_REGION_RANKING_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_REGION_RANKING_FOR_GRID";

		public static final String POSITION_FIELD_NAME = "POSITION";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";

		public static final String COMPETITION_NAME_FIELD_NAME = "COMPETITION_NAME";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";

		public static final String SALESMAN_GROUP_DEF_ID_FIELD_NAME = "SALESMAN_GROUP_DEF_ID";

		public static final String SALESMAN_GROUP_NAME_FIELD_NAME = "SALESMAN_GROUP_NAME";

		public static final String REGION_ID_FIELD_NAME = "REGION_ID";

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";

		public static final String SALESMAN_COUNT_FIELD_NAME = "SALESMAN_COUNT";

		public static final String SALES_COUNT_FIELD_NAME = "SALES_COUNT";

		public static final String SALES_POINTS_FIELD_NAME = "SALES_POINTS";

		public static final String SALES_COINS_FIELD_NAME = "SALES_COINS";

		public static final String TOTAL_UPE_FIELD_NAME = "TOTAL_UPE";

		public static final String TROPHY_POINTS_FIELD_NAME = "TROPHY_POINTS";

		public static final String TROPHY_COINS_FIELD_NAME = "TROPHY_COINS";

		public static final String TOTAL_POINTS_FIELD_NAME = "TOTAL_POINTS";

		public static final String TOTAL_COINS_FIELD_NAME = "TOTAL_COINS";

	}

	public static final class V_SALE_REGISTRATION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_SALE_REGISTRATION_FOR_GRID";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String CAR_TYPE_FIELD_NAME = "CAR_TYPE";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String REGISTRATION_DATE_FIELD_NAME = "REGISTRATION_DATE";

		public static final String REGISTRATION_STATE_FIELD_NAME = "REGISTRATION_STATE";

		public static final String CUSTOMER_NAME_FIELD_NAME = "CUSTOMER_NAME";

		public static final String CUSTOMER_CATEGORY_FIELD_NAME = "CUSTOMER_CATEGORY";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String SELLING_DATE_FIELD_NAME = "SELLING_DATE";

		public static final String SALE_REPORTING_DATE_FIELD_NAME = "SALE_REPORTING_DATE";

		public static final String UPE_FIELD_NAME = "UPE";

	}

	public static final class V_COMP_SALE_REGISTR_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_COMP_SALE_REGISTR_FOR_GRID";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String COMPETITION_ID_FIELD_NAME = "COMPETITION_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String CAR_TYPE_FIELD_NAME = "CAR_TYPE";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String REGISTRATION_DATE_FIELD_NAME = "REGISTRATION_DATE";

		public static final String REGISTRATION_STATE_FIELD_NAME = "REGISTRATION_STATE";

		public static final String CUSTOMER_NAME_FIELD_NAME = "CUSTOMER_NAME";

		public static final String CUSTOMER_CATEGORY_FIELD_NAME = "CUSTOMER_CATEGORY";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String SELLING_DATE_FIELD_NAME = "SELLING_DATE";

		public static final String SALE_REPORTING_DATE_FIELD_NAME = "SALE_REPORTING_DATE";

		public static final String UPE_FIELD_NAME = "UPE";

		public static final String POINTS_FIELD_NAME = "POINTS";

		public static final String COINS_FIELD_NAME = "COINS";

	}

	public static final class V_USER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_USER_FOR_GRID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String USER_STATE_FIELD_NAME = "USER_STATE";

		public static final String DISPLAY_NAME_FIELD_NAME = "DISPLAY_NAME";

		public static final String SALESMAN_NUMBER_FIELD_NAME = "SALESMAN_NUMBER";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String DISTRICT_NAME_FIELD_NAME = "DISTRICT_NAME";

		public static final String REGION_NAME_FIELD_NAME = "REGION_NAME";

		public static final String REGISTATION_DATE_FIELD_NAME = "REGISTATION_DATE";

		public static final String LAST_LOGIN_DATE_FIELD_NAME = "LAST_LOGIN_DATE";

	}

	public static final class V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_COMMUNITY_HIGHLIGHT_FOR_GRID";

		public static final String COMMUNITY_HIGHLIGHT_ID_FIELD_NAME = "COMMUNITY_HIGHLIGHT_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String TITLE_FIELD_NAME = "TITLE";

		public static final String TEXT_FIELD_NAME = "TEXT";

		public static final String IMAGE_ID_FIELD_NAME = "IMAGE_ID";

		public static final String LINK_URL_FIELD_NAME = "LINK_URL";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";

	}

	public static final class V_NEW_PRIZE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_NEW_PRIZE_FOR_GRID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";

		public static final String PRIZE_AVAILABLE_YEAR_FIELD_NAME = "PRIZE_AVAILABLE_YEAR";

		public static final String PRICE_FIELD_NAME = "PRICE";

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";

		public static final String TOTAL_PRICE_FIELD_NAME = "TOTAL_PRICE";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String WON_AT_FIELD_NAME = "WON_AT";

		public static final String REFUSAL_DEADLINE_FIELD_NAME = "REFUSAL_DEADLINE";

	}

	public static final class V_ACCEPTED_PRIZE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_ACCEPTED_PRIZE_FOR_GRID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";

		public static final String PRIZE_AVAILABLE_YEAR_FIELD_NAME = "PRIZE_AVAILABLE_YEAR";

		public static final String PRICE_FIELD_NAME = "PRICE";

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";

		public static final String TOTAL_PRICE_FIELD_NAME = "TOTAL_PRICE";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String WON_AT_FIELD_NAME = "WON_AT";

		public static final String ACCEPTED_BY_USER_NAME_FIELD_NAME = "ACCEPTED_BY_USER_NAME";

		public static final String ACCEPTED_AT_FIELD_NAME = "ACCEPTED_AT";

		public static final String IS_TAX_PAID_BY_SEAT_FIELD_NAME = "IS_TAX_PAID_BY_SEAT";

	}

	public static final class V_REFUSED_PRIZE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_REFUSED_PRIZE_FOR_GRID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";

		public static final String PRIZE_AVAILABLE_YEAR_FIELD_NAME = "PRIZE_AVAILABLE_YEAR";

		public static final String PRICE_FIELD_NAME = "PRICE";

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";

		public static final String TOTAL_PRICE_FIELD_NAME = "TOTAL_PRICE";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String WON_AT_FIELD_NAME = "WON_AT";

		public static final String REFUSED_BY_USER_NAME_FIELD_NAME = "REFUSED_BY_USER_NAME";

		public static final String REFUSED_AT_FIELD_NAME = "REFUSED_AT";

	}

	public static final class V_PRIZE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_PRIZE_FOR_GRID";

		public static final String PRIZE_ID_FIELD_NAME = "PRIZE_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PRIZE_NAME_FIELD_NAME = "PRIZE_NAME";

		public static final String PRIZE_AVAILABLE_AT_FIELD_NAME = "PRIZE_AVAILABLE_AT";

		public static final String PRIZE_AVAILABLE_YEAR_FIELD_NAME = "PRIZE_AVAILABLE_YEAR";

		public static final String PRICE_FIELD_NAME = "PRICE";

		public static final String PRIZE_COUNT_FIELD_NAME = "PRIZE_COUNT";

		public static final String TOTAL_PRICE_FIELD_NAME = "TOTAL_PRICE";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String REFUSAL_DEADLINE_FIELD_NAME = "REFUSAL_DEADLINE";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String MEMBER_ID_FIELD_NAME = "MEMBER_ID";

		public static final String WON_BY_USER_NAME_FIELD_NAME = "WON_BY_USER_NAME";

		public static final String WON_AT_FIELD_NAME = "WON_AT";

		public static final String ACCEPTED_BY_USER_NAME_FIELD_NAME = "ACCEPTED_BY_USER_NAME";

		public static final String ACCEPTED_AT_FIELD_NAME = "ACCEPTED_AT";

		public static final String REFUSED_BY_USER_NAME_FIELD_NAME = "REFUSED_BY_USER_NAME";

		public static final String REFUSED_AT_FIELD_NAME = "REFUSED_AT";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";

		public static final String IS_DOCUMENT_ATTACHED_FIELD_NAME = "IS_DOCUMENT_ATTACHED";

	}

	public static final class V_USER_ACCOUNT_GROUP_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_USER_ACCOUNT_GROUP_FOR_GRID";

		public static final String USER_ACCOUNT_GROUP_ID_FIELD_NAME = "USER_ACCOUNT_GROUP_ID";

		public static final String DEPARTMENT_ID_FIELD_NAME = "DEPARTMENT_ID";

		public static final String USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME = "USER_ACCOUNT_GROUP_NUMBER";

		public static final String PARENT_USER_ACCOUNT_GROUP_ID_FIELD_NAME = "PARENT_USER_ACCOUNT_GROUP_ID";

		public static final String MASTER_USER_ID_FIELD_NAME = "MASTER_USER_ID";

		public static final String MASTER_USER_NAME_FIELD_NAME = "MASTER_USER_NAME";

		public static final String SLAVE_USER_ID_FIELD_NAME = "SLAVE_USER_ID";

		public static final String SLAVE_USER_NAME_FIELD_NAME = "SLAVE_USER_NAME";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

	}

	public static final class V_ENH_TROPHY_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "V_ENH_TROPHY_SALE_EVALUATION";

		public static final String TROPHY_SALE_EVALUATION_ID_FIELD_NAME = "TROPHY_SALE_EVALUATION_ID";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String MASTER_SALESMAN_ID_FIELD_NAME = "MASTER_SALESMAN_ID";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String REGISTRATION_DATE_FIELD_NAME = "REGISTRATION_DATE";

		public static final String POINTS_FIELD_NAME = "POINTS";

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";

		public static final String COINS_FIELD_NAME = "COINS";

		public static final String TROPHY_SALE_EVALUATION_STATE_FIELD_NAME = "TROPHY_SALE_EVALUATION_STATE";

	}

	public static final class V_ENHANCED_SALE_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "V_ENHANCED_SALE_EVALUATION";

		public static final String SALE_EVALUATION_ID_FIELD_NAME = "SALE_EVALUATION_ID";

		public static final String SALE_EVALUATION_GROUP_ID_FIELD_NAME = "SALE_EVALUATION_GROUP_ID";

		public static final String SALE_REGISTRATION_ID_FIELD_NAME = "SALE_REGISTRATION_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String MASTER_SALESMAN_ID_FIELD_NAME = "MASTER_SALESMAN_ID";

		public static final String POINTS_FIELD_NAME = "POINTS";

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";

		public static final String COINS_FIELD_NAME = "COINS";

		public static final String UPE_FIELD_NAME = "UPE";

		public static final String CANCELED_FIELD_NAME = "CANCELED";

		public static final String CANCEL_DESCRIPTION_FIELD_NAME = "CANCEL_DESCRIPTION";

	}

	public static final class V_ENHANCED_TROPHY_EVALUATION_ENTITY {

		public static final String ENTITY_NAME = "V_ENHANCED_TROPHY_EVALUATION";

		public static final String TROPHY_EVALUATION_ID_FIELD_NAME = "TROPHY_EVALUATION_ID";

		public static final String TROPHY_STEP_ID_FIELD_NAME = "TROPHY_STEP_ID";

		public static final String TROPHY_SE_GROUP_ID_FIELD_NAME = "TROPHY_SE_GROUP_ID";

		public static final String SALESMAN_ID_FIELD_NAME = "SALESMAN_ID";

		public static final String MASTER_SALESMAN_ID_FIELD_NAME = "MASTER_SALESMAN_ID";

		public static final String POINTS_FIELD_NAME = "POINTS";

		public static final String BONUS_FIELD_NAME = "BONUS";

		public static final String PRESENT_AWARDED_FIELD_NAME = "PRESENT_AWARDED";

		public static final String LOTTERY_TICKETS_FIELD_NAME = "LOTTERY_TICKETS";

		public static final String COINS_FIELD_NAME = "COINS";

	}



	/* ** END OF GENERATED CODE ** */

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
