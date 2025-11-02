package com.bcpraha.prj.sdsc.bl.common.to.metadata;

/**
 * <p>
 * Title: {@link BCcgTOConstraintMetadata}
 * </p>
 * <p>
 * Description: TO constraint metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 12.2.2016 16:02:00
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

		public static final boolean PORTAL_USER_ID_NULLABLE = false;

		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 50;
		public static final boolean FIRST_NAME_NULLABLE = true;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = true;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final int SC_EMAIL_LENGTH = 100;
		public static final boolean SC_EMAIL_NULLABLE = true;

		public static final int DA_EMAIL_LENGTH = 100;
		public static final boolean DA_EMAIL_NULLABLE = true;

		public static final int SALUTATION_TYPE_LENGTH = 1;
		public static final boolean SALUTATION_TYPE_NULLABLE = true;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_ENTITY {

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean PARENT_DEALER_ID_NULLABLE = true;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = true;

		public static final int DEALER_SHORT_NAME_LENGTH = 50;
		public static final boolean DEALER_SHORT_NAME_NULLABLE = true;

		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = true;

		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final boolean DISTRICT_ID_NULLABLE = true;

		public static final boolean IS_A_DEALER_NULLABLE = true;

		public static final boolean IS_SERVICE_DEALER_NULLABLE = true;

		public static final boolean IS_MAJOR_CUSTOMER_DEALER_NULLABLE = true;

		public static final boolean EXTERNAL_DEALER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_REGISTRATION_ENTITY {

		public static final boolean SALE_REGISTRATION_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final boolean REGISTRATION_DATE_NULLABLE = false;

		public static final int REGISTRATION_TYPE_LENGTH = 1;
		public static final boolean REGISTRATION_TYPE_NULLABLE = false;

		public static final int REGISTRATION_STATE_LENGTH = 1;
		public static final boolean REGISTRATION_STATE_NULLABLE = false;

		public static final boolean REGISTRATION_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean REGISTRATION_INDEX_NULLABLE = false;

		public static final int CUSTOMER_NAME1_LENGTH = 50;
		public static final boolean CUSTOMER_NAME1_NULLABLE = true;

		public static final int CUSTOMER_NAME2_LENGTH = 50;
		public static final boolean CUSTOMER_NAME2_NULLABLE = true;

		public static final int CUSTOMER_CATEGORY_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NULLABLE = true;

		public static final int WHOLESALE_CONTRACT_NUMBER_LENGTH = 10;
		public static final boolean WHOLESALE_CONTRACT_NUMBER_NULLABLE = true;

		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = true;

		public static final boolean SALE_DEALER_ID_NULLABLE = true;

		public static final int SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean SALESMAN_NUMBER_NULLABLE = true;

		public static final int CAR_TYPE_LENGTH = 1;
		public static final boolean CAR_TYPE_NULLABLE = true;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = true;

		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = true;

		public static final int CAR_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final int CAR_MODEL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_MODEL_EQUIPMENT_NULLABLE = true;

		public static final int CAR_FUEL_TYPE_LENGTH = 1;
		public static final boolean CAR_FUEL_TYPE_NULLABLE = true;

		public static final int CAR_PR_CODES_LENGTH = 500;
		public static final boolean CAR_PR_CODES_NULLABLE = true;

		public static final int CAR_ACTION_CODES_LENGTH = 1000;
		public static final boolean CAR_ACTION_CODES_NULLABLE = true;

		public static final boolean IS_CAR_DELIVERED_DIRECTLY_NULLABLE = true;

		public static final boolean SELLING_DATE_NULLABLE = true;

		public static final boolean CUST_SALE_REPORTING_DATE_NULLABLE = true;

		public static final boolean SALE_REPORTING_DATE_NULLABLE = true;

		public static final boolean FIRST_REGISTRATION_DATE_NULLABLE = true;

		public static final boolean INVOICE_UPE_NULLABLE = true;

		public static final boolean CATALOG_UPE_NULLABLE = true;

		public static final boolean CANCELED_NULLABLE = false;

		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final boolean UPDATE_ENABLED_NULLABLE = false;

		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = true;

		public static final boolean SERVICE_CLERK_ID_NULLABLE = true;

		public static final boolean CAR_BONUS_APPLICATION_NUMBER_NULLABLE = true;

		public static final boolean EXTERNAL_CAR_CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_GROUP_DEF_ENTITY {

		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final int SALESMAN_GROUP_NAME_LENGTH = 100;
		public static final boolean SALESMAN_GROUP_NAME_NULLABLE = false;

		public static final int SALESMAN_GROUP_SHORT_NAME_LENGTH = 50;
		public static final boolean SALESMAN_GROUP_SHORT_NAME_NULLABLE = false;

		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = true;

		public static final boolean MIN_SALES_TARGET_NULLABLE = true;

		public static final boolean MAX_SALES_TARGET_NULLABLE = true;

		public static final boolean TOP_SALESMEN_COUNT_NULLABLE = false;

		public static final boolean TOP_SALESMEN_MIN_POINTS_NULLABLE = false;

		public static final boolean TOP_SALESMEN_HIGHLIGHT_POINTS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PARTNERSHIP_ENTITY {

		public static final boolean DEALER_PARTNERSHIP_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean EXTERNAL_DEALER_PARTNERSHIP_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PARTNERSHIP_REL_ENTITY {

		public static final boolean DEALER_PARTNERSHIP_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALES_COMPETITION_ENTITY {

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean SALESMAN_REG_START_DATE_NULLABLE = false;

		public static final boolean SALESMAN_REG_END_DATE_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = false;

		public static final boolean SELLING_START_DATE_NULLABLE = false;

		public static final boolean SELLING_END_DATE_NULLABLE = false;

		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = true;

		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = true;

		public static final boolean IS_PRIZE_GENERATION_EXECUTED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SALESMAN_ENTITY {

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final int SALESMAN_STATUS_LENGTH = 1;
		public static final boolean SALESMAN_STATUS_NULLABLE = false;

		public static final int EXTERNAL_SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean EXTERNAL_SALESMAN_NUMBER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_USER_AGREEMENT_ENTITY {

		public static final boolean USER_AGREEMENT_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean AGREEMENT_ID_NULLABLE = false;

		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSC_AGREEMENT_ENTITY {

		public static final boolean AGREEMENT_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int AGREEMENT_CODE_LENGTH = 30;
		public static final boolean AGREEMENT_CODE_NULLABLE = false;

		public static final int AGREEMENT_TYPE_LENGTH = 1;
		public static final boolean AGREEMENT_TYPE_NULLABLE = false;

		public static final int COMPETITION_GROUP_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_GROUP_TYPE_NULLABLE = false;

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_GROUP_ENTITY {

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int SALE_EVALUATION_CODE_LENGTH = 30;
		public static final boolean SALE_EVALUATION_CODE_NULLABLE = false;

		public static final int SALE_EVALUATION_TYPE_LENGTH = 1;
		public static final boolean SALE_EVALUATION_TYPE_NULLABLE = false;

		public static final int SALE_BRAND_LENGTH = 1;
		public static final boolean SALE_BRAND_NULLABLE = false;

		public static final boolean SALESMAN_REG_START_DATE_NULLABLE = true;

		public static final boolean SALESMAN_REG_END_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_ENTITY {

		public static final boolean SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_ID_NULLABLE = true;

		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = true;

		public static final boolean POINTS_NULLABLE = true;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean CANCELED_NULLABLE = false;

		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_GROUP_ENTITY {

		public static final boolean SALESMAN_GROUP_ID_NULLABLE = false;

		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SYSTEM_MESSAGE_ENTITY {

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int SYSTEM_MESSAGE_CODE_LENGTH = 30;
		public static final boolean SYSTEM_MESSAGE_CODE_NULLABLE = false;

		public static final int COMPETITION_GROUP_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_GROUP_TYPE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SYSTEM_MESSAGE_ENTITY {

		public static final boolean USER_SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean CONFIRM_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final int TROPHY_TYPE_LENGTH = 1;
		public static final boolean TROPHY_TYPE_NULLABLE = false;

		public static final int TROPHY_IMAGE_CODE_LENGTH = 30;
		public static final boolean TROPHY_IMAGE_CODE_NULLABLE = true;

		public static final int TROPHY_NAME_LENGTH = 50;
		public static final boolean TROPHY_NAME_NULLABLE = true;

		public static final int TROPHY_CODE_LENGTH = 50;
		public static final boolean TROPHY_CODE_NULLABLE = true;

		public static final int TROPHY_CONDITION_MODE_LENGTH = 1;
		public static final boolean TROPHY_CONDITION_MODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_STEP_ENTITY {

		public static final boolean TROPHY_STEP_ID_NULLABLE = false;

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final int TROPHY_STEP_NAME_FORMATTED_LENGTH = 50;
		public static final boolean TROPHY_STEP_NAME_FORMATTED_NULLABLE = true;

		public static final int TROPHY_STEP_NAME_LENGTH = 50;
		public static final boolean TROPHY_STEP_NAME_NULLABLE = false;

		public static final int TROPHY_STEP_AWARD_LENGTH = 50;
		public static final boolean TROPHY_STEP_AWARD_NULLABLE = true;

		public static final int TROPHY_TYPE_IMAGE_CODE_LENGTH = 50;
		public static final boolean TROPHY_TYPE_IMAGE_CODE_NULLABLE = true;

		public static final int TROPHY_OVERLAY_IMAGE_CODE_LENGTH = 50;
		public static final boolean TROPHY_OVERLAY_IMAGE_CODE_NULLABLE = true;

		public static final boolean TROPHY_IMAGE_ID_NULLABLE = true;

		public static final int TROPHY_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean TROPHY_AWARD_DESCRIPTION_NULLABLE = true;

		public static final boolean TROPHY_LIMIT_NULLABLE = true;

		public static final boolean COUNT_NULLABLE = true;

		public static final boolean PERCENTAGE_NULLABLE = true;

		public static final boolean POINTS_NULLABLE = true;

		public static final int POINT_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean POINT_AWARD_DESCRIPTION_NULLABLE = true;

		public static final boolean COINS_NULLABLE = true;

		public static final int COIN_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean COIN_AWARD_DESCRIPTION_NULLABLE = true;

		public static final boolean BONUS_NULLABLE = true;

		public static final int BONUS_TYPE_LENGTH = 1;
		public static final boolean BONUS_TYPE_NULLABLE = true;

		public static final int BONUS_AWARD_DESCRIPTION_LENGTH = 200;
		public static final boolean BONUS_AWARD_DESCRIPTION_NULLABLE = true;

		public static final int PRESENT_NAME_LENGTH = 50;
		public static final boolean PRESENT_NAME_NULLABLE = true;

		public static final boolean LOTTERY_PRIZES_NULLABLE = true;

		public static final int LOTTERY_PRIZE_NAME_LENGTH = 100;
		public static final boolean LOTTERY_PRIZE_NAME_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_SE_GROUP_ENTITY {

		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = true;

		public static final boolean SALESMAN_GROUP_DEF_ID_NULLABLE = true;

		public static final boolean TROPHY_GROUP_NUMBER_NULLABLE = false;

		public static final boolean TROPHY_ACTIVE_SINCE_NULLABLE = false;

		public static final boolean TROPHY_ACTIVE_UNTIL_NULLABLE = false;

		public static final boolean TROPHY_EVALUATION_START_DATE_NULLABLE = false;

		public static final boolean TROPHY_EVALUATION_END_DATE_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = true;

		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = true;

		public static final boolean FIRST_REGISTRATION_START_DATE_NULLABLE = true;

		public static final boolean FIRST_REGISTRATION_END_DATE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean ONLY_WON_TROPHY_VISIBLE_NULLABLE = false;

		public static final boolean IS_PRIZE_GENERATION_EXECUTED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_SALE_EVALUATION_ENTITY {

		public static final boolean TROPHY_SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_ID_NULLABLE = true;

		public static final boolean SALESMAN_ID_NULLABLE = true;

		public static final int ORIGINAL_COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean ORIGINAL_COMMISSION_NUMBER_NULLABLE = true;

		public static final boolean ORIGINAL_COMMISSION_YEAR_NULLABLE = true;

		public static final boolean ORIGINAL_REGISTRATION_DATE_NULLABLE = true;

		public static final int TROPHY_SALE_EVALUATION_STATE_LENGTH = 1;
		public static final boolean TROPHY_SALE_EVALUATION_STATE_NULLABLE = false;

		public static final boolean POINTS_NULLABLE = true;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_EVALUATION_ENTITY {

		public static final boolean TROPHY_EVALUATION_ID_NULLABLE = false;

		public static final boolean TROPHY_STEP_ID_NULLABLE = false;

		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean POINTS_NULLABLE = true;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean BONUS_NULLABLE = true;

		public static final boolean PRESENT_AWARDED_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_CAR_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_MULTIPLIER_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean MULTIPLIER_NULLABLE = false;

		public static final boolean MULTIPLY_POINTS_NULLABLE = false;

		public static final boolean MULTIPLY_COINS_NULLABLE = false;

		public static final boolean MULTIPLY_LOTTERY_TICKETS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_CUSTOM_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final int CUSTOM_TROPHY_CODE_LENGTH = 30;
		public static final boolean CUSTOM_TROPHY_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPETITION_ENTITY {

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final boolean MASTER_COMPETITION_ID_NULLABLE = true;

		public static final int COMPETITION_NAME_LENGTH = 100;
		public static final boolean COMPETITION_NAME_NULLABLE = false;

		public static final int COMPETITION_SHORT_NAME_LENGTH = 50;
		public static final boolean COMPETITION_SHORT_NAME_NULLABLE = false;

		public static final int COMPETITION_CODE_LENGTH = 30;
		public static final boolean COMPETITION_CODE_NULLABLE = false;

		public static final boolean COMPETITION_COMMENT_NULLABLE = true;

		public static final int COMPETITION_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_TYPE_NULLABLE = false;

		public static final boolean DISPLAY_START_DATE_NULLABLE = false;

		public static final boolean DISPLAY_END_DATE_NULLABLE = false;

		public static final boolean EVALUATION_START_DATE_NULLABLE = false;

		public static final boolean EVALUATION_END_DATE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_COMPETITION_ENTITY {

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = false;

		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_GROUP_DEF_ENTITY {

		public static final boolean DEALER_GROUP_DEF_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int DEALER_GROUP_NAME_LENGTH = 100;
		public static final boolean DEALER_GROUP_NAME_NULLABLE = false;

		public static final int DEALER_GROUP_SHORT_NAME_LENGTH = 50;
		public static final boolean DEALER_GROUP_SHORT_NAME_NULLABLE = false;

		public static final int DEALER_GROUP_CODE_LENGTH = 30;
		public static final boolean DEALER_GROUP_CODE_NULLABLE = false;

		public static final boolean MIN_SALES_TARGET_NULLABLE = true;

		public static final boolean MAX_SALES_TARGET_NULLABLE = true;

		public static final boolean TOP_DEALER_COUNT_NULLABLE = false;

		public static final boolean TOP_DEALER_MIN_POINTS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_GROUP_ENTITY {

		public static final boolean DEALER_GROUP_ID_NULLABLE = false;

		public static final boolean DEALER_GROUP_DEF_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_SALE_EVALUATION_ENTITY {

		public static final boolean DEALER_SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CURRENT_SALE_COUNT_NULLABLE = true;

		public static final boolean COMPARED_SALE_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_AGREEMENT_ENTITY {

		public static final boolean DEALER_AGREEMENT_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean AGREEMENT_ID_NULLABLE = false;

		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final boolean ACCEPTED_BY_USER_ID_NULLABLE = false;

		public static final boolean ACCEPTED_BY_DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYSTEM_CONFIGURATION_ENTITY {

		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean NEXT_USER_ACCOUNT_GROUP_NUMBER_NULLABLE = false;

		public static final boolean MAX_AGE_OF_OFFER_SALES_IN_DAYS_NULLABLE = true;

		public static final boolean OFFER_SALES_SINCE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESC_SALESMAN_MEETING_ENTITY {

		public static final boolean SALESMAN_MEETING_ID_NULLABLE = false;

		public static final boolean PORTAL_USER_ID_NULLABLE = false;

		public static final boolean PARTICIPATION_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_REGION_ENTITY {

		public static final boolean REGION_ID_NULLABLE = false;

		public static final int REGION_CODE_LENGTH = 20;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final int REGION_NAME_LENGTH = 30;
		public static final boolean REGION_NAME_NULLABLE = false;

		public static final boolean EXTERNAL_REGION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DISTRICT_ENTITY {

		public static final boolean DISTRICT_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final int DISTRICT_CODE_LENGTH = 20;
		public static final boolean DISTRICT_CODE_NULLABLE = false;

		public static final int DISTRICT_NAME_LENGTH = 30;
		public static final boolean DISTRICT_NAME_NULLABLE = false;

		public static final boolean EXTERNAL_DISTRICT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALESMAN_PARTICIPATION_ENTITY {

		public static final boolean SALESMAN_PARTICIPATION_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final boolean CANCELED_NULLABLE = false;

		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_EVALUATION_PERIOD_ENTITY {

		public static final boolean SALE_EVALUATION_PERIOD_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_START_DATE_NULLABLE = true;

		public static final boolean SALE_REGISTRATION_END_DATE_NULLABLE = true;

		public static final boolean SELLING_START_DATE_NULLABLE = true;

		public static final boolean SELLING_END_DATE_NULLABLE = true;

		public static final boolean SALE_REPORTING_START_DATE_NULLABLE = true;

		public static final boolean SALE_REPORTING_END_DATE_NULLABLE = true;

		public static final boolean MAX_SALE_REGISTRATION_DELAY_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_GROUP_ENTITY {

		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int GROUP_NAME_LENGTH = 100;
		public static final boolean GROUP_NAME_NULLABLE = false;

		public static final int GROUP_CODE_LENGTH = 30;
		public static final boolean GROUP_CODE_NULLABLE = false;

		public static final boolean GROUP_DESCRIPTION_NULLABLE = true;

		public static final boolean NORMALIZED_REFERENCE_VALUE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_ENTITY {

		public static final boolean DEALER_EVALUATION_ID_NULLABLE = false;

		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean DEALER_EVALUATION_PERIOD_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean REFERENCE_VALUE_NULLABLE = false;

		public static final boolean POINTS_NULLABLE = false;

		public static final boolean EXTRA_POINTS_NULLABLE = true;

		public static final boolean EVALUABLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_EVALUATION_PERIOD_ENTITY {

		public static final boolean DEALER_EVALUATION_PERIOD_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int PERIOD_NAME_LENGTH = 100;
		public static final boolean PERIOD_NAME_NULLABLE = false;

		public static final int PERIOD_SHORT_NAME_LENGTH = 50;
		public static final boolean PERIOD_SHORT_NAME_NULLABLE = false;

		public static final boolean PERIOD_START_DATE_NULLABLE = false;

		public static final boolean PERIOD_END_DATE_NULLABLE = false;

		public static final boolean EVALUABLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_REFERENCE_VALUE_ENTITY {

		public static final boolean DEALER_REFERENCE_VALUE_ID_NULLABLE = false;

		public static final boolean DEALER_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean NORMALIZED_REFERENCE_VALUE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SALESMAN_STATUS_HISTORY_ENTITY {

		public static final boolean SALESMAN_STATUS_HISTORY_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean STATUS_CHANGE_DATE_NULLABLE = false;

		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final int SALESMAN_STATUS_LENGTH = 1;
		public static final boolean SALESMAN_STATUS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_ENTITY {

		public static final boolean LOTTERY_ID_NULLABLE = false;

		public static final int LOTTERY_NAME_LENGTH = 50;
		public static final boolean LOTTERY_NAME_NULLABLE = false;

		public static final int LOTTERY_CODE_LENGTH = 30;
		public static final boolean LOTTERY_CODE_NULLABLE = false;

		public static final int LOTTERY_TYPE_LENGTH = 1;
		public static final boolean LOTTERY_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_SE_GROUP_ENTITY {

		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean LOTTERY_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_GROUP_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_SALE_EVALUATION_ENTITY {

		public static final boolean LOTTERY_SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean SALE_EVALUATION_ID_NULLABLE = false;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_LT_DEF_ENTITY {

		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;

		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;

		public static final int EXTRA_LOTTERY_TICKET_TYPE_LENGTH = 1;
		public static final boolean EXTRA_LOTTERY_TICKET_TYPE_NULLABLE = false;

		public static final boolean COINS_NULLABLE = false;

		public static final boolean LOTTERY_TICKETS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_LT_EVALUATION_ENTITY {

		public static final boolean EXTRA_LT_EVALUATION_ID_NULLABLE = false;

		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean EVALUATION_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_RANKING_LT_DEF_ENTITY {

		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;

		public static final boolean TOP_SALESMEN_COUNT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_EXTRA_CUSTOM_LT_DEF_ENTITY {

		public static final boolean EXTRA_LT_DEF_ID_NULLABLE = false;

		public static final int CUSTOM_EXTRA_LT_CODE_LENGTH = 30;
		public static final boolean CUSTOM_EXTRA_LT_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_EVALUATION_ENTITY {

		public static final boolean LOTTERY_EVALUATION_ID_NULLABLE = false;

		public static final boolean LOTTERY_SE_GROUP_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean EXTRA_COINS_NULLABLE = true;

		public static final boolean LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean EXTRA_LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_CATEGORY_ENTITY {

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = false;

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final int PRIZE_CATEGORY_NAME_LENGTH = 50;
		public static final boolean PRIZE_CATEGORY_NAME_NULLABLE = false;

		public static final int PRIZE_CATEGORY_CODE_LENGTH = 30;
		public static final boolean PRIZE_CATEGORY_CODE_NULLABLE = false;

		public static final boolean PRIZE_CATEGORY_IMAGE_ID_NULLABLE = true;

		public static final boolean WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE = true;

		public static final boolean PRIZE_CATEGORY_IMAGE_X_NULLABLE = true;

		public static final boolean PRIZE_CATEGORY_IMAGE_Y_NULLABLE = true;

		public static final int PRIZE_CATEGORY_DESCRIPTION_LENGTH = 500;
		public static final boolean PRIZE_CATEGORY_DESCRIPTION_NULLABLE = true;

		public static final int PRIZE_WINNER_TITLE_LENGTH = 100;
		public static final boolean PRIZE_WINNER_TITLE_NULLABLE = true;

		public static final int PRIZE_WINNER_DESCRIPTION_LENGTH = 500;
		public static final boolean PRIZE_WINNER_DESCRIPTION_NULLABLE = true;

		public static final boolean IS_EXTRA_DRAW_PRIZE_NULLABLE = false;

		public static final boolean IS_FIRST_WIN_NULLABLE = false;

		public static final boolean PRIZE_TOTAL_COUNT_NULLABLE = false;

		public static final boolean BUSINESS_SALESMAN_PRIZE_COUNT_NULLABLE = false;

		public static final boolean SALESMAN_POSSIBLE_WINS_NULLABLE = false;

		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean PRIZE_CATEGORY_NUMBER_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_ENTITY {

		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = false;

		public static final int PRIZE_NAME_LENGTH = 50;
		public static final boolean PRIZE_NAME_NULLABLE = false;

		public static final int PRIZE_CODE_LENGTH = 30;
		public static final boolean PRIZE_CODE_NULLABLE = false;

		public static final boolean PRIZE_DESCRIPTION_NULLABLE = true;

		public static final boolean PRIZE_IMAGE_ID_NULLABLE = true;

		public static final boolean WON_PRIZE_IMAGE_ID_NULLABLE = true;

		public static final boolean PRIZE_COUNT_NULLABLE = true;

		public static final boolean SALESMAN_POSSIBLE_WINS_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_DRAW_ENTITY {

		public static final boolean LOTTERY_DRAW_ID_NULLABLE = false;

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;

		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;

		public static final int LOTTERY_PRIZE_COMMENT_LENGTH = 100;
		public static final boolean LOTTERY_PRIZE_COMMENT_NULLABLE = true;

		public static final boolean NO_PRIZE_NULLABLE = false;

		public static final int DRAW_STATE_LENGTH = 1;
		public static final boolean DRAW_STATE_NULLABLE = false;

		public static final boolean DRAW_DATE_NULLABLE = true;

		public static final boolean SALESMAN_ID_NULLABLE = true;

		public static final boolean USED_COINS_NULLABLE = true;

		public static final boolean EXTRA_COINS_NULLABLE = true;

		public static final boolean USED_LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean EXTRA_LOTTERY_TICKETS_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPETITION_SHORTCUT_ENTITY {

		public static final boolean COMPETITION_SHORTCUT_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int COMPETITION_VIEW_TYPE_LENGTH = 1;
		public static final boolean COMPETITION_VIEW_TYPE_NULLABLE = false;

		public static final int COMPETITION_SHORTCUT_NAME_LENGTH = 50;
		public static final boolean COMPETITION_SHORTCUT_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_TROPHY_CONDITION_ENTITY {

		public static final boolean TROPHY_CONDITION_ID_NULLABLE = false;

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final int TROPHY_CONDITION_TYPE_LENGTH = 2;
		public static final boolean TROPHY_CONDITION_TYPE_NULLABLE = false;

		public static final int STRING_VALUE_LENGTH = 50;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final boolean ALLOWED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_COMPARATIVE_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final int TROPHY_COMPARISON_TYPE_LENGTH = 1;
		public static final boolean TROPHY_COMPARISON_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_DEALER_PARTICIPATION_ENTITY {

		public static final boolean DEALER_PARTICIPATION_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CANCELED_NULLABLE = false;

		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_DRAW_STRATEGY_ENTITY {

		public static final boolean LOTTERY_DRAW_STRATEGY_ID_NULLABLE = false;

		public static final boolean LOTTERY_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final int LOTTERY_DRAW_STRATEGY_CODE_LENGTH = 30;
		public static final boolean LOTTERY_DRAW_STRATEGY_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRESALE_REGISTRATION_ENTITY {

		public static final boolean PRESALE_REGISTRATION_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean REGISTRATION_DATE_NULLABLE = false;

		public static final int CUSTOMER_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_NULLABLE = true;

		public static final int CUSTOMER_CATEGORY_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final int CAR_GEARBOX_NAME_LENGTH = 100;
		public static final boolean CAR_GEARBOX_NAME_NULLABLE = true;

		public static final int CAR_ENGINE_NAME_LENGTH = 100;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = true;

		public static final boolean ORDER_DATE_NULLABLE = false;

		public static final boolean UPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final int CAR_GEARBOX_NAME_LENGTH = 100;
		public static final boolean CAR_GEARBOX_NAME_NULLABLE = true;

		public static final int CAR_ENGINE_NAME_LENGTH = 100;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = true;

		public static final int CAR_ENGINE_POWER_DESCRIPTION_LENGTH = 100;
		public static final boolean CAR_ENGINE_POWER_DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;

		public static final int SALESMAN_TYPE_LENGTH = 1;
		public static final boolean SALESMAN_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESC_UNASSIGNED_DESY_CAR_ENTITY {

		public static final boolean UNASSIGNED_DESY_CAR_ID_NULLABLE = false;

		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_INCREMENT_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean INCREMENT_VALUE_NULLABLE = false;

		public static final boolean INCREMENT_POINTS_NULLABLE = false;

		public static final boolean INCREMENT_COINS_NULLABLE = false;

		public static final boolean INCREMENT_LOTTERY_TICKETS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SERVICE_CLERK_ENTITY {

		public static final boolean SERVICE_CLERK_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SERVICE_PARTICIPATION_ENTITY {

		public static final boolean SERVICE_PARTICIPATION_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final boolean SERVICE_CLERK_ID_NULLABLE = false;

		public static final boolean CANCELED_NULLABLE = false;

		public static final boolean CANCEL_DESCRIPTION_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SESSION_ENTITY {

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int APPLICATION_MODULE_LENGTH = 1;
		public static final boolean APPLICATION_MODULE_NULLABLE = false;

		public static final boolean LOGIN_DATE_NULLABLE = false;

		public static final boolean LAST_ACTIVITY_AT_NULLABLE = false;

		public static final boolean LOGOUT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ROLE_ENTITY {

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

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

		public static final int FILE_NAME_LENGTH = 255;
		public static final boolean FILE_NAME_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean TEMPORAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_IMAGE_ENTITY {

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final int FILE_NAME_LENGTH = 255;
		public static final boolean FILE_NAME_NULLABLE = false;

		public static final boolean TEMPORAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_RESPONSIVE_IMAGE_ENTITY {

		public static final boolean RESPONSIVE_IMAGE_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final int IMAGE_TYPE_LENGTH = 1;
		public static final boolean IMAGE_TYPE_NULLABLE = false;

		public static final boolean WIDTH_NULLABLE = true;

		public static final boolean HEIGHT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_ENTITY {

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = true;

		public static final int MEMBER_NAME_LENGTH = 200;
		public static final boolean MEMBER_NAME_NULLABLE = false;

		public static final int SIGNATURE_LENGTH = 100;
		public static final boolean SIGNATURE_NULLABLE = true;

		public static final int HOBBY_DESCRIPTION_LENGTH = 200;
		public static final boolean HOBBY_DESCRIPTION_NULLABLE = true;

		public static final int EMAIL_NOTIFICATION_TYPE_LENGTH = 1;
		public static final boolean EMAIL_NOTIFICATION_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_ENTITY {

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final int ARTICLE_TITLE_LENGTH = 100;
		public static final boolean ARTICLE_TITLE_NULLABLE = false;

		public static final boolean ARTICLE_TEXT_NULLABLE = false;

		public static final boolean ARTICLE_ABSTRACT_NULLABLE = true;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_LIKE_ENTITY {

		public static final boolean ARTICLE_LIKE_ID_NULLABLE = false;

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_ENTITY {

		public static final boolean FORUM_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int FORUM_NAME_LENGTH = 100;
		public static final boolean FORUM_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_CATEGORY_ENTITY {

		public static final boolean FORUM_CATEGORY_ID_NULLABLE = false;

		public static final boolean FORUM_ID_NULLABLE = false;

		public static final int FORUM_CATEGORY_NAME_LENGTH = 100;
		public static final boolean FORUM_CATEGORY_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean IS_PINNED_NULLABLE = false;

		public static final boolean PIN_CHANGED_AT_NULLABLE = false;

		public static final boolean LAST_ARTICLE_CREATED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_ENTITY {

		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;

		public static final boolean FORUM_CATEGORY_ID_NULLABLE = false;

		public static final int FORUM_TOPIC_NAME_LENGTH = 100;
		public static final boolean FORUM_TOPIC_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean VISIBLE_SINCE_NULLABLE = true;

		public static final boolean IS_RESPONSE_ALLOWED_NULLABLE = false;

		public static final boolean IS_PINNED_NULLABLE = false;

		public static final boolean PIN_CHANGED_AT_NULLABLE = false;

		public static final boolean LAST_ARTICLE_CREATED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_ARTICLE_ENTITY {

		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;

		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final boolean IS_MAIN_ARTICLE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_SETTING_ENTITY {

		public static final boolean FORUM_TOPIC_SETTING_ID_NULLABLE = false;

		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final boolean IS_NOTIFIED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_CONTACT_ENTITY {

		public static final boolean MEMBER_CONTACT_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CONTACT_ID_NULLABLE = false;

		public static final int CONTACT_STATE_LENGTH = 1;
		public static final boolean CONTACT_STATE_NULLABLE = false;

		public static final boolean CONTACT_STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean CONTACT_STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_SYSTEM_IMAGE_ENTITY {

		public static final boolean SYSTEM_IMAGE_ID_NULLABLE = false;

		public static final int SYSTEM_IMAGE_TYPE_LENGTH = 1;
		public static final boolean SYSTEM_IMAGE_TYPE_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final int ACTIVITY_TYPE_LENGTH = 1;
		public static final boolean ACTIVITY_TYPE_NULLABLE = false;

		public static final boolean ACTIVITY_BY_NULLABLE = false;

		public static final boolean ACTIVITY_AT_NULLABLE = false;

		public static final int ACTIVITY_DESCRIPTION_LENGTH = 200;
		public static final boolean ACTIVITY_DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FTA_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FORUM_TOPIC_VISIT_ENTITY {

		public static final boolean FORUM_TOPIC_VISIT_ID_NULLABLE = false;

		public static final boolean FORUM_TOPIC_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean VISITED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_IMAGE_ENTITY {

		public static final boolean MEMBER_IMAGE_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_FTA_SEARCH_INDEX_ENTITY {

		public static final boolean FORUM_TOPIC_ARTICLE_ID_NULLABLE = false;

		public static final int FORUM_TOPIC_NAME_LENGTH = 100;
		public static final boolean FORUM_TOPIC_NAME_NULLABLE = true;

		public static final boolean ARTICLE_TEXT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_MEMBER_SEARCH_QUERY_ENTITY {

		public static final boolean MEMBER_SEARCH_QUERY_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final int SEARCH_QUERY_LENGTH = 200;
		public static final boolean SEARCH_QUERY_NULLABLE = false;

		public static final boolean LAST_USAGE_AT_NULLABLE = false;

		public static final boolean USAGE_COUNT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PERIOD_ENTITY {

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final boolean LOTTERY_ID_NULLABLE = false;

		public static final int LOTTERY_PERIOD_NAME_LENGTH = 100;
		public static final boolean LOTTERY_PERIOD_NAME_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final boolean NO_PRIZE_COUNT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PERIOD_ENTITY {

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final boolean SLOT_MACHINE_INFO_ID_NULLABLE = true;

		public static final boolean SLOT_MACHINE_PANEL_ID_NULLABLE = true;

		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = true;

		public static final boolean CURRENT_PRIZE_OVERVIEW_ID_NULLABLE = true;

		public static final boolean WON_PRIZE_OVERVIEW_ID_NULLABLE = true;

		public static final boolean IS_WON_PRIZE_OVERVIEW_ACTIVE_NULLABLE = false;

		public static final int SLOT_MACHINE_PERIOD_STATE_LENGTH = 1;
		public static final boolean SLOT_MACHINE_PERIOD_STATE_NULLABLE = false;

		public static final int SLOT_MACHINE_MODE_LENGTH = 1;
		public static final boolean SLOT_MACHINE_MODE_NULLABLE = false;

		public static final int SLOT_MACHINE_THEME_LENGTH = 1;
		public static final boolean SLOT_MACHINE_THEME_NULLABLE = false;

		public static final boolean COINS_PER_ATTEMPT_NULLABLE = false;

		public static final boolean EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE = false;

		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final boolean MAXIMAL_DRAWS_PER_DAY_NULLABLE = true;

		public static final boolean MAXIMAL_WON_PRIZES_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_BUTTON_ENTITY {

		public static final boolean SLOT_MACHINE_BUTTON_ID_NULLABLE = false;

		public static final boolean X_NULLABLE = false;

		public static final boolean Y_NULLABLE = false;

		public static final boolean ENABLED_BUTTON_IMAGE_ID_NULLABLE = false;

		public static final boolean DISABLED_BUTTON_IMAGE_ID_NULLABLE = false;

		public static final boolean PRESSED_BUTTON_IMAGE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_BOX_ENTITY {

		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;

		public static final boolean X_NULLABLE = false;

		public static final boolean Y_NULLABLE = false;

		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;

		public static final boolean START_DELAY_NULLABLE = false;

		public static final boolean LEVER_X_NULLABLE = true;

		public static final boolean LEVER_Y_NULLABLE = true;

		public static final boolean LEVER_IMAGE_ID_NULLABLE = true;

		public static final boolean LEVER_ANIMATION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_IMAGE_ENTITY {

		public static final boolean SLOT_MACHINE_IMAGE_ID_NULLABLE = false;

		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PANEL_ENTITY {

		public static final boolean SLOT_MACHINE_PANEL_ID_NULLABLE = false;

		public static final boolean SLOT_MACHINE_BOX_ID_NULLABLE = false;

		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_INFO_ENTITY {

		public static final boolean SLOT_MACHINE_INFO_ID_NULLABLE = false;

		public static final int TOP_LINE_LENGTH = 100;
		public static final boolean TOP_LINE_NULLABLE = true;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final int CURRENT_PRIZE_LABEL_LENGTH = 100;
		public static final boolean CURRENT_PRIZE_LABEL_NULLABLE = true;

		public static final int CURRENT_PRIZE_TEXT_LENGTH = 100;
		public static final boolean CURRENT_PRIZE_TEXT_NULLABLE = true;

		public static final int WINNING_SM_IMAGE_LABEL_LENGTH = 100;
		public static final boolean WINNING_SM_IMAGE_LABEL_NULLABLE = true;

		public static final boolean WINNING_SM_IMAGE_ID_NULLABLE = true;

		public static final int COINS_PER_ATTEMPT_LABEL_LENGTH = 100;
		public static final boolean COINS_PER_ATTEMPT_LABEL_NULLABLE = true;

		public static final int AVAILABLE_COINS_LABEL_LENGTH = 100;
		public static final boolean AVAILABLE_COINS_LABEL_NULLABLE = true;

		public static final int AVAILABLE_EXTRA_COINS_LABEL_LENGTH = 100;
		public static final boolean AVAILABLE_EXTRA_COINS_LABEL_NULLABLE = true;

		public static final boolean START_BUTTON_ID_NULLABLE = true;

		public static final boolean EXTRA_START_BUTTON_ID_NULLABLE = true;

		public static final boolean STOP_BUTTON_ID_NULLABLE = true;

		public static final int BACKGROUND_COLOR_CODE_LENGTH = 20;
		public static final boolean BACKGROUND_COLOR_CODE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_OVERVIEW_ENTITY {

		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = false;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = false;

		public static final boolean IS_PUZZLE_ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PUZZLE_ENTITY {

		public static final boolean SLOT_MACHINE_PUZZLE_ID_NULLABLE = false;

		public static final boolean SLOT_MACHINE_OVERVIEW_ID_NULLABLE = false;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final boolean ACTIVE_SINCE_NULLABLE = false;

		public static final boolean ACTIVE_IMAGE_ID_NULLABLE = false;

		public static final boolean DEFAULT_IMAGE_ID_NULLABLE = true;

		public static final boolean PUZZLE_POSITION_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SM_PRIZE_OVERVIEW_ENTITY {

		public static final boolean SLOT_MACHINE_PRIZE_OVERVIEW_ID_NULLABLE = false;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final int SUBTITLE_LENGTH = 100;
		public static final boolean SUBTITLE_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 500;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean BACKGROUND_IMAGE_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY {

		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = false;

		public static final int PARAMETER_NAME_LENGTH = 200;
		public static final boolean PARAMETER_NAME_NULLABLE = false;

		public static final int PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PARAMETER_TYPE_NULLABLE = false;

		public static final boolean IS_MANDATORY_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LP_PARAM_DEF_OPTION_ENTITY {

		public static final boolean LP_PARAM_DEF_OPTION_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;

		public static final int VALUE_LENGTH = 200;
		public static final boolean VALUE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LP_PARAM_VALUE_ENTITY {

		public static final boolean LOTTERY_PRIZE_PARAM_VALUE_ID_NULLABLE = false;

		public static final boolean LOTTERY_DRAW_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE = false;

		public static final boolean LP_PARAM_DEF_OPTION_ID_NULLABLE = true;

		public static final int VALUE_LENGTH = 200;
		public static final boolean VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SLOT_MACHINE_PREVIEW_ENTITY {

		public static final boolean SLOT_MACHINE_PREVIEW_ID_NULLABLE = false;

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean NEXT_SLOT_MACHINE_IMAGE_ID_NULLABLE = true;

		public static final boolean CURRENT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SM_PREVIEW_DRAW_ENTITY {

		public static final boolean SLOT_MACHINE_PREVIEW_DRAW_ID_NULLABLE = false;

		public static final boolean SLOT_MACHINE_PREVIEW_ID_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;

		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;

		public static final boolean NO_PRIZE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_LOTTERY_RESTRICTION_ENTITY {

		public static final boolean LOTTERY_RESTRICTION_ID_NULLABLE = false;

		public static final boolean LOTTERY_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final int RESTRICTION_TYPE_LENGTH = 1;
		public static final boolean RESTRICTION_TYPE_NULLABLE = false;

		public static final int RESTRICTION_MODE_LENGTH = 1;
		public static final boolean RESTRICTION_MODE_NULLABLE = false;

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = true;

		public static final boolean LOTTERY_PRIZE_CATEGORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_AGREEMENT_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean AGREEMENT_ID_NULLABLE = false;

		public static final boolean AGREEMENT_DATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_REPLICA_TROPHY_ENTITY {

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean REPLICATE_POINTS_NULLABLE = false;

		public static final boolean REPLICATE_COINS_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_REPLICA_TROPHY_STEP_ENTITY {

		public static final boolean REPLICA_TROPHY_STEP_ID_NULLABLE = false;

		public static final boolean TROPHY_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = false;

		public static final boolean POINTS_NULLABLE = true;

		public static final boolean COINS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_JOB_DETAILS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = false;

		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 250;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final int JOB_CLASS_NAME_LENGTH = 250;
		public static final boolean JOB_CLASS_NAME_NULLABLE = false;

		public static final int IS_DURABLE_LENGTH = 1;
		public static final boolean IS_DURABLE_NULLABLE = false;

		public static final int IS_NONCONCURRENT_LENGTH = 1;
		public static final boolean IS_NONCONCURRENT_NULLABLE = false;

		public static final int IS_UPDATE_DATA_LENGTH = 1;
		public static final boolean IS_UPDATE_DATA_NULLABLE = false;

		public static final int REQUESTS_RECOVERY_LENGTH = 1;
		public static final boolean REQUESTS_RECOVERY_NULLABLE = false;

		public static final boolean JOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = false;

		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 250;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean NEXT_FIRE_TIME_NULLABLE = true;

		public static final boolean PREV_FIRE_TIME_NULLABLE = true;

		public static final boolean PRIORITY_NULLABLE = true;

		public static final int TRIGGER_STATE_LENGTH = 16;
		public static final boolean TRIGGER_STATE_NULLABLE = true;

		public static final int TRIGGER_TYPE_LENGTH = 8;
		public static final boolean TRIGGER_TYPE_NULLABLE = true;

		public static final boolean START_TIME_NULLABLE = true;

		public static final boolean END_TIME_NULLABLE = true;

		public static final int CALENDAR_NAME_LENGTH = 200;
		public static final boolean CALENDAR_NAME_NULLABLE = true;

		public static final boolean MISFIRE_INSTR_NULLABLE = true;

		public static final boolean JOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPLE_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final boolean REPEAT_COUNT_NULLABLE = false;

		public static final boolean REPEAT_INTERVAL_NULLABLE = false;

		public static final boolean TIMES_TRIGGERED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CRON_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final int CRON_EXPRESSION_LENGTH = 120;
		public static final boolean CRON_EXPRESSION_NULLABLE = false;

		public static final int TIME_ZONE_ID_LENGTH = 80;
		public static final boolean TIME_ZONE_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_CALENDARS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int CALENDAR_NAME_LENGTH = 200;
		public static final boolean CALENDAR_NAME_NULLABLE = false;

		public static final boolean CALENDAR_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_PAUSED_TRIGGER_GRPS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SIMPROP_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final int STR_PROP_1_LENGTH = 512;
		public static final boolean STR_PROP_1_NULLABLE = true;

		public static final int STR_PROP_2_LENGTH = 512;
		public static final boolean STR_PROP_2_NULLABLE = true;

		public static final int STR_PROP_3_LENGTH = 512;
		public static final boolean STR_PROP_3_NULLABLE = true;

		public static final boolean INT_PROP_1_NULLABLE = true;

		public static final boolean INT_PROP_2_NULLABLE = true;

		public static final boolean LONG_PROP_1_NULLABLE = true;

		public static final boolean LONG_PROP_2_NULLABLE = true;

		public static final boolean DEC_PROP_1_NULLABLE = true;

		public static final boolean DEC_PROP_2_NULLABLE = true;

		public static final int BOOL_PROP_1_LENGTH = 1;
		public static final boolean BOOL_PROP_1_NULLABLE = true;

		public static final int BOOL_PROP_2_LENGTH = 1;
		public static final boolean BOOL_PROP_2_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_BLOB_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final boolean BLOB_DATA_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_FIRED_TRIGGERS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 512;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int ENTRY_ID_LENGTH = 95;
		public static final boolean ENTRY_ID_NULLABLE = false;

		public static final int TRIGGER_NAME_LENGTH = 200;
		public static final boolean TRIGGER_NAME_NULLABLE = false;

		public static final int TRIGGER_GROUP_LENGTH = 200;
		public static final boolean TRIGGER_GROUP_NULLABLE = false;

		public static final int INSTANCE_NAME_LENGTH = 200;
		public static final boolean INSTANCE_NAME_NULLABLE = false;

		public static final boolean FIRED_TIME_NULLABLE = false;

		public static final boolean SCHED_TIME_NULLABLE = false;

		public static final boolean PRIORITY_NULLABLE = false;

		public static final int STATE_LENGTH = 16;
		public static final boolean STATE_NULLABLE = false;

		public static final int JOB_NAME_LENGTH = 200;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final int JOB_GROUP_LENGTH = 200;
		public static final boolean JOB_GROUP_NULLABLE = true;

		public static final int IS_NONCONCURRENT_LENGTH = 1;
		public static final boolean IS_NONCONCURRENT_NULLABLE = true;

		public static final int REQUESTS_RECOVERY_LENGTH = 1;
		public static final boolean REQUESTS_RECOVERY_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_SCHEDULER_STATE_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int INSTANCE_NAME_LENGTH = 200;
		public static final boolean INSTANCE_NAME_NULLABLE = false;

		public static final boolean LAST_CHECKIN_TIME_NULLABLE = false;

		public static final boolean CHECKIN_INTERVAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class QRZ_LOCKS_ENTITY {

		public static final int SCHED_NAME_LENGTH = 120;
		public static final boolean SCHED_NAME_NULLABLE = false;

		public static final int LOCK_NAME_LENGTH = 200;
		public static final boolean LOCK_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_STATE_HISTORY_ENTITY {

		public static final boolean USER_STATE_HISTORY_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_DEFINITION_ENTITY {

		public static final boolean PRIZE_DEFINITION_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int PRIZE_CODE_LENGTH = 30;
		public static final boolean PRIZE_CODE_NULLABLE = false;

		public static final int PRIZE_NAME_LENGTH = 100;
		public static final boolean PRIZE_NAME_NULLABLE = false;

		public static final boolean PRIZE_COUNT_NULLABLE = false;

		public static final boolean PRICE_NULLABLE = false;

		public static final boolean IS_PRIZE_SPLIT_POSSIBLE_NULLABLE = false;

		public static final int PRIZE_TYPE_LENGTH = 1;
		public static final boolean PRIZE_TYPE_NULLABLE = false;

		public static final boolean LOTTERY_PRIZE_ID_NULLABLE = true;

		public static final boolean TROPHY_SE_GROUP_ID_NULLABLE = true;

		public static final boolean PRIZE_AVAILABLE_AT_NULLABLE = false;

		public static final int PRIZE_REFUSAL_DEADLINE_TYPE_LENGTH = 1;
		public static final boolean PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE = false;

		public static final boolean REFUSAL_DEADLINE_NULLABLE = true;

		public static final boolean REFUSAL_DECISION_PERIOD_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

	}

	public static final class DSC_PRIZE_ENTITY {

		public static final boolean PRIZE_ID_NULLABLE = false;

		public static final boolean PRIZE_DEFINITION_ID_NULLABLE = false;

		public static final boolean SALESMAN_ID_NULLABLE = true;

		public static final boolean WON_AT_NULLABLE = true;

		public static final int PRIZE_STATE_LENGTH = 1;
		public static final boolean PRIZE_STATE_NULLABLE = false;

		public static final boolean PRIZE_COUNT_NULLABLE = false;

		public static final boolean PRIZE_AVAILABLE_AT_NULLABLE = false;

		public static final boolean ACCEPTED_BY_NULLABLE = true;

		public static final boolean ACCEPTED_AT_NULLABLE = true;

		public static final boolean REFUSAL_DEADLINE_NULLABLE = true;

		public static final boolean REFUSED_BY_NULLABLE = true;

		public static final boolean REFUSED_AT_NULLABLE = true;

		public static final boolean REFUSED_PRIZE_COUNT_NULLABLE = true;

		public static final boolean IS_TAX_PAID_BY_SEAT_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean ORIGINAL_PRIZE_ID_NULLABLE = true;

		public static final boolean LOTTERY_DRAW_ID_NULLABLE = true;

		public static final boolean TROPHY_EVALUATION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_COMMUNITY_HIGHLIGHT_ENTITY {

		public static final boolean COMMUNITY_HIGHLIGHT_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final int LINK_URL_LENGTH = 300;
		public static final boolean LINK_URL_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_MAILING_LIST_ENTITY {

		public static final boolean MAILING_LIST_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int MAILING_LIST_CODE_LENGTH = 30;
		public static final boolean MAILING_LIST_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_MAILING_LIST_ITEM_ENTITY {

		public static final boolean MAILING_LIST_ITEM_ID_NULLABLE = false;

		public static final boolean MAILING_LIST_ID_NULLABLE = false;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_ENTITY {

		public static final boolean GALLERY_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int GALLERY_NAME_LENGTH = 100;
		public static final boolean GALLERY_NAME_NULLABLE = false;

		public static final int GALLERY_DESCRIPTION_LENGTH = 100;
		public static final boolean GALLERY_DESCRIPTION_NULLABLE = true;

		public static final boolean THUMBNAIL_IMAGE_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_KEYWORD_ENTITY {

		public static final boolean KEYWORD_ID_NULLABLE = false;

		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_KEYWORD_ENTITY {

		public static final boolean GALLERY_KEYWORD_ID_NULLABLE = false;

		public static final boolean GALLERY_ID_NULLABLE = false;

		public static final boolean KEYWORD_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ENTITY {

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final boolean GALLERY_ID_NULLABLE = false;

		public static final int MEDIA_NAME_LENGTH = 100;
		public static final boolean MEDIA_NAME_NULLABLE = true;

		public static final int MEDIA_DESCRIPTION_LENGTH = 100;
		public static final boolean MEDIA_DESCRIPTION_NULLABLE = true;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final boolean THUMBNAIL_IMAGE_ID_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean IS_MAIN_MEDIA_NULLABLE = false;

		public static final boolean IS_DOWNLOAD_ALLOWED_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_KEYWORD_ENTITY {

		public static final boolean GALLERY_MEDIA_KEYWORD_ID_NULLABLE = false;

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final boolean KEYWORD_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_LIKE_ENTITY {

		public static final boolean GALLERY_MEDIA_LIKE_ID_NULLABLE = false;

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ARTICLE_ENTITY {

		public static final boolean GALLERY_MEDIA_ARTICLE_ID_NULLABLE = false;

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GM_SEARCH_INDEX_ENTITY {

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final int MEDIA_NAME_LENGTH = 100;
		public static final boolean MEDIA_NAME_NULLABLE = true;

		public static final int MEDIA_DESCRIPTION_LENGTH = 100;
		public static final boolean MEDIA_DESCRIPTION_NULLABLE = true;

		public static final int KEYWORDS_LENGTH = 200;
		public static final boolean KEYWORDS_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_MEDIA_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final boolean GALLERY_MEDIA_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_ARTICLE_IMAGE_ENTITY {

		public static final boolean ARTICLE_IMAGE_ID_NULLABLE = false;

		public static final boolean ARTICLE_ID_NULLABLE = false;

		public static final boolean IMAGE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final boolean GALLERY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GMA_ACTIVITY_ENTITY {

		public static final boolean ACTIVITY_ID_NULLABLE = false;

		public static final boolean GALLERY_MEDIA_ARTICLE_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCM_GALLERY_SETTING_ENTITY {

		public static final boolean GALLERY_SETTING_ID_NULLABLE = false;

		public static final boolean GALLERY_ID_NULLABLE = false;

		public static final boolean MEMBER_ID_NULLABLE = false;

		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_DOCUMENT_ENTITY {

		public static final boolean PRIZE_DOCUMENT_ID_NULLABLE = false;

		public static final boolean PRIZE_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_EMAIL_ENTITY {

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final int EMAIL_FROM_LENGTH = 1000;
		public static final boolean EMAIL_FROM_NULLABLE = false;

		public static final int EMAIL_TO_LENGTH = 1000;
		public static final boolean EMAIL_TO_NULLABLE = true;

		public static final int EMAIL_CC_LENGTH = 1000;
		public static final boolean EMAIL_CC_NULLABLE = true;

		public static final int EMAIL_BCC_LENGTH = 1000;
		public static final boolean EMAIL_BCC_NULLABLE = true;

		public static final int SUBJECT_LENGTH = 300;
		public static final boolean SUBJECT_NULLABLE = false;

		public static final boolean BODY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_PRIZE_NOTIFICATION_ENTITY {

		public static final boolean PRIZE_NOTIFICATION_ID_NULLABLE = false;

		public static final boolean PRIZE_ID_NULLABLE = false;

		public static final int EMAIL_NOTIFICATION_TYPE_LENGTH = 1;
		public static final boolean EMAIL_NOTIFICATION_TYPE_NULLABLE = false;

		public static final boolean EMAIL_ID_NULLABLE = false;

		public static final boolean SENT_BY_NULLABLE = false;

		public static final boolean SENT_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_DISTRICT_ENTITY {

		public static final boolean USER_DISTRICT_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean DISTRICT_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_REGION_ENTITY {

		public static final boolean USER_REGION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ACCOUNT_GROUP_ENTITY {

		public static final boolean USER_ACCOUNT_GROUP_ID_NULLABLE = false;

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int USER_ACCOUNT_GROUP_NUMBER_LENGTH = 30;
		public static final boolean USER_ACCOUNT_GROUP_NUMBER_NULLABLE = false;

		public static final boolean PARENT_USER_ACCOUNT_GROUP_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean MASTER_UA_GROUP_ITEM_ID_NULLABLE = true;

		public static final boolean SLAVE_UA_GROUP_ITEM_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_ACCOUNT_GROUP_ITEM_ENTITY {

		public static final boolean USER_ACCOUNT_GROUP_ITEM_ID_NULLABLE = false;

		public static final boolean USER_ACCOUNT_GROUP_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_DEPARTMENT_ENTITY {

		public static final boolean DEPARTMENT_ID_NULLABLE = false;

		public static final int DEPARTMENT_CODE_LENGTH = 30;
		public static final boolean DEPARTMENT_CODE_NULLABLE = false;

		public static final int DEPARTMENT_NAME_LENGTH = 50;
		public static final boolean DEPARTMENT_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSC_SALE_FORCE_VALIDATION_ENTITY {

		public static final boolean SALE_FORCE_VALIDATION_ID_NULLABLE = false;

		public static final boolean SALE_REGISTRATION_ID_NULLABLE = false;

		public static final boolean COMPETITION_ID_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 500;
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

	public static final class DSC_SPINNING_WHEEL_PERIOD_ENTITY {

		public static final boolean LOTTERY_PERIOD_ID_NULLABLE = false;

		public static final int SPINNING_WHEEL_PERIOD_STATE_LENGTH = 1;
		public static final boolean SPINNING_WHEEL_PERIOD_STATE_NULLABLE = false;

		public static final int SPINNING_WHEEL_THEME_LENGTH = 1;
		public static final boolean SPINNING_WHEEL_THEME_NULLABLE = false;

		public static final boolean COINS_PER_ATTEMPT_NULLABLE = false;

		public static final boolean EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE = false;

		public static final boolean MINIMAL_COINS_FOR_WIN_NULLABLE = false;

		public static final boolean MINIMAL_NO_WINNING_DRAWS_NULLABLE = false;

		public static final boolean MAXIMAL_DRAWS_PER_DAY_NULLABLE = true;

		public static final boolean MAXIMAL_WON_PRIZES_NULLABLE = true;

		public static final int TOP_LINE_LENGTH = 100;
		public static final boolean TOP_LINE_NULLABLE = true;

		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = true;

		public static final int SUBTITLE_LENGTH = 100;
		public static final boolean SUBTITLE_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	/* ** END OF GENERATED CODE * **/

}
