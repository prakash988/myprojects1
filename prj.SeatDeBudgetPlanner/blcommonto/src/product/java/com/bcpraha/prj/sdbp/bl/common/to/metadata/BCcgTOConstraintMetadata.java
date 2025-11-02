package com.bcpraha.prj.sdbp.bl.common.to.metadata;

/**
 * <p>
 * Title: {@link BCcgTOConstraintMetadata}
 * </p>
 * <p>
 * Description:  TO constraint metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.07.2019 10:26
 */
public final class BCcgTOConstraintMetadata {

	/**
	 * Constructs {@link BCcgTOConstraintMetadata}
	 */
	private BCcgTOConstraintMetadata() {
	}

	public static final class DSY_USER_ENTITY {

		public static final boolean USER_ID_NULLABLE = false;

		public static final int PORTAL_USER_IDENT_LENGTH = 30;
		public static final boolean PORTAL_USER_IDENT_NULLABLE = false;

		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 50;
		public static final boolean FIRST_NAME_NULLABLE = true;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final int CAR_MODEL_NAME_LENGTH = 50;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = false;

		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;

		public static final boolean IS_CHANNEL_NULLABLE = false;

		public static final boolean IS_SYSTEM_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_VALUE_LEVEL_ENTITY {

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_YEAR_ENTITY {

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_INSTRUMENT_ENTITY {

		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_FORECAST_PI_ENTITY {

		public static final boolean FORECAST_PI_ID_NULLABLE = false;

		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;

		public static final int FORECAST_PERIOD_TYPE_LENGTH = 4;
		public static final boolean FORECAST_PERIOD_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PI_INPUT_ENTITY {

		public static final boolean PI_INPUT_ID_NULLABLE = false;

		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;

		public static final boolean VOLUME_BASIS_VERSION_ID_NULLABLE = true;

		public static final int INPUT_NAME_LENGTH = 50;
		public static final boolean INPUT_NAME_NULLABLE = false;

		public static final int INPUT_COMMENT_LENGTH = 150;
		public static final boolean INPUT_COMMENT_NULLABLE = true;

		public static final boolean IS_FINAL_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_FORECAST_PI_INPUT_ENTITY {

		public static final boolean PI_INPUT_ID_NULLABLE = false;

		public static final boolean FORECAST_PI_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PI_VERSION_ENTITY {

		public static final boolean PI_VERSION_ID_NULLABLE = false;

		public static final boolean PI_INPUT_ID_NULLABLE = false;

		public static final int VERSION_NAME_LENGTH = 50;
		public static final boolean VERSION_NAME_NULLABLE = false;

		public static final int VERSION_COMMENT_LENGTH = 150;
		public static final boolean VERSION_COMMENT_NULLABLE = true;

		public static final boolean IS_FINAL_NULLABLE = false;

		public static final boolean IS_TRANSMITTED_TO_DWH_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_SHEET_ENTITY {

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean PI_VERSION_ID_NULLABLE = true;

		public static final boolean PI_INPUT_ID_NULLABLE = true;

		public static final boolean LOCKED_BY_USER_ID_NULLABLE = true;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean BASIS_PLANNING_SHEET_ID_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 200;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = false;

		public static final boolean DELETED_NULLABLE = false;

		public static final int DELETE_COMMENT_LENGTH = 150;
		public static final boolean DELETE_COMMENT_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_VOLUME_VALUE_ENTITY {

		public static final boolean PS_VOLUME_VALUE_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean VALUE_NULLABLE = true;

		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SEASONAL_CURVE_ENTITY {

		public static final boolean SEASONAL_CURVE_ID_NULLABLE = false;

		public static final int SEASONAL_CURVE_NAME_LENGTH = 50;
		public static final boolean SEASONAL_CURVE_NAME_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SEASONAL_CURVE_ITEM_ENTITY {

		public static final boolean SEASONAL_CURVE_ITEM_ID_NULLABLE = false;

		public static final boolean SEASONAL_CURVE_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final boolean VALUE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_VALUE_CONTEXT_ENTITY {

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final int VALUE_CONTEXT_TYPE_LENGTH = 1;
		public static final boolean VALUE_CONTEXT_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_VOLUME_VALUE_HISTORY_ENTITY {

		public static final boolean PS_VOLUME_VALUE_HISTORY_ID_NULLABLE = false;

		public static final boolean PS_VOLUME_VALUE_ID_NULLABLE = false;

		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final int VALUE_TYPE_LENGTH = 1;
		public static final boolean VALUE_TYPE_NULLABLE = false;

		public static final boolean VALUE_NULLABLE = true;

		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_SHEET_RELATION_ENTITY {

		public static final boolean PLANNING_SHEET_RELATION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean COMPARED_PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_CONTEXT_ENTITY {

		public static final boolean CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = true;

		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = true;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_CONTEXT_ENTITY {

		public static final boolean CAR_MODEL_CONTEXT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_CC_CONTEXT_ENTITY {

		public static final boolean PS_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean PLANNING_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_CM_CONTEXT_ENTITY {

		public static final boolean PS_CM_CONTEXT_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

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

		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 10;
		public static final boolean RESOURCE_DATA_FORMAT_TYPE_NULLABLE = false;

		public static final boolean DATA_SIZE_NULLABLE = false;

		public static final boolean STORED_DATA_SIZE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_ATTACHMENT_CONTEXT_ENTITY {

		public static final boolean ATTACHMENT_CONTEXT_ID_NULLABLE = false;

		public static final boolean PS_COMMENT_ID_NULLABLE = true;

		public static final boolean SS_ASSISTANT_COMMENT_ID_NULLABLE = true;

		public static final boolean SPECIAL_CMR_COMMENT_ID_NULLABLE = true;

		public static final boolean UPE_COMMENT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DRE_ATTACHMENT_ENTITY {

		public static final boolean ATTACHMENT_ID_NULLABLE = false;

		public static final boolean ATTACHMENT_CONTEXT_ID_NULLABLE = false;

		public static final int ATTACHMENT_NAME_LENGTH = 100;
		public static final boolean ATTACHMENT_NAME_NULLABLE = false;

		public static final int ATTACHMENT_FILENAME_LENGTH = 512;
		public static final boolean ATTACHMENT_FILENAME_NULLABLE = true;

		public static final boolean ATTACHMENT_COMMENT_NULLABLE = true;

		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_COMMENT_ENTITY {

		public static final boolean PS_COMMENT_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_STATE_HISTORY_ENTITY {

		public static final boolean PS_STATE_HISTORY_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VOLUME_PLANNING_SHEET_ENTITY {

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean LAST_DWH_TRANSMISSION_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_PLANNING_SHEET_ENTITY {

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean CC_GROUP_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_ENTITY {

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean ASSISTANT_DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_ACTION_ENTITY {

		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean GS_ACTION_DEF_ID_NULLABLE = true;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean ACTION_DESCRIPTION_NULLABLE = true;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESR_GS_ACTION_DEF_ENTITY {

		public static final boolean GS_ACTION_DEF_ID_NULLABLE = false;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final boolean EXTERNAL_GS_ACTION_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_ACTION_ITEM_ENTITY {

		public static final boolean SS_ASSISTANT_ACTION_ITEM_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;

		public static final boolean LAST_SS_AA_ITEM_HISTORY_ID_NULLABLE = true;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = true;

		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean CURRENT_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_PRICE_PER_CAR_RATE_NULLABLE = true;

		public static final boolean PLANNED_PRICE_PER_CAR_NULLABLE = true;

		public static final boolean PAYED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final boolean APPLICATION_COUNT_NULLABLE = true;

		public static final boolean INVOICED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean APPLICATION_WARNING_NULLABLE = false;

		public static final boolean VERIFIED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_TOTAL_ITEM_ENTITY {

		public static final boolean SS_ASSISTANT_TOTAL_ITEM_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_TOTAL_PRICE_NULLABLE = true;

		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final boolean MAX_PRICE_PER_CAR_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_SS_VALUE_ENTITY {

		public static final boolean PS_SS_VALUE_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean TOTAL_PRICE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_AA_ITEM_HISTORY_ENTITY {

		public static final boolean SS_AA_ITEM_HISTORY_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ACTION_ITEM_ID_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = true;

		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean CURRENT_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_PRICE_PER_CAR_RATE_NULLABLE = true;

		public static final boolean PLANNED_PRICE_PER_CAR_NULLABLE = true;

		public static final boolean PAYED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final boolean APPLICATION_COUNT_NULLABLE = true;

		public static final boolean INVOICED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean VERIFIED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_ALIAS_ENTITY {

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean IS_PARENT_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_ALIAS_ITEM_ENTITY {

		public static final boolean CC_ALIAS_ITEM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ALIAS_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_GROUP_ENTITY {

		public static final boolean CC_GROUP_ID_NULLABLE = false;

		public static final int CC_GROUP_NAME_LENGTH = 50;
		public static final boolean CC_GROUP_NAME_NULLABLE = false;

		public static final int EXTERNAL_GROUP_CODE_LIST_LENGTH = 50;
		public static final boolean EXTERNAL_GROUP_CODE_LIST_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_GROUP_ITEM_ENTITY {

		public static final boolean CC_GROUP_ITEM_ID_NULLABLE = false;

		public static final boolean CC_GROUP_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_USER_RELATION_ENTITY {

		public static final boolean PS_USER_RELATION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final boolean IS_LAST_VISITED_NULLABLE = false;

		public static final boolean LAST_VISIT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_STRUCTURE_ENTITY {

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final int CC_STRUCTURE_NAME_LENGTH = 50;
		public static final boolean CC_STRUCTURE_NAME_NULLABLE = false;

		public static final int CC_STRUCTURE_CODE_LENGTH = 30;
		public static final boolean CC_STRUCTURE_CODE_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean MAJOR_VERSION_NULLABLE = true;

		public static final boolean MINOR_VERSION_NULLABLE = true;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_STRUCTURE_ITEM_ENTITY {

		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean PARENT_CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = true;

		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = true;

		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 300;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final boolean IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = false;

		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_PUBLISHED_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_GROUP_ITEM_CONTEXT_ENTITY {

		public static final boolean CC_GROUP_ITEM_CONTEXT_ID_NULLABLE = false;

		public static final boolean CC_GROUP_ITEM_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_GROUP_CONTEXT_ENTITY {

		public static final boolean CC_GROUP_CONTEXT_ID_NULLABLE = false;

		public static final boolean CC_GROUP_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SPECIAL_CAR_MODEL_RATIO_ENTITY {

		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final boolean SPECIAL_CMR_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SPECIAL_CM_RATIO_ITEM_ENTITY {

		public static final boolean SPECIAL_CM_RATIO_ITEM_ID_NULLABLE = false;

		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VOLUME_ASSISTANT_ENTITY {

		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VA_ORDER_STATUS_ITEM_ENTITY {

		public static final boolean VA_ORDER_STATUS_ITEM_ID_NULLABLE = false;

		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int ORDER_STATUS_LENGTH = 2;
		public static final boolean ORDER_STATUS_NULLABLE = false;

		public static final boolean SCHEDULED_YEAR_NULLABLE = true;

		public static final boolean SCHEDULED_WEEK_NULLABLE = true;

		public static final boolean VALUE_NULLABLE = true;

		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VA_FORERUN_ORDER_ENTITY {

		public static final boolean VA_FORERUN_ORDER_ID_NULLABLE = false;

		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;

		public static final boolean MONTH_INDEX_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VA_FORERUN_ORDER_ITEM_ENTITY {

		public static final boolean VA_FORERUN_ORDER_ITEM_ID_NULLABLE = false;

		public static final boolean VA_FORERUN_ORDER_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final boolean VOLUME_VALUE_FROM_OS_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_FROM_OS_NULLABLE = true;

		public static final boolean VOLUME_VALUE_FROM_UIS_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_FROM_UIS_NULLABLE = true;

		public static final boolean UIS_VALUE_NULLABLE = true;

		public static final boolean UIS_SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean UIS_SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean VOLUME_VALUE_FROM_UDS_NULLABLE = true;

		public static final boolean VOLUME_VALUE_RATE_FROM_UDS_NULLABLE = true;

		public static final boolean UDS_VALUE_NULLABLE = true;

		public static final boolean UDS_SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean UDS_SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VA_OS_RELEVANCE_ENTITY {

		public static final boolean VA_ORDER_STATUS_RELEVANCE_ID_NULLABLE = false;

		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;

		public static final int ORDER_STATUS_LENGTH = 2;
		public static final boolean ORDER_STATUS_NULLABLE = false;

		public static final boolean SCHEDULED_YEAR_NULLABLE = true;

		public static final boolean SCHEDULED_WEEK_NULLABLE = true;

		public static final boolean MONTH_INDEX_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SB_PLANNING_SHEET_ENTITY {

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean VOLUME_BASIS_VERSION_ID_NULLABLE = true;

		public static final boolean FORECAST_SB_PLANNING_SHEET_ID_NULLABLE = true;

		public static final boolean SEASONAL_CURVE_ID_NULLABLE = true;

		public static final int STOCK_BALANCING_NAME_LENGTH = 50;
		public static final boolean STOCK_BALANCING_NAME_NULLABLE = false;

		public static final int STOCK_BALANCING_TYPE_LENGTH = 1;
		public static final boolean STOCK_BALANCING_TYPE_NULLABLE = false;

		public static final int STOCK_BALANCING_MODE_LENGTH = 1;
		public static final boolean STOCK_BALANCING_MODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_SB_VALUE_ENTITY {

		public static final boolean PS_SB_VALUE_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean IMPORTER_STOCK_NULLABLE = true;

		public static final boolean DEALER_STOCK_NULLABLE = true;

		public static final boolean PRODUCTION_NULLABLE = true;

		public static final boolean STOCK_INDEX_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_SB_MARKET_VALUE_ENTITY {

		public static final boolean PS_SB_MARKET_VALUE_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean BUDGET_VALUE_NULLABLE = true;

		public static final boolean CURRENT_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_SS_ACTION_ENTITY {

		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean GS_ACTION_DEF_ID_NULLABLE = true;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = true;

		public static final boolean ABSTRACT_ACTION_START_DATE_NULLABLE = true;

		public static final boolean ABSTRACT_ACTION_END_DATE_NULLABLE = true;

		public static final int ABSTRACT_VALUE_CONTEXT_TYPE_LENGTH = 1;
		public static final boolean ABSTRACT_VALUE_CONTEXT_TYPE_NULLABLE = true;

		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PS_SS_ACTION_CC_CONTEXT_ENTITY {

		public static final boolean PS_SS_ACTION_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_VC_ASSISTANT_ENTITY {

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ACTION_ASSISTANT_ENTITY {

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_ACTION_REL_ENTITY {

		public static final boolean SS_ASSISTANT_ACTION_REL_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_SS_ASSISTANT_COMMENT_ENTITY {

		public static final boolean SS_ASSISTANT_COMMENT_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;

		public static final boolean SS_ASSISTANT_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_PROPERTY_ENTITY {

		public static final boolean PROPERTY_ID_NULLABLE = false;

		public static final int PROPERTY_CODE_LENGTH = 30;
		public static final boolean PROPERTY_CODE_NULLABLE = false;

		public static final int PROPERTY_DATA_TYPE_LENGTH = 1;
		public static final boolean PROPERTY_DATA_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_PROPERTY_VALUE_ENTITY {

		public static final boolean PROPERTY_VALUE_ID_NULLABLE = false;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final boolean DATE_TIME_VALE_NULLABLE = true;

		public static final int STRING_VALUE_LENGTH = 1000;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final boolean CLOB_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_PROPERTY_VALUE_ENTITY {

		public static final boolean PROPERTY_VALUE_ID_NULLABLE = false;

		public static final boolean PROPERTY_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SPECIAL_CMR_CC_CONTEXT_ENTITY {

		public static final boolean SPECIAL_CMR_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_UPE_CC_CONTEXT_ENTITY {

		public static final boolean UPE_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_UPE_ENTITY {

		public static final boolean UPE_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final boolean UPE_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_UPE_ITEM_ENTITY {

		public static final boolean UPE_ITEM_ID_NULLABLE = false;

		public static final boolean UPE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final boolean YEAR_NULLABLE = true;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean LAST_UPE_ITEM_HISTORY_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_UPE_ITEM_HISTORY_ENTITY {

		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = false;

		public static final boolean UPE_ITEM_ID_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SCMR_ITEM_HISTORY_ENTITY {

		public static final boolean SCMR_ITEM_HISTORY_ID_NULLABLE = false;

		public static final boolean SPECIAL_CM_RATIO_ITEM_ID_NULLABLE = false;

		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_UPE_COMMENT_ENTITY {

		public static final boolean UPE_COMMENT_ID_NULLABLE = false;

		public static final boolean UPE_ID_NULLABLE = false;

		public static final boolean UPE_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPL_SPECIAL_CMR_COMMENT_ENTITY {

		public static final boolean SPECIAL_CMR_COMMENT_ID_NULLABLE = false;

		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;

		public static final boolean SPECIAL_CMR_COMMENT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_VPS_DWH_TRANSMISSION_ENTITY {

		public static final boolean VPS_DWH_TRANSMISSION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean IS_TRANSMITTED_NULLABLE = false;

		public static final boolean DWH_TRANSMISSION_DATE_NULLABLE = false;

		public static final boolean DWH_TRANSMISSION_USER_ID_NULLABLE = false;

		public static final boolean DWH_TRANSMISSION_END_DATE_NULLABLE = true;

		public static final boolean DWH_TRANSMISSION_END_USER_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LRP_REPORT_ENTITY {

		public static final boolean REPORT_ID_NULLABLE = false;

		public static final int REPORT_NAME_LENGTH = 50;
		public static final boolean REPORT_NAME_NULLABLE = false;

		public static final int REPORT_CODE_LENGTH = 30;
		public static final boolean REPORT_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LRP_REPORT_CC_CONTEXT_ENTITY {

		public static final boolean REPORT_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean REPORT_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final int COLOR_LENGTH = 6;
		public static final boolean COLOR_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ENTITY {

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = true;

		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = true;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = true;

		public static final int CREATED_AT_LENGTH = 20;
		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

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

		public static final int EXTERNAL_USER_ROLE_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_USER_ROLE_CODE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SESSION_ENTITY {

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean LOGIN_DATE_NULLABLE = false;

		public static final boolean LAST_ACTIVITY_AT_NULLABLE = false;

		public static final boolean LOGOUT_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYS_CONFIGURATION_ENTITY {

		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;

		public static final int MANDANT_LENGTH = 1;
		public static final boolean MANDANT_NULLABLE = false;

		public static final boolean NEXT_PROMOTE_ACTION_NUMBER_NULLABLE = false;

		public static final boolean NEXT_TOC_TEXT_BLOCK_NUMBER_NULLABLE = false;

		public static final boolean NEXT_TRANSPORT_PP_NUMBER_NULLABLE = false;

		public static final boolean NEXT_STOCK_PP_NUMBER_NULLABLE = false;

		public static final boolean NEXT_CORRECTION_PP_NUMBER_NULLABLE = false;

		public static final boolean NEXT_CC_CHANNEL_NUMBER_NULLABLE = false;

		public static final boolean IS_FORECAST_V_PLAN_SUPPORTED_NULLABLE = false;

		public static final boolean IS_POTENTIAL_V_PLAN_SUPPORTED_NULLABLE = false;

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

		public static final boolean IS_SCANNED_NULLABLE = false;

		public static final int VIRUS_SCAN_VERSION_LENGTH = 50;
		public static final boolean VIRUS_SCAN_VERSION_NULLABLE = true;

		public static final int VIRUS_SCAN_RESULT_LENGTH = 1;
		public static final boolean VIRUS_SCAN_RESULT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PROMOTE_ACTION_ENTITY {

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final int PROMOTE_ACTION_CODE_LENGTH = 30;
		public static final boolean PROMOTE_ACTION_CODE_NULLABLE = false;

		public static final int PROMOTE_ACTION_NAME_LENGTH = 100;
		public static final boolean PROMOTE_ACTION_NAME_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final int PROMOTE_ACTION_CAR_BRAND_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_CAR_BRAND_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = false;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final int SALES_TYPE_LENGTH = 1;
		public static final boolean SALES_TYPE_NULLABLE = true;

		public static final boolean BASELINE_BUDGET_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CURRENT_PA_VERSION_ID_NULLABLE = true;

		public static final boolean EXTERNAL_DATA_UPDATED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_CAR_MODEL_ENTITY {

		public static final boolean PA_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_CUSTOMER_CATEGORY_ENTITY {

		public static final boolean PA_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_EXTERNAL_ACTION_ENTITY {

		public static final boolean PA_EXTERNAL_ACTION_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PROMOTE_ACTION_DOCUMENT_ENTITY {

		public static final boolean PROMOTE_ACTION_DOCUMENT_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PROMOTE_ACTION_VERSION_ENTITY {

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean VERSION_NUMBER_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final int PROMOTE_ACTION_VERSION_STATE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_VERSION_STATE_NULLABLE = false;

		public static final boolean VOLUME_PLANNING_SHEET_ID_NULLABLE = true;

		public static final boolean STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean PUBLISHED_BY_NULLABLE = true;

		public static final boolean PUBLISHED_AT_NULLABLE = true;

		public static final int TOC_DESCRIPTION_LENGTH = 60;
		public static final boolean TOC_DESCRIPTION_NULLABLE = true;

		public static final boolean PROGNOSIS_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final boolean PROGNOSIS_ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final int PROGNOSIS_CAR_TRAFFIC_LIGHT_LENGTH = 1;
		public static final boolean PROGNOSIS_CAR_TRAFFIC_LIGHT_NULLABLE = true;

		public static final boolean PROGNOSIS_PLANNED_BUDGET_NULLABLE = true;

		public static final boolean PROGNOSIS_ACTUAL_AMOUNT_NULLABLE = true;

		public static final int PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_LENGTH = 1;
		public static final boolean PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean ACTUAL_DATA_REFERENCE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PROMOTE_ACTION_TYPE_ENTITY {

		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = false;

		public static final int PROMOTE_ACTION_TYPE_CODE_LENGTH = 30;
		public static final boolean PROMOTE_ACTION_TYPE_CODE_NULLABLE = false;

		public static final int PROMOTE_ACTION_TYPE_NAME_LENGTH = 50;
		public static final boolean PROMOTE_ACTION_TYPE_NAME_NULLABLE = false;

		public static final int BUDGET_STRATEGY_TYPE_LENGTH = 1;
		public static final boolean BUDGET_STRATEGY_TYPE_NULLABLE = false;

		public static final int EXTERNAL_ACTION_TYPE_LENGTH = 1;
		public static final boolean EXTERNAL_ACTION_TYPE_NULLABLE = true;

		public static final int DEFAULT_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DEFAULT_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final int DEFAULT_SALES_TYPE_LENGTH = 1;
		public static final boolean DEFAULT_SALES_TYPE_NULLABLE = true;

		public static final boolean IS_TOC_TEXT_BLOCK_SUPPORTED_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PA_TYPE_GROUP_ENTITY {

		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = false;

		public static final int PA_TYPE_GROUP_CODE_LENGTH = 30;
		public static final boolean PA_TYPE_GROUP_CODE_NULLABLE = false;

		public static final int PA_TYPE_GROUP_NAME_LENGTH = 100;
		public static final boolean PA_TYPE_GROUP_NAME_NULLABLE = false;

		public static final boolean IS_CAR_RELATED_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PROMOTE_ACTION_SECTION_ENTITY {

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final int PROMOTE_ACTION_SECTION_TYPE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_TYPE_NULLABLE = false;

		public static final int PROMOTE_ACTION_SECTION_STATE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_STATE_NULLABLE = false;

		public static final boolean STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean PLANNED_BUDGET_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean ACTUAL_BUDGET_NULLABLE = true;

		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_SECTION_APPROVAL_ENTITY {

		public static final boolean PA_SECTION_APPROVAL_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final int APPROVAL_STATE_LENGTH = 1;
		public static final boolean APPROVAL_STATE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = true;

		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final boolean APPROVED_IN_VERSION_ID_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_SECTION_DOCUMENT_ENTITY {

		public static final boolean PA_SECTION_DOCUMENT_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = false;

		public static final int DOCUMENT_TYPE_LENGTH = 1;
		public static final boolean DOCUMENT_TYPE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_BUDGET_PLAN_ITEM_ENTITY {

		public static final boolean PA_BUDGET_PLAN_ITEM_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean TOTAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean TOTAL_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_BUDGET_PER_CAR_RATE_NULLABLE = true;

		public static final boolean PLANNED_BUDGET_PER_CAR_NULLABLE = true;

		public static final boolean PLANNED_BUDGET_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PA_PARAMETER_ENTITY {

		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = true;

		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = true;

		public static final int PROMOTE_ACTION_SECTION_TYPE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_TYPE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PAP_APPROVAL_USER_ROLE_ENTITY {

		public static final boolean PAP_APPROVAL_USER_ROLE_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PACC_APPROVAL_USER_ROLE_ENTITY {

		public static final boolean PACC_APPROVAL_USER_ROLE_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY {

		public static final boolean PA_BUDGET_ACTUAL_ITEM_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final boolean ACTUAL_AMOUNT_PER_CAR_NULLABLE = true;

		public static final boolean ACTUAL_AMOUNT_NULLABLE = true;

		public static final boolean ACTUAL_UPE_NULLABLE = true;

		public static final boolean FORECAST_CAR_COUNT_NULLABLE = true;

		public static final boolean FORECAST_AMOUNT_PER_CAR_NULLABLE = true;

		public static final boolean FORECAST_AMOUNT_NULLABLE = true;

		public static final boolean FORECAST_UPE_NULLABLE = true;

		public static final boolean TOTAL_CAR_COUNT_NULLABLE = true;

		public static final boolean TOTAL_AMOUNT_PER_CAR_NULLABLE = true;

		public static final boolean TOTAL_AMOUNT_NULLABLE = true;

		public static final boolean TOTAL_UPE_NULLABLE = true;

		public static final boolean FWOP_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final boolean FWOP_FORECAST_AMOUNT_NULLABLE = true;

		public static final boolean FWIP_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final boolean FWIP_ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final boolean FWIP_FORECAST_AMOUNT_NULLABLE = true;

		public static final boolean FWIP_ACTUAL_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESR_NADIN_ACTION_DEF_ENTITY {

		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_EXT_INCENTIVE_ACTION_ENTITY {

		public static final boolean EXTERNAL_INCENTIVE_ACTION_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean YEAR_NULLABLE = false;

		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = false;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final int ACTION_STATE_LENGTH = 1;
		public static final boolean ACTION_STATE_NULLABLE = false;

		public static final int ACCOUNT_NAME_LENGTH = 100;
		public static final boolean ACCOUNT_NAME_NULLABLE = true;

		public static final int BUDGET_NAME_LENGTH = 100;
		public static final boolean BUDGET_NAME_NULLABLE = true;

		public static final boolean NEW_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean NEW_APPLICATION_AMOUNT_NULLABLE = true;

		public static final boolean EXPORTED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean EXPORTED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final boolean BOOKED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean BOOKED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final boolean DECLINED_APPLICATION_COUNT_NULLABLE = true;

		public static final boolean DECLINED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_EXTERNAL_BANK_ACTION_ENTITY {

		public static final boolean EXTERNAL_BANK_ACTION_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean VKF_BANK_ACTION_GROUP_ID_NULLABLE = false;

		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final int RESPONSIBLE_USER_ROLE_NAME_LENGTH = 100;
		public static final boolean RESPONSIBLE_USER_ROLE_NAME_NULLABLE = true;

		public static final int INVOICE_RECIPIENT_UR_NAME_LENGTH = 100;
		public static final boolean INVOICE_RECIPIENT_UR_NAME_NULLABLE = true;

		public static final int INVOICE_ISSUER_NAME_LENGTH = 100;
		public static final boolean INVOICE_ISSUER_NAME_NULLABLE = true;

		public static final int CREATED_BY_USER_NAME_LENGTH = 100;
		public static final boolean CREATED_BY_USER_NAME_NULLABLE = true;

		public static final boolean CREATED_AT_NULLABLE = true;

		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final boolean AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_EXTERNAL_SYSTEM_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final int EXTERNAL_SYSTEM_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_SYSTEM_CODE_NULLABLE = false;

		public static final int EXTERNAL_SYSTEM_NAME_LENGTH = 50;
		public static final boolean EXTERNAL_SYSTEM_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BASELINE_BUDGET_ENTITY {

		public static final boolean BASELINE_BUDGET_ID_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;

		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final int BASELINE_BUDGET_NAME_LENGTH = 100;
		public static final boolean BASELINE_BUDGET_NAME_NULLABLE = false;

		public static final boolean VERSION_NUMBER_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BASELINE_BUDGET_ITEM_ENTITY {

		public static final boolean BASELINE_BUDGET_ITEM_ID_NULLABLE = false;

		public static final boolean BASELINE_BUDGET_ID_NULLABLE = false;

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final boolean UPE_NULLABLE = true;

		public static final boolean BUDGET_NULLABLE = true;

		public static final boolean LEASING_RATE_NULLABLE = true;

		public static final boolean FINANCING_RATE_NULLABLE = true;

		public static final boolean SERVICE_RATE_NULLABLE = true;

		public static final boolean MAINTENANCE_RATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LBU_BB_CC_CONTEXT_ENTITY {

		public static final boolean BASELINE_BUDGET_CC_CONTEXT_ID_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CLUSTER_ENTITY {

		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = false;

		public static final int CUSTOMER_CLUSTER_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CLUSTER_CODE_NULLABLE = false;

		public static final int CUSTOMER_CLUSTER_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CLUSTER_NAME_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean PROCESSING_TYPE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BUDGET_ANALYSIS_ENTITY {

		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;

		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final int BUDGET_ANALYSIS_TYPE_LENGTH = 1;
		public static final boolean BUDGET_ANALYSIS_TYPE_NULLABLE = false;

		public static final int BUDGET_ANALYSIS_NAME_LENGTH = 100;
		public static final boolean BUDGET_ANALYSIS_NAME_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final int VISIBILITY_TYPE_LENGTH = 1;
		public static final boolean VISIBILITY_TYPE_NULLABLE = false;

		public static final int SOURCE_MONETARY_BASIS_TYPE_LENGTH = 1;
		public static final boolean SOURCE_MONETARY_BASIS_TYPE_NULLABLE = false;

		public static final boolean SOURCE_BASELINE_BUDGET_ID_NULLABLE = true;

		public static final boolean SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE = true;

		public static final int SOURCE_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean SOURCE_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean SOURCE_PENETRATION_PERCENTAGE_NULLABLE = true;

		public static final int TARGET_MONETARY_BASIS_TYPE_LENGTH = 1;
		public static final boolean TARGET_MONETARY_BASIS_TYPE_NULLABLE = false;

		public static final boolean TARGET_BASELINE_BUDGET_ID_NULLABLE = true;

		public static final boolean TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE = true;

		public static final int TARGET_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean TARGET_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final boolean TARGET_PENETRATION_PERCENTAGE_NULLABLE = true;

		public static final boolean CAR_MODEL_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final int GROUPING_TYPE_LENGTH = 1;
		public static final boolean GROUPING_TYPE_NULLABLE = false;

		public static final int KPI_TYPE_LENGTH = 1;
		public static final boolean KPI_TYPE_NULLABLE = false;

		public static final int PA_VERSION_SELECTION_TYPE_LENGTH = 1;
		public static final boolean PA_VERSION_SELECTION_TYPE_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BA_PROMOTE_ACTION_ENTITY {

		public static final boolean BA_PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean PREFERRED_PA_VERSION_ID_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_TRANSACTION_ENTITY {

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean USER_SESSION_ID_NULLABLE = false;

		public static final int TRANSACTION_CODE_LENGTH = 500;
		public static final boolean TRANSACTION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_SELECTION_TRN_ENTITY {

		public static final boolean PA_SELECTION_TRN_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BA_PROMOTE_ACTION_TRN_ENTITY {

		public static final boolean BA_PROMOTE_ACTION_TRN_ID_NULLABLE = false;

		public static final boolean BA_PROMOTE_ACTION_ID_NULLABLE = true;

		public static final boolean PROMOTE_ACTION_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean PREFERRED_PA_VERSION_ID_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_TRANSPORT_PP_HISTORY_ENTITY {

		public static final boolean TRANSPORT_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean TRANSIT_IN_DAYS_NULLABLE = false;

		public static final boolean TRANSSHIP_IN_DAYS_NULLABLE = false;

		public static final boolean TRANSIT_TO_DEALER_IN_DAYS_NULLABLE = false;

		public static final boolean STOCK_OFFER_DELAY_IN_DAYS_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_TRANSPORT_PP_ENTITY {

		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;

		public static final int TRANSPORT_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean TRANSPORT_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean TRANSIT_IN_DAYS_NULLABLE = false;

		public static final boolean TRANSSHIP_IN_DAYS_NULLABLE = false;

		public static final boolean TRANSIT_TO_DEALER_IN_DAYS_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_TRANSSHIP_POINT_ENTITY {

		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = false;

		public static final int TRANSSHIP_POINT_CODE_LENGTH = 200;
		public static final boolean TRANSSHIP_POINT_CODE_NULLABLE = false;

		public static final int TRANSSHIP_POINT_NAME_LENGTH = 200;
		public static final boolean TRANSSHIP_POINT_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_TRANSPORT_PP_CAR_MODEL_ENTITY {

		public static final boolean TRANSPORT_PP_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_TRANSPORT_PP_CM_HISTORY_ENTITY {

		public static final boolean TRANSPORT_PP_CM_HISTORY_ID_NULLABLE = false;

		public static final boolean TRANSPORT_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_ENTITY {

		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;

		public static final int STOCK_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean STOCK_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean STOCK_IN_DAYS_NULLABLE = false;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_CAR_MODEL_ENTITY {

		public static final boolean STOCK_PP_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_HISTORY_ENTITY {

		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean STOCK_IN_DAYS_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_CM_HISTORY_ENTITY {

		public static final boolean STOCK_PP_CM_HISTORY_ID_NULLABLE = false;

		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_CC_ENTITY {

		public static final boolean STOCK_PP_CC_ID_NULLABLE = false;

		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_STOCK_PP_CC_HISTORY_ENTITY {

		public static final boolean STOCK_PP_CC_HISTORY_ID_NULLABLE = false;

		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECT_PP_CC_HISTORY_ENTITY {

		public static final boolean CORRECTION_PP_CC_HISTORY_ID_NULLABLE = false;

		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_CC_ENTITY {

		public static final boolean CORRECTION_PP_CC_ID_NULLABLE = false;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECT_PP_PC_HISTORY_ENTITY {

		public static final boolean CORRECTION_PP_PC_HISTORY_ID_NULLABLE = false;

		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;

		public static final int PR_CODE_LENGTH = 3;
		public static final boolean PR_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_HISTORY_ENTITY {

		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final int PLANNING_PARAM_DISCRIMINATOR_LENGTH = 1;
		public static final boolean PLANNING_PARAM_DISCRIMINATOR_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final int PLANNING_PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PLANNING_PARAMETER_TYPE_NULLABLE = false;

		public static final boolean CORRECTION_IN_DAYS_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_PR_CODE_ENTITY {

		public static final boolean CORRECTION_PP_PR_CODE_ID_NULLABLE = false;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final int PR_CODE_LENGTH = 3;
		public static final boolean PR_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_ENTITY {

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final int CORRECTION_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean CORRECTION_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final int PLANNING_PARAM_DISCRIMINATOR_LENGTH = 1;
		public static final boolean PLANNING_PARAM_DISCRIMINATOR_NULLABLE = false;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final int PLANNING_PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PLANNING_PARAMETER_TYPE_NULLABLE = false;

		public static final boolean CORRECTION_IN_DAYS_NULLABLE = false;

		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_NA_ENTITY {

		public static final boolean CORRECTION_PP_NA_ID_NULLABLE = false;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECT_PP_NA_HISTORY_ENTITY {

		public static final boolean CORRECTION_PP_NA_HISTORY_ID_NULLABLE = false;

		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BA_CAR_MODEL_ENTITY {

		public static final boolean BUDGET_ANALYSIS_CAR_MODEL_ID_NULLABLE = false;

		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BA_CC_ENTITY {

		public static final boolean BA_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CCS_COMPATIBILITY_ENTITY {

		public static final boolean CC_STRUCTURE_COMPATIBILITY_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean COMPATIBLE_CC_STRUCTURE_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DBU_BA_PAT_BUDGET_GROUP_ENTITY {

		public static final boolean BA_PAT_BUDGET_GROUP_ID_NULLABLE = false;

		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;

		public static final boolean PA_TYPE_BUDGET_GROUP_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LPA_PAT_BUDGET_GROUP_ENTITY {

		public static final boolean PA_TYPE_BUDGET_GROUP_ID_NULLABLE = false;

		public static final int PAT_BUDGET_GROUP_NAME_LENGTH = 100;
		public static final boolean PAT_BUDGET_GROUP_NAME_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = true;

		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = true;

		public static final boolean IS_BB_PENETRATION_SUPPORTED_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_MONTHLY_PI_ENTITY {

		public static final boolean MONTHLY_PI_ID_NULLABLE = false;

		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_MONTHLY_PI_INPUT_ENTITY {

		public static final boolean PI_INPUT_ID_NULLABLE = false;

		public static final boolean MONTHLY_PI_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_ENTITY {

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_ENTITY {

		public static final boolean CAR_ID_NULLABLE = false;

		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final int CAR_LINE_CODE_LENGTH = 30;
		public static final boolean CAR_LINE_CODE_NULLABLE = true;

		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final int CAR_LINE_GROUP_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_GROUP_NAME_NULLABLE = true;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = true;

		public static final int CAR_MODEL_NAME_LENGTH = 200;
		public static final boolean CAR_MODEL_NAME_NULLABLE = true;

		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 20;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = true;

		public static final int SPECIAL_CAR_MODEL_NAME_LENGTH = 300;
		public static final boolean SPECIAL_CAR_MODEL_NAME_NULLABLE = true;

		public static final int CAR_MODEL_YEAR_LENGTH = 50;
		public static final boolean CAR_MODEL_YEAR_NULLABLE = true;

		public static final int CAR_EQUIPMENT_LINE_CODE_LENGTH = 200;
		public static final boolean CAR_EQUIPMENT_LINE_CODE_NULLABLE = true;

		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 200;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final int CAR_COLOR_CODE_LENGTH = 30;
		public static final boolean CAR_COLOR_CODE_NULLABLE = true;

		public static final int CAR_COLOR_NAME_LENGTH = 300;
		public static final boolean CAR_COLOR_NAME_NULLABLE = true;

		public static final int CAR_MOTOR_CODE_LENGTH = 30;
		public static final boolean CAR_MOTOR_CODE_NULLABLE = true;

		public static final int CAR_MOTOR_NAME_LENGTH = 300;
		public static final boolean CAR_MOTOR_NAME_NULLABLE = true;

		public static final int CAR_FUEL_TYPE_LENGTH = 1;
		public static final boolean CAR_FUEL_TYPE_NULLABLE = true;

		public static final int CAR_STATUS_CODE_LENGTH = 30;
		public static final boolean CAR_STATUS_CODE_NULLABLE = true;

		public static final int CAR_STATUS_NAME_LENGTH = 100;
		public static final boolean CAR_STATUS_NAME_NULLABLE = true;

		public static final boolean SELLING_CONTRACT_DATE_NULLABLE = true;

		public static final boolean SELLING_CONTRACT_REPORT_DATE_NULLABLE = true;

		public static final int CUSTOMER_NUMBER_LENGTH = 30;
		public static final boolean CUSTOMER_NUMBER_NULLABLE = true;

		public static final int CUSTOMER_NAME_LENGTH = 300;
		public static final boolean CUSTOMER_NAME_NULLABLE = true;

		public static final boolean CUSTOMER_ASSIGNMENT_DATE_NULLABLE = true;

		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = true;

		public static final int PROCESSING_TYPE_CODE_LENGTH = 30;
		public static final boolean PROCESSING_TYPE_CODE_NULLABLE = true;

		public static final boolean NADIN_ORDER_DEALER_ID_NULLABLE = true;

		public static final boolean NADIN_ORDER_DATE_NULLABLE = true;

		public static final boolean ORDER_DEALER_ID_NULLABLE = true;

		public static final boolean ORDER_DATE_NULLABLE = true;

		public static final boolean ORDER_CANCELLATION_DATE_NULLABLE = true;

		public static final boolean IMPORTER_INVOICE_DATE_NULLABLE = true;

		public static final boolean PRODUCTION_DATE_NULLABLE = true;

		public static final boolean PRODUCTION_WEEK_NULLABLE = true;

		public static final boolean ARRIVED_TO_IMPORTER_DATE_NULLABLE = true;

		public static final boolean SHIPPED_FROM_IMPORTER_DATE_NULLABLE = true;

		public static final boolean DESIRED_WEEK_DATE_NULLABLE = true;

		public static final boolean SCHEDULED_WEEK_DATE_NULLABLE = true;

		public static final boolean PLANNED_INVOICE_DATE_NULLABLE = true;

		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final boolean SELLING_DEALER_ID_NULLABLE = true;

		public static final boolean SUPPLIER_DEALER_ID_NULLABLE = true;

		public static final boolean DELIVERY_DEALER_ID_NULLABLE = true;

		public static final boolean FIRST_REGISTRATION_DATE_NULLABLE = true;

		public static final int LICENSE_PLATE_LENGTH = 30;
		public static final boolean LICENSE_PLATE_NULLABLE = true;

		public static final boolean IS_RESERVED_BY_SEAT_NULLABLE = false;

		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;

		public static final boolean PLANNED_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean PLANNED_TP_ARRIVAL_DATE_VH_ID_NULLABLE = true;

		public static final boolean CALCULATED_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CORR_ACT_TP_ARRIVAL_DATE_VH_ID_NULLABLE = true;

		public static final boolean EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CURRENT_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean PLANNED_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean PLANNED_TP_DEPARTURE_VH_ID_NULLABLE = true;

		public static final boolean CALCULATED_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean CORR_ACT_TP_DEPART_DATE_VH_ID_NULLABLE = true;

		public static final boolean EFF_ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean CURRENT_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final boolean PLANNED_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean PLANNED_STOCK_ARRIVAL_VH_ID_NULLABLE = true;

		public static final boolean CALCULATED_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CORR_ACT_STOCK_ARRI_DATE_VH_ID_NULLABLE = true;

		public static final boolean EFF_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean CURRENT_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean PLANNED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean PLANNED_CUST_DEL_DATE_VH_ID_NULLABLE = true;

		public static final boolean CALCULATED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean EXPECTED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean REPORTED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean CURRENT_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean CURRENT_DEALER_ID_NULLABLE = true;

		public static final boolean INCONSISTENCY_COUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_SELECTION_TRN_ENTITY {

		public static final boolean CAR_SELECTION_TRN_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_VALUE_HISTORY_ENTITY {

		public static final boolean CAR_VALUE_HISTORY_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final int CAR_VALUE_TYPE_LENGTH = 5;
		public static final boolean CAR_VALUE_TYPE_NULLABLE = false;

		public static final int STRING_VALUE_LENGTH = 100;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final boolean DATE_VALUE_NULLABLE = true;

		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final int VALUE_CHANGE_TYPE_LENGTH = 1;
		public static final boolean VALUE_CHANGE_TYPE_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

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

		public static final boolean OPERATION_RESULT_NULLABLE = true;

		public static final boolean OPERATION_USER_FRIENDLY_RESULT_NULLABLE = true;

		public static final boolean PERFORMED_BY_NULLABLE = false;

		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LOG_ENTITY {

		public static final boolean EXTERNAL_CAR_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_ENTITY {

		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final boolean EXTERNAL_CAR_CHANGED_AT_NULLABLE = true;

		public static final boolean LAST_EXTERNAL_CAR_IMPORT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_EQUIPMENT_ENTITY {

		public static final boolean CAR_EQUIPMENT_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final int CAR_PR_CODE_LENGTH = 30;
		public static final boolean CAR_PR_CODE_NULLABLE = false;

		public static final int CAR_EQUIPMENT_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_NAME_NULLABLE = false;

		public static final boolean PRICE_NULLABLE = true;

		public static final boolean IS_FROM_ORDER_NULLABLE = false;

		public static final boolean IS_FROM_INVOICE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_NADIN_ACTION_ENTITY {

		public static final boolean CAR_NADIN_ACTION_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_TREE_CONFIG_ENTITY {

		public static final boolean PLANNING_TREE_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PLANNING_TREE_ITEM_ENTITY {

		public static final boolean PLANNING_TREE_ITEM_ID_NULLABLE = false;

		public static final boolean PLANNING_TREE_CONFIGURATION_ID_NULLABLE = false;

		public static final boolean PLANNING_YEAR_ID_NULLABLE = true;

		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = true;

		public static final boolean FORECAST_PI_ID_NULLABLE = true;

		public static final boolean MONTHLY_PI_ID_NULLABLE = true;

		public static final boolean PI_INPUT_ID_NULLABLE = true;

		public static final boolean PI_VERSION_ID_NULLABLE = true;

		public static final boolean IS_EXPANDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PLANNING_SHEET_ENTITY {

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final boolean STATE_CHANGED_BY_NULLABLE = false;

		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBVP_TOTAL_ITEM_ENTITY {

		public static final boolean PBVP_TOTAL_ITEM_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean POTENTIAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean ACTUAL_VOLUME_PORTION_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PLANNING_SECTION_ENTITY {

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;

		public static final int PLANNING_SECTION_NAME_LENGTH = 100;
		public static final boolean PLANNING_SECTION_NAME_NULLABLE = false;

		public static final int PLANNING_SECTION_TYPE_LENGTH = 1;
		public static final boolean PLANNING_SECTION_TYPE_NULLABLE = false;

		public static final int CC_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean CC_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final int NADIN_ACTION_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean NADIN_ACTION_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final int SELLING_DEALER_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean SELLING_DEALER_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final int SUPPLIER_DEALER_ASSIG_TYPE_LENGTH = 1;
		public static final boolean SUPPLIER_DEALER_ASSIG_TYPE_NULLABLE = false;

		public static final boolean IMPORTER_ARRIVAL_DATE_NULLABLE = true;

		public static final int IMPORTER_ARRIVAL_DATE_OPERATOR_LENGTH = 10;
		public static final boolean IMPORTER_ARRIVAL_DATE_OPERATOR_NULLABLE = true;

		public static final boolean STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final int STOCK_ARRIVAL_DATE_OPERATOR_LENGTH = 10;
		public static final boolean STOCK_ARRIVAL_DATE_OPERATOR_NULLABLE = true;

		public static final boolean CALCULATED_AT_NULLABLE = true;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PS_CC_ENTITY {

		public static final boolean PBV_PS_CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PS_NADIN_ACTION_ENTITY {

		public static final boolean PBV_PS_NADIN_ACTION_ID_NULLABLE = false;

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PS_CAR_ENTITY {

		public static final boolean PBV_PS_CAR_ID_NULLABLE = false;

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final boolean EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final boolean EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PS_ITEM_ENTITY {

		public static final boolean PBV_PLANNING_SECTION_ITEM_ID_NULLABLE = false;

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final boolean CAR_MODEL_ID_NULLABLE = false;

		public static final boolean POTENTIAL_VOLUME_VALUE_NULLABLE = true;

		public static final boolean ACTUAL_VOLUME_PORTION_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_PLANNING_PARAMETER_ENTITY {

		public static final boolean CAR_PLANNING_PARAMETER_ID_NULLABLE = false;

		public static final boolean CAR_ID_NULLABLE = false;

		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = true;

		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = true;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_PROCESSING_TYPE_ENTITY {

		public static final boolean PROCESSING_TYPE_ID_NULLABLE = false;

		public static final int PROCESSING_TYPE_CODE_LENGTH = 30;
		public static final boolean PROCESSING_TYPE_CODE_NULLABLE = false;

		public static final int PROCESSING_TYPE_NAME_LENGTH = 50;
		public static final boolean PROCESSING_TYPE_NAME_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_TOC_CATEGORY_ENTITY {

		public static final boolean TOC_CATEGORY_ID_NULLABLE = false;

		public static final int CATEGORY_CODE_LENGTH = 100;
		public static final boolean CATEGORY_CODE_NULLABLE = false;

		public static final int CATEGORY_NAME_LENGTH = 100;
		public static final boolean CATEGORY_NAME_NULLABLE = false;

		public static final int EXTERNAL_OKAPI_CATEGORY_NAME_LENGTH = 100;
		public static final boolean EXTERNAL_OKAPI_CATEGORY_NAME_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_TOC_TEXT_BLOCK_ENTITY {

		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;

		public static final int TOC_TEXT_BLOCK_CODE_LENGTH = 30;
		public static final boolean TOC_TEXT_BLOCK_CODE_NULLABLE = false;

		public static final boolean TOC_CATEGORY_ID_NULLABLE = false;

		public static final int KEYWORD_LENGTH = 200;
		public static final boolean KEYWORD_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean IS_FOR_INTERNAL_NULLABLE = false;

		public static final boolean IS_FOR_DEALER_NULLABLE = false;

		public static final boolean IS_FOR_CUSTOMER_NULLABLE = false;

		public static final boolean FORMATTED_TEXT_NULLABLE = false;

		public static final boolean PLAIN_TEXT_NULLABLE = true;

		public static final boolean IS_IMPORTANT_NULLABLE = false;

		public static final boolean CREATED_BY_NULLABLE = false;

		public static final boolean CREATED_AT_NULLABLE = false;

		public static final boolean CHANGED_BY_NULLABLE = false;

		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_TOC_TEXT_BLOCK_ENTITY {

		public static final boolean PA_TOC_TEXT_BLOCK_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;

		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;

		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_TOC_TEXT_BLOCK_TRN_ENTITY {

		public static final boolean TOC_TEXT_BLOCK_TRN_ID_NULLABLE = false;

		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final boolean IS_EXCLUDED_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPA_PA_ANALYSIS_ITEM_ENTITY {

		public static final boolean PA_ANALYSIS_ITEM_ID_NULLABLE = false;

		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;

		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;

		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final boolean PLANNED_UNITS_NULLABLE = true;

		public static final boolean FORECAST_UNITS_NULLABLE = true;

		public static final boolean ACTUAL_UNITS_NULLABLE = true;

		public static final boolean PLANNED_UPE_NULLABLE = true;

		public static final boolean FORECAST_UPE_NULLABLE = true;

		public static final boolean ACTUAL_UPE_NULLABLE = true;

		public static final boolean PLANNED_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final boolean FORECAST_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final boolean ACTUAL_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final boolean PLANNED_AMOUNT_NULLABLE = true;

		public static final boolean FORECAST_AMOUNT_NULLABLE = true;

		public static final boolean ACTUAL_AMOUNT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CATEGORY_KPI_ENTITY {

		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = false;

		public static final int KPI_CODE_LENGTH = 30;
		public static final boolean KPI_CODE_NULLABLE = false;

		public static final int KPI_NAME_LENGTH = 100;
		public static final boolean KPI_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CC_STRUCTURE_ITEM_TRN_ENTITY {

		public static final boolean CC_STRUCTURE_ITEM_TRN_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = true;

		public static final boolean CC_STRUCTURE_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean TRANSACTION_ID_NULLABLE = false;

		public static final boolean PARENT_CUSTOMER_CATEGORY_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = true;

		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = true;

		public static final int DESCRIPTION_LENGTH = 300;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final boolean IS_INTERNAL_NULLABLE = true;

		public static final boolean IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE = true;

		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = true;

		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = true;

		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final boolean IS_PUBLISHED_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = true;

		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final boolean IS_DELETED_NULLABLE = false;

		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CCS_ITEM_CONTEXT_ENTITY {

		public static final boolean CCS_ITEM_CONTEXT_ID_NULLABLE = false;

		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;

		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = false;

		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_PBV_PS_DEALER_ENTITY {

		public static final boolean PBV_PS_DEALER_ID_NULLABLE = false;

		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = false;

		public static final int DEALER_TYPE_LENGTH = 1;
		public static final boolean DEALER_TYPE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECTION_PP_CM_ENTITY {

		public static final boolean CORRECTION_PP_CM_ID_NULLABLE = false;

		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;

		public static final boolean IS_INCLUDED_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DPL_CORRECT_PP_CM_HISTORY_ENTITY {

		public static final boolean CORRECTION_PP_CM_HISTORY_ID_NULLABLE = false;

		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;

		public static final boolean IS_INCLUDED_NULLABLE = false;

		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

}
