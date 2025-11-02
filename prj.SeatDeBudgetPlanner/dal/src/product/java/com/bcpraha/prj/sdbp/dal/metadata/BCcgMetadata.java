package com.bcpraha.prj.sdbp.dal.metadata;

/**
 * <p>
 * Title: {@link BCcgMetadata}
 * </p>
 * <p>
 * Description: Metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision: 1599 $
 */

public final class BCcgMetadata {

	public static final String SCHEMA_VERSION = "2.1.14.10";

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

		public static final String PORTAL_USER_IDENT_FIELD_NAME = "PORTAL_USER_IDENT";
		public static final int PORTAL_USER_IDENT_LENGTH = 30;
		public static final boolean PORTAL_USER_IDENT_NULLABLE = false;

		public static final String LOGIN_NAME_FIELD_NAME = "LOGIN_NAME";
		public static final int LOGIN_NAME_LENGTH = 50;
		public static final boolean LOGIN_NAME_NULLABLE = false;

		public static final String FIRST_NAME_FIELD_NAME = "FIRST_NAME";
		public static final int FIRST_NAME_LENGTH = 50;
		public static final boolean FIRST_NAME_NULLABLE = true;

		public static final String LAST_NAME_FIELD_NAME = "LAST_NAME";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "EMAIL";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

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

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";
		public static final int CAR_MODEL_NAME_LENGTH = 50;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";
		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String EXTERNAL_CAR_MODEL_ID_FIELD_NAME = "EXTERNAL_CAR_MODEL_ID";
		public static final boolean EXTERNAL_CAR_MODEL_ID_NULLABLE = true;

		public static final String CREATED_BY_FIELD_NAME = "CREATED_BY";
		public static final boolean CREATED_BY_NULLABLE = true;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = true;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = true;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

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


	public static final class LCU_CUSTOMER_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "LCU_CUSTOMER_CATEGORY";

		public static final String SEQUENCE_NAME = "S_LCU_CUSTOMER_CATEGORY";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";
		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = false;

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = false;

		public static final String IS_CHANNEL_FIELD_NAME = "IS_CHANNEL";
		public static final boolean IS_CHANNEL_NULLABLE = false;

		public static final String IS_SYSTEM_FIELD_NAME = "IS_SYSTEM";
		public static final boolean IS_SYSTEM_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_VALUE_LEVEL_ENTITY {

		public static final String ENTITY_NAME = "LPL_VALUE_LEVEL";

		public static final String SEQUENCE_NAME = "S_LPL_VALUE_LEVEL";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = true;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PLANNING_YEAR_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_YEAR";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_YEAR";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PLANNING_INSTRUMENT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_INSTRUMENT";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_INSTRUMENT";

		public static final String PLANNING_INSTRUMENT_ID_FIELD_NAME = "PLANNING_INSTRUMENT_ID";
		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;
		public static final String PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_INSTRUMENT.PLANNING_INSTRUMENT_ID";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";
		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_FORECAST_PI_ENTITY {

		public static final String ENTITY_NAME = "DPL_FORECAST_PI";

		public static final String SEQUENCE_NAME = "S_DPL_FORECAST_PI";

		public static final String FORECAST_PI_ID_FIELD_NAME = "FORECAST_PI_ID";
		public static final boolean FORECAST_PI_ID_NULLABLE = false;
		public static final String FORECAST_PI_ID_ROOT_PRIMARY_KEY = "DPL_FORECAST_PI.FORECAST_PI_ID";

		public static final String PLANNING_INSTRUMENT_ID_FIELD_NAME = "PLANNING_INSTRUMENT_ID";
		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;
		public static final String PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_INSTRUMENT.PLANNING_INSTRUMENT_ID";

		public static final String FORECAST_PERIOD_TYPE_FIELD_NAME = "FORECAST_PERIOD_TYPE";
		public static final int FORECAST_PERIOD_TYPE_LENGTH = 4;
		public static final boolean FORECAST_PERIOD_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PI_INPUT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PI_INPUT";

		public static final String SEQUENCE_NAME = "S_DPL_PI_INPUT";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = false;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String PLANNING_INSTRUMENT_ID_FIELD_NAME = "PLANNING_INSTRUMENT_ID";
		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;
		public static final String PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_INSTRUMENT.PLANNING_INSTRUMENT_ID";

		public static final String VOLUME_BASIS_VERSION_ID_FIELD_NAME = "VOLUME_BASIS_VERSION_ID";
		public static final boolean VOLUME_BASIS_VERSION_ID_NULLABLE = true;
		public static final String VOLUME_BASIS_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String INPUT_NAME_FIELD_NAME = "INPUT_NAME";
		public static final int INPUT_NAME_LENGTH = 50;
		public static final boolean INPUT_NAME_NULLABLE = false;

		public static final String INPUT_COMMENT_FIELD_NAME = "INPUT_COMMENT";
		public static final int INPUT_COMMENT_LENGTH = 150;
		public static final boolean INPUT_COMMENT_NULLABLE = true;

		public static final String IS_FINAL_FIELD_NAME = "IS_FINAL";
		public static final boolean IS_FINAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_FORECAST_PI_INPUT_ENTITY {

		public static final String ENTITY_NAME = "DPL_FORECAST_PI_INPUT";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = false;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String FORECAST_PI_ID_FIELD_NAME = "FORECAST_PI_ID";
		public static final boolean FORECAST_PI_ID_NULLABLE = false;
		public static final String FORECAST_PI_ID_ROOT_PRIMARY_KEY = "DPL_FORECAST_PI.FORECAST_PI_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PI_VERSION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PI_VERSION";

		public static final String SEQUENCE_NAME = "S_DPL_PI_VERSION";

		public static final String PI_VERSION_ID_FIELD_NAME = "PI_VERSION_ID";
		public static final boolean PI_VERSION_ID_NULLABLE = false;
		public static final String PI_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = false;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String VERSION_NAME_FIELD_NAME = "VERSION_NAME";
		public static final int VERSION_NAME_LENGTH = 50;
		public static final boolean VERSION_NAME_NULLABLE = false;

		public static final String VERSION_COMMENT_FIELD_NAME = "VERSION_COMMENT";
		public static final int VERSION_COMMENT_LENGTH = 150;
		public static final boolean VERSION_COMMENT_NULLABLE = true;

		public static final String IS_FINAL_FIELD_NAME = "IS_FINAL";
		public static final boolean IS_FINAL_NULLABLE = false;

		public static final String IS_TRANSMITTED_TO_DWH_FIELD_NAME = "IS_TRANSMITTED_TO_DWH";
		public static final boolean IS_TRANSMITTED_TO_DWH_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PLANNING_SHEET_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_SHEET";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_SHEET";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String PI_VERSION_ID_FIELD_NAME = "PI_VERSION_ID";
		public static final boolean PI_VERSION_ID_NULLABLE = true;
		public static final String PI_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = true;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String LOCKED_BY_USER_ID_FIELD_NAME = "LOCKED_BY_USER_ID";
		public static final boolean LOCKED_BY_USER_ID_NULLABLE = true;
		public static final String LOCKED_BY_USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String BASIS_PLANNING_SHEET_ID_FIELD_NAME = "BASIS_PLANNING_SHEET_ID";
		public static final boolean BASIS_PLANNING_SHEET_ID_NULLABLE = true;
		public static final String BASIS_PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 200;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = false;

		public static final String DELETED_FIELD_NAME = "DELETED";
		public static final boolean DELETED_NULLABLE = false;

		public static final String DELETE_COMMENT_FIELD_NAME = "DELETE_COMMENT";
		public static final int DELETE_COMMENT_LENGTH = 150;
		public static final boolean DELETE_COMMENT_NULLABLE = true;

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


	public static final class DPL_PS_VOLUME_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_VOLUME_VALUE";

		public static final String SEQUENCE_NAME = "S_DPL_PS_VOLUME_VALUE";

		public static final String PS_VOLUME_VALUE_ID_FIELD_NAME = "PS_VOLUME_VALUE_ID";
		public static final boolean PS_VOLUME_VALUE_ID_NULLABLE = false;
		public static final String PS_VOLUME_VALUE_ID_ROOT_PRIMARY_KEY = "DPL_PS_VOLUME_VALUE.PS_VOLUME_VALUE_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final boolean VALUE_NULLABLE = true;

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";
		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";
		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_SEASONAL_CURVE_ENTITY {

		public static final String ENTITY_NAME = "LPL_SEASONAL_CURVE";

		public static final String SEQUENCE_NAME = "S_LPL_SEASONAL_CURVE";

		public static final String SEASONAL_CURVE_ID_FIELD_NAME = "SEASONAL_CURVE_ID";
		public static final boolean SEASONAL_CURVE_ID_NULLABLE = false;
		public static final String SEASONAL_CURVE_ID_ROOT_PRIMARY_KEY = "LPL_SEASONAL_CURVE.SEASONAL_CURVE_ID";

		public static final String SEASONAL_CURVE_NAME_FIELD_NAME = "SEASONAL_CURVE_NAME";
		public static final int SEASONAL_CURVE_NAME_LENGTH = 50;
		public static final boolean SEASONAL_CURVE_NAME_NULLABLE = false;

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


	public static final class LPL_SEASONAL_CURVE_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LPL_SEASONAL_CURVE_ITEM";

		public static final String SEQUENCE_NAME = "S_LPL_SEASONAL_CURVE_ITEM";

		public static final String SEASONAL_CURVE_ITEM_ID_FIELD_NAME = "SEASONAL_CURVE_ITEM_ID";
		public static final boolean SEASONAL_CURVE_ITEM_ID_NULLABLE = false;
		public static final String SEASONAL_CURVE_ITEM_ID_ROOT_PRIMARY_KEY = "LPL_SEASONAL_CURVE_ITEM.SEASONAL_CURVE_ITEM_ID";

		public static final String SEASONAL_CURVE_ID_FIELD_NAME = "SEASONAL_CURVE_ID";
		public static final boolean SEASONAL_CURVE_ID_NULLABLE = false;
		public static final String SEASONAL_CURVE_ID_ROOT_PRIMARY_KEY = "LPL_SEASONAL_CURVE.SEASONAL_CURVE_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final boolean VALUE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_VALUE_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LPL_VALUE_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LPL_VALUE_CONTEXT";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String VALUE_CONTEXT_TYPE_FIELD_NAME = "VALUE_CONTEXT_TYPE";
		public static final int VALUE_CONTEXT_TYPE_LENGTH = 1;
		public static final boolean VALUE_CONTEXT_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_VOLUME_VALUE_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_VOLUME_VALUE_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_PS_VOLUME_VALUE_HISTORY";

		public static final String PS_VOLUME_VALUE_HISTORY_ID_FIELD_NAME = "PS_VOLUME_VALUE_HISTORY_ID";
		public static final boolean PS_VOLUME_VALUE_HISTORY_ID_NULLABLE = false;
		public static final String PS_VOLUME_VALUE_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_PS_VOLUME_VALUE_HISTORY.PS_VOLUME_VALUE_HISTORY_ID";

		public static final String PS_VOLUME_VALUE_ID_FIELD_NAME = "PS_VOLUME_VALUE_ID";
		public static final boolean PS_VOLUME_VALUE_ID_NULLABLE = false;
		public static final String PS_VOLUME_VALUE_ID_ROOT_PRIMARY_KEY = "DPL_PS_VOLUME_VALUE.PS_VOLUME_VALUE_ID";

		public static final String VALUE_ORIGIN_TYPE_FIELD_NAME = "VALUE_ORIGIN_TYPE";
		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final String VALUE_TYPE_FIELD_NAME = "VALUE_TYPE";
		public static final int VALUE_TYPE_LENGTH = 1;
		public static final boolean VALUE_TYPE_NULLABLE = false;

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final boolean VALUE_NULLABLE = true;

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";
		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";
		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PLANNING_SHEET_RELATION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_SHEET_RELATION";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_SHEET_RELATION";

		public static final String PLANNING_SHEET_RELATION_ID_FIELD_NAME = "PLANNING_SHEET_RELATION_ID";
		public static final boolean PLANNING_SHEET_RELATION_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_RELATION_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET_RELATION.PLANNING_SHEET_RELATION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String COMPARED_PLANNING_SHEET_ID_FIELD_NAME = "COMPARED_PLANNING_SHEET_ID";
		public static final boolean COMPARED_PLANNING_SHEET_ID_NULLABLE = false;
		public static final String COMPARED_PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LCU_CC_CONTEXT";

		public static final String CC_CONTEXT_ID_FIELD_NAME = "CC_CONTEXT_ID";
		public static final boolean CC_CONTEXT_ID_NULLABLE = false;
		public static final String CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LCU_CC_CONTEXT.CC_CONTEXT_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";
		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = true;

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCA_CAR_MODEL_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LCA_CAR_MODEL_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LCA_CAR_MODEL_CONTEXT";

		public static final String CAR_MODEL_CONTEXT_ID_FIELD_NAME = "CAR_MODEL_CONTEXT_ID";
		public static final boolean CAR_MODEL_CONTEXT_ID_NULLABLE = false;
		public static final String CAR_MODEL_CONTEXT_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL_CONTEXT.CAR_MODEL_CONTEXT_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "CAR_MODEL_SET_ID";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL_SET.CAR_MODEL_SET_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_DPL_PS_CC_CONTEXT";

		public static final String PS_CC_CONTEXT_ID_FIELD_NAME = "PS_CC_CONTEXT_ID";
		public static final boolean PS_CC_CONTEXT_ID_NULLABLE = false;
		public static final String PS_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "DPL_PS_CC_CONTEXT.PS_CC_CONTEXT_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String PLANNING_CUSTOMER_CATEGORY_FIELD_NAME = "PLANNING_CUSTOMER_CATEGORY";
		public static final boolean PLANNING_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_CM_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_CM_CONTEXT";

		public static final String SEQUENCE_NAME = "S_DPL_PS_CM_CONTEXT";

		public static final String PS_CM_CONTEXT_ID_FIELD_NAME = "PS_CM_CONTEXT_ID";
		public static final boolean PS_CM_CONTEXT_ID_NULLABLE = false;
		public static final String PS_CM_CONTEXT_ID_ROOT_PRIMARY_KEY = "DPL_PS_CM_CONTEXT.PS_CM_CONTEXT_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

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
		public static final int RESOURCE_DATA_FORMAT_TYPE_LENGTH = 10;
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


	public static final class DRE_ATTACHMENT_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "DRE_ATTACHMENT_CONTEXT";

		public static final String SEQUENCE_NAME = "S_DRE_ATTACHMENT_CONTEXT";

		public static final String ATTACHMENT_CONTEXT_ID_FIELD_NAME = "ATTACHMENT_CONTEXT_ID";
		public static final boolean ATTACHMENT_CONTEXT_ID_NULLABLE = false;
		public static final String ATTACHMENT_CONTEXT_ID_ROOT_PRIMARY_KEY = "DRE_ATTACHMENT_CONTEXT.ATTACHMENT_CONTEXT_ID";

		public static final String PS_COMMENT_ID_FIELD_NAME = "PS_COMMENT_ID";
		public static final boolean PS_COMMENT_ID_NULLABLE = true;
		public static final String PS_COMMENT_ID_ROOT_PRIMARY_KEY = "DPL_PS_COMMENT.PS_COMMENT_ID";

		public static final String SS_ASSISTANT_COMMENT_ID_FIELD_NAME = "SS_ASSISTANT_COMMENT_ID";
		public static final boolean SS_ASSISTANT_COMMENT_ID_NULLABLE = true;
		public static final String SS_ASSISTANT_COMMENT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_COMMENT.SS_ASSISTANT_COMMENT_ID";

		public static final String SPECIAL_CMR_COMMENT_ID_FIELD_NAME = "SPECIAL_CMR_COMMENT_ID";
		public static final boolean SPECIAL_CMR_COMMENT_ID_NULLABLE = true;
		public static final String SPECIAL_CMR_COMMENT_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CMR_COMMENT.SPECIAL_CMR_COMMENT_ID";

		public static final String UPE_COMMENT_ID_FIELD_NAME = "UPE_COMMENT_ID";
		public static final boolean UPE_COMMENT_ID_NULLABLE = true;
		public static final String UPE_COMMENT_ID_ROOT_PRIMARY_KEY = "LPL_UPE_COMMENT.UPE_COMMENT_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DRE_ATTACHMENT_ENTITY {

		public static final String ENTITY_NAME = "DRE_ATTACHMENT";

		public static final String SEQUENCE_NAME = "S_DRE_ATTACHMENT";

		public static final String ATTACHMENT_ID_FIELD_NAME = "ATTACHMENT_ID";
		public static final boolean ATTACHMENT_ID_NULLABLE = false;
		public static final String ATTACHMENT_ID_ROOT_PRIMARY_KEY = "DRE_ATTACHMENT.ATTACHMENT_ID";

		public static final String ATTACHMENT_CONTEXT_ID_FIELD_NAME = "ATTACHMENT_CONTEXT_ID";
		public static final boolean ATTACHMENT_CONTEXT_ID_NULLABLE = false;
		public static final String ATTACHMENT_CONTEXT_ID_ROOT_PRIMARY_KEY = "DRE_ATTACHMENT_CONTEXT.ATTACHMENT_CONTEXT_ID";

		public static final String ATTACHMENT_NAME_FIELD_NAME = "ATTACHMENT_NAME";
		public static final int ATTACHMENT_NAME_LENGTH = 100;
		public static final boolean ATTACHMENT_NAME_NULLABLE = false;

		public static final String ATTACHMENT_FILENAME_FIELD_NAME = "ATTACHMENT_FILENAME";
		public static final int ATTACHMENT_FILENAME_LENGTH = 512;
		public static final boolean ATTACHMENT_FILENAME_NULLABLE = true;

		public static final String ATTACHMENT_COMMENT_FIELD_NAME = "ATTACHMENT_COMMENT";
		public static final boolean ATTACHMENT_COMMENT_NULLABLE = true;

		public static final String RESOURCE_DATA_ID_FIELD_NAME = "RESOURCE_DATA_ID";
		public static final boolean RESOURCE_DATA_ID_NULLABLE = false;
		public static final String RESOURCE_DATA_ID_ROOT_PRIMARY_KEY = "DRE_RESOURCE_DATA.RESOURCE_DATA_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_COMMENT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_COMMENT";

		public static final String SEQUENCE_NAME = "S_DPL_PS_COMMENT";

		public static final String PS_COMMENT_ID_FIELD_NAME = "PS_COMMENT_ID";
		public static final boolean PS_COMMENT_ID_NULLABLE = false;
		public static final String PS_COMMENT_ID_ROOT_PRIMARY_KEY = "DPL_PS_COMMENT.PS_COMMENT_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String PLANNING_SHEET_COMMENT_FIELD_NAME = "PLANNING_SHEET_COMMENT";
		public static final boolean PLANNING_SHEET_COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_STATE_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_STATE_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_PS_STATE_HISTORY";

		public static final String PS_STATE_HISTORY_ID_FIELD_NAME = "PS_STATE_HISTORY_ID";
		public static final boolean PS_STATE_HISTORY_ID_NULLABLE = false;
		public static final String PS_STATE_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_PS_STATE_HISTORY.PS_STATE_HISTORY_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VOLUME_PLANNING_SHEET_ENTITY {

		public static final String ENTITY_NAME = "DPL_VOLUME_PLANNING_SHEET";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String LAST_DWH_TRANSMISSION_ID_FIELD_NAME = "LAST_DWH_TRANSMISSION_ID";
		public static final boolean LAST_DWH_TRANSMISSION_ID_NULLABLE = true;
		public static final String LAST_DWH_TRANSMISSION_ID_ROOT_PRIMARY_KEY = "DPL_VPS_DWH_TRANSMISSION.VPS_DWH_TRANSMISSION_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_PLANNING_SHEET_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_PLANNING_SHEET";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String CC_GROUP_ID_FIELD_NAME = "CC_GROUP_ID";
		public static final boolean CC_GROUP_ID_NULLABLE = false;
		public static final String CC_GROUP_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP.CC_GROUP_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ASSISTANT_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String ASSISTANT_DESCRIPTION_FIELD_NAME = "ASSISTANT_DESCRIPTION";
		public static final boolean ASSISTANT_DESCRIPTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ASSISTANT_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT_ACTION";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT_ACTION";

		public static final String SS_ASSISTANT_ACTION_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_ID";
		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION.SS_ASSISTANT_ACTION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SS_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";
		public static final boolean GS_ACTION_DEF_ID_NULLABLE = true;
		public static final String GS_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_GS_ACTION_DEF.GS_ACTION_DEF_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String ACTION_DESCRIPTION_FIELD_NAME = "ACTION_DESCRIPTION";
		public static final boolean ACTION_DESCRIPTION_NULLABLE = true;

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESR_GS_ACTION_DEF_ENTITY {

		public static final String ENTITY_NAME = "ESR_GS_ACTION_DEF";

		public static final String SEQUENCE_NAME = "S_ESR_GS_ACTION_DEF";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";
		public static final boolean GS_ACTION_DEF_ID_NULLABLE = false;
		public static final String GS_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_GS_ACTION_DEF.GS_ACTION_DEF_ID";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final String EXTERNAL_GS_ACTION_DEF_ID_FIELD_NAME = "EXTERNAL_GS_ACTION_DEF_ID";
		public static final boolean EXTERNAL_GS_ACTION_DEF_ID_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ASSISTANT_ACTION_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT_ACTION_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT_ACTION_ITEM";

		public static final String SS_ASSISTANT_ACTION_ITEM_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_ITEM_ID";
		public static final boolean SS_ASSISTANT_ACTION_ITEM_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION_ITEM.SS_ASSISTANT_ACTION_ITEM_ID";

		public static final String SS_ASSISTANT_ACTION_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_ID";
		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION.SS_ASSISTANT_ACTION_ID";

		public static final String LAST_SS_AA_ITEM_HISTORY_ID_FIELD_NAME = "LAST_SS_AA_ITEM_HISTORY_ID";
		public static final boolean LAST_SS_AA_ITEM_HISTORY_ID_NULLABLE = true;
		public static final String LAST_SS_AA_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_SS_AA_ITEM_HISTORY.SS_AA_ITEM_HISTORY_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String UPE_ITEM_HISTORY_ID_FIELD_NAME = "UPE_ITEM_HISTORY_ID";
		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = true;
		public static final String UPE_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM_HISTORY.UPE_ITEM_HISTORY_ID";

		public static final String VOLUME_VALUE_FIELD_NAME = "VOLUME_VALUE";
		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FIELD_NAME = "VOLUME_VALUE_RATE";
		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String CURRENT_VOLUME_VALUE_FIELD_NAME = "CURRENT_VOLUME_VALUE";
		public static final boolean CURRENT_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_PRICE_PER_CAR_RATE_FIELD_NAME = "PLANNED_PRICE_PER_CAR_RATE";
		public static final boolean PLANNED_PRICE_PER_CAR_RATE_NULLABLE = true;

		public static final String PLANNED_PRICE_PER_CAR_FIELD_NAME = "PLANNED_PRICE_PER_CAR";
		public static final boolean PLANNED_PRICE_PER_CAR_NULLABLE = true;

		public static final String PAYED_APPLICATION_COUNT_FIELD_NAME = "PAYED_APPLICATION_COUNT";
		public static final boolean PAYED_APPLICATION_COUNT_NULLABLE = true;

		public static final String PAYED_TOTAL_PRICE_FIELD_NAME = "PAYED_TOTAL_PRICE";
		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final String APPLICATION_COUNT_FIELD_NAME = "APPLICATION_COUNT";
		public static final boolean APPLICATION_COUNT_NULLABLE = true;

		public static final String INVOICED_APPLICATION_COUNT_FIELD_NAME = "INVOICED_APPLICATION_COUNT";
		public static final boolean INVOICED_APPLICATION_COUNT_NULLABLE = true;

		public static final String APPLICATION_WARNING_FIELD_NAME = "APPLICATION_WARNING";
		public static final boolean APPLICATION_WARNING_NULLABLE = false;

		public static final String VERIFIED_FIELD_NAME = "VERIFIED";
		public static final boolean VERIFIED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ASSISTANT_TOTAL_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT_TOTAL_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT_TOTAL_ITEM";

		public static final String SS_ASSISTANT_TOTAL_ITEM_ID_FIELD_NAME = "SS_ASSISTANT_TOTAL_ITEM_ID";
		public static final boolean SS_ASSISTANT_TOTAL_ITEM_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_TOTAL_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_TOTAL_ITEM.SS_ASSISTANT_TOTAL_ITEM_ID";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_TOTAL_PRICE_FIELD_NAME = "PLANNED_TOTAL_PRICE";
		public static final boolean PLANNED_TOTAL_PRICE_NULLABLE = true;

		public static final String PAYED_TOTAL_PRICE_FIELD_NAME = "PAYED_TOTAL_PRICE";
		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final String MAX_PRICE_PER_CAR_FIELD_NAME = "MAX_PRICE_PER_CAR";
		public static final boolean MAX_PRICE_PER_CAR_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_SS_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_SS_VALUE";

		public static final String SEQUENCE_NAME = "S_DPL_PS_SS_VALUE";

		public static final String PS_SS_VALUE_ID_FIELD_NAME = "PS_SS_VALUE_ID";
		public static final boolean PS_SS_VALUE_ID_NULLABLE = false;
		public static final String PS_SS_VALUE_ID_ROOT_PRIMARY_KEY = "DPL_PS_SS_VALUE.PS_SS_VALUE_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SS_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String TOTAL_PRICE_FIELD_NAME = "TOTAL_PRICE";
		public static final boolean TOTAL_PRICE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_AA_ITEM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_AA_ITEM_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_SS_AA_ITEM_HISTORY";

		public static final String SS_AA_ITEM_HISTORY_ID_FIELD_NAME = "SS_AA_ITEM_HISTORY_ID";
		public static final boolean SS_AA_ITEM_HISTORY_ID_NULLABLE = false;
		public static final String SS_AA_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_SS_AA_ITEM_HISTORY.SS_AA_ITEM_HISTORY_ID";

		public static final String SS_ASSISTANT_ACTION_ITEM_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_ITEM_ID";
		public static final boolean SS_ASSISTANT_ACTION_ITEM_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION_ITEM.SS_ASSISTANT_ACTION_ITEM_ID";

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String UPE_ITEM_HISTORY_ID_FIELD_NAME = "UPE_ITEM_HISTORY_ID";
		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = true;
		public static final String UPE_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM_HISTORY.UPE_ITEM_HISTORY_ID";

		public static final String VOLUME_VALUE_FIELD_NAME = "VOLUME_VALUE";
		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FIELD_NAME = "VOLUME_VALUE_RATE";
		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String CURRENT_VOLUME_VALUE_FIELD_NAME = "CURRENT_VOLUME_VALUE";
		public static final boolean CURRENT_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_PRICE_PER_CAR_RATE_FIELD_NAME = "PLANNED_PRICE_PER_CAR_RATE";
		public static final boolean PLANNED_PRICE_PER_CAR_RATE_NULLABLE = true;

		public static final String PLANNED_PRICE_PER_CAR_FIELD_NAME = "PLANNED_PRICE_PER_CAR";
		public static final boolean PLANNED_PRICE_PER_CAR_NULLABLE = true;

		public static final String PAYED_APPLICATION_COUNT_FIELD_NAME = "PAYED_APPLICATION_COUNT";
		public static final boolean PAYED_APPLICATION_COUNT_NULLABLE = true;

		public static final String PAYED_TOTAL_PRICE_FIELD_NAME = "PAYED_TOTAL_PRICE";
		public static final boolean PAYED_TOTAL_PRICE_NULLABLE = true;

		public static final String APPLICATION_COUNT_FIELD_NAME = "APPLICATION_COUNT";
		public static final boolean APPLICATION_COUNT_NULLABLE = true;

		public static final String INVOICED_APPLICATION_COUNT_FIELD_NAME = "INVOICED_APPLICATION_COUNT";
		public static final boolean INVOICED_APPLICATION_COUNT_NULLABLE = true;

		public static final String VERIFIED_FIELD_NAME = "VERIFIED";
		public static final boolean VERIFIED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_ALIAS_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_ALIAS";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String IS_PARENT_CUSTOMER_CATEGORY_FIELD_NAME = "IS_PARENT_CUSTOMER_CATEGORY";
		public static final boolean IS_PARENT_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_ALIAS_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_ALIAS_ITEM";

		public static final String SEQUENCE_NAME = "S_LCU_CC_ALIAS_ITEM";

		public static final String CC_ALIAS_ITEM_ID_FIELD_NAME = "CC_ALIAS_ITEM_ID";
		public static final boolean CC_ALIAS_ITEM_ID_NULLABLE = false;
		public static final String CC_ALIAS_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_ALIAS_ITEM.CC_ALIAS_ITEM_ID";

		public static final String CUSTOMER_CATEGORY_ALIAS_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ALIAS_ID";
		public static final boolean CUSTOMER_CATEGORY_ALIAS_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ALIAS_ID_ROOT_PRIMARY_KEY = "LCU_CC_ALIAS.CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_GROUP_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_GROUP";

		public static final String SEQUENCE_NAME = "S_LCU_CC_GROUP";

		public static final String CC_GROUP_ID_FIELD_NAME = "CC_GROUP_ID";
		public static final boolean CC_GROUP_ID_NULLABLE = false;
		public static final String CC_GROUP_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP.CC_GROUP_ID";

		public static final String CC_GROUP_NAME_FIELD_NAME = "CC_GROUP_NAME";
		public static final int CC_GROUP_NAME_LENGTH = 50;
		public static final boolean CC_GROUP_NAME_NULLABLE = false;

		public static final String EXTERNAL_GROUP_CODE_LIST_FIELD_NAME = "EXTERNAL_GROUP_CODE_LIST";
		public static final int EXTERNAL_GROUP_CODE_LIST_LENGTH = 50;
		public static final boolean EXTERNAL_GROUP_CODE_LIST_NULLABLE = false;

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


	public static final class LCU_CC_GROUP_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_GROUP_ITEM";

		public static final String SEQUENCE_NAME = "S_LCU_CC_GROUP_ITEM";

		public static final String CC_GROUP_ITEM_ID_FIELD_NAME = "CC_GROUP_ITEM_ID";
		public static final boolean CC_GROUP_ITEM_ID_NULLABLE = false;
		public static final String CC_GROUP_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP_ITEM.CC_GROUP_ITEM_ID";

		public static final String CC_GROUP_ID_FIELD_NAME = "CC_GROUP_ID";
		public static final boolean CC_GROUP_ID_NULLABLE = false;
		public static final String CC_GROUP_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP.CC_GROUP_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_USER_RELATION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_USER_RELATION";

		public static final String SEQUENCE_NAME = "S_DPL_PS_USER_RELATION";

		public static final String PS_USER_RELATION_ID_FIELD_NAME = "PS_USER_RELATION_ID";
		public static final boolean PS_USER_RELATION_ID_NULLABLE = false;
		public static final String PS_USER_RELATION_ID_ROOT_PRIMARY_KEY = "DPL_PS_USER_RELATION.PS_USER_RELATION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String IS_FAVOURITE_FIELD_NAME = "IS_FAVOURITE";
		public static final boolean IS_FAVOURITE_NULLABLE = false;

		public static final String IS_LAST_VISITED_FIELD_NAME = "IS_LAST_VISITED";
		public static final boolean IS_LAST_VISITED_NULLABLE = false;

		public static final String LAST_VISIT_DATE_FIELD_NAME = "LAST_VISIT_DATE";
		public static final boolean LAST_VISIT_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_STRUCTURE_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_STRUCTURE";

		public static final String SEQUENCE_NAME = "S_LCU_CC_STRUCTURE";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CC_STRUCTURE_NAME_FIELD_NAME = "CC_STRUCTURE_NAME";
		public static final int CC_STRUCTURE_NAME_LENGTH = 50;
		public static final boolean CC_STRUCTURE_NAME_NULLABLE = false;

		public static final String CC_STRUCTURE_CODE_FIELD_NAME = "CC_STRUCTURE_CODE";
		public static final int CC_STRUCTURE_CODE_LENGTH = 30;
		public static final boolean CC_STRUCTURE_CODE_NULLABLE = false;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String MAJOR_VERSION_FIELD_NAME = "MAJOR_VERSION";
		public static final boolean MAJOR_VERSION_NULLABLE = true;

		public static final String MINOR_VERSION_FIELD_NAME = "MINOR_VERSION";
		public static final boolean MINOR_VERSION_NULLABLE = true;

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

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


	public static final class LCU_CC_STRUCTURE_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_STRUCTURE_ITEM";

		public static final String SEQUENCE_NAME = "S_LCU_CC_STRUCTURE_ITEM";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";
		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE_ITEM.CC_STRUCTURE_ITEM_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_ID";
		public static final boolean PARENT_CUSTOMER_CATEGORY_ID_NULLABLE = true;
		public static final String PARENT_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";
		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = true;
		public static final String CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CLUSTER.CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_ID";
		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = true;
		public static final String CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY_KPI.CUSTOMER_CATEGORY_KPI_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";
		public static final int CUSTOMER_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CATEGORY_NAME_NULLABLE = true;

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = true;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 300;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";
		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final String IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME = "IS_DEMO_CAR_CUSTOMER_CATEGORY";
		public static final boolean IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final String IS_DEFAULT_PLANNING_CC_FIELD_NAME = "IS_DEFAULT_PLANNING_CC";
		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = false;

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";
		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = true;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String IS_PUBLISHED_FIELD_NAME = "IS_PUBLISHED";
		public static final boolean IS_PUBLISHED_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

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


	public static final class LCU_CC_GROUP_ITEM_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_GROUP_ITEM_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LCU_CC_GROUP_ITEM_CONTEXT";

		public static final String CC_GROUP_ITEM_CONTEXT_ID_FIELD_NAME = "CC_GROUP_ITEM_CONTEXT_ID";
		public static final boolean CC_GROUP_ITEM_CONTEXT_ID_NULLABLE = false;
		public static final String CC_GROUP_ITEM_CONTEXT_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP_ITEM_CONTEXT.CC_GROUP_ITEM_CONTEXT_ID";

		public static final String CC_GROUP_ITEM_ID_FIELD_NAME = "CC_GROUP_ITEM_ID";
		public static final boolean CC_GROUP_ITEM_ID_NULLABLE = false;
		public static final String CC_GROUP_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP_ITEM.CC_GROUP_ITEM_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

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


	public static final class LCU_CC_GROUP_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_GROUP_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LCU_CC_GROUP_CONTEXT";

		public static final String CC_GROUP_CONTEXT_ID_FIELD_NAME = "CC_GROUP_CONTEXT_ID";
		public static final boolean CC_GROUP_CONTEXT_ID_NULLABLE = false;
		public static final String CC_GROUP_CONTEXT_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP_CONTEXT.CC_GROUP_CONTEXT_ID";

		public static final String CC_GROUP_ID_FIELD_NAME = "CC_GROUP_ID";
		public static final boolean CC_GROUP_ID_NULLABLE = false;
		public static final String CC_GROUP_ID_ROOT_PRIMARY_KEY = "LCU_CC_GROUP.CC_GROUP_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_SPECIAL_CAR_MODEL_RATIO_ENTITY {

		public static final String ENTITY_NAME = "LPL_SPECIAL_CAR_MODEL_RATIO";

		public static final String SEQUENCE_NAME = "S_LPL_SPECIAL_CAR_MODEL_RATIO";

		public static final String SPECIAL_CAR_MODEL_RATIO_ID_FIELD_NAME = "SPECIAL_CAR_MODEL_RATIO_ID";
		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;
		public static final String SPECIAL_CAR_MODEL_RATIO_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CAR_MODEL_RATIO.SPECIAL_CAR_MODEL_RATIO_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";
		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final String SPECIAL_CMR_CC_CONTEXT_ID_FIELD_NAME = "SPECIAL_CMR_CC_CONTEXT_ID";
		public static final boolean SPECIAL_CMR_CC_CONTEXT_ID_NULLABLE = false;
		public static final String SPECIAL_CMR_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CMR_CC_CONTEXT.SPECIAL_CMR_CC_CONTEXT_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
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


	public static final class LPL_SPECIAL_CM_RATIO_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LPL_SPECIAL_CM_RATIO_ITEM";

		public static final String SEQUENCE_NAME = "S_LPL_SPECIAL_CM_RATIO_ITEM";

		public static final String SPECIAL_CM_RATIO_ITEM_ID_FIELD_NAME = "SPECIAL_CM_RATIO_ITEM_ID";
		public static final boolean SPECIAL_CM_RATIO_ITEM_ID_NULLABLE = false;
		public static final String SPECIAL_CM_RATIO_ITEM_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CM_RATIO_ITEM.SPECIAL_CM_RATIO_ITEM_ID";

		public static final String SPECIAL_CAR_MODEL_RATIO_ID_FIELD_NAME = "SPECIAL_CAR_MODEL_RATIO_ID";
		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;
		public static final String SPECIAL_CAR_MODEL_RATIO_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CAR_MODEL_RATIO.SPECIAL_CAR_MODEL_RATIO_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FIELD_NAME = "VOLUME_VALUE_RATE";
		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VOLUME_ASSISTANT_ENTITY {

		public static final String ENTITY_NAME = "DPL_VOLUME_ASSISTANT";

		public static final String SEQUENCE_NAME = "S_DPL_VOLUME_ASSISTANT";

		public static final String VOLUME_ASSISTANT_ID_FIELD_NAME = "VOLUME_ASSISTANT_ID";
		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;
		public static final String VOLUME_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_ASSISTANT.VOLUME_ASSISTANT_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VA_ORDER_STATUS_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_VA_ORDER_STATUS_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_VA_ORDER_STATUS_ITEM";

		public static final String VA_ORDER_STATUS_ITEM_ID_FIELD_NAME = "VA_ORDER_STATUS_ITEM_ID";
		public static final boolean VA_ORDER_STATUS_ITEM_ID_NULLABLE = false;
		public static final String VA_ORDER_STATUS_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_VA_ORDER_STATUS_ITEM.VA_ORDER_STATUS_ITEM_ID";

		public static final String VOLUME_ASSISTANT_ID_FIELD_NAME = "VOLUME_ASSISTANT_ID";
		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;
		public static final String VOLUME_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_ASSISTANT.VOLUME_ASSISTANT_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String ORDER_STATUS_FIELD_NAME = "ORDER_STATUS";
		public static final int ORDER_STATUS_LENGTH = 2;
		public static final boolean ORDER_STATUS_NULLABLE = false;

		public static final String SCHEDULED_YEAR_FIELD_NAME = "SCHEDULED_YEAR";
		public static final boolean SCHEDULED_YEAR_NULLABLE = true;

		public static final String SCHEDULED_WEEK_FIELD_NAME = "SCHEDULED_WEEK";
		public static final boolean SCHEDULED_WEEK_NULLABLE = true;

		public static final String VALUE_FIELD_NAME = "VALUE";
		public static final boolean VALUE_NULLABLE = true;

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";
		public static final boolean SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";
		public static final boolean SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VA_FORERUN_ORDER_ENTITY {

		public static final String ENTITY_NAME = "DPL_VA_FORERUN_ORDER";

		public static final String SEQUENCE_NAME = "S_DPL_VA_FORERUN_ORDER";

		public static final String VA_FORERUN_ORDER_ID_FIELD_NAME = "VA_FORERUN_ORDER_ID";
		public static final boolean VA_FORERUN_ORDER_ID_NULLABLE = false;
		public static final String VA_FORERUN_ORDER_ID_ROOT_PRIMARY_KEY = "DPL_VA_FORERUN_ORDER.VA_FORERUN_ORDER_ID";

		public static final String VOLUME_ASSISTANT_ID_FIELD_NAME = "VOLUME_ASSISTANT_ID";
		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;
		public static final String VOLUME_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_ASSISTANT.VOLUME_ASSISTANT_ID";

		public static final String MONTH_INDEX_FIELD_NAME = "MONTH_INDEX";
		public static final boolean MONTH_INDEX_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VA_FORERUN_ORDER_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_VA_FORERUN_ORDER_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_VA_FORERUN_ORDER_ITEM";

		public static final String VA_FORERUN_ORDER_ITEM_ID_FIELD_NAME = "VA_FORERUN_ORDER_ITEM_ID";
		public static final boolean VA_FORERUN_ORDER_ITEM_ID_NULLABLE = false;
		public static final String VA_FORERUN_ORDER_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_VA_FORERUN_ORDER_ITEM.VA_FORERUN_ORDER_ITEM_ID";

		public static final String VA_FORERUN_ORDER_ID_FIELD_NAME = "VA_FORERUN_ORDER_ID";
		public static final boolean VA_FORERUN_ORDER_ID_NULLABLE = false;
		public static final String VA_FORERUN_ORDER_ID_ROOT_PRIMARY_KEY = "DPL_VA_FORERUN_ORDER.VA_FORERUN_ORDER_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String VOLUME_VALUE_FROM_OS_FIELD_NAME = "VOLUME_VALUE_FROM_OS";
		public static final boolean VOLUME_VALUE_FROM_OS_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FROM_OS_FIELD_NAME = "VOLUME_VALUE_RATE_FROM_OS";
		public static final boolean VOLUME_VALUE_RATE_FROM_OS_NULLABLE = true;

		public static final String VOLUME_VALUE_FROM_UIS_FIELD_NAME = "VOLUME_VALUE_FROM_UIS";
		public static final boolean VOLUME_VALUE_FROM_UIS_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FROM_UIS_FIELD_NAME = "VOLUME_VALUE_RATE_FROM_UIS";
		public static final boolean VOLUME_VALUE_RATE_FROM_UIS_NULLABLE = true;

		public static final String UIS_VALUE_FIELD_NAME = "UIS_VALUE";
		public static final boolean UIS_VALUE_NULLABLE = true;

		public static final String UIS_SERIAL_MODEL_PORTION_FIELD_NAME = "UIS_SERIAL_MODEL_PORTION";
		public static final boolean UIS_SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final String UIS_SPECIAL_MODEL_PORTION_FIELD_NAME = "UIS_SPECIAL_MODEL_PORTION";
		public static final boolean UIS_SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final String VOLUME_VALUE_FROM_UDS_FIELD_NAME = "VOLUME_VALUE_FROM_UDS";
		public static final boolean VOLUME_VALUE_FROM_UDS_NULLABLE = true;

		public static final String VOLUME_VALUE_RATE_FROM_UDS_FIELD_NAME = "VOLUME_VALUE_RATE_FROM_UDS";
		public static final boolean VOLUME_VALUE_RATE_FROM_UDS_NULLABLE = true;

		public static final String UDS_VALUE_FIELD_NAME = "UDS_VALUE";
		public static final boolean UDS_VALUE_NULLABLE = true;

		public static final String UDS_SERIAL_MODEL_PORTION_FIELD_NAME = "UDS_SERIAL_MODEL_PORTION";
		public static final boolean UDS_SERIAL_MODEL_PORTION_NULLABLE = true;

		public static final String UDS_SPECIAL_MODEL_PORTION_FIELD_NAME = "UDS_SPECIAL_MODEL_PORTION";
		public static final boolean UDS_SPECIAL_MODEL_PORTION_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VA_OS_RELEVANCE_ENTITY {

		public static final String ENTITY_NAME = "DPL_VA_OS_RELEVANCE";

		public static final String SEQUENCE_NAME = "S_DPL_VA_OS_RELEVANCE";

		public static final String VA_ORDER_STATUS_RELEVANCE_ID_FIELD_NAME = "VA_ORDER_STATUS_RELEVANCE_ID";
		public static final boolean VA_ORDER_STATUS_RELEVANCE_ID_NULLABLE = false;
		public static final String VA_ORDER_STATUS_RELEVANCE_ID_ROOT_PRIMARY_KEY = "DPL_VA_OS_RELEVANCE.VA_ORDER_STATUS_RELEVANCE_ID";

		public static final String VOLUME_ASSISTANT_ID_FIELD_NAME = "VOLUME_ASSISTANT_ID";
		public static final boolean VOLUME_ASSISTANT_ID_NULLABLE = false;
		public static final String VOLUME_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_ASSISTANT.VOLUME_ASSISTANT_ID";

		public static final String ORDER_STATUS_FIELD_NAME = "ORDER_STATUS";
		public static final int ORDER_STATUS_LENGTH = 2;
		public static final boolean ORDER_STATUS_NULLABLE = false;

		public static final String SCHEDULED_YEAR_FIELD_NAME = "SCHEDULED_YEAR";
		public static final boolean SCHEDULED_YEAR_NULLABLE = true;

		public static final String SCHEDULED_WEEK_FIELD_NAME = "SCHEDULED_WEEK";
		public static final boolean SCHEDULED_WEEK_NULLABLE = true;

		public static final String MONTH_INDEX_FIELD_NAME = "MONTH_INDEX";
		public static final boolean MONTH_INDEX_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SB_PLANNING_SHEET_ENTITY {

		public static final String ENTITY_NAME = "DPL_SB_PLANNING_SHEET";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String VOLUME_BASIS_VERSION_ID_FIELD_NAME = "VOLUME_BASIS_VERSION_ID";
		public static final boolean VOLUME_BASIS_VERSION_ID_NULLABLE = true;
		public static final String VOLUME_BASIS_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String FORECAST_SB_PLANNING_SHEET_ID_FIELD_NAME = "FORECAST_SB_PLANNING_SHEET_ID";
		public static final boolean FORECAST_SB_PLANNING_SHEET_ID_NULLABLE = true;
		public static final String FORECAST_SB_PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SB_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String SEASONAL_CURVE_ID_FIELD_NAME = "SEASONAL_CURVE_ID";
		public static final boolean SEASONAL_CURVE_ID_NULLABLE = true;
		public static final String SEASONAL_CURVE_ID_ROOT_PRIMARY_KEY = "LPL_SEASONAL_CURVE.SEASONAL_CURVE_ID";

		public static final String STOCK_BALANCING_NAME_FIELD_NAME = "STOCK_BALANCING_NAME";
		public static final int STOCK_BALANCING_NAME_LENGTH = 50;
		public static final boolean STOCK_BALANCING_NAME_NULLABLE = false;

		public static final String STOCK_BALANCING_TYPE_FIELD_NAME = "STOCK_BALANCING_TYPE";
		public static final int STOCK_BALANCING_TYPE_LENGTH = 1;
		public static final boolean STOCK_BALANCING_TYPE_NULLABLE = false;

		public static final String STOCK_BALANCING_MODE_FIELD_NAME = "STOCK_BALANCING_MODE";
		public static final int STOCK_BALANCING_MODE_LENGTH = 1;
		public static final boolean STOCK_BALANCING_MODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_SB_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_SB_VALUE";

		public static final String SEQUENCE_NAME = "S_DPL_PS_SB_VALUE";

		public static final String PS_SB_VALUE_ID_FIELD_NAME = "PS_SB_VALUE_ID";
		public static final boolean PS_SB_VALUE_ID_NULLABLE = false;
		public static final String PS_SB_VALUE_ID_ROOT_PRIMARY_KEY = "DPL_PS_SB_VALUE.PS_SB_VALUE_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SB_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String IMPORTER_STOCK_FIELD_NAME = "IMPORTER_STOCK";
		public static final boolean IMPORTER_STOCK_NULLABLE = true;

		public static final String DEALER_STOCK_FIELD_NAME = "DEALER_STOCK";
		public static final boolean DEALER_STOCK_NULLABLE = true;

		public static final String PRODUCTION_FIELD_NAME = "PRODUCTION";
		public static final boolean PRODUCTION_NULLABLE = true;

		public static final String STOCK_INDEX_FIELD_NAME = "STOCK_INDEX";
		public static final boolean STOCK_INDEX_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_SB_MARKET_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_SB_MARKET_VALUE";

		public static final String SEQUENCE_NAME = "S_DPL_PS_SB_MARKET_VALUE";

		public static final String PS_SB_MARKET_VALUE_ID_FIELD_NAME = "PS_SB_MARKET_VALUE_ID";
		public static final boolean PS_SB_MARKET_VALUE_ID_NULLABLE = false;
		public static final String PS_SB_MARKET_VALUE_ID_ROOT_PRIMARY_KEY = "DPL_PS_SB_MARKET_VALUE.PS_SB_MARKET_VALUE_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SB_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String BUDGET_VALUE_FIELD_NAME = "BUDGET_VALUE";
		public static final boolean BUDGET_VALUE_NULLABLE = true;

		public static final String CURRENT_VALUE_FIELD_NAME = "CURRENT_VALUE";
		public static final boolean CURRENT_VALUE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PS_SS_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_SS_ACTION";

		public static final String SEQUENCE_NAME = "S_DPL_PS_SS_ACTION";

		public static final String PS_SS_ACTION_ID_FIELD_NAME = "PS_SS_ACTION_ID";
		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;
		public static final String PS_SS_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_PS_SS_ACTION.PS_SS_ACTION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SS_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";
		public static final boolean GS_ACTION_DEF_ID_NULLABLE = true;
		public static final String GS_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_GS_ACTION_DEF.GS_ACTION_DEF_ID";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = true;

		public static final String ABSTRACT_ACTION_START_DATE_FIELD_NAME = "ABSTRACT_ACTION_START_DATE";
		public static final boolean ABSTRACT_ACTION_START_DATE_NULLABLE = true;

		public static final String ABSTRACT_ACTION_END_DATE_FIELD_NAME = "ABSTRACT_ACTION_END_DATE";
		public static final boolean ABSTRACT_ACTION_END_DATE_NULLABLE = true;

		public static final String ABSTRACT_VALUE_CONTEXT_TYPE_FIELD_NAME = "ABSTRACT_VALUE_CONTEXT_TYPE";
		public static final int ABSTRACT_VALUE_CONTEXT_TYPE_LENGTH = 1;
		public static final boolean ABSTRACT_VALUE_CONTEXT_TYPE_NULLABLE = true;

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";
		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = false;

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


	public static final class DPL_PS_SS_ACTION_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "DPL_PS_SS_ACTION_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_DPL_PS_SS_ACTION_CC_CONTEXT";

		public static final String PS_SS_ACTION_CC_CONTEXT_ID_FIELD_NAME = "PS_SS_ACTION_CC_CONTEXT_ID";
		public static final boolean PS_SS_ACTION_CC_CONTEXT_ID_NULLABLE = false;
		public static final String PS_SS_ACTION_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "DPL_PS_SS_ACTION_CC_CONTEXT.PS_SS_ACTION_CC_CONTEXT_ID";

		public static final String PS_SS_ACTION_ID_FIELD_NAME = "PS_SS_ACTION_ID";
		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;
		public static final String PS_SS_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_PS_SS_ACTION.PS_SS_ACTION_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_VC_ASSISTANT_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_VC_ASSISTANT";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_SS_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String VALUE_CONTEXT_ID_FIELD_NAME = "VALUE_CONTEXT_ID";
		public static final boolean VALUE_CONTEXT_ID_NULLABLE = false;
		public static final String VALUE_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_CONTEXT.VALUE_CONTEXT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ACTION_ASSISTANT_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ACTION_ASSISTANT";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String PS_SS_ACTION_ID_FIELD_NAME = "PS_SS_ACTION_ID";
		public static final boolean PS_SS_ACTION_ID_NULLABLE = false;
		public static final String PS_SS_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_PS_SS_ACTION.PS_SS_ACTION_ID";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_SS_ASSISTANT_ACTION_REL_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT_ACTION_REL";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT_ACTION_REL";

		public static final String SS_ASSISTANT_ACTION_REL_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_REL_ID";
		public static final boolean SS_ASSISTANT_ACTION_REL_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_REL_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION_REL.SS_ASSISTANT_ACTION_REL_ID";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String SS_ASSISTANT_ACTION_ID_FIELD_NAME = "SS_ASSISTANT_ACTION_ID";
		public static final boolean SS_ASSISTANT_ACTION_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_ACTION.SS_ASSISTANT_ACTION_ID";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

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


	public static final class DPL_SS_ASSISTANT_COMMENT_ENTITY {

		public static final String ENTITY_NAME = "DPL_SS_ASSISTANT_COMMENT";

		public static final String SEQUENCE_NAME = "S_DPL_SS_ASSISTANT_COMMENT";

		public static final String SS_ASSISTANT_COMMENT_ID_FIELD_NAME = "SS_ASSISTANT_COMMENT_ID";
		public static final boolean SS_ASSISTANT_COMMENT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_COMMENT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT_COMMENT.SS_ASSISTANT_COMMENT_ID";

		public static final String SS_ASSISTANT_ID_FIELD_NAME = "SS_ASSISTANT_ID";
		public static final boolean SS_ASSISTANT_ID_NULLABLE = false;
		public static final String SS_ASSISTANT_ID_ROOT_PRIMARY_KEY = "DPL_SS_ASSISTANT.SS_ASSISTANT_ID";

		public static final String SS_ASSISTANT_COMMENT_FIELD_NAME = "SS_ASSISTANT_COMMENT";
		public static final boolean SS_ASSISTANT_COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_PROPERTY_ENTITY {

		public static final String ENTITY_NAME = "LSY_PROPERTY";

		public static final String SEQUENCE_NAME = "S_LSY_PROPERTY";

		public static final String PROPERTY_ID_FIELD_NAME = "PROPERTY_ID";
		public static final boolean PROPERTY_ID_NULLABLE = false;
		public static final String PROPERTY_ID_ROOT_PRIMARY_KEY = "LSY_PROPERTY.PROPERTY_ID";

		public static final String PROPERTY_CODE_FIELD_NAME = "PROPERTY_CODE";
		public static final int PROPERTY_CODE_LENGTH = 30;
		public static final boolean PROPERTY_CODE_NULLABLE = false;

		public static final String PROPERTY_DATA_TYPE_FIELD_NAME = "PROPERTY_DATA_TYPE";
		public static final int PROPERTY_DATA_TYPE_LENGTH = 1;
		public static final boolean PROPERTY_DATA_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_PROPERTY_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DSY_PROPERTY_VALUE";

		public static final String SEQUENCE_NAME = "S_DSY_PROPERTY_VALUE";

		public static final String PROPERTY_VALUE_ID_FIELD_NAME = "PROPERTY_VALUE_ID";
		public static final boolean PROPERTY_VALUE_ID_NULLABLE = false;
		public static final String PROPERTY_VALUE_ID_ROOT_PRIMARY_KEY = "DSY_PROPERTY_VALUE.PROPERTY_VALUE_ID";

		public static final String INTEGER_VALUE_FIELD_NAME = "INTEGER_VALUE";
		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final String DATE_TIME_VALE_FIELD_NAME = "DATE_TIME_VALE";
		public static final boolean DATE_TIME_VALE_NULLABLE = true;

		public static final String STRING_VALUE_FIELD_NAME = "STRING_VALUE";
		public static final int STRING_VALUE_LENGTH = 1000;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final String CLOB_VALUE_FIELD_NAME = "CLOB_VALUE";
		public static final boolean CLOB_VALUE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_USER_PROPERTY_VALUE_ENTITY {

		public static final String ENTITY_NAME = "DSY_USER_PROPERTY_VALUE";

		public static final String PROPERTY_VALUE_ID_FIELD_NAME = "PROPERTY_VALUE_ID";
		public static final boolean PROPERTY_VALUE_ID_NULLABLE = false;
		public static final String PROPERTY_VALUE_ID_ROOT_PRIMARY_KEY = "DSY_PROPERTY_VALUE.PROPERTY_VALUE_ID";

		public static final String PROPERTY_ID_FIELD_NAME = "PROPERTY_ID";
		public static final boolean PROPERTY_ID_NULLABLE = false;
		public static final String PROPERTY_ID_ROOT_PRIMARY_KEY = "LSY_PROPERTY.PROPERTY_ID";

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


	public static final class LPL_SPECIAL_CMR_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LPL_SPECIAL_CMR_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LPL_SPECIAL_CMR_CC_CONTEXT";

		public static final String SPECIAL_CMR_CC_CONTEXT_ID_FIELD_NAME = "SPECIAL_CMR_CC_CONTEXT_ID";
		public static final boolean SPECIAL_CMR_CC_CONTEXT_ID_NULLABLE = false;
		public static final String SPECIAL_CMR_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CMR_CC_CONTEXT.SPECIAL_CMR_CC_CONTEXT_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_UPE_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LPL_UPE_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LPL_UPE_CC_CONTEXT";

		public static final String UPE_CC_CONTEXT_ID_FIELD_NAME = "UPE_CC_CONTEXT_ID";
		public static final boolean UPE_CC_CONTEXT_ID_NULLABLE = false;
		public static final String UPE_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_UPE_CC_CONTEXT.UPE_CC_CONTEXT_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_UPE_ENTITY {

		public static final String ENTITY_NAME = "LPL_UPE";

		public static final String SEQUENCE_NAME = "S_LPL_UPE";

		public static final String UPE_ID_FIELD_NAME = "UPE_ID";
		public static final boolean UPE_ID_NULLABLE = false;
		public static final String UPE_ID_ROOT_PRIMARY_KEY = "LPL_UPE.UPE_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";
		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = false;

		public static final String UPE_CC_CONTEXT_ID_FIELD_NAME = "UPE_CC_CONTEXT_ID";
		public static final boolean UPE_CC_CONTEXT_ID_NULLABLE = false;
		public static final String UPE_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LPL_UPE_CC_CONTEXT.UPE_CC_CONTEXT_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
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


	public static final class LPL_UPE_ITEM_ENTITY {

		public static final String ENTITY_NAME = "LPL_UPE_ITEM";

		public static final String SEQUENCE_NAME = "S_LPL_UPE_ITEM";

		public static final String UPE_ITEM_ID_FIELD_NAME = "UPE_ITEM_ID";
		public static final boolean UPE_ITEM_ID_NULLABLE = false;
		public static final String UPE_ITEM_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM.UPE_ITEM_ID";

		public static final String UPE_ID_FIELD_NAME = "UPE_ID";
		public static final boolean UPE_ID_NULLABLE = false;
		public static final String UPE_ID_ROOT_PRIMARY_KEY = "LPL_UPE.UPE_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = true;

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String LAST_UPE_ITEM_HISTORY_ID_FIELD_NAME = "LAST_UPE_ITEM_HISTORY_ID";
		public static final boolean LAST_UPE_ITEM_HISTORY_ID_NULLABLE = true;
		public static final String LAST_UPE_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM_HISTORY.UPE_ITEM_HISTORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_UPE_ITEM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "LPL_UPE_ITEM_HISTORY";

		public static final String SEQUENCE_NAME = "S_LPL_UPE_ITEM_HISTORY";

		public static final String UPE_ITEM_HISTORY_ID_FIELD_NAME = "UPE_ITEM_HISTORY_ID";
		public static final boolean UPE_ITEM_HISTORY_ID_NULLABLE = false;
		public static final String UPE_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM_HISTORY.UPE_ITEM_HISTORY_ID";

		public static final String UPE_ITEM_ID_FIELD_NAME = "UPE_ITEM_ID";
		public static final boolean UPE_ITEM_ID_NULLABLE = false;
		public static final String UPE_ITEM_ID_ROOT_PRIMARY_KEY = "LPL_UPE_ITEM.UPE_ITEM_ID";

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String VALUE_ORIGIN_TYPE_FIELD_NAME = "VALUE_ORIGIN_TYPE";
		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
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


	public static final class LPL_SCMR_ITEM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "LPL_SCMR_ITEM_HISTORY";

		public static final String SEQUENCE_NAME = "S_LPL_SCMR_ITEM_HISTORY";

		public static final String SCMR_ITEM_HISTORY_ID_FIELD_NAME = "SCMR_ITEM_HISTORY_ID";
		public static final boolean SCMR_ITEM_HISTORY_ID_NULLABLE = false;
		public static final String SCMR_ITEM_HISTORY_ID_ROOT_PRIMARY_KEY = "LPL_SCMR_ITEM_HISTORY.SCMR_ITEM_HISTORY_ID";

		public static final String SPECIAL_CM_RATIO_ITEM_ID_FIELD_NAME = "SPECIAL_CM_RATIO_ITEM_ID";
		public static final boolean SPECIAL_CM_RATIO_ITEM_ID_NULLABLE = false;
		public static final String SPECIAL_CM_RATIO_ITEM_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CM_RATIO_ITEM.SPECIAL_CM_RATIO_ITEM_ID";

		public static final String VOLUME_VALUE_RATE_FIELD_NAME = "VOLUME_VALUE_RATE";
		public static final boolean VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String VALUE_ORIGIN_TYPE_FIELD_NAME = "VALUE_ORIGIN_TYPE";
		public static final int VALUE_ORIGIN_TYPE_LENGTH = 1;
		public static final boolean VALUE_ORIGIN_TYPE_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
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


	public static final class LPL_UPE_COMMENT_ENTITY {

		public static final String ENTITY_NAME = "LPL_UPE_COMMENT";

		public static final String SEQUENCE_NAME = "S_LPL_UPE_COMMENT";

		public static final String UPE_COMMENT_ID_FIELD_NAME = "UPE_COMMENT_ID";
		public static final boolean UPE_COMMENT_ID_NULLABLE = false;
		public static final String UPE_COMMENT_ID_ROOT_PRIMARY_KEY = "LPL_UPE_COMMENT.UPE_COMMENT_ID";

		public static final String UPE_ID_FIELD_NAME = "UPE_ID";
		public static final boolean UPE_ID_NULLABLE = false;
		public static final String UPE_ID_ROOT_PRIMARY_KEY = "LPL_UPE.UPE_ID";

		public static final String UPE_COMMENT_FIELD_NAME = "UPE_COMMENT";
		public static final boolean UPE_COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPL_SPECIAL_CMR_COMMENT_ENTITY {

		public static final String ENTITY_NAME = "LPL_SPECIAL_CMR_COMMENT";

		public static final String SEQUENCE_NAME = "S_LPL_SPECIAL_CMR_COMMENT";

		public static final String SPECIAL_CMR_COMMENT_ID_FIELD_NAME = "SPECIAL_CMR_COMMENT_ID";
		public static final boolean SPECIAL_CMR_COMMENT_ID_NULLABLE = false;
		public static final String SPECIAL_CMR_COMMENT_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CMR_COMMENT.SPECIAL_CMR_COMMENT_ID";

		public static final String SPECIAL_CAR_MODEL_RATIO_ID_FIELD_NAME = "SPECIAL_CAR_MODEL_RATIO_ID";
		public static final boolean SPECIAL_CAR_MODEL_RATIO_ID_NULLABLE = false;
		public static final String SPECIAL_CAR_MODEL_RATIO_ID_ROOT_PRIMARY_KEY = "LPL_SPECIAL_CAR_MODEL_RATIO.SPECIAL_CAR_MODEL_RATIO_ID";

		public static final String SPECIAL_CMR_COMMENT_FIELD_NAME = "SPECIAL_CMR_COMMENT";
		public static final boolean SPECIAL_CMR_COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_VPS_DWH_TRANSMISSION_ENTITY {

		public static final String ENTITY_NAME = "DPL_VPS_DWH_TRANSMISSION";

		public static final String SEQUENCE_NAME = "S_DPL_VPS_DWH_TRANSMISSION";

		public static final String VPS_DWH_TRANSMISSION_ID_FIELD_NAME = "VPS_DWH_TRANSMISSION_ID";
		public static final boolean VPS_DWH_TRANSMISSION_ID_NULLABLE = false;
		public static final String VPS_DWH_TRANSMISSION_ID_ROOT_PRIMARY_KEY = "DPL_VPS_DWH_TRANSMISSION.VPS_DWH_TRANSMISSION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String IS_TRANSMITTED_FIELD_NAME = "IS_TRANSMITTED";
		public static final boolean IS_TRANSMITTED_NULLABLE = false;

		public static final String DWH_TRANSMISSION_DATE_FIELD_NAME = "DWH_TRANSMISSION_DATE";
		public static final boolean DWH_TRANSMISSION_DATE_NULLABLE = false;

		public static final String DWH_TRANSMISSION_USER_ID_FIELD_NAME = "DWH_TRANSMISSION_USER_ID";
		public static final boolean DWH_TRANSMISSION_USER_ID_NULLABLE = false;
		public static final String DWH_TRANSMISSION_USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String DWH_TRANSMISSION_END_DATE_FIELD_NAME = "DWH_TRANSMISSION_END_DATE";
		public static final boolean DWH_TRANSMISSION_END_DATE_NULLABLE = true;

		public static final String DWH_TRANSMISSION_END_USER_ID_FIELD_NAME = "DWH_TRANSMISSION_END_USER_ID";
		public static final boolean DWH_TRANSMISSION_END_USER_ID_NULLABLE = true;
		public static final String DWH_TRANSMISSION_END_USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LRP_REPORT_ENTITY {

		public static final String ENTITY_NAME = "LRP_REPORT";

		public static final String SEQUENCE_NAME = "S_LRP_REPORT";

		public static final String REPORT_ID_FIELD_NAME = "REPORT_ID";
		public static final boolean REPORT_ID_NULLABLE = false;
		public static final String REPORT_ID_ROOT_PRIMARY_KEY = "LRP_REPORT.REPORT_ID";

		public static final String REPORT_NAME_FIELD_NAME = "REPORT_NAME";
		public static final int REPORT_NAME_LENGTH = 50;
		public static final boolean REPORT_NAME_NULLABLE = false;

		public static final String REPORT_CODE_FIELD_NAME = "REPORT_CODE";
		public static final int REPORT_CODE_LENGTH = 30;
		public static final boolean REPORT_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LRP_REPORT_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LRP_REPORT_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LRP_REPORT_CC_CONTEXT";

		public static final String REPORT_CC_CONTEXT_ID_FIELD_NAME = "REPORT_CC_CONTEXT_ID";
		public static final boolean REPORT_CC_CONTEXT_ID_NULLABLE = false;
		public static final String REPORT_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LRP_REPORT_CC_CONTEXT.REPORT_CC_CONTEXT_ID";

		public static final String REPORT_ID_FIELD_NAME = "REPORT_ID";
		public static final boolean REPORT_ID_NULLABLE = false;
		public static final String REPORT_ID_ROOT_PRIMARY_KEY = "LRP_REPORT.REPORT_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String COLOR_FIELD_NAME = "COLOR";
		public static final int COLOR_LENGTH = 6;
		public static final boolean COLOR_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCA_CAR_MODEL_SET_ENTITY {

		public static final String ENTITY_NAME = "LCA_CAR_MODEL_SET";

		public static final String SEQUENCE_NAME = "S_LCA_CAR_MODEL_SET";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "CAR_MODEL_SET_ID";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL_SET.CAR_MODEL_SET_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = true;

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";
		public static final int PLANNING_INSTRUMENT_TYPE_LENGTH = 10;
		public static final boolean PLANNING_INSTRUMENT_TYPE_NULLABLE = true;

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATED_BY_FIELD_NAME = "CREATED_BY";
		public static final boolean CREATED_BY_NULLABLE = true;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final int CREATED_AT_LENGTH = 20;
		public static final boolean CREATED_AT_NULLABLE = true;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = true;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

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

		public static final String EXTERNAL_USER_ROLE_CODE_FIELD_NAME = "EXTERNAL_USER_ROLE_CODE";
		public static final int EXTERNAL_USER_ROLE_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_USER_ROLE_CODE_NULLABLE = true;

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


	public static final class DSY_SYS_CONFIGURATION_ENTITY {

		public static final String ENTITY_NAME = "DSY_SYS_CONFIGURATION";

		public static final String SEQUENCE_NAME = "S_DSY_SYS_CONFIGURATION";

		public static final String SYSTEM_CONFIGURATION_ID_FIELD_NAME = "SYSTEM_CONFIGURATION_ID";
		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;
		public static final String SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY = "DSY_SYS_CONFIGURATION.SYSTEM_CONFIGURATION_ID";

		public static final String MANDANT_FIELD_NAME = "MANDANT";
		public static final int MANDANT_LENGTH = 1;
		public static final boolean MANDANT_NULLABLE = false;

		public static final String NEXT_PROMOTE_ACTION_NUMBER_FIELD_NAME = "NEXT_PROMOTE_ACTION_NUMBER";
		public static final boolean NEXT_PROMOTE_ACTION_NUMBER_NULLABLE = false;

		public static final String NEXT_TOC_TEXT_BLOCK_NUMBER_FIELD_NAME = "NEXT_TOC_TEXT_BLOCK_NUMBER";
		public static final boolean NEXT_TOC_TEXT_BLOCK_NUMBER_NULLABLE = false;

		public static final String NEXT_TRANSPORT_PP_NUMBER_FIELD_NAME = "NEXT_TRANSPORT_PP_NUMBER";
		public static final boolean NEXT_TRANSPORT_PP_NUMBER_NULLABLE = false;

		public static final String NEXT_STOCK_PP_NUMBER_FIELD_NAME = "NEXT_STOCK_PP_NUMBER";
		public static final boolean NEXT_STOCK_PP_NUMBER_NULLABLE = false;

		public static final String NEXT_CORRECTION_PP_NUMBER_FIELD_NAME = "NEXT_CORRECTION_PP_NUMBER";
		public static final boolean NEXT_CORRECTION_PP_NUMBER_NULLABLE = false;

		public static final String NEXT_CC_CHANNEL_NUMBER_FIELD_NAME = "NEXT_CC_CHANNEL_NUMBER";
		public static final boolean NEXT_CC_CHANNEL_NUMBER_NULLABLE = false;

		public static final String IS_FORECAST_V_PLAN_SUPPORTED_FIELD_NAME = "IS_FORECAST_V_PLAN_SUPPORTED";
		public static final boolean IS_FORECAST_V_PLAN_SUPPORTED_NULLABLE = false;

		public static final String IS_POTENTIAL_V_PLAN_SUPPORTED_FIELD_NAME = "IS_POTENTIAL_V_PLAN_SUPPORTED";
		public static final boolean IS_POTENTIAL_V_PLAN_SUPPORTED_NULLABLE = false;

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

		public static final String IS_SCANNED_FIELD_NAME = "IS_SCANNED";
		public static final boolean IS_SCANNED_NULLABLE = false;

		public static final String VIRUS_SCAN_VERSION_FIELD_NAME = "VIRUS_SCAN_VERSION";
		public static final int VIRUS_SCAN_VERSION_LENGTH = 50;
		public static final boolean VIRUS_SCAN_VERSION_NULLABLE = true;

		public static final String VIRUS_SCAN_RESULT_FIELD_NAME = "VIRUS_SCAN_RESULT";
		public static final int VIRUS_SCAN_RESULT_LENGTH = 1;
		public static final boolean VIRUS_SCAN_RESULT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PROMOTE_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPA_PROMOTE_ACTION";

		public static final String SEQUENCE_NAME = "S_DPA_PROMOTE_ACTION";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_CODE_FIELD_NAME = "PROMOTE_ACTION_CODE";
		public static final int PROMOTE_ACTION_CODE_LENGTH = 30;
		public static final boolean PROMOTE_ACTION_CODE_NULLABLE = false;

		public static final String PROMOTE_ACTION_NAME_FIELD_NAME = "PROMOTE_ACTION_NAME";
		public static final int PROMOTE_ACTION_NAME_LENGTH = 100;
		public static final boolean PROMOTE_ACTION_NAME_NULLABLE = false;

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String PROMOTE_ACTION_CAR_BRAND_FIELD_NAME = "PROMOTE_ACTION_CAR_BRAND";
		public static final int PROMOTE_ACTION_CAR_BRAND_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_CAR_BRAND_NULLABLE = false;

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";
		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY = "LPA_PROMOTE_ACTION_TYPE.PROMOTE_ACTION_TYPE_ID";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String SALES_TYPE_FIELD_NAME = "SALES_TYPE";
		public static final int SALES_TYPE_LENGTH = 1;
		public static final boolean SALES_TYPE_NULLABLE = true;

		public static final String BASELINE_BUDGET_ID_FIELD_NAME = "BASELINE_BUDGET_ID";
		public static final boolean BASELINE_BUDGET_ID_NULLABLE = true;
		public static final String BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET.BASELINE_BUDGET_ID";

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

		public static final String CURRENT_PA_VERSION_ID_FIELD_NAME = "CURRENT_PA_VERSION_ID";
		public static final boolean CURRENT_PA_VERSION_ID_NULLABLE = true;
		public static final String CURRENT_PA_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String EXTERNAL_DATA_UPDATED_AT_FIELD_NAME = "EXTERNAL_DATA_UPDATED_AT";
		public static final boolean EXTERNAL_DATA_UPDATED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_CAR_MODEL";

		public static final String SEQUENCE_NAME = "S_DPA_PA_CAR_MODEL";

		public static final String PA_CAR_MODEL_ID_FIELD_NAME = "PA_CAR_MODEL_ID";
		public static final boolean PA_CAR_MODEL_ID_NULLABLE = false;
		public static final String PA_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "DPA_PA_CAR_MODEL.PA_CAR_MODEL_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_CUSTOMER_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_CUSTOMER_CATEGORY";

		public static final String SEQUENCE_NAME = "S_DPA_PA_CUSTOMER_CATEGORY";

		public static final String PA_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PA_CUSTOMER_CATEGORY_ID";
		public static final boolean PA_CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String PA_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "DPA_PA_CUSTOMER_CATEGORY.PA_CUSTOMER_CATEGORY_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_EXTERNAL_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_EXTERNAL_ACTION";

		public static final String SEQUENCE_NAME = "S_DPA_PA_EXTERNAL_ACTION";

		public static final String PA_EXTERNAL_ACTION_ID_FIELD_NAME = "PA_EXTERNAL_ACTION_ID";
		public static final boolean PA_EXTERNAL_ACTION_ID_NULLABLE = false;
		public static final String PA_EXTERNAL_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PA_EXTERNAL_ACTION.PA_EXTERNAL_ACTION_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String NADIN_ACTION_DEF_ID_FIELD_NAME = "NADIN_ACTION_DEF_ID";
		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;
		public static final String NADIN_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_NADIN_ACTION_DEF.NADIN_ACTION_DEF_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PROMOTE_ACTION_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "DPA_PROMOTE_ACTION_DOCUMENT";

		public static final String SEQUENCE_NAME = "S_DPA_PROMOTE_ACTION_DOCUMENT";

		public static final String PROMOTE_ACTION_DOCUMENT_ID_FIELD_NAME = "PROMOTE_ACTION_DOCUMENT_ID";
		public static final boolean PROMOTE_ACTION_DOCUMENT_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_DOCUMENT_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_DOCUMENT.PROMOTE_ACTION_DOCUMENT_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "DRE_DOCUMENT.DOCUMENT_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final String CREATED_BY_FIELD_NAME = "CREATED_BY";
		public static final boolean CREATED_BY_NULLABLE = false;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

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


	public static final class DPA_PROMOTE_ACTION_VERSION_ENTITY {

		public static final String ENTITY_NAME = "DPA_PROMOTE_ACTION_VERSION";

		public static final String SEQUENCE_NAME = "S_DPA_PROMOTE_ACTION_VERSION";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";
		public static final boolean VERSION_NUMBER_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String PROMOTE_ACTION_VERSION_STATE_FIELD_NAME = "PROMOTE_ACTION_VERSION_STATE";
		public static final int PROMOTE_ACTION_VERSION_STATE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_VERSION_STATE_NULLABLE = false;

		public static final String VOLUME_PLANNING_SHEET_ID_FIELD_NAME = "VOLUME_PLANNING_SHEET_ID";
		public static final boolean VOLUME_PLANNING_SHEET_ID_NULLABLE = true;
		public static final String VOLUME_PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_VOLUME_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String STATE_CHANGED_BY_FIELD_NAME = "STATE_CHANGED_BY";
		public static final boolean STATE_CHANGED_BY_NULLABLE = false;
		public static final String STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String STATE_CHANGED_AT_FIELD_NAME = "STATE_CHANGED_AT";
		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final String PUBLISHED_BY_FIELD_NAME = "PUBLISHED_BY";
		public static final boolean PUBLISHED_BY_NULLABLE = true;
		public static final String PUBLISHED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String PUBLISHED_AT_FIELD_NAME = "PUBLISHED_AT";
		public static final boolean PUBLISHED_AT_NULLABLE = true;

		public static final String TOC_DESCRIPTION_FIELD_NAME = "TOC_DESCRIPTION";
		public static final int TOC_DESCRIPTION_LENGTH = 60;
		public static final boolean TOC_DESCRIPTION_NULLABLE = true;

		public static final String PROGNOSIS_PLANNED_CAR_COUNT_FIELD_NAME = "PROGNOSIS_PLANNED_CAR_COUNT";
		public static final boolean PROGNOSIS_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final String PROGNOSIS_ACTUAL_CAR_COUNT_FIELD_NAME = "PROGNOSIS_ACTUAL_CAR_COUNT";
		public static final boolean PROGNOSIS_ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final String PROGNOSIS_CAR_TRAFFIC_LIGHT_FIELD_NAME = "PROGNOSIS_CAR_TRAFFIC_LIGHT";
		public static final int PROGNOSIS_CAR_TRAFFIC_LIGHT_LENGTH = 1;
		public static final boolean PROGNOSIS_CAR_TRAFFIC_LIGHT_NULLABLE = true;

		public static final String PROGNOSIS_PLANNED_BUDGET_FIELD_NAME = "PROGNOSIS_PLANNED_BUDGET";
		public static final boolean PROGNOSIS_PLANNED_BUDGET_NULLABLE = true;

		public static final String PROGNOSIS_ACTUAL_AMOUNT_FIELD_NAME = "PROGNOSIS_ACTUAL_AMOUNT";
		public static final boolean PROGNOSIS_ACTUAL_AMOUNT_NULLABLE = true;

		public static final String PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_FIELD_NAME = "PROGNOSIS_AMOUNT_TRAFFIC_LIGHT";
		public static final int PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_LENGTH = 1;
		public static final boolean PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_NULLABLE = true;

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

		public static final String ACTUAL_DATA_REFERENCE_DATE_FIELD_NAME = "ACTUAL_DATA_REFERENCE_DATE";
		public static final boolean ACTUAL_DATA_REFERENCE_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPA_PROMOTE_ACTION_TYPE_ENTITY {

		public static final String ENTITY_NAME = "LPA_PROMOTE_ACTION_TYPE";

		public static final String SEQUENCE_NAME = "S_LPA_PROMOTE_ACTION_TYPE";

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";
		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY = "LPA_PROMOTE_ACTION_TYPE.PROMOTE_ACTION_TYPE_ID";

		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_GROUP_ID";
		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PA_TYPE_GROUP.PROMOTE_ACTION_TYPE_GROUP_ID";

		public static final String PROMOTE_ACTION_TYPE_CODE_FIELD_NAME = "PROMOTE_ACTION_TYPE_CODE";
		public static final int PROMOTE_ACTION_TYPE_CODE_LENGTH = 30;
		public static final boolean PROMOTE_ACTION_TYPE_CODE_NULLABLE = false;

		public static final String PROMOTE_ACTION_TYPE_NAME_FIELD_NAME = "PROMOTE_ACTION_TYPE_NAME";
		public static final int PROMOTE_ACTION_TYPE_NAME_LENGTH = 50;
		public static final boolean PROMOTE_ACTION_TYPE_NAME_NULLABLE = false;

		public static final String BUDGET_STRATEGY_TYPE_FIELD_NAME = "BUDGET_STRATEGY_TYPE";
		public static final int BUDGET_STRATEGY_TYPE_LENGTH = 1;
		public static final boolean BUDGET_STRATEGY_TYPE_NULLABLE = false;

		public static final String EXTERNAL_ACTION_TYPE_FIELD_NAME = "EXTERNAL_ACTION_TYPE";
		public static final int EXTERNAL_ACTION_TYPE_LENGTH = 1;
		public static final boolean EXTERNAL_ACTION_TYPE_NULLABLE = true;

		public static final String DEFAULT_DATA_SOURCE_TYPE_FIELD_NAME = "DEFAULT_DATA_SOURCE_TYPE";
		public static final int DEFAULT_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DEFAULT_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String DEFAULT_SALES_TYPE_FIELD_NAME = "DEFAULT_SALES_TYPE";
		public static final int DEFAULT_SALES_TYPE_LENGTH = 1;
		public static final boolean DEFAULT_SALES_TYPE_NULLABLE = true;

		public static final String IS_TOC_TEXT_BLOCK_SUPPORTED_FIELD_NAME = "IS_TOC_TEXT_BLOCK_SUPPORTED";
		public static final boolean IS_TOC_TEXT_BLOCK_SUPPORTED_NULLABLE = false;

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


	public static final class LPA_PA_TYPE_GROUP_ENTITY {

		public static final String ENTITY_NAME = "LPA_PA_TYPE_GROUP";

		public static final String SEQUENCE_NAME = "S_LPA_PA_TYPE_GROUP";

		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_GROUP_ID";
		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PA_TYPE_GROUP.PROMOTE_ACTION_TYPE_GROUP_ID";

		public static final String PA_TYPE_GROUP_CODE_FIELD_NAME = "PA_TYPE_GROUP_CODE";
		public static final int PA_TYPE_GROUP_CODE_LENGTH = 30;
		public static final boolean PA_TYPE_GROUP_CODE_NULLABLE = false;

		public static final String PA_TYPE_GROUP_NAME_FIELD_NAME = "PA_TYPE_GROUP_NAME";
		public static final int PA_TYPE_GROUP_NAME_LENGTH = 100;
		public static final boolean PA_TYPE_GROUP_NAME_NULLABLE = false;

		public static final String IS_CAR_RELATED_FIELD_NAME = "IS_CAR_RELATED";
		public static final boolean IS_CAR_RELATED_NULLABLE = false;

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


	public static final class DPA_PROMOTE_ACTION_SECTION_ENTITY {

		public static final String ENTITY_NAME = "DPA_PROMOTE_ACTION_SECTION";

		public static final String SEQUENCE_NAME = "S_DPA_PROMOTE_ACTION_SECTION";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String PROMOTE_ACTION_SECTION_TYPE_FIELD_NAME = "PROMOTE_ACTION_SECTION_TYPE";
		public static final int PROMOTE_ACTION_SECTION_TYPE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_TYPE_NULLABLE = false;

		public static final String PROMOTE_ACTION_SECTION_STATE_FIELD_NAME = "PROMOTE_ACTION_SECTION_STATE";
		public static final int PROMOTE_ACTION_SECTION_STATE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_STATE_NULLABLE = false;

		public static final String STATE_CHANGED_BY_FIELD_NAME = "STATE_CHANGED_BY";
		public static final boolean STATE_CHANGED_BY_NULLABLE = false;
		public static final String STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String STATE_CHANGED_AT_FIELD_NAME = "STATE_CHANGED_AT";
		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final String PLANNED_BUDGET_FIELD_NAME = "PLANNED_BUDGET";
		public static final boolean PLANNED_BUDGET_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String ACTUAL_BUDGET_FIELD_NAME = "ACTUAL_BUDGET";
		public static final boolean ACTUAL_BUDGET_NULLABLE = true;

		public static final String ACTUAL_VOLUME_VALUE_FIELD_NAME = "ACTUAL_VOLUME_VALUE";
		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_SECTION_APPROVAL_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_SECTION_APPROVAL";

		public static final String SEQUENCE_NAME = "S_DPA_PA_SECTION_APPROVAL";

		public static final String PA_SECTION_APPROVAL_ID_FIELD_NAME = "PA_SECTION_APPROVAL_ID";
		public static final boolean PA_SECTION_APPROVAL_ID_NULLABLE = false;
		public static final String PA_SECTION_APPROVAL_ID_ROOT_PRIMARY_KEY = "DPA_PA_SECTION_APPROVAL.PA_SECTION_APPROVAL_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "USER_ROLE_DEF_ID";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "LSY_USER_ROLE_DEF.USER_ROLE_DEF_ID";

		public static final String APPROVAL_STATE_FIELD_NAME = "APPROVAL_STATE";
		public static final int APPROVAL_STATE_LENGTH = 1;
		public static final boolean APPROVAL_STATE_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = true;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final String APPROVED_IN_VERSION_ID_FIELD_NAME = "APPROVED_IN_VERSION_ID";
		public static final boolean APPROVED_IN_VERSION_ID_NULLABLE = true;
		public static final String APPROVED_IN_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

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


	public static final class DPA_PA_SECTION_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_SECTION_DOCUMENT";

		public static final String SEQUENCE_NAME = "S_DPA_PA_SECTION_DOCUMENT";

		public static final String PA_SECTION_DOCUMENT_ID_FIELD_NAME = "PA_SECTION_DOCUMENT_ID";
		public static final boolean PA_SECTION_DOCUMENT_ID_NULLABLE = false;
		public static final String PA_SECTION_DOCUMENT_ID_ROOT_PRIMARY_KEY = "DPA_PA_SECTION_DOCUMENT.PA_SECTION_DOCUMENT_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "DRE_DOCUMENT.DOCUMENT_ID";

		public static final String DOCUMENT_TYPE_FIELD_NAME = "DOCUMENT_TYPE";
		public static final int DOCUMENT_TYPE_LENGTH = 1;
		public static final boolean DOCUMENT_TYPE_NULLABLE = false;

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


	public static final class DPA_PA_BUDGET_PLAN_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_BUDGET_PLAN_ITEM";

		public static final String SEQUENCE_NAME = "S_DPA_PA_BUDGET_PLAN_ITEM";

		public static final String PA_BUDGET_PLAN_ITEM_ID_FIELD_NAME = "PA_BUDGET_PLAN_ITEM_ID";
		public static final boolean PA_BUDGET_PLAN_ITEM_ID_NULLABLE = false;
		public static final String PA_BUDGET_PLAN_ITEM_ID_ROOT_PRIMARY_KEY = "DPA_PA_BUDGET_PLAN_ITEM.PA_BUDGET_PLAN_ITEM_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String TOTAL_VOLUME_VALUE_FIELD_NAME = "TOTAL_VOLUME_VALUE";
		public static final boolean TOTAL_VOLUME_VALUE_NULLABLE = true;

		public static final String TOTAL_VOLUME_VALUE_RATE_FIELD_NAME = "TOTAL_VOLUME_VALUE_RATE";
		public static final boolean TOTAL_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String VOLUME_VALUE_FIELD_NAME = "VOLUME_VALUE";
		public static final boolean VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_RATE_FIELD_NAME = "PLANNED_VOLUME_VALUE_RATE";
		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_BUDGET_PER_CAR_RATE_FIELD_NAME = "PLANNED_BUDGET_PER_CAR_RATE";
		public static final boolean PLANNED_BUDGET_PER_CAR_RATE_NULLABLE = true;

		public static final String PLANNED_BUDGET_PER_CAR_FIELD_NAME = "PLANNED_BUDGET_PER_CAR";
		public static final boolean PLANNED_BUDGET_PER_CAR_NULLABLE = true;

		public static final String PLANNED_BUDGET_FIELD_NAME = "PLANNED_BUDGET";
		public static final boolean PLANNED_BUDGET_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPA_PA_PARAMETER_ENTITY {

		public static final String ENTITY_NAME = "LPA_PA_PARAMETER";

		public static final String SEQUENCE_NAME = "S_LPA_PA_PARAMETER";

		public static final String PROMOTE_ACTION_PARAMETER_ID_FIELD_NAME = "PROMOTE_ACTION_PARAMETER_ID";
		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_PARAMETER_ID_ROOT_PRIMARY_KEY = "LPA_PA_PARAMETER.PROMOTE_ACTION_PARAMETER_ID";

		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_GROUP_ID";
		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = true;
		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PA_TYPE_GROUP.PROMOTE_ACTION_TYPE_GROUP_ID";

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";
		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = true;
		public static final String PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY = "LPA_PROMOTE_ACTION_TYPE.PROMOTE_ACTION_TYPE_ID";

		public static final String PROMOTE_ACTION_SECTION_TYPE_FIELD_NAME = "PROMOTE_ACTION_SECTION_TYPE";
		public static final int PROMOTE_ACTION_SECTION_TYPE_LENGTH = 1;
		public static final boolean PROMOTE_ACTION_SECTION_TYPE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPA_PAP_APPROVAL_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "LPA_PAP_APPROVAL_USER_ROLE";

		public static final String SEQUENCE_NAME = "S_LPA_PAP_APPROVAL_USER_ROLE";

		public static final String PAP_APPROVAL_USER_ROLE_ID_FIELD_NAME = "PAP_APPROVAL_USER_ROLE_ID";
		public static final boolean PAP_APPROVAL_USER_ROLE_ID_NULLABLE = false;
		public static final String PAP_APPROVAL_USER_ROLE_ID_ROOT_PRIMARY_KEY = "LPA_PAP_APPROVAL_USER_ROLE.PAP_APPROVAL_USER_ROLE_ID";

		public static final String PROMOTE_ACTION_PARAMETER_ID_FIELD_NAME = "PROMOTE_ACTION_PARAMETER_ID";
		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_PARAMETER_ID_ROOT_PRIMARY_KEY = "LPA_PA_PARAMETER.PROMOTE_ACTION_PARAMETER_ID";

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "USER_ROLE_DEF_ID";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "LSY_USER_ROLE_DEF.USER_ROLE_DEF_ID";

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


	public static final class LPA_PACC_APPROVAL_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "LPA_PACC_APPROVAL_USER_ROLE";

		public static final String SEQUENCE_NAME = "S_LPA_PACC_APPROVAL_USER_ROLE";

		public static final String PACC_APPROVAL_USER_ROLE_ID_FIELD_NAME = "PACC_APPROVAL_USER_ROLE_ID";
		public static final boolean PACC_APPROVAL_USER_ROLE_ID_NULLABLE = false;
		public static final String PACC_APPROVAL_USER_ROLE_ID_ROOT_PRIMARY_KEY = "LPA_PACC_APPROVAL_USER_ROLE.PACC_APPROVAL_USER_ROLE_ID";

		public static final String PROMOTE_ACTION_PARAMETER_ID_FIELD_NAME = "PROMOTE_ACTION_PARAMETER_ID";
		public static final boolean PROMOTE_ACTION_PARAMETER_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_PARAMETER_ID_ROOT_PRIMARY_KEY = "LPA_PA_PARAMETER.PROMOTE_ACTION_PARAMETER_ID";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";
		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE_ITEM.CC_STRUCTURE_ITEM_ID";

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


	public static final class DPA_PA_BUDGET_ACTUAL_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_BUDGET_ACTUAL_ITEM";

		public static final String SEQUENCE_NAME = "S_DPA_PA_BUDGET_ACTUAL_ITEM";

		public static final String PA_BUDGET_ACTUAL_ITEM_ID_FIELD_NAME = "PA_BUDGET_ACTUAL_ITEM_ID";
		public static final boolean PA_BUDGET_ACTUAL_ITEM_ID_NULLABLE = false;
		public static final String PA_BUDGET_ACTUAL_ITEM_ID_ROOT_PRIMARY_KEY = "DPA_PA_BUDGET_ACTUAL_ITEM.PA_BUDGET_ACTUAL_ITEM_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String ACTUAL_VOLUME_VALUE_FIELD_NAME = "ACTUAL_VOLUME_VALUE";
		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final String ACTUAL_CAR_COUNT_FIELD_NAME = "ACTUAL_CAR_COUNT";
		public static final boolean ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final String ACTUAL_AMOUNT_PER_CAR_FIELD_NAME = "ACTUAL_AMOUNT_PER_CAR";
		public static final boolean ACTUAL_AMOUNT_PER_CAR_NULLABLE = true;

		public static final String ACTUAL_AMOUNT_FIELD_NAME = "ACTUAL_AMOUNT";
		public static final boolean ACTUAL_AMOUNT_NULLABLE = true;

		public static final String ACTUAL_UPE_FIELD_NAME = "ACTUAL_UPE";
		public static final boolean ACTUAL_UPE_NULLABLE = true;

		public static final String FORECAST_CAR_COUNT_FIELD_NAME = "FORECAST_CAR_COUNT";
		public static final boolean FORECAST_CAR_COUNT_NULLABLE = true;

		public static final String FORECAST_AMOUNT_PER_CAR_FIELD_NAME = "FORECAST_AMOUNT_PER_CAR";
		public static final boolean FORECAST_AMOUNT_PER_CAR_NULLABLE = true;

		public static final String FORECAST_AMOUNT_FIELD_NAME = "FORECAST_AMOUNT";
		public static final boolean FORECAST_AMOUNT_NULLABLE = true;

		public static final String FORECAST_UPE_FIELD_NAME = "FORECAST_UPE";
		public static final boolean FORECAST_UPE_NULLABLE = true;

		public static final String TOTAL_CAR_COUNT_FIELD_NAME = "TOTAL_CAR_COUNT";
		public static final boolean TOTAL_CAR_COUNT_NULLABLE = true;

		public static final String TOTAL_AMOUNT_PER_CAR_FIELD_NAME = "TOTAL_AMOUNT_PER_CAR";
		public static final boolean TOTAL_AMOUNT_PER_CAR_NULLABLE = true;

		public static final String TOTAL_AMOUNT_FIELD_NAME = "TOTAL_AMOUNT";
		public static final boolean TOTAL_AMOUNT_NULLABLE = true;

		public static final String TOTAL_UPE_FIELD_NAME = "TOTAL_UPE";
		public static final boolean TOTAL_UPE_NULLABLE = true;

		public static final String FWOP_PLANNED_CAR_COUNT_FIELD_NAME = "FWOP_PLANNED_CAR_COUNT";
		public static final boolean FWOP_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final String FWOP_FORECAST_AMOUNT_FIELD_NAME = "FWOP_FORECAST_AMOUNT";
		public static final boolean FWOP_FORECAST_AMOUNT_NULLABLE = true;

		public static final String FWIP_PLANNED_CAR_COUNT_FIELD_NAME = "FWIP_PLANNED_CAR_COUNT";
		public static final boolean FWIP_PLANNED_CAR_COUNT_NULLABLE = true;

		public static final String FWIP_ACTUAL_CAR_COUNT_FIELD_NAME = "FWIP_ACTUAL_CAR_COUNT";
		public static final boolean FWIP_ACTUAL_CAR_COUNT_NULLABLE = true;

		public static final String FWIP_FORECAST_AMOUNT_FIELD_NAME = "FWIP_FORECAST_AMOUNT";
		public static final boolean FWIP_FORECAST_AMOUNT_NULLABLE = true;

		public static final String FWIP_ACTUAL_AMOUNT_FIELD_NAME = "FWIP_ACTUAL_AMOUNT";
		public static final boolean FWIP_ACTUAL_AMOUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESR_NADIN_ACTION_DEF_ENTITY {

		public static final String ENTITY_NAME = "ESR_NADIN_ACTION_DEF";

		public static final String SEQUENCE_NAME = "S_ESR_NADIN_ACTION_DEF";

		public static final String NADIN_ACTION_DEF_ID_FIELD_NAME = "NADIN_ACTION_DEF_ID";
		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;
		public static final String NADIN_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_NADIN_ACTION_DEF.NADIN_ACTION_DEF_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String NADIN_ACTION_CODE_FIELD_NAME = "NADIN_ACTION_CODE";
		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_EXT_INCENTIVE_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPA_EXT_INCENTIVE_ACTION";

		public static final String SEQUENCE_NAME = "S_DPA_EXT_INCENTIVE_ACTION";

		public static final String EXTERNAL_INCENTIVE_ACTION_ID_FIELD_NAME = "EXTERNAL_INCENTIVE_ACTION_ID";
		public static final boolean EXTERNAL_INCENTIVE_ACTION_ID_NULLABLE = false;
		public static final String EXTERNAL_INCENTIVE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_EXT_INCENTIVE_ACTION.EXTERNAL_INCENTIVE_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";
		public static final boolean YEAR_NULLABLE = false;

		public static final String ACTION_CODE_FIELD_NAME = "ACTION_CODE";
		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = false;

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String ACTION_STATE_FIELD_NAME = "ACTION_STATE";
		public static final int ACTION_STATE_LENGTH = 1;
		public static final boolean ACTION_STATE_NULLABLE = false;

		public static final String ACCOUNT_NAME_FIELD_NAME = "ACCOUNT_NAME";
		public static final int ACCOUNT_NAME_LENGTH = 100;
		public static final boolean ACCOUNT_NAME_NULLABLE = true;

		public static final String BUDGET_NAME_FIELD_NAME = "BUDGET_NAME";
		public static final int BUDGET_NAME_LENGTH = 100;
		public static final boolean BUDGET_NAME_NULLABLE = true;

		public static final String NEW_APPLICATION_COUNT_FIELD_NAME = "NEW_APPLICATION_COUNT";
		public static final boolean NEW_APPLICATION_COUNT_NULLABLE = true;

		public static final String NEW_APPLICATION_AMOUNT_FIELD_NAME = "NEW_APPLICATION_AMOUNT";
		public static final boolean NEW_APPLICATION_AMOUNT_NULLABLE = true;

		public static final String EXPORTED_APPLICATION_COUNT_FIELD_NAME = "EXPORTED_APPLICATION_COUNT";
		public static final boolean EXPORTED_APPLICATION_COUNT_NULLABLE = true;

		public static final String EXPORTED_APPLICATION_AMOUNT_FIELD_NAME = "EXPORTED_APPLICATION_AMOUNT";
		public static final boolean EXPORTED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final String BOOKED_APPLICATION_COUNT_FIELD_NAME = "BOOKED_APPLICATION_COUNT";
		public static final boolean BOOKED_APPLICATION_COUNT_NULLABLE = true;

		public static final String BOOKED_APPLICATION_AMOUNT_FIELD_NAME = "BOOKED_APPLICATION_AMOUNT";
		public static final boolean BOOKED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final String DECLINED_APPLICATION_COUNT_FIELD_NAME = "DECLINED_APPLICATION_COUNT";
		public static final boolean DECLINED_APPLICATION_COUNT_NULLABLE = true;

		public static final String DECLINED_APPLICATION_AMOUNT_FIELD_NAME = "DECLINED_APPLICATION_AMOUNT";
		public static final boolean DECLINED_APPLICATION_AMOUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_EXTERNAL_BANK_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPA_EXTERNAL_BANK_ACTION";

		public static final String SEQUENCE_NAME = "S_DPA_EXTERNAL_BANK_ACTION";

		public static final String EXTERNAL_BANK_ACTION_ID_FIELD_NAME = "EXTERNAL_BANK_ACTION_ID";
		public static final boolean EXTERNAL_BANK_ACTION_ID_NULLABLE = false;
		public static final String EXTERNAL_BANK_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_EXTERNAL_BANK_ACTION.EXTERNAL_BANK_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String VKF_BANK_ACTION_GROUP_ID_FIELD_NAME = "VKF_BANK_ACTION_GROUP_ID";
		public static final boolean VKF_BANK_ACTION_GROUP_ID_NULLABLE = false;

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME = "RESPONSIBLE_USER_ROLE_NAME";
		public static final int RESPONSIBLE_USER_ROLE_NAME_LENGTH = 100;
		public static final boolean RESPONSIBLE_USER_ROLE_NAME_NULLABLE = true;

		public static final String INVOICE_RECIPIENT_UR_NAME_FIELD_NAME = "INVOICE_RECIPIENT_UR_NAME";
		public static final int INVOICE_RECIPIENT_UR_NAME_LENGTH = 100;
		public static final boolean INVOICE_RECIPIENT_UR_NAME_NULLABLE = true;

		public static final String INVOICE_ISSUER_NAME_FIELD_NAME = "INVOICE_ISSUER_NAME";
		public static final int INVOICE_ISSUER_NAME_LENGTH = 100;
		public static final boolean INVOICE_ISSUER_NAME_NULLABLE = true;

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";
		public static final int CREATED_BY_USER_NAME_LENGTH = 100;
		public static final boolean CREATED_BY_USER_NAME_NULLABLE = true;

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = true;

		public static final String CAR_COUNT_FIELD_NAME = "CAR_COUNT";
		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final String AMOUNT_FIELD_NAME = "AMOUNT";
		public static final boolean AMOUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_EXTERNAL_SYSTEM_ENTITY {

		public static final String ENTITY_NAME = "LSY_EXTERNAL_SYSTEM";

		public static final String SEQUENCE_NAME = "S_LSY_EXTERNAL_SYSTEM";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "EXTERNAL_SYSTEM_ID";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "LSY_EXTERNAL_SYSTEM.EXTERNAL_SYSTEM_ID";

		public static final String EXTERNAL_SYSTEM_CODE_FIELD_NAME = "EXTERNAL_SYSTEM_CODE";
		public static final int EXTERNAL_SYSTEM_CODE_LENGTH = 30;
		public static final boolean EXTERNAL_SYSTEM_CODE_NULLABLE = false;

		public static final String EXTERNAL_SYSTEM_NAME_FIELD_NAME = "EXTERNAL_SYSTEM_NAME";
		public static final int EXTERNAL_SYSTEM_NAME_LENGTH = 50;
		public static final boolean EXTERNAL_SYSTEM_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BASELINE_BUDGET_ENTITY {

		public static final String ENTITY_NAME = "DBU_BASELINE_BUDGET";

		public static final String SEQUENCE_NAME = "S_DBU_BASELINE_BUDGET";

		public static final String BASELINE_BUDGET_ID_FIELD_NAME = "BASELINE_BUDGET_ID";
		public static final boolean BASELINE_BUDGET_ID_NULLABLE = false;
		public static final String BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET.BASELINE_BUDGET_ID";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "CAR_MODEL_SET_ID";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL_SET.CAR_MODEL_SET_ID";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";
		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final String BASELINE_BUDGET_NAME_FIELD_NAME = "BASELINE_BUDGET_NAME";
		public static final int BASELINE_BUDGET_NAME_LENGTH = 100;
		public static final boolean BASELINE_BUDGET_NAME_NULLABLE = false;

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";
		public static final boolean VERSION_NUMBER_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 2000;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "DRE_DOCUMENT.DOCUMENT_ID";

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


	public static final class DBU_BASELINE_BUDGET_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DBU_BASELINE_BUDGET_ITEM";

		public static final String SEQUENCE_NAME = "S_DBU_BASELINE_BUDGET_ITEM";

		public static final String BASELINE_BUDGET_ITEM_ID_FIELD_NAME = "BASELINE_BUDGET_ITEM_ID";
		public static final boolean BASELINE_BUDGET_ITEM_ID_NULLABLE = false;
		public static final String BASELINE_BUDGET_ITEM_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET_ITEM.BASELINE_BUDGET_ITEM_ID";

		public static final String BASELINE_BUDGET_ID_FIELD_NAME = "BASELINE_BUDGET_ID";
		public static final boolean BASELINE_BUDGET_ID_NULLABLE = false;
		public static final String BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET.BASELINE_BUDGET_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String UPE_FIELD_NAME = "UPE";
		public static final boolean UPE_NULLABLE = true;

		public static final String BUDGET_FIELD_NAME = "BUDGET";
		public static final boolean BUDGET_NULLABLE = true;

		public static final String LEASING_RATE_FIELD_NAME = "LEASING_RATE";
		public static final boolean LEASING_RATE_NULLABLE = true;

		public static final String FINANCING_RATE_FIELD_NAME = "FINANCING_RATE";
		public static final boolean FINANCING_RATE_NULLABLE = true;

		public static final String SERVICE_RATE_FIELD_NAME = "SERVICE_RATE";
		public static final boolean SERVICE_RATE_NULLABLE = true;

		public static final String MAINTENANCE_RATE_FIELD_NAME = "MAINTENANCE_RATE";
		public static final boolean MAINTENANCE_RATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LBU_BB_CC_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LBU_BB_CC_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LBU_BB_CC_CONTEXT";

		public static final String BASELINE_BUDGET_CC_CONTEXT_ID_FIELD_NAME = "BASELINE_BUDGET_CC_CONTEXT_ID";
		public static final boolean BASELINE_BUDGET_CC_CONTEXT_ID_NULLABLE = false;
		public static final String BASELINE_BUDGET_CC_CONTEXT_ID_ROOT_PRIMARY_KEY = "LBU_BB_CC_CONTEXT.BASELINE_BUDGET_CC_CONTEXT_ID";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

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


	public static final class LCU_CUSTOMER_CLUSTER_ENTITY {

		public static final String ENTITY_NAME = "LCU_CUSTOMER_CLUSTER";

		public static final String SEQUENCE_NAME = "S_LCU_CUSTOMER_CLUSTER";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";
		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = false;
		public static final String CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CLUSTER.CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";
		public static final int CUSTOMER_CLUSTER_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CLUSTER_CODE_NULLABLE = false;

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";
		public static final int CUSTOMER_CLUSTER_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CLUSTER_NAME_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String PROCESSING_TYPE_ID_FIELD_NAME = "PROCESSING_TYPE_ID";
		public static final boolean PROCESSING_TYPE_ID_NULLABLE = false;
		public static final String PROCESSING_TYPE_ID_ROOT_PRIMARY_KEY = "LCU_PROCESSING_TYPE.PROCESSING_TYPE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BUDGET_ANALYSIS_ENTITY {

		public static final String ENTITY_NAME = "DBU_BUDGET_ANALYSIS";

		public static final String SEQUENCE_NAME = "S_DBU_BUDGET_ANALYSIS";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";
		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY = "DBU_BUDGET_ANALYSIS.BUDGET_ANALYSIS_ID";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = false;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";
		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final String BUDGET_ANALYSIS_TYPE_FIELD_NAME = "BUDGET_ANALYSIS_TYPE";
		public static final int BUDGET_ANALYSIS_TYPE_LENGTH = 1;
		public static final boolean BUDGET_ANALYSIS_TYPE_NULLABLE = false;

		public static final String BUDGET_ANALYSIS_NAME_FIELD_NAME = "BUDGET_ANALYSIS_NAME";
		public static final int BUDGET_ANALYSIS_NAME_LENGTH = 100;
		public static final boolean BUDGET_ANALYSIS_NAME_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String VISIBILITY_TYPE_FIELD_NAME = "VISIBILITY_TYPE";
		public static final int VISIBILITY_TYPE_LENGTH = 1;
		public static final boolean VISIBILITY_TYPE_NULLABLE = false;

		public static final String SOURCE_MONETARY_BASIS_TYPE_FIELD_NAME = "SOURCE_MONETARY_BASIS_TYPE";
		public static final int SOURCE_MONETARY_BASIS_TYPE_LENGTH = 1;
		public static final boolean SOURCE_MONETARY_BASIS_TYPE_NULLABLE = false;

		public static final String SOURCE_BASELINE_BUDGET_ID_FIELD_NAME = "SOURCE_BASELINE_BUDGET_ID";
		public static final boolean SOURCE_BASELINE_BUDGET_ID_NULLABLE = true;
		public static final String SOURCE_BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET.BASELINE_BUDGET_ID";

		public static final String SOURCE_VOLUME_BASIS_VERSION_ID_FIELD_NAME = "SOURCE_VOLUME_BASIS_VERSION_ID";
		public static final boolean SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE = true;
		public static final String SOURCE_VOLUME_BASIS_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String SOURCE_DATA_SOURCE_TYPE_FIELD_NAME = "SOURCE_DATA_SOURCE_TYPE";
		public static final int SOURCE_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean SOURCE_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String SOURCE_PENETRATION_PERCENTAGE_FIELD_NAME = "SOURCE_PENETRATION_PERCENTAGE";
		public static final boolean SOURCE_PENETRATION_PERCENTAGE_NULLABLE = true;

		public static final String TARGET_MONETARY_BASIS_TYPE_FIELD_NAME = "TARGET_MONETARY_BASIS_TYPE";
		public static final int TARGET_MONETARY_BASIS_TYPE_LENGTH = 1;
		public static final boolean TARGET_MONETARY_BASIS_TYPE_NULLABLE = false;

		public static final String TARGET_BASELINE_BUDGET_ID_FIELD_NAME = "TARGET_BASELINE_BUDGET_ID";
		public static final boolean TARGET_BASELINE_BUDGET_ID_NULLABLE = true;
		public static final String TARGET_BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY = "DBU_BASELINE_BUDGET.BASELINE_BUDGET_ID";

		public static final String TARGET_VOLUME_BASIS_VERSION_ID_FIELD_NAME = "TARGET_VOLUME_BASIS_VERSION_ID";
		public static final boolean TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE = true;
		public static final String TARGET_VOLUME_BASIS_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String TARGET_DATA_SOURCE_TYPE_FIELD_NAME = "TARGET_DATA_SOURCE_TYPE";
		public static final int TARGET_DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean TARGET_DATA_SOURCE_TYPE_NULLABLE = true;

		public static final String TARGET_PENETRATION_PERCENTAGE_FIELD_NAME = "TARGET_PENETRATION_PERCENTAGE";
		public static final boolean TARGET_PENETRATION_PERCENTAGE_NULLABLE = true;

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = true;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String GROUPING_TYPE_FIELD_NAME = "GROUPING_TYPE";
		public static final int GROUPING_TYPE_LENGTH = 1;
		public static final boolean GROUPING_TYPE_NULLABLE = false;

		public static final String KPI_TYPE_FIELD_NAME = "KPI_TYPE";
		public static final int KPI_TYPE_LENGTH = 1;
		public static final boolean KPI_TYPE_NULLABLE = false;

		public static final String PA_VERSION_SELECTION_TYPE_FIELD_NAME = "PA_VERSION_SELECTION_TYPE";
		public static final int PA_VERSION_SELECTION_TYPE_LENGTH = 1;
		public static final boolean PA_VERSION_SELECTION_TYPE_NULLABLE = false;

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


	public static final class DBU_BA_PROMOTE_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DBU_BA_PROMOTE_ACTION";

		public static final String SEQUENCE_NAME = "S_DBU_BA_PROMOTE_ACTION";

		public static final String BA_PROMOTE_ACTION_ID_FIELD_NAME = "BA_PROMOTE_ACTION_ID";
		public static final boolean BA_PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String BA_PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DBU_BA_PROMOTE_ACTION.BA_PROMOTE_ACTION_ID";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";
		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY = "DBU_BUDGET_ANALYSIS.BUDGET_ANALYSIS_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String PREFERRED_PA_VERSION_ID_FIELD_NAME = "PREFERRED_PA_VERSION_ID";
		public static final boolean PREFERRED_PA_VERSION_ID_NULLABLE = true;
		public static final String PREFERRED_PA_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String IS_SELECTED_FIELD_NAME = "IS_SELECTED";
		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DSY_TRANSACTION_ENTITY {

		public static final String ENTITY_NAME = "DSY_TRANSACTION";

		public static final String SEQUENCE_NAME = "S_DSY_TRANSACTION";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String USER_SESSION_ID_FIELD_NAME = "USER_SESSION_ID";
		public static final boolean USER_SESSION_ID_NULLABLE = false;
		public static final String USER_SESSION_ID_ROOT_PRIMARY_KEY = "DSY_USER_SESSION.USER_SESSION_ID";

		public static final String TRANSACTION_CODE_FIELD_NAME = "TRANSACTION_CODE";
		public static final int TRANSACTION_CODE_LENGTH = 500;
		public static final boolean TRANSACTION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_SELECTION_TRN_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_SELECTION_TRN";

		public static final String SEQUENCE_NAME = "S_DPA_PA_SELECTION_TRN";

		public static final String PA_SELECTION_TRN_ID_FIELD_NAME = "PA_SELECTION_TRN_ID";
		public static final boolean PA_SELECTION_TRN_ID_NULLABLE = false;
		public static final String PA_SELECTION_TRN_ID_ROOT_PRIMARY_KEY = "DPA_PA_SELECTION_TRN.PA_SELECTION_TRN_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BA_PROMOTE_ACTION_TRN_ENTITY {

		public static final String ENTITY_NAME = "DBU_BA_PROMOTE_ACTION_TRN";

		public static final String SEQUENCE_NAME = "S_DBU_BA_PROMOTE_ACTION_TRN";

		public static final String BA_PROMOTE_ACTION_TRN_ID_FIELD_NAME = "BA_PROMOTE_ACTION_TRN_ID";
		public static final boolean BA_PROMOTE_ACTION_TRN_ID_NULLABLE = false;
		public static final String BA_PROMOTE_ACTION_TRN_ID_ROOT_PRIMARY_KEY = "DBU_BA_PROMOTE_ACTION_TRN.BA_PROMOTE_ACTION_TRN_ID";

		public static final String BA_PROMOTE_ACTION_ID_FIELD_NAME = "BA_PROMOTE_ACTION_ID";
		public static final boolean BA_PROMOTE_ACTION_ID_NULLABLE = true;
		public static final String BA_PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DBU_BA_PROMOTE_ACTION.BA_PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";
		public static final boolean PROMOTE_ACTION_ID_NULLABLE = true;
		public static final String PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION.PROMOTE_ACTION_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String PREFERRED_PA_VERSION_ID_FIELD_NAME = "PREFERRED_PA_VERSION_ID";
		public static final boolean PREFERRED_PA_VERSION_ID_NULLABLE = true;
		public static final String PREFERRED_PA_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String IS_SELECTED_FIELD_NAME = "IS_SELECTED";
		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final String ORIGINAL_CHANGE_DATE_FIELD_NAME = "ORIGINAL_CHANGE_DATE";
		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_TRANSPORT_PP_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_TRANSPORT_PP_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_TRANSPORT_PP_HISTORY";

		public static final String TRANSPORT_PP_HISTORY_ID_FIELD_NAME = "TRANSPORT_PP_HISTORY_ID";
		public static final boolean TRANSPORT_PP_HISTORY_ID_NULLABLE = false;
		public static final String TRANSPORT_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP_HISTORY.TRANSPORT_PP_HISTORY_ID";

		public static final String TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_ID";
		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP.TRANSPORT_PLANNING_PARAM_ID";

		public static final String TRANSSHIP_POINT_ID_FIELD_NAME = "TRANSSHIP_POINT_ID";
		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;
		public static final String TRANSSHIP_POINT_ID_ROOT_PRIMARY_KEY = "LSY_TRANSSHIP_POINT.TRANSSHIP_POINT_ID";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String TRANSIT_IN_DAYS_FIELD_NAME = "TRANSIT_IN_DAYS";
		public static final boolean TRANSIT_IN_DAYS_NULLABLE = false;

		public static final String TRANSSHIP_IN_DAYS_FIELD_NAME = "TRANSSHIP_IN_DAYS";
		public static final boolean TRANSSHIP_IN_DAYS_NULLABLE = false;

		public static final String TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME = "TRANSIT_TO_DEALER_IN_DAYS";
		public static final boolean TRANSIT_TO_DEALER_IN_DAYS_NULLABLE = false;

		public static final String STOCK_OFFER_DELAY_IN_DAYS_FIELD_NAME = "STOCK_OFFER_DELAY_IN_DAYS";
		public static final boolean STOCK_OFFER_DELAY_IN_DAYS_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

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


	public static final class DPL_TRANSPORT_PP_ENTITY {

		public static final String ENTITY_NAME = "DPL_TRANSPORT_PP";

		public static final String SEQUENCE_NAME = "S_DPL_TRANSPORT_PP";

		public static final String TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_ID";
		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP.TRANSPORT_PLANNING_PARAM_ID";

		public static final String TRANSPORT_PLANNING_PARAM_CODE_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_CODE";
		public static final int TRANSPORT_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean TRANSPORT_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final String TRANSSHIP_POINT_ID_FIELD_NAME = "TRANSSHIP_POINT_ID";
		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;
		public static final String TRANSSHIP_POINT_ID_ROOT_PRIMARY_KEY = "LSY_TRANSSHIP_POINT.TRANSSHIP_POINT_ID";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String TRANSIT_IN_DAYS_FIELD_NAME = "TRANSIT_IN_DAYS";
		public static final boolean TRANSIT_IN_DAYS_NULLABLE = false;

		public static final String TRANSSHIP_IN_DAYS_FIELD_NAME = "TRANSSHIP_IN_DAYS";
		public static final boolean TRANSSHIP_IN_DAYS_NULLABLE = false;

		public static final String TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME = "TRANSIT_TO_DEALER_IN_DAYS";
		public static final boolean TRANSIT_TO_DEALER_IN_DAYS_NULLABLE = false;

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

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


	public static final class LSY_TRANSSHIP_POINT_ENTITY {

		public static final String ENTITY_NAME = "LSY_TRANSSHIP_POINT";

		public static final String SEQUENCE_NAME = "S_LSY_TRANSSHIP_POINT";

		public static final String TRANSSHIP_POINT_ID_FIELD_NAME = "TRANSSHIP_POINT_ID";
		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = false;
		public static final String TRANSSHIP_POINT_ID_ROOT_PRIMARY_KEY = "LSY_TRANSSHIP_POINT.TRANSSHIP_POINT_ID";

		public static final String TRANSSHIP_POINT_CODE_FIELD_NAME = "TRANSSHIP_POINT_CODE";
		public static final int TRANSSHIP_POINT_CODE_LENGTH = 200;
		public static final boolean TRANSSHIP_POINT_CODE_NULLABLE = false;

		public static final String TRANSSHIP_POINT_NAME_FIELD_NAME = "TRANSSHIP_POINT_NAME";
		public static final int TRANSSHIP_POINT_NAME_LENGTH = 200;
		public static final boolean TRANSSHIP_POINT_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_TRANSPORT_PP_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "DPL_TRANSPORT_PP_CAR_MODEL";

		public static final String SEQUENCE_NAME = "S_DPL_TRANSPORT_PP_CAR_MODEL";

		public static final String TRANSPORT_PP_CAR_MODEL_ID_FIELD_NAME = "TRANSPORT_PP_CAR_MODEL_ID";
		public static final boolean TRANSPORT_PP_CAR_MODEL_ID_NULLABLE = false;
		public static final String TRANSPORT_PP_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP_CAR_MODEL.TRANSPORT_PP_CAR_MODEL_ID";

		public static final String TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_ID";
		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP.TRANSPORT_PLANNING_PARAM_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_TRANSPORT_PP_CM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_TRANSPORT_PP_CM_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_TRANSPORT_PP_CM_HISTORY";

		public static final String TRANSPORT_PP_CM_HISTORY_ID_FIELD_NAME = "TRANSPORT_PP_CM_HISTORY_ID";
		public static final boolean TRANSPORT_PP_CM_HISTORY_ID_NULLABLE = false;
		public static final String TRANSPORT_PP_CM_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP_CM_HISTORY.TRANSPORT_PP_CM_HISTORY_ID";

		public static final String TRANSPORT_PP_HISTORY_ID_FIELD_NAME = "TRANSPORT_PP_HISTORY_ID";
		public static final boolean TRANSPORT_PP_HISTORY_ID_NULLABLE = false;
		public static final String TRANSPORT_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP_HISTORY.TRANSPORT_PP_HISTORY_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_STOCK_PP_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";
		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP.STOCK_PLANNING_PARAM_ID";

		public static final String STOCK_PLANNING_PARAM_CODE_FIELD_NAME = "STOCK_PLANNING_PARAM_CODE";
		public static final int STOCK_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean STOCK_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String STOCK_IN_DAYS_FIELD_NAME = "STOCK_IN_DAYS";
		public static final boolean STOCK_IN_DAYS_NULLABLE = false;

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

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


	public static final class DPL_STOCK_PP_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP_CAR_MODEL";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP_CAR_MODEL";

		public static final String STOCK_PP_CAR_MODEL_ID_FIELD_NAME = "STOCK_PP_CAR_MODEL_ID";
		public static final boolean STOCK_PP_CAR_MODEL_ID_NULLABLE = false;
		public static final String STOCK_PP_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_CAR_MODEL.STOCK_PP_CAR_MODEL_ID";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";
		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP.STOCK_PLANNING_PARAM_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_STOCK_PP_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP_HISTORY";

		public static final String STOCK_PP_HISTORY_ID_FIELD_NAME = "STOCK_PP_HISTORY_ID";
		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;
		public static final String STOCK_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_HISTORY.STOCK_PP_HISTORY_ID";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";
		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP.STOCK_PLANNING_PARAM_ID";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String STOCK_IN_DAYS_FIELD_NAME = "STOCK_IN_DAYS";
		public static final boolean STOCK_IN_DAYS_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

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


	public static final class DPL_STOCK_PP_CM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP_CM_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP_CM_HISTORY";

		public static final String STOCK_PP_CM_HISTORY_ID_FIELD_NAME = "STOCK_PP_CM_HISTORY_ID";
		public static final boolean STOCK_PP_CM_HISTORY_ID_NULLABLE = false;
		public static final String STOCK_PP_CM_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_CM_HISTORY.STOCK_PP_CM_HISTORY_ID";

		public static final String STOCK_PP_HISTORY_ID_FIELD_NAME = "STOCK_PP_HISTORY_ID";
		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;
		public static final String STOCK_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_HISTORY.STOCK_PP_HISTORY_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_STOCK_PP_CC_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP_CC";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP_CC";

		public static final String STOCK_PP_CC_ID_FIELD_NAME = "STOCK_PP_CC_ID";
		public static final boolean STOCK_PP_CC_ID_NULLABLE = false;
		public static final String STOCK_PP_CC_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_CC.STOCK_PP_CC_ID";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";
		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP.STOCK_PLANNING_PARAM_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_STOCK_PP_CC_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_STOCK_PP_CC_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_STOCK_PP_CC_HISTORY";

		public static final String STOCK_PP_CC_HISTORY_ID_FIELD_NAME = "STOCK_PP_CC_HISTORY_ID";
		public static final boolean STOCK_PP_CC_HISTORY_ID_NULLABLE = false;
		public static final String STOCK_PP_CC_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_CC_HISTORY.STOCK_PP_CC_HISTORY_ID";

		public static final String STOCK_PP_HISTORY_ID_FIELD_NAME = "STOCK_PP_HISTORY_ID";
		public static final boolean STOCK_PP_HISTORY_ID_NULLABLE = false;
		public static final String STOCK_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP_HISTORY.STOCK_PP_HISTORY_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECT_PP_CC_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECT_PP_CC_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECT_PP_CC_HISTORY";

		public static final String CORRECTION_PP_CC_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_CC_HISTORY_ID";
		public static final boolean CORRECTION_PP_CC_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_CC_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECT_PP_CC_HISTORY.CORRECTION_PP_CC_HISTORY_ID";

		public static final String CORRECTION_PP_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_HISTORY_ID";
		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_HISTORY.CORRECTION_PP_HISTORY_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECTION_PP_CC_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP_CC";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP_CC";

		public static final String CORRECTION_PP_CC_ID_FIELD_NAME = "CORRECTION_PP_CC_ID";
		public static final boolean CORRECTION_PP_CC_ID_NULLABLE = false;
		public static final String CORRECTION_PP_CC_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_CC.CORRECTION_PP_CC_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECT_PP_PC_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECT_PP_PC_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECT_PP_PC_HISTORY";

		public static final String CORRECTION_PP_PC_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_PC_HISTORY_ID";
		public static final boolean CORRECTION_PP_PC_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_PC_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECT_PP_PC_HISTORY.CORRECTION_PP_PC_HISTORY_ID";

		public static final String CORRECTION_PP_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_HISTORY_ID";
		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_HISTORY.CORRECTION_PP_HISTORY_ID";

		public static final String PR_CODE_FIELD_NAME = "PR_CODE";
		public static final int PR_CODE_LENGTH = 3;
		public static final boolean PR_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECTION_PP_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP_HISTORY";

		public static final String CORRECTION_PP_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_HISTORY_ID";
		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_HISTORY.CORRECTION_PP_HISTORY_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME = "PLANNING_PARAM_DISCRIMINATOR";
		public static final int PLANNING_PARAM_DISCRIMINATOR_LENGTH = 1;
		public static final boolean PLANNING_PARAM_DISCRIMINATOR_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String PLANNING_PARAMETER_TYPE_FIELD_NAME = "PLANNING_PARAMETER_TYPE";
		public static final int PLANNING_PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PLANNING_PARAMETER_TYPE_NULLABLE = false;

		public static final String CORRECTION_IN_DAYS_FIELD_NAME = "CORRECTION_IN_DAYS";
		public static final boolean CORRECTION_IN_DAYS_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = false;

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


	public static final class DPL_CORRECTION_PP_PR_CODE_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP_PR_CODE";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP_PR_CODE";

		public static final String CORRECTION_PP_PR_CODE_ID_FIELD_NAME = "CORRECTION_PP_PR_CODE_ID";
		public static final boolean CORRECTION_PP_PR_CODE_ID_NULLABLE = false;
		public static final String CORRECTION_PP_PR_CODE_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_PR_CODE.CORRECTION_PP_PR_CODE_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String PR_CODE_FIELD_NAME = "PR_CODE";
		public static final int PR_CODE_LENGTH = 3;
		public static final boolean PR_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECTION_PP_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String CORRECTION_PLANNING_PARAM_CODE_FIELD_NAME = "CORRECTION_PLANNING_PARAM_CODE";
		public static final int CORRECTION_PLANNING_PARAM_CODE_LENGTH = 50;
		public static final boolean CORRECTION_PLANNING_PARAM_CODE_NULLABLE = false;

		public static final String PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME = "PLANNING_PARAM_DISCRIMINATOR";
		public static final int PLANNING_PARAM_DISCRIMINATOR_LENGTH = 1;
		public static final boolean PLANNING_PARAM_DISCRIMINATOR_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String PLANNING_PARAMETER_TYPE_FIELD_NAME = "PLANNING_PARAMETER_TYPE";
		public static final int PLANNING_PARAMETER_TYPE_LENGTH = 1;
		public static final boolean PLANNING_PARAMETER_TYPE_NULLABLE = false;

		public static final String CORRECTION_IN_DAYS_FIELD_NAME = "CORRECTION_IN_DAYS";
		public static final boolean CORRECTION_IN_DAYS_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String IS_DEFAULT_FIELD_NAME = "IS_DEFAULT";
		public static final boolean IS_DEFAULT_NULLABLE = false;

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


	public static final class DPL_CORRECTION_PP_NA_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP_NA";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP_NA";

		public static final String CORRECTION_PP_NA_ID_FIELD_NAME = "CORRECTION_PP_NA_ID";
		public static final boolean CORRECTION_PP_NA_ID_NULLABLE = false;
		public static final String CORRECTION_PP_NA_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_NA.CORRECTION_PP_NA_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String NADIN_ACTION_DEF_ID_FIELD_NAME = "NADIN_ACTION_DEF_ID";
		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;
		public static final String NADIN_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_NADIN_ACTION_DEF.NADIN_ACTION_DEF_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECT_PP_NA_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECT_PP_NA_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECT_PP_NA_HISTORY";

		public static final String CORRECTION_PP_NA_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_NA_HISTORY_ID";
		public static final boolean CORRECTION_PP_NA_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_NA_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECT_PP_NA_HISTORY.CORRECTION_PP_NA_HISTORY_ID";

		public static final String CORRECTION_PP_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_HISTORY_ID";
		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_HISTORY.CORRECTION_PP_HISTORY_ID";

		public static final String NADIN_ACTION_DEF_ID_FIELD_NAME = "NADIN_ACTION_DEF_ID";
		public static final boolean NADIN_ACTION_DEF_ID_NULLABLE = false;
		public static final String NADIN_ACTION_DEF_ID_ROOT_PRIMARY_KEY = "ESR_NADIN_ACTION_DEF.NADIN_ACTION_DEF_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BA_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "DBU_BA_CAR_MODEL";

		public static final String SEQUENCE_NAME = "S_DBU_BA_CAR_MODEL";

		public static final String BUDGET_ANALYSIS_CAR_MODEL_ID_FIELD_NAME = "BUDGET_ANALYSIS_CAR_MODEL_ID";
		public static final boolean BUDGET_ANALYSIS_CAR_MODEL_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "DBU_BA_CAR_MODEL.BUDGET_ANALYSIS_CAR_MODEL_ID";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";
		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY = "DBU_BUDGET_ANALYSIS.BUDGET_ANALYSIS_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BA_CC_ENTITY {

		public static final String ENTITY_NAME = "DBU_BA_CC";

		public static final String SEQUENCE_NAME = "S_DBU_BA_CC";

		public static final String BA_CUSTOMER_CATEGORY_ID_FIELD_NAME = "BA_CUSTOMER_CATEGORY_ID";
		public static final boolean BA_CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String BA_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "DBU_BA_CC.BA_CUSTOMER_CATEGORY_ID";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";
		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY = "DBU_BUDGET_ANALYSIS.BUDGET_ANALYSIS_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CCS_COMPATIBILITY_ENTITY {

		public static final String ENTITY_NAME = "LCU_CCS_COMPATIBILITY";

		public static final String SEQUENCE_NAME = "S_LCU_CCS_COMPATIBILITY";

		public static final String CC_STRUCTURE_COMPATIBILITY_ID_FIELD_NAME = "CC_STRUCTURE_COMPATIBILITY_ID";
		public static final boolean CC_STRUCTURE_COMPATIBILITY_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_COMPATIBILITY_ID_ROOT_PRIMARY_KEY = "LCU_CCS_COMPATIBILITY.CC_STRUCTURE_COMPATIBILITY_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String COMPATIBLE_CC_STRUCTURE_ID_FIELD_NAME = "COMPATIBLE_CC_STRUCTURE_ID";
		public static final boolean COMPATIBLE_CC_STRUCTURE_ID_NULLABLE = false;
		public static final String COMPATIBLE_CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DBU_BA_PAT_BUDGET_GROUP_ENTITY {

		public static final String ENTITY_NAME = "DBU_BA_PAT_BUDGET_GROUP";

		public static final String SEQUENCE_NAME = "S_DBU_BA_PAT_BUDGET_GROUP";

		public static final String BA_PAT_BUDGET_GROUP_ID_FIELD_NAME = "BA_PAT_BUDGET_GROUP_ID";
		public static final boolean BA_PAT_BUDGET_GROUP_ID_NULLABLE = false;
		public static final String BA_PAT_BUDGET_GROUP_ID_ROOT_PRIMARY_KEY = "DBU_BA_PAT_BUDGET_GROUP.BA_PAT_BUDGET_GROUP_ID";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";
		public static final boolean BUDGET_ANALYSIS_ID_NULLABLE = false;
		public static final String BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY = "DBU_BUDGET_ANALYSIS.BUDGET_ANALYSIS_ID";

		public static final String PA_TYPE_BUDGET_GROUP_ID_FIELD_NAME = "PA_TYPE_BUDGET_GROUP_ID";
		public static final boolean PA_TYPE_BUDGET_GROUP_ID_NULLABLE = false;
		public static final String PA_TYPE_BUDGET_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PAT_BUDGET_GROUP.PA_TYPE_BUDGET_GROUP_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LPA_PAT_BUDGET_GROUP_ENTITY {

		public static final String ENTITY_NAME = "LPA_PAT_BUDGET_GROUP";

		public static final String SEQUENCE_NAME = "S_LPA_PAT_BUDGET_GROUP";

		public static final String PA_TYPE_BUDGET_GROUP_ID_FIELD_NAME = "PA_TYPE_BUDGET_GROUP_ID";
		public static final boolean PA_TYPE_BUDGET_GROUP_ID_NULLABLE = false;
		public static final String PA_TYPE_BUDGET_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PAT_BUDGET_GROUP.PA_TYPE_BUDGET_GROUP_ID";

		public static final String PAT_BUDGET_GROUP_NAME_FIELD_NAME = "PAT_BUDGET_GROUP_NAME";
		public static final int PAT_BUDGET_GROUP_NAME_LENGTH = 100;
		public static final boolean PAT_BUDGET_GROUP_NAME_NULLABLE = false;

		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_GROUP_ID";
		public static final boolean PROMOTE_ACTION_TYPE_GROUP_ID_NULLABLE = true;
		public static final String PROMOTE_ACTION_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "LPA_PA_TYPE_GROUP.PROMOTE_ACTION_TYPE_GROUP_ID";

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";
		public static final boolean PROMOTE_ACTION_TYPE_ID_NULLABLE = true;
		public static final String PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY = "LPA_PROMOTE_ACTION_TYPE.PROMOTE_ACTION_TYPE_ID";

		public static final String IS_BB_PENETRATION_SUPPORTED_FIELD_NAME = "IS_BB_PENETRATION_SUPPORTED";
		public static final boolean IS_BB_PENETRATION_SUPPORTED_NULLABLE = false;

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


	public static final class DPL_MONTHLY_PI_ENTITY {

		public static final String ENTITY_NAME = "DPL_MONTHLY_PI";

		public static final String SEQUENCE_NAME = "S_DPL_MONTHLY_PI";

		public static final String MONTHLY_PI_ID_FIELD_NAME = "MONTHLY_PI_ID";
		public static final boolean MONTHLY_PI_ID_NULLABLE = false;
		public static final String MONTHLY_PI_ID_ROOT_PRIMARY_KEY = "DPL_MONTHLY_PI.MONTHLY_PI_ID";

		public static final String PLANNING_INSTRUMENT_ID_FIELD_NAME = "PLANNING_INSTRUMENT_ID";
		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = false;
		public static final String PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_INSTRUMENT.PLANNING_INSTRUMENT_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_MONTHLY_PI_INPUT_ENTITY {

		public static final String ENTITY_NAME = "DPL_MONTHLY_PI_INPUT";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = false;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String MONTHLY_PI_ID_FIELD_NAME = "MONTHLY_PI_ID";
		public static final boolean MONTHLY_PI_ID_NULLABLE = true;
		public static final String MONTHLY_PI_ID_ROOT_PRIMARY_KEY = "DPL_MONTHLY_PI.MONTHLY_PI_ID";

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

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final String DEALER_NAME_FIELD_NAME = "DEALER_NAME";
		public static final int DEALER_NAME_LENGTH = 100;
		public static final boolean DEALER_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR";

		public static final String SEQUENCE_NAME = "S_DCA_CAR";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";
		public static final int COMMISSION_NUMBER_LENGTH = 6;
		public static final boolean COMMISSION_NUMBER_NULLABLE = false;

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";
		public static final boolean COMMISSION_YEAR_NULLABLE = false;

		public static final String VIN_FIELD_NAME = "VIN";
		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";
		public static final int CAR_BRAND_LENGTH = 1;
		public static final boolean CAR_BRAND_NULLABLE = false;

		public static final String CAR_LINE_CODE_FIELD_NAME = "CAR_LINE_CODE";
		public static final int CAR_LINE_CODE_LENGTH = 30;
		public static final boolean CAR_LINE_CODE_NULLABLE = true;

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";
		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final String CAR_LINE_GROUP_NAME_FIELD_NAME = "CAR_LINE_GROUP_NAME";
		public static final int CAR_LINE_GROUP_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_GROUP_NAME_NULLABLE = true;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = true;

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";
		public static final int CAR_MODEL_NAME_LENGTH = 200;
		public static final boolean CAR_MODEL_NAME_NULLABLE = true;

		public static final String CAR_MODEL_EXTENSION_CODE_FIELD_NAME = "CAR_MODEL_EXTENSION_CODE";
		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 20;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = true;

		public static final String SPECIAL_CAR_MODEL_NAME_FIELD_NAME = "SPECIAL_CAR_MODEL_NAME";
		public static final int SPECIAL_CAR_MODEL_NAME_LENGTH = 300;
		public static final boolean SPECIAL_CAR_MODEL_NAME_NULLABLE = true;

		public static final String CAR_MODEL_YEAR_FIELD_NAME = "CAR_MODEL_YEAR";
		public static final int CAR_MODEL_YEAR_LENGTH = 50;
		public static final boolean CAR_MODEL_YEAR_NULLABLE = true;

		public static final String CAR_EQUIPMENT_LINE_CODE_FIELD_NAME = "CAR_EQUIPMENT_LINE_CODE";
		public static final int CAR_EQUIPMENT_LINE_CODE_LENGTH = 200;
		public static final boolean CAR_EQUIPMENT_LINE_CODE_NULLABLE = true;

		public static final String CAR_EQUIPMENT_LINE_NAME_FIELD_NAME = "CAR_EQUIPMENT_LINE_NAME";
		public static final int CAR_EQUIPMENT_LINE_NAME_LENGTH = 200;
		public static final boolean CAR_EQUIPMENT_LINE_NAME_NULLABLE = true;

		public static final String CAR_COLOR_CODE_FIELD_NAME = "CAR_COLOR_CODE";
		public static final int CAR_COLOR_CODE_LENGTH = 30;
		public static final boolean CAR_COLOR_CODE_NULLABLE = true;

		public static final String CAR_COLOR_NAME_FIELD_NAME = "CAR_COLOR_NAME";
		public static final int CAR_COLOR_NAME_LENGTH = 300;
		public static final boolean CAR_COLOR_NAME_NULLABLE = true;

		public static final String CAR_MOTOR_CODE_FIELD_NAME = "CAR_MOTOR_CODE";
		public static final int CAR_MOTOR_CODE_LENGTH = 30;
		public static final boolean CAR_MOTOR_CODE_NULLABLE = true;

		public static final String CAR_MOTOR_NAME_FIELD_NAME = "CAR_MOTOR_NAME";
		public static final int CAR_MOTOR_NAME_LENGTH = 300;
		public static final boolean CAR_MOTOR_NAME_NULLABLE = true;

		public static final String CAR_FUEL_TYPE_FIELD_NAME = "CAR_FUEL_TYPE";
		public static final int CAR_FUEL_TYPE_LENGTH = 1;
		public static final boolean CAR_FUEL_TYPE_NULLABLE = true;

		public static final String CAR_STATUS_CODE_FIELD_NAME = "CAR_STATUS_CODE";
		public static final int CAR_STATUS_CODE_LENGTH = 30;
		public static final boolean CAR_STATUS_CODE_NULLABLE = true;

		public static final String CAR_STATUS_NAME_FIELD_NAME = "CAR_STATUS_NAME";
		public static final int CAR_STATUS_NAME_LENGTH = 100;
		public static final boolean CAR_STATUS_NAME_NULLABLE = true;

		public static final String SELLING_CONTRACT_DATE_FIELD_NAME = "SELLING_CONTRACT_DATE";
		public static final boolean SELLING_CONTRACT_DATE_NULLABLE = true;

		public static final String SELLING_CONTRACT_REPORT_DATE_FIELD_NAME = "SELLING_CONTRACT_REPORT_DATE";
		public static final boolean SELLING_CONTRACT_REPORT_DATE_NULLABLE = true;

		public static final String CUSTOMER_NUMBER_FIELD_NAME = "CUSTOMER_NUMBER";
		public static final int CUSTOMER_NUMBER_LENGTH = 30;
		public static final boolean CUSTOMER_NUMBER_NULLABLE = true;

		public static final String CUSTOMER_NAME_FIELD_NAME = "CUSTOMER_NAME";
		public static final int CUSTOMER_NAME_LENGTH = 300;
		public static final boolean CUSTOMER_NAME_NULLABLE = true;

		public static final String CUSTOMER_ASSIGNMENT_DATE_FIELD_NAME = "CUSTOMER_ASSIGNMENT_DATE";
		public static final boolean CUSTOMER_ASSIGNMENT_DATE_NULLABLE = true;

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";
		public static final int CUSTOMER_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CATEGORY_CODE_NULLABLE = true;

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";
		public static final int PROCESSING_TYPE_CODE_LENGTH = 30;
		public static final boolean PROCESSING_TYPE_CODE_NULLABLE = true;

		public static final String NADIN_ORDER_DEALER_ID_FIELD_NAME = "NADIN_ORDER_DEALER_ID";
		public static final boolean NADIN_ORDER_DEALER_ID_NULLABLE = true;
		public static final String NADIN_ORDER_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String NADIN_ORDER_DATE_FIELD_NAME = "NADIN_ORDER_DATE";
		public static final boolean NADIN_ORDER_DATE_NULLABLE = true;

		public static final String ORDER_DEALER_ID_FIELD_NAME = "ORDER_DEALER_ID";
		public static final boolean ORDER_DEALER_ID_NULLABLE = true;
		public static final String ORDER_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String ORDER_DATE_FIELD_NAME = "ORDER_DATE";
		public static final boolean ORDER_DATE_NULLABLE = true;

		public static final String ORDER_CANCELLATION_DATE_FIELD_NAME = "ORDER_CANCELLATION_DATE";
		public static final boolean ORDER_CANCELLATION_DATE_NULLABLE = true;

		public static final String IMPORTER_INVOICE_DATE_FIELD_NAME = "IMPORTER_INVOICE_DATE";
		public static final boolean IMPORTER_INVOICE_DATE_NULLABLE = true;

		public static final String PRODUCTION_DATE_FIELD_NAME = "PRODUCTION_DATE";
		public static final boolean PRODUCTION_DATE_NULLABLE = true;

		public static final String PRODUCTION_WEEK_FIELD_NAME = "PRODUCTION_WEEK";
		public static final boolean PRODUCTION_WEEK_NULLABLE = true;

		public static final String ARRIVED_TO_IMPORTER_DATE_FIELD_NAME = "ARRIVED_TO_IMPORTER_DATE";
		public static final boolean ARRIVED_TO_IMPORTER_DATE_NULLABLE = true;

		public static final String SHIPPED_FROM_IMPORTER_DATE_FIELD_NAME = "SHIPPED_FROM_IMPORTER_DATE";
		public static final boolean SHIPPED_FROM_IMPORTER_DATE_NULLABLE = true;

		public static final String DESIRED_WEEK_DATE_FIELD_NAME = "DESIRED_WEEK_DATE";
		public static final boolean DESIRED_WEEK_DATE_NULLABLE = true;

		public static final String SCHEDULED_WEEK_DATE_FIELD_NAME = "SCHEDULED_WEEK_DATE";
		public static final boolean SCHEDULED_WEEK_DATE_NULLABLE = true;

		public static final String PLANNED_INVOICE_DATE_FIELD_NAME = "PLANNED_INVOICE_DATE";
		public static final boolean PLANNED_INVOICE_DATE_NULLABLE = true;

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";
		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final String SELLING_DEALER_ID_FIELD_NAME = "SELLING_DEALER_ID";
		public static final boolean SELLING_DEALER_ID_NULLABLE = true;
		public static final String SELLING_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String SUPPLIER_DEALER_ID_FIELD_NAME = "SUPPLIER_DEALER_ID";
		public static final boolean SUPPLIER_DEALER_ID_NULLABLE = true;
		public static final String SUPPLIER_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String DELIVERY_DEALER_ID_FIELD_NAME = "DELIVERY_DEALER_ID";
		public static final boolean DELIVERY_DEALER_ID_NULLABLE = true;
		public static final String DELIVERY_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String FIRST_REGISTRATION_DATE_FIELD_NAME = "FIRST_REGISTRATION_DATE";
		public static final boolean FIRST_REGISTRATION_DATE_NULLABLE = true;

		public static final String LICENSE_PLATE_FIELD_NAME = "LICENSE_PLATE";
		public static final int LICENSE_PLATE_LENGTH = 30;
		public static final boolean LICENSE_PLATE_NULLABLE = true;

		public static final String IS_RESERVED_BY_SEAT_FIELD_NAME = "IS_RESERVED_BY_SEAT";
		public static final boolean IS_RESERVED_BY_SEAT_NULLABLE = false;

		public static final String TRANSSHIP_POINT_ID_FIELD_NAME = "TRANSSHIP_POINT_ID";
		public static final boolean TRANSSHIP_POINT_ID_NULLABLE = true;
		public static final String TRANSSHIP_POINT_ID_ROOT_PRIMARY_KEY = "LSY_TRANSSHIP_POINT.TRANSSHIP_POINT_ID";

		public static final String PLANNED_TP_ARRIVAL_DATE_FIELD_NAME = "PLANNED_TP_ARRIVAL_DATE";
		public static final boolean PLANNED_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String PLANNED_TP_ARRIVAL_DATE_VH_ID_FIELD_NAME = "PLANNED_TP_ARRIVAL_DATE_VH_ID";
		public static final boolean PLANNED_TP_ARRIVAL_DATE_VH_ID_NULLABLE = true;
		public static final String PLANNED_TP_ARRIVAL_DATE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String CALCULATED_TP_ARRIVAL_DATE_FIELD_NAME = "CALCULATED_TP_ARRIVAL_DATE";
		public static final boolean CALCULATED_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "ACTUAL_TP_ARRIVAL_DATE";
		public static final boolean ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String CORR_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "CORR_ACTUAL_TP_ARRIVAL_DATE";
		public static final boolean CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String CORR_ACT_TP_ARRIVAL_DATE_VH_ID_FIELD_NAME = "CORR_ACT_TP_ARRIVAL_DATE_VH_ID";
		public static final boolean CORR_ACT_TP_ARRIVAL_DATE_VH_ID_NULLABLE = true;
		public static final String CORR_ACT_TP_ARRIVAL_DATE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String EFF_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "EFF_ACTUAL_TP_ARRIVAL_DATE";
		public static final boolean EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String CURRENT_TP_ARRIVAL_DATE_FIELD_NAME = "CURRENT_TP_ARRIVAL_DATE";
		public static final boolean CURRENT_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String PLANNED_TP_DEPARTURE_DATE_FIELD_NAME = "PLANNED_TP_DEPARTURE_DATE";
		public static final boolean PLANNED_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String PLANNED_TP_DEPARTURE_VH_ID_FIELD_NAME = "PLANNED_TP_DEPARTURE_VH_ID";
		public static final boolean PLANNED_TP_DEPARTURE_VH_ID_NULLABLE = true;
		public static final String PLANNED_TP_DEPARTURE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String CALCULATED_TP_DEPARTURE_DATE_FIELD_NAME = "CALCULATED_TP_DEPARTURE_DATE";
		public static final boolean CALCULATED_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME = "ACTUAL_TP_DEPARTURE_DATE";
		public static final boolean ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String CORR_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME = "CORR_ACTUAL_TP_DEPARTURE_DATE";
		public static final boolean CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String CORR_ACT_TP_DEPART_DATE_VH_ID_FIELD_NAME = "CORR_ACT_TP_DEPART_DATE_VH_ID";
		public static final boolean CORR_ACT_TP_DEPART_DATE_VH_ID_NULLABLE = true;
		public static final String CORR_ACT_TP_DEPART_DATE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String EFF_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME = "EFF_ACTUAL_TP_DEPARTURE_DATE";
		public static final boolean EFF_ACTUAL_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String CURRENT_TP_DEPARTURE_DATE_FIELD_NAME = "CURRENT_TP_DEPARTURE_DATE";
		public static final boolean CURRENT_TP_DEPARTURE_DATE_NULLABLE = true;

		public static final String PLANNED_STOCK_ARRIVAL_DATE_FIELD_NAME = "PLANNED_STOCK_ARRIVAL_DATE";
		public static final boolean PLANNED_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String PLANNED_STOCK_ARRIVAL_VH_ID_FIELD_NAME = "PLANNED_STOCK_ARRIVAL_VH_ID";
		public static final boolean PLANNED_STOCK_ARRIVAL_VH_ID_NULLABLE = true;
		public static final String PLANNED_STOCK_ARRIVAL_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String CALCULATED_STOCK_ARRIVAL_DATE_FIELD_NAME = "CALCULATED_STOCK_ARRIVAL_DATE";
		public static final boolean CALCULATED_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME = "ACTUAL_STOCK_ARRIVAL_DATE";
		public static final boolean ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String CORR_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME = "CORR_ACTUAL_STOCK_ARRIVAL_DATE";
		public static final boolean CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String CORR_ACT_STOCK_ARRI_DATE_VH_ID_FIELD_NAME = "CORR_ACT_STOCK_ARRI_DATE_VH_ID";
		public static final boolean CORR_ACT_STOCK_ARRI_DATE_VH_ID_NULLABLE = true;
		public static final String CORR_ACT_STOCK_ARRI_DATE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String EFF_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME = "EFF_ACTUAL_STOCK_ARRIVAL_DATE";
		public static final boolean EFF_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String CURRENT_STOCK_ARRIVAL_DATE_FIELD_NAME = "CURRENT_STOCK_ARRIVAL_DATE";
		public static final boolean CURRENT_STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String PLANNED_CUST_DELIVERY_DATE_FIELD_NAME = "PLANNED_CUST_DELIVERY_DATE";
		public static final boolean PLANNED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String PLANNED_CUST_DEL_DATE_VH_ID_FIELD_NAME = "PLANNED_CUST_DEL_DATE_VH_ID";
		public static final boolean PLANNED_CUST_DEL_DATE_VH_ID_NULLABLE = true;
		public static final String PLANNED_CUST_DEL_DATE_VH_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String CALCULATED_CUST_DELIVERY_DATE_FIELD_NAME = "CALCULATED_CUST_DELIVERY_DATE";
		public static final boolean CALCULATED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String EXPECTED_CUST_DELIVERY_DATE_FIELD_NAME = "EXPECTED_CUST_DELIVERY_DATE";
		public static final boolean EXPECTED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String REPORTED_CUST_DELIVERY_DATE_FIELD_NAME = "REPORTED_CUST_DELIVERY_DATE";
		public static final boolean REPORTED_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME = "ACTUAL_CUST_DELIVERY_DATE";
		public static final boolean ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String EFF_ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME = "EFF_ACTUAL_CUST_DELIVERY_DATE";
		public static final boolean EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String CURRENT_CUST_DELIVERY_DATE_FIELD_NAME = "CURRENT_CUST_DELIVERY_DATE";
		public static final boolean CURRENT_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String CURRENT_DEALER_ID_FIELD_NAME = "CURRENT_DEALER_ID";
		public static final boolean CURRENT_DEALER_ID_NULLABLE = true;
		public static final String CURRENT_DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String INCONSISTENCY_COUNT_FIELD_NAME = "INCONSISTENCY_COUNT";
		public static final boolean INCONSISTENCY_COUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_SELECTION_TRN_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR_SELECTION_TRN";

		public static final String SEQUENCE_NAME = "S_DCA_CAR_SELECTION_TRN";

		public static final String CAR_SELECTION_TRN_ID_FIELD_NAME = "CAR_SELECTION_TRN_ID";
		public static final boolean CAR_SELECTION_TRN_ID_NULLABLE = false;
		public static final String CAR_SELECTION_TRN_ID_ROOT_PRIMARY_KEY = "DCA_CAR_SELECTION_TRN.CAR_SELECTION_TRN_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_VALUE_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR_VALUE_HISTORY";

		public static final String SEQUENCE_NAME = "S_DCA_CAR_VALUE_HISTORY";

		public static final String CAR_VALUE_HISTORY_ID_FIELD_NAME = "CAR_VALUE_HISTORY_ID";
		public static final boolean CAR_VALUE_HISTORY_ID_NULLABLE = false;
		public static final String CAR_VALUE_HISTORY_ID_ROOT_PRIMARY_KEY = "DCA_CAR_VALUE_HISTORY.CAR_VALUE_HISTORY_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String CAR_VALUE_TYPE_FIELD_NAME = "CAR_VALUE_TYPE";
		public static final int CAR_VALUE_TYPE_LENGTH = 5;
		public static final boolean CAR_VALUE_TYPE_NULLABLE = false;

		public static final String STRING_VALUE_FIELD_NAME = "STRING_VALUE";
		public static final int STRING_VALUE_LENGTH = 100;
		public static final boolean STRING_VALUE_NULLABLE = true;

		public static final String LOGICAL_VALUE_FIELD_NAME = "LOGICAL_VALUE";
		public static final boolean LOGICAL_VALUE_NULLABLE = true;

		public static final String DATE_VALUE_FIELD_NAME = "DATE_VALUE";
		public static final boolean DATE_VALUE_NULLABLE = true;

		public static final String INTEGER_VALUE_FIELD_NAME = "INTEGER_VALUE";
		public static final boolean INTEGER_VALUE_NULLABLE = true;

		public static final String VALUE_CHANGE_TYPE_FIELD_NAME = "VALUE_CHANGE_TYPE";
		public static final int VALUE_CHANGE_TYPE_LENGTH = 1;
		public static final boolean VALUE_CHANGE_TYPE_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "CHANGED_BY";
		public static final boolean CHANGED_BY_NULLABLE = false;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";
		public static final boolean CHANGED_AT_NULLABLE = false;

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


	public static final class DSY_EXTERNAL_SYSTEM_LOG_ENTITY {

		public static final String ENTITY_NAME = "DSY_EXTERNAL_SYSTEM_LOG";

		public static final String SEQUENCE_NAME = "S_DSY_EXTERNAL_SYSTEM_LOG";

		public static final String EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME = "EXTERNAL_SYSTEM_LOG_ID";
		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY = "DSY_EXTERNAL_SYSTEM_LOG.EXTERNAL_SYSTEM_LOG_ID";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "EXTERNAL_SYSTEM_ID";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "LSY_EXTERNAL_SYSTEM.EXTERNAL_SYSTEM_ID";

		public static final String OPERATION_TYPE_FIELD_NAME = "OPERATION_TYPE";
		public static final int OPERATION_TYPE_LENGTH = 1;
		public static final boolean OPERATION_TYPE_NULLABLE = false;

		public static final String OPERATION_RESULT_FIELD_NAME = "OPERATION_RESULT";
		public static final boolean OPERATION_RESULT_NULLABLE = true;

		public static final String OPERATION_USER_FRIENDLY_RESULT_FIELD_NAME = "OPERATION_USER_FRIENDLY_RESULT";
		public static final boolean OPERATION_USER_FRIENDLY_RESULT_NULLABLE = true;

		public static final String PERFORMED_BY_FIELD_NAME = "PERFORMED_BY";
		public static final boolean PERFORMED_BY_NULLABLE = false;
		public static final String PERFORMED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String PERFORMED_AT_FIELD_NAME = "PERFORMED_AT";
		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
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


	public static final class ECA_EXTERNAL_CAR_LOG_ENTITY {

		public static final String ENTITY_NAME = "ECA_EXTERNAL_CAR_LOG";

		public static final String SEQUENCE_NAME = "S_ECA_EXTERNAL_CAR_LOG";

		public static final String EXTERNAL_CAR_LOG_ID_FIELD_NAME = "EXTERNAL_CAR_LOG_ID";
		public static final boolean EXTERNAL_CAR_LOG_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LOG_ID_ROOT_PRIMARY_KEY = "ECA_EXTERNAL_CAR_LOG.EXTERNAL_CAR_LOG_ID";

		public static final String EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME = "EXTERNAL_SYSTEM_LOG_ID";
		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY = "DSY_EXTERNAL_SYSTEM_LOG.EXTERNAL_SYSTEM_LOG_ID";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "EXTERNAL_CAR_ID";
		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY = "ECA_EXTERNAL_CAR.EXTERNAL_CAR_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ECA_EXTERNAL_CAR_ENTITY {

		public static final String ENTITY_NAME = "ECA_EXTERNAL_CAR";

		public static final String SEQUENCE_NAME = "S_ECA_EXTERNAL_CAR";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "EXTERNAL_CAR_ID";
		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY = "ECA_EXTERNAL_CAR.EXTERNAL_CAR_ID";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "EXTERNAL_SYSTEM_ID";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "LSY_EXTERNAL_SYSTEM.EXTERNAL_SYSTEM_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String EXTERNAL_CAR_CHANGED_AT_FIELD_NAME = "EXTERNAL_CAR_CHANGED_AT";
		public static final boolean EXTERNAL_CAR_CHANGED_AT_NULLABLE = true;

		public static final String LAST_EXTERNAL_CAR_IMPORT_ID_FIELD_NAME = "LAST_EXTERNAL_CAR_IMPORT_ID";
		public static final boolean LAST_EXTERNAL_CAR_IMPORT_ID_NULLABLE = true;
		public static final String LAST_EXTERNAL_CAR_IMPORT_ID_ROOT_PRIMARY_KEY = "ECA_EXTERNAL_CAR_LOG.EXTERNAL_CAR_LOG_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_EQUIPMENT_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR_EQUIPMENT";

		public static final String SEQUENCE_NAME = "S_DCA_CAR_EQUIPMENT";

		public static final String CAR_EQUIPMENT_ID_FIELD_NAME = "CAR_EQUIPMENT_ID";
		public static final boolean CAR_EQUIPMENT_ID_NULLABLE = false;
		public static final String CAR_EQUIPMENT_ID_ROOT_PRIMARY_KEY = "DCA_CAR_EQUIPMENT.CAR_EQUIPMENT_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String CAR_PR_CODE_FIELD_NAME = "CAR_PR_CODE";
		public static final int CAR_PR_CODE_LENGTH = 30;
		public static final boolean CAR_PR_CODE_NULLABLE = false;

		public static final String CAR_EQUIPMENT_NAME_FIELD_NAME = "CAR_EQUIPMENT_NAME";
		public static final int CAR_EQUIPMENT_NAME_LENGTH = 100;
		public static final boolean CAR_EQUIPMENT_NAME_NULLABLE = false;

		public static final String PRICE_FIELD_NAME = "PRICE";
		public static final boolean PRICE_NULLABLE = true;

		public static final String IS_FROM_ORDER_FIELD_NAME = "IS_FROM_ORDER";
		public static final boolean IS_FROM_ORDER_NULLABLE = false;

		public static final String IS_FROM_INVOICE_FIELD_NAME = "IS_FROM_INVOICE";
		public static final boolean IS_FROM_INVOICE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_NADIN_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR_NADIN_ACTION";

		public static final String SEQUENCE_NAME = "S_DCA_CAR_NADIN_ACTION";

		public static final String CAR_NADIN_ACTION_ID_FIELD_NAME = "CAR_NADIN_ACTION_ID";
		public static final boolean CAR_NADIN_ACTION_ID_NULLABLE = false;
		public static final String CAR_NADIN_ACTION_ID_ROOT_PRIMARY_KEY = "DCA_CAR_NADIN_ACTION.CAR_NADIN_ACTION_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String NADIN_ACTION_CODE_FIELD_NAME = "NADIN_ACTION_CODE";
		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PLANNING_TREE_CONFIG_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_TREE_CONFIG";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_TREE_CONFIG";

		public static final String PLANNING_TREE_CONFIGURATION_ID_FIELD_NAME = "PLANNING_TREE_CONFIGURATION_ID";
		public static final boolean PLANNING_TREE_CONFIGURATION_ID_NULLABLE = false;
		public static final String PLANNING_TREE_CONFIGURATION_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_TREE_CONFIG.PLANNING_TREE_CONFIGURATION_ID";

		public static final String USER_ID_FIELD_NAME = "USER_ID";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";
		public static final boolean CREATED_AT_NULLABLE = false;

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


	public static final class DPL_PLANNING_TREE_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_PLANNING_TREE_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_PLANNING_TREE_ITEM";

		public static final String PLANNING_TREE_ITEM_ID_FIELD_NAME = "PLANNING_TREE_ITEM_ID";
		public static final boolean PLANNING_TREE_ITEM_ID_NULLABLE = false;
		public static final String PLANNING_TREE_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_TREE_ITEM.PLANNING_TREE_ITEM_ID";

		public static final String PLANNING_TREE_CONFIGURATION_ID_FIELD_NAME = "PLANNING_TREE_CONFIGURATION_ID";
		public static final boolean PLANNING_TREE_CONFIGURATION_ID_NULLABLE = false;
		public static final String PLANNING_TREE_CONFIGURATION_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_TREE_CONFIG.PLANNING_TREE_CONFIGURATION_ID";

		public static final String PLANNING_YEAR_ID_FIELD_NAME = "PLANNING_YEAR_ID";
		public static final boolean PLANNING_YEAR_ID_NULLABLE = true;
		public static final String PLANNING_YEAR_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_YEAR.PLANNING_YEAR_ID";

		public static final String PLANNING_INSTRUMENT_ID_FIELD_NAME = "PLANNING_INSTRUMENT_ID";
		public static final boolean PLANNING_INSTRUMENT_ID_NULLABLE = true;
		public static final String PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_INSTRUMENT.PLANNING_INSTRUMENT_ID";

		public static final String FORECAST_PI_ID_FIELD_NAME = "FORECAST_PI_ID";
		public static final boolean FORECAST_PI_ID_NULLABLE = true;
		public static final String FORECAST_PI_ID_ROOT_PRIMARY_KEY = "DPL_FORECAST_PI.FORECAST_PI_ID";

		public static final String MONTHLY_PI_ID_FIELD_NAME = "MONTHLY_PI_ID";
		public static final boolean MONTHLY_PI_ID_NULLABLE = true;
		public static final String MONTHLY_PI_ID_ROOT_PRIMARY_KEY = "DPL_MONTHLY_PI.MONTHLY_PI_ID";

		public static final String PI_INPUT_ID_FIELD_NAME = "PI_INPUT_ID";
		public static final boolean PI_INPUT_ID_NULLABLE = true;
		public static final String PI_INPUT_ID_ROOT_PRIMARY_KEY = "DPL_PI_INPUT.PI_INPUT_ID";

		public static final String PI_VERSION_ID_FIELD_NAME = "PI_VERSION_ID";
		public static final boolean PI_VERSION_ID_NULLABLE = true;
		public static final String PI_VERSION_ID_ROOT_PRIMARY_KEY = "DPL_PI_VERSION.PI_VERSION_ID";

		public static final String IS_EXPANDED_FIELD_NAME = "IS_EXPANDED";
		public static final boolean IS_EXPANDED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PLANNING_SHEET_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PLANNING_SHEET";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String STATE_FIELD_NAME = "STATE";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String STATE_CHANGED_BY_FIELD_NAME = "STATE_CHANGED_BY";
		public static final boolean STATE_CHANGED_BY_NULLABLE = false;
		public static final String STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "DSY_USER.USER_ID";

		public static final String STATE_CHANGED_AT_FIELD_NAME = "STATE_CHANGED_AT";
		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "CAR_MODEL_SET_ID";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL_SET.CAR_MODEL_SET_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBVP_TOTAL_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBVP_TOTAL_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_PBVP_TOTAL_ITEM";

		public static final String PBVP_TOTAL_ITEM_ID_FIELD_NAME = "PBVP_TOTAL_ITEM_ID";
		public static final boolean PBVP_TOTAL_ITEM_ID_NULLABLE = false;
		public static final String PBVP_TOTAL_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_PBVP_TOTAL_ITEM.PBVP_TOTAL_ITEM_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String POTENTIAL_VOLUME_VALUE_FIELD_NAME = "POTENTIAL_VOLUME_VALUE";
		public static final boolean POTENTIAL_VOLUME_VALUE_NULLABLE = true;

		public static final String ACTUAL_VOLUME_PORTION_FIELD_NAME = "ACTUAL_VOLUME_PORTION";
		public static final boolean ACTUAL_VOLUME_PORTION_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_RATE_FIELD_NAME = "PLANNED_VOLUME_VALUE_RATE";
		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String ACTUAL_VOLUME_VALUE_FIELD_NAME = "ACTUAL_VOLUME_VALUE";
		public static final boolean ACTUAL_VOLUME_VALUE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PLANNING_SECTION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PLANNING_SECTION";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PLANNING_SECTION";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String PLANNING_SHEET_ID_FIELD_NAME = "PLANNING_SHEET_ID";
		public static final boolean PLANNING_SHEET_ID_NULLABLE = false;
		public static final String PLANNING_SHEET_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SHEET.PLANNING_SHEET_ID";

		public static final String PLANNING_SECTION_NAME_FIELD_NAME = "PLANNING_SECTION_NAME";
		public static final int PLANNING_SECTION_NAME_LENGTH = 100;
		public static final boolean PLANNING_SECTION_NAME_NULLABLE = false;

		public static final String PLANNING_SECTION_TYPE_FIELD_NAME = "PLANNING_SECTION_TYPE";
		public static final int PLANNING_SECTION_TYPE_LENGTH = 1;
		public static final boolean PLANNING_SECTION_TYPE_NULLABLE = false;

		public static final String CC_ASSIGNMENT_TYPE_FIELD_NAME = "CC_ASSIGNMENT_TYPE";
		public static final int CC_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean CC_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final String NADIN_ACTION_ASSIGNMENT_TYPE_FIELD_NAME = "NADIN_ACTION_ASSIGNMENT_TYPE";
		public static final int NADIN_ACTION_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean NADIN_ACTION_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final String SELLING_DEALER_ASSIGNMENT_TYPE_FIELD_NAME = "SELLING_DEALER_ASSIGNMENT_TYPE";
		public static final int SELLING_DEALER_ASSIGNMENT_TYPE_LENGTH = 1;
		public static final boolean SELLING_DEALER_ASSIGNMENT_TYPE_NULLABLE = false;

		public static final String SUPPLIER_DEALER_ASSIG_TYPE_FIELD_NAME = "SUPPLIER_DEALER_ASSIG_TYPE";
		public static final int SUPPLIER_DEALER_ASSIG_TYPE_LENGTH = 1;
		public static final boolean SUPPLIER_DEALER_ASSIG_TYPE_NULLABLE = false;

		public static final String IMPORTER_ARRIVAL_DATE_FIELD_NAME = "IMPORTER_ARRIVAL_DATE";
		public static final boolean IMPORTER_ARRIVAL_DATE_NULLABLE = true;

		public static final String IMPORTER_ARRIVAL_DATE_OPERATOR_FIELD_NAME = "IMPORTER_ARRIVAL_DATE_OPERATOR";
		public static final int IMPORTER_ARRIVAL_DATE_OPERATOR_LENGTH = 10;
		public static final boolean IMPORTER_ARRIVAL_DATE_OPERATOR_NULLABLE = true;

		public static final String STOCK_ARRIVAL_DATE_FIELD_NAME = "STOCK_ARRIVAL_DATE";
		public static final boolean STOCK_ARRIVAL_DATE_NULLABLE = true;

		public static final String STOCK_ARRIVAL_DATE_OPERATOR_FIELD_NAME = "STOCK_ARRIVAL_DATE_OPERATOR";
		public static final int STOCK_ARRIVAL_DATE_OPERATOR_LENGTH = 10;
		public static final boolean STOCK_ARRIVAL_DATE_OPERATOR_NULLABLE = true;

		public static final String CALCULATED_AT_FIELD_NAME = "CALCULATED_AT";
		public static final boolean CALCULATED_AT_NULLABLE = true;

		public static final String IS_SELECTED_FIELD_NAME = "IS_SELECTED";
		public static final boolean IS_SELECTED_NULLABLE = false;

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


	public static final class DPL_PBV_PS_CC_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PS_CC";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PS_CC";

		public static final String PBV_PS_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PBV_PS_CUSTOMER_CATEGORY_ID";
		public static final boolean PBV_PS_CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String PBV_PS_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PS_CC.PBV_PS_CUSTOMER_CATEGORY_ID";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PS_NADIN_ACTION_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PS_NADIN_ACTION";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PS_NADIN_ACTION";

		public static final String PBV_PS_NADIN_ACTION_ID_FIELD_NAME = "PBV_PS_NADIN_ACTION_ID";
		public static final boolean PBV_PS_NADIN_ACTION_ID_NULLABLE = false;
		public static final String PBV_PS_NADIN_ACTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PS_NADIN_ACTION.PBV_PS_NADIN_ACTION_ID";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String NADIN_ACTION_CODE_FIELD_NAME = "NADIN_ACTION_CODE";
		public static final int NADIN_ACTION_CODE_LENGTH = 100;
		public static final boolean NADIN_ACTION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PS_CAR_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PS_CAR";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PS_CAR";

		public static final String PBV_PS_CAR_ID_FIELD_NAME = "PBV_PS_CAR_ID";
		public static final boolean PBV_PS_CAR_ID_NULLABLE = false;
		public static final String PBV_PS_CAR_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PS_CAR.PBV_PS_CAR_ID";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String EFF_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "EFF_ACTUAL_TP_ARRIVAL_DATE";
		public static final boolean EFF_ACTUAL_TP_ARRIVAL_DATE_NULLABLE = true;

		public static final String EFF_ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME = "EFF_ACTUAL_CUST_DELIVERY_DATE";
		public static final boolean EFF_ACTUAL_CUST_DELIVERY_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PS_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PS_ITEM";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PS_ITEM";

		public static final String PBV_PLANNING_SECTION_ITEM_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ITEM_ID";
		public static final boolean PBV_PLANNING_SECTION_ITEM_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ITEM_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PS_ITEM.PBV_PLANNING_SECTION_ITEM_ID";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "LCA_CAR_MODEL.CAR_MODEL_ID";

		public static final String POTENTIAL_VOLUME_VALUE_FIELD_NAME = "POTENTIAL_VOLUME_VALUE";
		public static final boolean POTENTIAL_VOLUME_VALUE_NULLABLE = true;

		public static final String ACTUAL_VOLUME_PORTION_FIELD_NAME = "ACTUAL_VOLUME_PORTION";
		public static final boolean ACTUAL_VOLUME_PORTION_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_FIELD_NAME = "PLANNED_VOLUME_VALUE";
		public static final boolean PLANNED_VOLUME_VALUE_NULLABLE = true;

		public static final String PLANNED_VOLUME_VALUE_RATE_FIELD_NAME = "PLANNED_VOLUME_VALUE_RATE";
		public static final boolean PLANNED_VOLUME_VALUE_RATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DCA_CAR_PLANNING_PARAMETER_ENTITY {

		public static final String ENTITY_NAME = "DCA_CAR_PLANNING_PARAMETER";

		public static final String SEQUENCE_NAME = "S_DCA_CAR_PLANNING_PARAMETER";

		public static final String CAR_PLANNING_PARAMETER_ID_FIELD_NAME = "CAR_PLANNING_PARAMETER_ID";
		public static final boolean CAR_PLANNING_PARAMETER_ID_NULLABLE = false;
		public static final String CAR_PLANNING_PARAMETER_ID_ROOT_PRIMARY_KEY = "DCA_CAR_PLANNING_PARAMETER.CAR_PLANNING_PARAMETER_ID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";
		public static final boolean CAR_ID_NULLABLE = false;
		public static final String CAR_ID_ROOT_PRIMARY_KEY = "DCA_CAR.CAR_ID";

		public static final String TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_ID";
		public static final boolean TRANSPORT_PLANNING_PARAM_ID_NULLABLE = true;
		public static final String TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_TRANSPORT_PP.TRANSPORT_PLANNING_PARAM_ID";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";
		public static final boolean STOCK_PLANNING_PARAM_ID_NULLABLE = true;
		public static final String STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_STOCK_PP.STOCK_PLANNING_PARAM_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = true;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_PROCESSING_TYPE_ENTITY {

		public static final String ENTITY_NAME = "LCU_PROCESSING_TYPE";

		public static final String SEQUENCE_NAME = "S_LCU_PROCESSING_TYPE";

		public static final String PROCESSING_TYPE_ID_FIELD_NAME = "PROCESSING_TYPE_ID";
		public static final boolean PROCESSING_TYPE_ID_NULLABLE = false;
		public static final String PROCESSING_TYPE_ID_ROOT_PRIMARY_KEY = "LCU_PROCESSING_TYPE.PROCESSING_TYPE_ID";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";
		public static final int PROCESSING_TYPE_CODE_LENGTH = 30;
		public static final boolean PROCESSING_TYPE_CODE_NULLABLE = false;

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";
		public static final int PROCESSING_TYPE_NAME_LENGTH = 50;
		public static final boolean PROCESSING_TYPE_NAME_NULLABLE = false;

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


	public static final class DPA_TOC_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "DPA_TOC_CATEGORY";

		public static final String SEQUENCE_NAME = "S_DPA_TOC_CATEGORY";

		public static final String TOC_CATEGORY_ID_FIELD_NAME = "TOC_CATEGORY_ID";
		public static final boolean TOC_CATEGORY_ID_NULLABLE = false;
		public static final String TOC_CATEGORY_ID_ROOT_PRIMARY_KEY = "DPA_TOC_CATEGORY.TOC_CATEGORY_ID";

		public static final String CATEGORY_CODE_FIELD_NAME = "CATEGORY_CODE";
		public static final int CATEGORY_CODE_LENGTH = 100;
		public static final boolean CATEGORY_CODE_NULLABLE = false;

		public static final String CATEGORY_NAME_FIELD_NAME = "CATEGORY_NAME";
		public static final int CATEGORY_NAME_LENGTH = 100;
		public static final boolean CATEGORY_NAME_NULLABLE = false;

		public static final String EXTERNAL_OKAPI_CATEGORY_NAME_FIELD_NAME = "EXTERNAL_OKAPI_CATEGORY_NAME";
		public static final int EXTERNAL_OKAPI_CATEGORY_NAME_LENGTH = 100;
		public static final boolean EXTERNAL_OKAPI_CATEGORY_NAME_NULLABLE = false;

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


	public static final class DPA_TOC_TEXT_BLOCK_ENTITY {

		public static final String ENTITY_NAME = "DPA_TOC_TEXT_BLOCK";

		public static final String SEQUENCE_NAME = "S_DPA_TOC_TEXT_BLOCK";

		public static final String TOC_TEXT_BLOCK_ID_FIELD_NAME = "TOC_TEXT_BLOCK_ID";
		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;
		public static final String TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY = "DPA_TOC_TEXT_BLOCK.TOC_TEXT_BLOCK_ID";

		public static final String TOC_TEXT_BLOCK_CODE_FIELD_NAME = "TOC_TEXT_BLOCK_CODE";
		public static final int TOC_TEXT_BLOCK_CODE_LENGTH = 30;
		public static final boolean TOC_TEXT_BLOCK_CODE_NULLABLE = false;

		public static final String TOC_CATEGORY_ID_FIELD_NAME = "TOC_CATEGORY_ID";
		public static final boolean TOC_CATEGORY_ID_NULLABLE = false;
		public static final String TOC_CATEGORY_ID_ROOT_PRIMARY_KEY = "DPA_TOC_CATEGORY.TOC_CATEGORY_ID";

		public static final String KEYWORD_FIELD_NAME = "KEYWORD";
		public static final int KEYWORD_LENGTH = 200;
		public static final boolean KEYWORD_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String IS_FOR_INTERNAL_FIELD_NAME = "IS_FOR_INTERNAL";
		public static final boolean IS_FOR_INTERNAL_NULLABLE = false;

		public static final String IS_FOR_DEALER_FIELD_NAME = "IS_FOR_DEALER";
		public static final boolean IS_FOR_DEALER_NULLABLE = false;

		public static final String IS_FOR_CUSTOMER_FIELD_NAME = "IS_FOR_CUSTOMER";
		public static final boolean IS_FOR_CUSTOMER_NULLABLE = false;

		public static final String FORMATTED_TEXT_FIELD_NAME = "FORMATTED_TEXT";
		public static final boolean FORMATTED_TEXT_NULLABLE = false;

		public static final String PLAIN_TEXT_FIELD_NAME = "PLAIN_TEXT";
		public static final boolean PLAIN_TEXT_NULLABLE = true;

		public static final String IS_IMPORTANT_FIELD_NAME = "IS_IMPORTANT";
		public static final boolean IS_IMPORTANT_NULLABLE = false;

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


	public static final class DPA_PA_TOC_TEXT_BLOCK_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_TOC_TEXT_BLOCK";

		public static final String SEQUENCE_NAME = "S_DPA_PA_TOC_TEXT_BLOCK";

		public static final String PA_TOC_TEXT_BLOCK_ID_FIELD_NAME = "PA_TOC_TEXT_BLOCK_ID";
		public static final boolean PA_TOC_TEXT_BLOCK_ID_NULLABLE = false;
		public static final String PA_TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY = "DPA_PA_TOC_TEXT_BLOCK.PA_TOC_TEXT_BLOCK_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";
		public static final boolean PROMOTE_ACTION_VERSION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_VERSION.PROMOTE_ACTION_VERSION_ID";

		public static final String TOC_TEXT_BLOCK_ID_FIELD_NAME = "TOC_TEXT_BLOCK_ID";
		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;
		public static final String TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY = "DPA_TOC_TEXT_BLOCK.TOC_TEXT_BLOCK_ID";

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


	public static final class DPA_TOC_TEXT_BLOCK_TRN_ENTITY {

		public static final String ENTITY_NAME = "DPA_TOC_TEXT_BLOCK_TRN";

		public static final String SEQUENCE_NAME = "S_DPA_TOC_TEXT_BLOCK_TRN";

		public static final String TOC_TEXT_BLOCK_TRN_ID_FIELD_NAME = "TOC_TEXT_BLOCK_TRN_ID";
		public static final boolean TOC_TEXT_BLOCK_TRN_ID_NULLABLE = false;
		public static final String TOC_TEXT_BLOCK_TRN_ID_ROOT_PRIMARY_KEY = "DPA_TOC_TEXT_BLOCK_TRN.TOC_TEXT_BLOCK_TRN_ID";

		public static final String TOC_TEXT_BLOCK_ID_FIELD_NAME = "TOC_TEXT_BLOCK_ID";
		public static final boolean TOC_TEXT_BLOCK_ID_NULLABLE = false;
		public static final String TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY = "DPA_TOC_TEXT_BLOCK.TOC_TEXT_BLOCK_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String IS_SELECTED_FIELD_NAME = "IS_SELECTED";
		public static final boolean IS_SELECTED_NULLABLE = false;

		public static final String IS_EXCLUDED_FIELD_NAME = "IS_EXCLUDED";
		public static final boolean IS_EXCLUDED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPA_PA_ANALYSIS_ITEM_ENTITY {

		public static final String ENTITY_NAME = "DPA_PA_ANALYSIS_ITEM";

		public static final String SEQUENCE_NAME = "S_DPA_PA_ANALYSIS_ITEM";

		public static final String PA_ANALYSIS_ITEM_ID_FIELD_NAME = "PA_ANALYSIS_ITEM_ID";
		public static final boolean PA_ANALYSIS_ITEM_ID_NULLABLE = false;
		public static final String PA_ANALYSIS_ITEM_ID_ROOT_PRIMARY_KEY = "DPA_PA_ANALYSIS_ITEM.PA_ANALYSIS_ITEM_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";
		public static final boolean PROMOTE_ACTION_SECTION_ID_NULLABLE = false;
		public static final String PROMOTE_ACTION_SECTION_ID_ROOT_PRIMARY_KEY = "DPA_PROMOTE_ACTION_SECTION.PROMOTE_ACTION_SECTION_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";
		public static final boolean VALUE_LEVEL_ID_NULLABLE = false;
		public static final String VALUE_LEVEL_ID_ROOT_PRIMARY_KEY = "LPL_VALUE_LEVEL.VALUE_LEVEL_ID";

		public static final String MONTH_FIELD_NAME = "MONTH";
		public static final int MONTH_LENGTH = 2;
		public static final boolean MONTH_NULLABLE = false;

		public static final String PLANNED_UNITS_FIELD_NAME = "PLANNED_UNITS";
		public static final boolean PLANNED_UNITS_NULLABLE = true;

		public static final String FORECAST_UNITS_FIELD_NAME = "FORECAST_UNITS";
		public static final boolean FORECAST_UNITS_NULLABLE = true;

		public static final String ACTUAL_UNITS_FIELD_NAME = "ACTUAL_UNITS";
		public static final boolean ACTUAL_UNITS_NULLABLE = true;

		public static final String PLANNED_UPE_FIELD_NAME = "PLANNED_UPE";
		public static final boolean PLANNED_UPE_NULLABLE = true;

		public static final String FORECAST_UPE_FIELD_NAME = "FORECAST_UPE";
		public static final boolean FORECAST_UPE_NULLABLE = true;

		public static final String ACTUAL_UPE_FIELD_NAME = "ACTUAL_UPE";
		public static final boolean ACTUAL_UPE_NULLABLE = true;

		public static final String PLANNED_AMOUNT_PER_UNIT_FIELD_NAME = "PLANNED_AMOUNT_PER_UNIT";
		public static final boolean PLANNED_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final String FORECAST_AMOUNT_PER_UNIT_FIELD_NAME = "FORECAST_AMOUNT_PER_UNIT";
		public static final boolean FORECAST_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final String ACTUAL_AMOUNT_PER_UNIT_FIELD_NAME = "ACTUAL_AMOUNT_PER_UNIT";
		public static final boolean ACTUAL_AMOUNT_PER_UNIT_NULLABLE = true;

		public static final String PLANNED_AMOUNT_FIELD_NAME = "PLANNED_AMOUNT";
		public static final boolean PLANNED_AMOUNT_NULLABLE = true;

		public static final String FORECAST_AMOUNT_FIELD_NAME = "FORECAST_AMOUNT";
		public static final boolean FORECAST_AMOUNT_NULLABLE = true;

		public static final String ACTUAL_AMOUNT_FIELD_NAME = "ACTUAL_AMOUNT";
		public static final boolean ACTUAL_AMOUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CUSTOMER_CATEGORY_KPI_ENTITY {

		public static final String ENTITY_NAME = "LCU_CUSTOMER_CATEGORY_KPI";

		public static final String SEQUENCE_NAME = "S_LCU_CUSTOMER_CATEGORY_KPI";

		public static final String CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_ID";
		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = false;
		public static final String CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY_KPI.CUSTOMER_CATEGORY_KPI_ID";

		public static final String KPI_CODE_FIELD_NAME = "KPI_CODE";
		public static final int KPI_CODE_LENGTH = 30;
		public static final boolean KPI_CODE_NULLABLE = false;

		public static final String KPI_NAME_FIELD_NAME = "KPI_NAME";
		public static final int KPI_NAME_LENGTH = 100;
		public static final boolean KPI_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CC_STRUCTURE_ITEM_TRN_ENTITY {

		public static final String ENTITY_NAME = "LCU_CC_STRUCTURE_ITEM_TRN";

		public static final String SEQUENCE_NAME = "S_LCU_CC_STRUCTURE_ITEM_TRN";

		public static final String CC_STRUCTURE_ITEM_TRN_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_TRN_ID";
		public static final boolean CC_STRUCTURE_ITEM_TRN_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ITEM_TRN_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE_ITEM_TRN.CC_STRUCTURE_ITEM_TRN_ID";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";
		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = true;
		public static final String CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE_ITEM.CC_STRUCTURE_ITEM_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";
		public static final boolean CC_STRUCTURE_ID_NULLABLE = true;
		public static final String CC_STRUCTURE_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE.CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";
		public static final boolean CUSTOMER_CATEGORY_ID_NULLABLE = true;
		public static final String CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";
		public static final boolean TRANSACTION_ID_NULLABLE = false;
		public static final String TRANSACTION_ID_ROOT_PRIMARY_KEY = "DSY_TRANSACTION.TRANSACTION_ID";

		public static final String PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_ID";
		public static final boolean PARENT_CUSTOMER_CATEGORY_ID_NULLABLE = true;
		public static final String PARENT_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";
		public static final boolean CUSTOMER_CLUSTER_ID_NULLABLE = true;
		public static final String CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CLUSTER.CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_ID";
		public static final boolean CUSTOMER_CATEGORY_KPI_ID_NULLABLE = true;
		public static final String CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY = "LCU_CUSTOMER_CATEGORY_KPI.CUSTOMER_CATEGORY_KPI_ID";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";
		public static final int DESCRIPTION_LENGTH = 300;
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";
		public static final boolean IS_INTERNAL_NULLABLE = true;

		public static final String IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME = "IS_DEMO_CAR_CUSTOMER_CATEGORY";
		public static final boolean IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE = true;

		public static final String IS_DEFAULT_PLANNING_CC_FIELD_NAME = "IS_DEFAULT_PLANNING_CC";
		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = true;

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";
		public static final int INCENTIVE_TYPE_LENGTH = 1;
		public static final boolean INCENTIVE_TYPE_NULLABLE = true;

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";
		public static final boolean VALID_SINCE_NULLABLE = true;

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";
		public static final boolean VALID_UNTIL_NULLABLE = true;

		public static final String IS_PUBLISHED_FIELD_NAME = "IS_PUBLISHED";
		public static final boolean IS_PUBLISHED_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";
		public static final boolean ACTIVE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";
		public static final boolean SORT_ORDER_NULLABLE = true;

		public static final String IS_DELETED_FIELD_NAME = "IS_DELETED";
		public static final boolean IS_DELETED_NULLABLE = false;

		public static final String ORIGINAL_CHANGE_DATE_FIELD_NAME = "ORIGINAL_CHANGE_DATE";
		public static final boolean ORIGINAL_CHANGE_DATE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LCU_CCS_ITEM_CONTEXT_ENTITY {

		public static final String ENTITY_NAME = "LCU_CCS_ITEM_CONTEXT";

		public static final String SEQUENCE_NAME = "S_LCU_CCS_ITEM_CONTEXT";

		public static final String CCS_ITEM_CONTEXT_ID_FIELD_NAME = "CCS_ITEM_CONTEXT_ID";
		public static final boolean CCS_ITEM_CONTEXT_ID_NULLABLE = false;
		public static final String CCS_ITEM_CONTEXT_ID_ROOT_PRIMARY_KEY = "LCU_CCS_ITEM_CONTEXT.CCS_ITEM_CONTEXT_ID";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";
		public static final boolean CC_STRUCTURE_ITEM_ID_NULLABLE = false;
		public static final String CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY = "LCU_CC_STRUCTURE_ITEM.CC_STRUCTURE_ITEM_ID";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";
		public static final int DATA_SOURCE_TYPE_LENGTH = 2;
		public static final boolean DATA_SOURCE_TYPE_NULLABLE = false;

		public static final String IS_DEFAULT_PLANNING_CC_FIELD_NAME = "IS_DEFAULT_PLANNING_CC";
		public static final boolean IS_DEFAULT_PLANNING_CC_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_PBV_PS_DEALER_ENTITY {

		public static final String ENTITY_NAME = "DPL_PBV_PS_DEALER";

		public static final String SEQUENCE_NAME = "S_DPL_PBV_PS_DEALER";

		public static final String PBV_PS_DEALER_ID_FIELD_NAME = "PBV_PS_DEALER_ID";
		public static final boolean PBV_PS_DEALER_ID_NULLABLE = false;
		public static final String PBV_PS_DEALER_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PS_DEALER.PBV_PS_DEALER_ID";

		public static final String PBV_PLANNING_SECTION_ID_FIELD_NAME = "PBV_PLANNING_SECTION_ID";
		public static final boolean PBV_PLANNING_SECTION_ID_NULLABLE = false;
		public static final String PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY = "DPL_PBV_PLANNING_SECTION.PBV_PLANNING_SECTION_ID";

		public static final String DEALER_ID_FIELD_NAME = "DEALER_ID";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "DSY_DEALER.DEALER_ID";

		public static final String DEALER_TYPE_FIELD_NAME = "DEALER_TYPE";
		public static final int DEALER_TYPE_LENGTH = 1;
		public static final boolean DEALER_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECTION_PP_CM_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECTION_PP_CM";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECTION_PP_CM";

		public static final String CORRECTION_PP_CM_ID_FIELD_NAME = "CORRECTION_PP_CM_ID";
		public static final boolean CORRECTION_PP_CM_ID_NULLABLE = false;
		public static final String CORRECTION_PP_CM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_CM.CORRECTION_PP_CM_ID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";
		public static final boolean CORRECTION_PLANNING_PARAM_ID_NULLABLE = false;
		public static final String CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP.CORRECTION_PLANNING_PARAM_ID";

		public static final String IS_INCLUDED_FIELD_NAME = "IS_INCLUDED";
		public static final boolean IS_INCLUDED_NULLABLE = false;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_MODEL_EXTENSION_CODE_FIELD_NAME = "CAR_MODEL_EXTENSION_CODE";
		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class DPL_CORRECT_PP_CM_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "DPL_CORRECT_PP_CM_HISTORY";

		public static final String SEQUENCE_NAME = "S_DPL_CORRECT_PP_CM_HISTORY";

		public static final String CORRECTION_PP_CM_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_CM_HISTORY_ID";
		public static final boolean CORRECTION_PP_CM_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_CM_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECT_PP_CM_HISTORY.CORRECTION_PP_CM_HISTORY_ID";

		public static final String CORRECTION_PP_HISTORY_ID_FIELD_NAME = "CORRECTION_PP_HISTORY_ID";
		public static final boolean CORRECTION_PP_HISTORY_ID_NULLABLE = false;
		public static final String CORRECTION_PP_HISTORY_ID_ROOT_PRIMARY_KEY = "DPL_CORRECTION_PP_HISTORY.CORRECTION_PP_HISTORY_ID";

		public static final String IS_INCLUDED_FIELD_NAME = "IS_INCLUDED";
		public static final boolean IS_INCLUDED_NULLABLE = false;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_MODEL_EXTENSION_CODE_FIELD_NAME = "CAR_MODEL_EXTENSION_CODE";
		public static final int CAR_MODEL_EXTENSION_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_EXTENSION_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "CREATE_USER_ID";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "CHANGE_DATE";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "CHANGE_USER_ID";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class V_ESR_GS_ACTION_DEF_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_ACTION_DEF";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";

		public static final String GS_KIND_FIELD_NAME = "GS_KIND";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";

		public static final String ACTION_STATE_FIELD_NAME = "ACTION_STATE";

		public static final String ACTION_START_DATE_FIELD_NAME = "ACTION_START_DATE";

		public static final String ACTION_END_DATE_FIELD_NAME = "ACTION_END_DATE";

		public static final String REPORT_GROUP_FIELD_NAME = "REPORT_GROUP";

		public static final String VALUE_CONTEXT_TYPE_FIELD_NAME = "VALUE_CONTEXT_TYPE";


	}


	public static final class V_VOLUME_PLAN_ENTITY {

		public static final String ENTITY_NAME = "V_VOLUME_PLAN";

		public static final String PLANNING_YEAR_FIELD_NAME = "PLANNING_YEAR";

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";

		public static final String INPUT_FIELD_NAME = "INPUT";

		public static final String VERSION_FIELD_NAME = "VERSION";

		public static final String MONTH_FIELD_NAME = "MONTH";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_LINE_CODE_FIELD_NAME = "CAR_LINE_CODE";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";

		public static final String TOTAL_VALUE_FIELD_NAME = "TOTAL_VALUE";


	}


	public static final class V_ESR_DWH_VOLUME_FIGURE_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_VOLUME_FIGURE";

		public static final String MONTH_FIELD_NAME = "MONTH";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";

		public static final String VALUE_FIELD_NAME = "VALUE";


	}


	public static final class V_ESR_DWH_INVOICE_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_INVOICE";

		public static final String INVOICE_NUMBER_FIELD_NAME = "INVOICE_NUMBER";

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";

		public static final String UPE_FIELD_NAME = "UPE";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String IS_CANCELED_FIELD_NAME = "IS_CANCELED";


	}


	public static final class V_ESR_DWH_ORDER_STATUS_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_ORDER_STATUS";

		public static final String MONTH_FIELD_NAME = "MONTH";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String ORDER_STATUS_FIELD_NAME = "ORDER_STATUS";

		public static final String SCHEDULED_WEEK_YEAR_FIELD_NAME = "SCHEDULED_WEEK_YEAR";

		public static final String IS_ASSIGNED_TO_DEALER_FIELD_NAME = "IS_ASSIGNED_TO_DEALER";

		public static final String IS_SOLD_FIELD_NAME = "IS_SOLD";

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";

		public static final String VALUE_FIELD_NAME = "VALUE";


	}


	public static final class V_ESR_DWH_STOCK_STATUS_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_STOCK_STATUS";

		public static final String MONTH_FIELD_NAME = "MONTH";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String STOCK_TYPE_FIELD_NAME = "STOCK_TYPE";

		public static final String IS_ASSIGNED_TO_DEALER_FIELD_NAME = "IS_ASSIGNED_TO_DEALER";

		public static final String IS_SOLD_FIELD_NAME = "IS_SOLD";

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";

		public static final String VALUE_FIELD_NAME = "VALUE";


	}


	public static final class V_ESR_GS_ATTACHMENT_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_ATTACHMENT";

		public static final String GS_ATTACHMENT_ID_FIELD_NAME = "GS_ATTACHMENT_ID";

		public static final String ATTACHMENT_NAME_FIELD_NAME = "ATTACHMENT_NAME";

		public static final String ATTACHMENT_FILENAME_FIELD_NAME = "ATTACHMENT_FILENAME";

		public static final String ATTACHMENT_COMMENT_FIELD_NAME = "ATTACHMENT_COMMENT";

		public static final String ATTACHMENT_DATA_FIELD_NAME = "ATTACHMENT_DATA";


	}


	public static final class V_ESR_GS_AD_ATTACHMENT_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_AD_ATTACHMENT";

		public static final String GS_AD_ATTACHMENT_ID_FIELD_NAME = "GS_AD_ATTACHMENT_ID";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";

		public static final String GS_ATTACHMENT_ID_FIELD_NAME = "GS_ATTACHMENT_ID";


	}


	public static final class V_ESR_GS_ACTION_CC_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_ACTION_CC";

		public static final String GS_ACTION_CC_ID_FIELD_NAME = "GS_ACTION_CC_ID";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String IS_ALLOWED_FIELD_NAME = "IS_ALLOWED";


	}


	public static final class V_ESR_DWH_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_CAR_MODEL";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";


	}


	public static final class V_CUSTOMER_CATEGORY_LEAF_ENTITY {

		public static final String ENTITY_NAME = "V_CUSTOMER_CATEGORY_LEAF";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_2_LEVEL_ID_FIELD_NAME = "CUSTOMER_CATEGORY_2_LEVEL_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";

		public static final String CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME = "CUSTOMER_CLUSTER_SORT_ORDER";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";


	}


	public static final class V_CUSTOMER_CATEGORY_2ND_LEVEL_ENTITY {

		public static final String ENTITY_NAME = "V_CUSTOMER_CATEGORY_2ND_LEVEL";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";

		public static final String CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME = "CUSTOMER_CLUSTER_SORT_ORDER";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";


	}


	public static final class V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY {

		public static final String ENTITY_NAME = "V_CUSTOMER_CATEGORY_STRUCTURE";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String IS_CCS_ACTIVE_FIELD_NAME = "IS_CCS_ACTIVE";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_ID";

		public static final String PARENT_CUSTOMER_CATEGORY_NAME_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_NAME";

		public static final String PARENT_CUSTOMER_CATEGORY_CODE_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_CODE";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";

		public static final String IS_CHANNEL_FIELD_NAME = "IS_CHANNEL";

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";

		public static final String IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME = "IS_DEMO_CAR_CUSTOMER_CATEGORY";

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";

		public static final String IS_ACTIVE_FIELD_NAME = "IS_ACTIVE";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";

		public static final String CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME = "CUSTOMER_CLUSTER_SORT_ORDER";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";

		public static final String CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_ID";

		public static final String CUSTOMER_CATEGORY_KPI_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_NAME";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_GS_CC_STRUCTURE_ENTITY {

		public static final String ENTITY_NAME = "V_GS_CC_STRUCTURE";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String IS_ACTIVE_FIELD_NAME = "IS_ACTIVE";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";

		public static final String CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME = "CUSTOMER_CLUSTER_SORT_ORDER";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";


	}


	public static final class V_PROMOTE_ACTION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_PROMOTE_ACTION_FOR_GRID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_CODE_FIELD_NAME = "PROMOTE_ACTION_CODE";

		public static final String PROMOTE_ACTION_NAME_FIELD_NAME = "PROMOTE_ACTION_NAME";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PROMOTE_ACTION_CAR_BRAND_FIELD_NAME = "PROMOTE_ACTION_CAR_BRAND";

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";

		public static final String PA_TYPE_GROUP_NAME_FIELD_NAME = "PA_TYPE_GROUP_NAME";

		public static final String PROMOTE_ACTION_TYPE_NAME_FIELD_NAME = "PROMOTE_ACTION_TYPE_NAME";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String SALES_TYPE_FIELD_NAME = "SALES_TYPE";

		public static final String CURRENT_PA_VERSION_ID_FIELD_NAME = "CURRENT_PA_VERSION_ID";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String PROMOTE_ACTION_VERSION_STATE_FIELD_NAME = "PROMOTE_ACTION_VERSION_STATE";

		public static final String PUBLISHED_VERSION_NUMBER_FIELD_NAME = "PUBLISHED_VERSION_NUMBER";

		public static final String PUBLISHED_AT_FIELD_NAME = "PUBLISHED_AT";

		public static final String CC_STRUCTURE_NAME_FIELD_NAME = "CC_STRUCTURE_NAME";

		public static final String CAR_MODEL_CODES_FIELD_NAME = "CAR_MODEL_CODES";

		public static final String CUSTOMER_CATEGORY_CODES_FIELD_NAME = "CUSTOMER_CATEGORY_CODES";

		public static final String EXTERNAL_ACTION_NAMES_FIELD_NAME = "EXTERNAL_ACTION_NAMES";

		public static final String PLANNED_AMOUNT_FIELD_NAME = "PLANNED_AMOUNT";

		public static final String ACTUAL_AMOUNT_FIELD_NAME = "ACTUAL_AMOUNT";

		public static final String PLANNED_BUDGET_FIELD_NAME = "PLANNED_BUDGET";

		public static final String ACTUAL_BUDGET_FIELD_NAME = "ACTUAL_BUDGET";

		public static final String PROGNOSIS_PLANNED_CAR_COUNT_FIELD_NAME = "PROGNOSIS_PLANNED_CAR_COUNT";

		public static final String PROGNOSIS_ACTUAL_CAR_COUNT_FIELD_NAME = "PROGNOSIS_ACTUAL_CAR_COUNT";

		public static final String PROGNOSIS_CAR_EXPLOITATION_FIELD_NAME = "PROGNOSIS_CAR_EXPLOITATION";

		public static final String PROGNOSIS_DELTA_ACTUAL_CAR_CNT_FIELD_NAME = "PROGNOSIS_DELTA_ACTUAL_CAR_CNT";

		public static final String PROGNOSIS_CAR_TRAFFIC_LIGHT_FIELD_NAME = "PROGNOSIS_CAR_TRAFFIC_LIGHT";

		public static final String PROGNOSIS_PLANNED_BUDGET_FIELD_NAME = "PROGNOSIS_PLANNED_BUDGET";

		public static final String PROGNOSIS_ACTUAL_AMOUNT_FIELD_NAME = "PROGNOSIS_ACTUAL_AMOUNT";

		public static final String PROGNOSIS_AMOUNT_EXPLOITATION_FIELD_NAME = "PROGNOSIS_AMOUNT_EXPLOITATION";

		public static final String PROGNOSIS_DELTA_ACTUAL_AMOUNT_FIELD_NAME = "PROGNOSIS_DELTA_ACTUAL_AMOUNT";

		public static final String PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_FIELD_NAME = "PROGNOSIS_AMOUNT_TRAFFIC_LIGHT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_PA_DOCUMENT_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_PA_DOCUMENT_FOR_GRID";

		public static final String PROMOTE_ACTION_DOCUMENT_ID_FIELD_NAME = "PROMOTE_ACTION_DOCUMENT_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";

		public static final String DOCUMENT_NAME_FIELD_NAME = "DOCUMENT_NAME";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";


	}


	public static final class V_RP_VOLUME_PLAN_ENTITY {

		public static final String ENTITY_NAME = "V_RP_VOLUME_PLAN";

		public static final String PLANNING_YEAR_FIELD_NAME = "PLANNING_YEAR";

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";

		public static final String INPUT_FIELD_NAME = "INPUT";

		public static final String VERSION_FIELD_NAME = "VERSION";

		public static final String MONTH_FIELD_NAME = "MONTH";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_LINE_CODE_FIELD_NAME = "CAR_LINE_CODE";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";

		public static final String SPECIAL_MODEL_PORTION_FIELD_NAME = "SPECIAL_MODEL_PORTION";

		public static final String SERIAL_MODEL_PORTION_FIELD_NAME = "SERIAL_MODEL_PORTION";

		public static final String TOTAL_VALUE_FIELD_NAME = "TOTAL_VALUE";


	}


	public static final class V_ESR_GS_APPLICATION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_GS_APPLICATION";

		public static final String GS_APPLICATION_ID_FIELD_NAME = "GS_APPLICATION_ID";

		public static final String GS_ACTION_DEF_ID_FIELD_NAME = "GS_ACTION_DEF_ID";

		public static final String APPLICATION_STATE_FIELD_NAME = "APPLICATION_STATE";

		public static final String AMOUNT_FIELD_NAME = "AMOUNT";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_EQUIPMENT_FIELD_NAME = "CAR_MODEL_EQUIPMENT";

		public static final String IS_SPECIAL_CAR_MODEL_FIELD_NAME = "IS_SPECIAL_CAR_MODEL";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String DEALER_CONTRACT_TYPE_FIELD_NAME = "DEALER_CONTRACT_TYPE";

		public static final String WHOLESALE_CONTRACT_NUMBER_FIELD_NAME = "WHOLESALE_CONTRACT_NUMBER";

		public static final String REPORT_MONTH_FIELD_NAME = "REPORT_MONTH";

		public static final String REPORT_YEAR_FIELD_NAME = "REPORT_YEAR";

		public static final String IS_INVOICED_FIELD_NAME = "IS_INVOICED";

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";


	}


	public static final class V_PA_VERSION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_PA_VERSION_FOR_GRID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_CODE_FIELD_NAME = "PROMOTE_ACTION_CODE";

		public static final String PROMOTE_ACTION_NAME_FIELD_NAME = "PROMOTE_ACTION_NAME";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PROMOTE_ACTION_TYPE_ID_FIELD_NAME = "PROMOTE_ACTION_TYPE_ID";

		public static final String PA_TYPE_GROUP_NAME_FIELD_NAME = "PA_TYPE_GROUP_NAME";

		public static final String PROMOTE_ACTION_TYPE_NAME_FIELD_NAME = "PROMOTE_ACTION_TYPE_NAME";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String SALES_TYPE_FIELD_NAME = "SALES_TYPE";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String PROMOTE_ACTION_VERSION_STATE_FIELD_NAME = "PROMOTE_ACTION_VERSION_STATE";

		public static final String CAR_MODEL_CODES_FIELD_NAME = "CAR_MODEL_CODES";

		public static final String CUSTOMER_CATEGORY_CODES_FIELD_NAME = "CUSTOMER_CATEGORY_CODES";

		public static final String EXTERNAL_ACTION_NAMES_FIELD_NAME = "EXTERNAL_ACTION_NAMES";

		public static final String PLANNED_AMOUNT_FIELD_NAME = "PLANNED_AMOUNT";

		public static final String PLANNED_BUDGET_FIELD_NAME = "PLANNED_BUDGET";

		public static final String BUDGET_SECTION_STATE_FIELD_NAME = "BUDGET_SECTION_STATE";

		public static final String BUDGET_APPROVED_BY_USER_ROLES_FIELD_NAME = "BUDGET_APPROVED_BY_USER_ROLES";

		public static final String BA_PENDING_BY_USER_ROLES_FIELD_NAME = "BA_PENDING_BY_USER_ROLES";

		public static final String TOC_SECTION_STATE_FIELD_NAME = "TOC_SECTION_STATE";

		public static final String TOC_APPROVED_BY_USER_ROLES_FIELD_NAME = "TOC_APPROVED_BY_USER_ROLES";

		public static final String TA_PENDING_BY_USER_ROLES_FIELD_NAME = "TA_PENDING_BY_USER_ROLES";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_PA_STATISTICS_ITEM_ENTITY {

		public static final String ENTITY_NAME = "V_PA_STATISTICS_ITEM";

		public static final String PA_STATISTICS_ITEM_IDENT_FIELD_NAME = "PA_STATISTICS_ITEM_IDENT";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String PROMOTE_ACTION_SECTION_ID_FIELD_NAME = "PROMOTE_ACTION_SECTION_ID";

		public static final String VALUE_LEVEL_ID_FIELD_NAME = "VALUE_LEVEL_ID";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String PLANNED_UPE_FIELD_NAME = "PLANNED_UPE";

		public static final String TOTAL_VOLUME_VALUE_FIELD_NAME = "TOTAL_VOLUME_VALUE";

		public static final String TOTAL_VOLUME_VALUE_RATE_FIELD_NAME = "TOTAL_VOLUME_VALUE_RATE";

		public static final String PLANNED_CAR_COUNT_FIELD_NAME = "PLANNED_CAR_COUNT";

		public static final String PLANNED_AMOUNT_PER_CAR_FIELD_NAME = "PLANNED_AMOUNT_PER_CAR";

		public static final String PLANNED_AMOUNT_FIELD_NAME = "PLANNED_AMOUNT";

		public static final String ACTUAL_UPE_FIELD_NAME = "ACTUAL_UPE";

		public static final String ACTUAL_VOLUME_VALUE_FIELD_NAME = "ACTUAL_VOLUME_VALUE";

		public static final String ACTUAL_CAR_COUNT_FIELD_NAME = "ACTUAL_CAR_COUNT";

		public static final String ACTUAL_AMOUNT_PER_CAR_FIELD_NAME = "ACTUAL_AMOUNT_PER_CAR";

		public static final String ACTUAL_AMOUNT_FIELD_NAME = "ACTUAL_AMOUNT";

		public static final String FORECAST_CAR_COUNT_FIELD_NAME = "FORECAST_CAR_COUNT";

		public static final String FORECAST_AMOUNT_PER_CAR_FIELD_NAME = "FORECAST_AMOUNT_PER_CAR";

		public static final String FORECAST_AMOUNT_FIELD_NAME = "FORECAST_AMOUNT";

		public static final String TOTAL_CAR_COUNT_FIELD_NAME = "TOTAL_CAR_COUNT";

		public static final String TOTAL_AMOUNT_PER_CAR_FIELD_NAME = "TOTAL_AMOUNT_PER_CAR";

		public static final String TOTAL_AMOUNT_FIELD_NAME = "TOTAL_AMOUNT";

		public static final String FWOP_PLANNED_CAR_COUNT_FIELD_NAME = "FWOP_PLANNED_CAR_COUNT";

		public static final String FWOP_FORECAST_AMOUNT_FIELD_NAME = "FWOP_FORECAST_AMOUNT";

		public static final String FWIP_PLANNED_CAR_COUNT_FIELD_NAME = "FWIP_PLANNED_CAR_COUNT";

		public static final String FWIP_ACTUAL_CAR_COUNT_FIELD_NAME = "FWIP_ACTUAL_CAR_COUNT";

		public static final String FWIP_FORECAST_AMOUNT_FIELD_NAME = "FWIP_FORECAST_AMOUNT";

		public static final String FWIP_ACTUAL_AMOUNT_FIELD_NAME = "FWIP_ACTUAL_AMOUNT";


	}


	public static final class V_EXT_INCENT_ACTION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_EXT_INCENT_ACTION_FOR_GRID";

		public static final String EXTERNAL_INCENTIVE_ACTION_ID_FIELD_NAME = "EXTERNAL_INCENTIVE_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String ACTION_CODE_FIELD_NAME = "ACTION_CODE";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String ACTION_STATE_FIELD_NAME = "ACTION_STATE";

		public static final String ACCOUNT_NAME_FIELD_NAME = "ACCOUNT_NAME";

		public static final String BUDGET_NAME_FIELD_NAME = "BUDGET_NAME";

		public static final String NEW_APPLICATION_COUNT_FIELD_NAME = "NEW_APPLICATION_COUNT";

		public static final String NEW_APPLICATION_AMOUNT_FIELD_NAME = "NEW_APPLICATION_AMOUNT";

		public static final String EXPORTED_APPLICATION_COUNT_FIELD_NAME = "EXPORTED_APPLICATION_COUNT";

		public static final String EXPORTED_APPLICATION_AMOUNT_FIELD_NAME = "EXPORTED_APPLICATION_AMOUNT";

		public static final String BOOKED_APPLICATION_COUNT_FIELD_NAME = "BOOKED_APPLICATION_COUNT";

		public static final String BOOKED_APPLICATION_AMOUNT_FIELD_NAME = "BOOKED_APPLICATION_AMOUNT";

		public static final String DECLINED_APPLICATION_COUNT_FIELD_NAME = "DECLINED_APPLICATION_COUNT";

		public static final String DECLINED_APPLICATION_AMOUNT_FIELD_NAME = "DECLINED_APPLICATION_AMOUNT";


	}


	public static final class V_EXT_BANK_ACTION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_EXT_BANK_ACTION_FOR_GRID";

		public static final String EXTERNAL_BANK_ACTION_ID_FIELD_NAME = "EXTERNAL_BANK_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME = "RESPONSIBLE_USER_ROLE_NAME";

		public static final String INVOICE_RECIPIENT_UR_NAME_FIELD_NAME = "INVOICE_RECIPIENT_UR_NAME";

		public static final String INVOICE_ISSUER_NAME_FIELD_NAME = "INVOICE_ISSUER_NAME";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CAR_COUNT_FIELD_NAME = "CAR_COUNT";

		public static final String AMOUNT_FIELD_NAME = "AMOUNT";


	}


	public static final class V_ESR_VKF_INCENTIVE_ACTION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_INCENTIVE_ACTION";

		public static final String VKF_INCENTIVE_ACTION_ID_FIELD_NAME = "VKF_INCENTIVE_ACTION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String ACTION_CODE_FIELD_NAME = "ACTION_CODE";

		public static final String ACTION_NAME_FIELD_NAME = "ACTION_NAME";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String ACTION_STATE_FIELD_NAME = "ACTION_STATE";

		public static final String ACCOUNT_NAME_FIELD_NAME = "ACCOUNT_NAME";

		public static final String BUDGET_NAME_FIELD_NAME = "BUDGET_NAME";


	}


	public static final class V_ESR_VKF_APPLICATION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_APPLICATION";

		public static final String VKF_APPLICATION_ID_FIELD_NAME = "VKF_APPLICATION_ID";

		public static final String VKF_INCENTIVE_ACTION_ID_FIELD_NAME = "VKF_INCENTIVE_ACTION_ID";

		public static final String APPLICATION_STATE_FIELD_NAME = "APPLICATION_STATE";

		public static final String AMOUNT_FIELD_NAME = "AMOUNT";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";


	}


	public static final class V_ESR_VKF_BANK_ACTION_GROUP_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_BANK_ACTION_GROUP";

		public static final String VKF_BANK_ACTION_GROUP_ID_FIELD_NAME = "VKF_BANK_ACTION_GROUP_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String ACTION_GROUP_NAME_FIELD_NAME = "ACTION_GROUP_NAME";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String PROMOTION_TYPE_NAME_FIELD_NAME = "PROMOTION_TYPE_NAME";

		public static final String RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME = "RESPONSIBLE_USER_ROLE_NAME";

		public static final String INVOICE_RECIPIENT_UR_NAME_FIELD_NAME = "INVOICE_RECIPIENT_UR_NAME";

		public static final String INVOICE_ISSUER_NAME_FIELD_NAME = "INVOICE_ISSUER_NAME";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";


	}


	public static final class V_ESR_VKF_BANK_SUBVENTION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_BANK_SUBVENTION";

		public static final String VKF_BANK_SUBVENTION_ID_FIELD_NAME = "VKF_BANK_SUBVENTION_ID";

		public static final String VKF_BANK_ACTION_GROUP_ID_FIELD_NAME = "VKF_BANK_ACTION_GROUP_ID";

		public static final String AMOUNT_FIELD_NAME = "AMOUNT";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";


	}


	public static final class V_VKF_PROMOTE_ACTION_ENTITY {

		public static final String ENTITY_NAME = "V_VKF_PROMOTE_ACTION";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_CODE_FIELD_NAME = "PROMOTE_ACTION_CODE";

		public static final String PROMOTE_ACTION_NAME_FIELD_NAME = "PROMOTE_ACTION_NAME";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PROMOTE_ACTION_CAR_BRAND_FIELD_NAME = "PROMOTE_ACTION_CAR_BRAND";

		public static final String PROMOTE_ACTION_TYPE_CODE_FIELD_NAME = "PROMOTE_ACTION_TYPE_CODE";

		public static final String PROMOTE_ACTION_TYPE_GROUP_CODE_FIELD_NAME = "PROMOTE_ACTION_TYPE_GROUP_CODE";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String PA_VERSION_NUMBER_FIELD_NAME = "PA_VERSION_NUMBER";

		public static final String PA_VERSION_CHANGED_AT_FIELD_NAME = "PA_VERSION_CHANGED_AT";

		public static final String IS_PUBLISHED_FIELD_NAME = "IS_PUBLISHED";

		public static final String PUBLISHED_VERSION_NUMBER_FIELD_NAME = "PUBLISHED_VERSION_NUMBER";

		public static final String PUBLISHED_AT_FIELD_NAME = "PUBLISHED_AT";

		public static final String RELEASED_BUDGET_VERSION_NUMBER_FIELD_NAME = "RELEASED_BUDGET_VERSION_NUMBER";

		public static final String BUDGET_RELEASED_AT_FIELD_NAME = "BUDGET_RELEASED_AT";

		public static final String RELEASED_TOC_VERSION_NUMBER_FIELD_NAME = "RELEASED_TOC_VERSION_NUMBER";

		public static final String TOC_RELEASED_AT_FIELD_NAME = "TOC_RELEASED_AT";

		public static final String TOC_DESCRIPTION_FIELD_NAME = "TOC_DESCRIPTION";

		public static final String INTERNAL_DOCUMENT_ID_FIELD_NAME = "INTERNAL_DOCUMENT_ID";

		public static final String DEALER_DOCUMENT_ID_FIELD_NAME = "DEALER_DOCUMENT_ID";

		public static final String CUSTOMER_DOCUMENT_ID_FIELD_NAME = "CUSTOMER_DOCUMENT_ID";


	}


	public static final class V_ESR_VKF_CAR_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_CAR";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String AK_DATE_FIELD_NAME = "AK_DATE";

		public static final String AE_DATE_FIELD_NAME = "AE_DATE";

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";

		public static final String UPE_FIELD_NAME = "UPE";


	}


	public static final class V_ESR_VKF_CAR_NADIN_ACTION_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_VKF_CAR_NADIN_ACTION";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String NADIN_ACTION_CODE_FIELD_NAME = "NADIN_ACTION_CODE";


	}


	public static final class V_BASELINE_BUDGET_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_BASELINE_BUDGET_FOR_GRID";

		public static final String BASELINE_BUDGET_ID_FIELD_NAME = "BASELINE_BUDGET_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String BASELINE_BUDGET_NAME_FIELD_NAME = "BASELINE_BUDGET_NAME";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_BUDGET_ANALYSIS_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_BUDGET_ANALYSIS_FOR_GRID";

		public static final String BUDGET_ANALYSIS_ID_FIELD_NAME = "BUDGET_ANALYSIS_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String BUDGET_ANALYSIS_TYPE_FIELD_NAME = "BUDGET_ANALYSIS_TYPE";

		public static final String BUDGET_ANALYSIS_NAME_FIELD_NAME = "BUDGET_ANALYSIS_NAME";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String VISIBILITY_TYPE_FIELD_NAME = "VISIBILITY_TYPE";

		public static final String CREATED_BY_USER_ID_FIELD_NAME = "CREATED_BY_USER_ID";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_TRANSPORT_PP_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_TRANSPORT_PP_FOR_GRID";

		public static final String TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_ID";

		public static final String TRANSPORT_PLANNING_PARAM_CODE_FIELD_NAME = "TRANSPORT_PLANNING_PARAM_CODE";

		public static final String TRANSSHIP_POINT_CODE_FIELD_NAME = "TRANSSHIP_POINT_CODE";

		public static final String TRANSSHIP_POINT_NAME_FIELD_NAME = "TRANSSHIP_POINT_NAME";

		public static final String CAR_MODEL_CODES_FIELD_NAME = "CAR_MODEL_CODES";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String TRANSIT_IN_DAYS_FIELD_NAME = "TRANSIT_IN_DAYS";

		public static final String TRANSSHIP_IN_DAYS_FIELD_NAME = "TRANSSHIP_IN_DAYS";

		public static final String TRANSIT_TO_DEALER_IN_DAYS_FIELD_NAME = "TRANSIT_TO_DEALER_IN_DAYS";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_IN_EFFECT_FIELD_NAME = "IS_IN_EFFECT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_STOCK_PP_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_STOCK_PP_FOR_GRID";

		public static final String STOCK_PLANNING_PARAM_ID_FIELD_NAME = "STOCK_PLANNING_PARAM_ID";

		public static final String STOCK_PLANNING_PARAM_CODE_FIELD_NAME = "STOCK_PLANNING_PARAM_CODE";

		public static final String CAR_MODEL_CODES_FIELD_NAME = "CAR_MODEL_CODES";

		public static final String CUSTOMER_CATEGORY_CODES_FIELD_NAME = "CUSTOMER_CATEGORY_CODES";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String STOCK_IN_DAYS_FIELD_NAME = "STOCK_IN_DAYS";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_IN_EFFECT_FIELD_NAME = "IS_IN_EFFECT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_CORRECTION_PP_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_CORRECTION_PP_FOR_GRID";

		public static final String CORRECTION_PLANNING_PARAM_ID_FIELD_NAME = "CORRECTION_PLANNING_PARAM_ID";

		public static final String CORRECTION_PLANNING_PARAM_CODE_FIELD_NAME = "CORRECTION_PLANNING_PARAM_CODE";

		public static final String PLANNING_PARAM_DISCRIMINATOR_FIELD_NAME = "PLANNING_PARAM_DISCRIMINATOR";

		public static final String DISCRIMINATOR_CODES_FIELD_NAME = "DISCRIMINATOR_CODES";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String PLANNING_PARAMETER_TYPE_FIELD_NAME = "PLANNING_PARAMETER_TYPE";

		public static final String CORRECTION_IN_DAYS_FIELD_NAME = "CORRECTION_IN_DAYS";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_IN_EFFECT_FIELD_NAME = "IS_IN_EFFECT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_CAR_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_CAR_FOR_GRID";

		public static final String CAR_ID_FIELD_NAME = "CAR_ID";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_LINE_CODE_FIELD_NAME = "CAR_LINE_CODE";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String CAR_LINE_GROUP_NAME_FIELD_NAME = "CAR_LINE_GROUP_NAME";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_MODEL_EXTENSION_CODE_FIELD_NAME = "CAR_MODEL_EXTENSION_CODE";

		public static final String SPECIAL_CAR_MODEL_NAME_FIELD_NAME = "SPECIAL_CAR_MODEL_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String IS_CUSTOMER_ASSIGNED_FIELD_NAME = "IS_CUSTOMER_ASSIGNED";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String CAR_STATUS_CODE_FIELD_NAME = "CAR_STATUS_CODE";

		public static final String CAR_STATUS_NAME_FIELD_NAME = "CAR_STATUS_NAME";

		public static final String CAR_NADIN_ACTION_CODES_FIELD_NAME = "CAR_NADIN_ACTION_CODES";

		public static final String ORDER_DATE_FIELD_NAME = "ORDER_DATE";

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";

		public static final String SUPPLIER_DEALER_NUMBER_FIELD_NAME = "SUPPLIER_DEALER_NUMBER";

		public static final String SELLING_DEALER_NUMBER_FIELD_NAME = "SELLING_DEALER_NUMBER";

		public static final String DELIVERY_DEALER_NUMBER_FIELD_NAME = "DELIVERY_DEALER_NUMBER";

		public static final String IS_RESERVED_BY_SEAT_FIELD_NAME = "IS_RESERVED_BY_SEAT";

		public static final String TRANSSHIP_POINT_NAME_FIELD_NAME = "TRANSSHIP_POINT_NAME";

		public static final String PRODUCTION_DATE_FIELD_NAME = "PRODUCTION_DATE";

		public static final String PRODUCTION_WEEK_FIELD_NAME = "PRODUCTION_WEEK";

		public static final String IS_PRODUCED_FIELD_NAME = "IS_PRODUCED";

		public static final String PLANNED_TP_ARRIVAL_DATE_FIELD_NAME = "PLANNED_TP_ARRIVAL_DATE";

		public static final String CALCULATED_TP_ARRIVAL_DATE_FIELD_NAME = "CALCULATED_TP_ARRIVAL_DATE";

		public static final String ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "ACTUAL_TP_ARRIVAL_DATE";

		public static final String CORR_ACTUAL_TP_ARRIVAL_DATE_FIELD_NAME = "CORR_ACTUAL_TP_ARRIVAL_DATE";

		public static final String CURRENT_TP_ARRIVAL_DATE_FIELD_NAME = "CURRENT_TP_ARRIVAL_DATE";

		public static final String PLANNED_TP_DEPARTURE_DATE_FIELD_NAME = "PLANNED_TP_DEPARTURE_DATE";

		public static final String CALCULATED_TP_DEPARTURE_DATE_FIELD_NAME = "CALCULATED_TP_DEPARTURE_DATE";

		public static final String ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME = "ACTUAL_TP_DEPARTURE_DATE";

		public static final String CORR_ACTUAL_TP_DEPARTURE_DATE_FIELD_NAME = "CORR_ACTUAL_TP_DEPARTURE_DATE";

		public static final String CURRENT_TP_DEPARTURE_DATE_FIELD_NAME = "CURRENT_TP_DEPARTURE_DATE";

		public static final String PLANNED_STOCK_ARRIVAL_DATE_FIELD_NAME = "PLANNED_STOCK_ARRIVAL_DATE";

		public static final String CALCULATED_STOCK_ARRIVAL_DATE_FIELD_NAME = "CALCULATED_STOCK_ARRIVAL_DATE";

		public static final String ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME = "ACTUAL_STOCK_ARRIVAL_DATE";

		public static final String CORR_ACTUAL_STOCK_ARRIVAL_DATE_FIELD_NAME = "CORR_ACTUAL_STOCK_ARRIVAL_DATE";

		public static final String CURRENT_STOCK_ARRIVAL_DATE_FIELD_NAME = "CURRENT_STOCK_ARRIVAL_DATE";

		public static final String PLANNED_CUST_DELIVERY_DATE_FIELD_NAME = "PLANNED_CUST_DELIVERY_DATE";

		public static final String CALCULATED_CUST_DELIVERY_DATE_FIELD_NAME = "CALCULATED_CUST_DELIVERY_DATE";

		public static final String EXPECTED_CUST_DELIVERY_DATE_FIELD_NAME = "EXPECTED_CUST_DELIVERY_DATE";

		public static final String REPORTED_CUST_DELIVERY_DATE_FIELD_NAME = "REPORTED_CUST_DELIVERY_DATE";

		public static final String ACTUAL_CUST_DELIVERY_DATE_FIELD_NAME = "ACTUAL_CUST_DELIVERY_DATE";

		public static final String CURRENT_CUST_DELIVERY_DATE_FIELD_NAME = "CURRENT_CUST_DELIVERY_DATE";


	}


	public static final class V_ESR_DWH_CAR_EQUIPMENT_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_CAR_EQUIPMENT";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String CAR_EQUIPMENT_CODE_FIELD_NAME = "CAR_EQUIPMENT_CODE";

		public static final String CAR_EQUIPMENT_NAME_FIELD_NAME = "CAR_EQUIPMENT_NAME";

		public static final String PRICE_FIELD_NAME = "PRICE";

		public static final String IS_FROM_ORDER_FIELD_NAME = "IS_FROM_ORDER";

		public static final String IS_FROM_INVOICE_FIELD_NAME = "IS_FROM_INVOICE";


	}


	public static final class V_ESR_DWH_CAR_ENTITY {

		public static final String ENTITY_NAME = "V_ESR_DWH_CAR";

		public static final String COMMISSION_NUMBER_FIELD_NAME = "COMMISSION_NUMBER";

		public static final String COMMISSION_YEAR_FIELD_NAME = "COMMISSION_YEAR";

		public static final String VIN_FIELD_NAME = "VIN";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String CAR_LINE_CODE_FIELD_NAME = "CAR_LINE_CODE";

		public static final String CAR_LINE_NAME_FIELD_NAME = "CAR_LINE_NAME";

		public static final String CAR_LINE_GROUP_NAME_FIELD_NAME = "CAR_LINE_GROUP_NAME";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_MODEL_EXTENSION_CODE_FIELD_NAME = "CAR_MODEL_EXTENSION_CODE";

		public static final String IS_SPECIAL_CAR_MODEL_FIELD_NAME = "IS_SPECIAL_CAR_MODEL";

		public static final String SPECIAL_CAR_MODEL_NAME_FIELD_NAME = "SPECIAL_CAR_MODEL_NAME";

		public static final String CAR_MODEL_YEAR_FIELD_NAME = "CAR_MODEL_YEAR";

		public static final String CAR_EQUIPMENT_LINE_CODE_FIELD_NAME = "CAR_EQUIPMENT_LINE_CODE";

		public static final String CAR_EQUIPMENT_LINE_NAME_FIELD_NAME = "CAR_EQUIPMENT_LINE_NAME";

		public static final String CAR_COLOR_CODE_FIELD_NAME = "CAR_COLOR_CODE";

		public static final String CAR_COLOR_NAME_FIELD_NAME = "CAR_COLOR_NAME";

		public static final String CAR_MOTOR_CODE_FIELD_NAME = "CAR_MOTOR_CODE";

		public static final String CAR_MOTOR_NAME_FIELD_NAME = "CAR_MOTOR_NAME";

		public static final String CAR_FUEL_TYPE_FIELD_NAME = "CAR_FUEL_TYPE";

		public static final String CAR_STATUS_CODE_FIELD_NAME = "CAR_STATUS_CODE";

		public static final String CAR_STATUS_NAME_FIELD_NAME = "CAR_STATUS_NAME";

		public static final String SELLING_CONTRACT_DATE_FIELD_NAME = "SELLING_CONTRACT_DATE";

		public static final String SELLING_CONTRACT_REPORT_DATE_FIELD_NAME = "SELLING_CONTRACT_REPORT_DATE";

		public static final String CUSTOMER_NUMBER_FIELD_NAME = "CUSTOMER_NUMBER";

		public static final String CUSTOMER_NAME_FIELD_NAME = "CUSTOMER_NAME";

		public static final String CUSTOMER_ASSIGNMENT_DATE_FIELD_NAME = "CUSTOMER_ASSIGNMENT_DATE";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String NADIN_ORDER_DEALER_NUMBER_FIELD_NAME = "NADIN_ORDER_DEALER_NUMBER";

		public static final String NADIN_ORDER_DATE_FIELD_NAME = "NADIN_ORDER_DATE";

		public static final String ORDER_DEALER_NUMBER_FIELD_NAME = "ORDER_DEALER_NUMBER";

		public static final String ORDER_DATE_FIELD_NAME = "ORDER_DATE";

		public static final String ORDER_CANCELLATION_DATE_FIELD_NAME = "ORDER_CANCELLATION_DATE";

		public static final String SUPPLIER_DEALER_NUMBER_FIELD_NAME = "SUPPLIER_DEALER_NUMBER";

		public static final String IMPORTER_INVOICE_DATE_FIELD_NAME = "IMPORTER_INVOICE_DATE";

		public static final String PRODUCTION_WEEK_FIELD_NAME = "PRODUCTION_WEEK";

		public static final String PRODUCTION_DATE_FIELD_NAME = "PRODUCTION_DATE";

		public static final String ARRIVED_TO_IMPORTER_DATE_FIELD_NAME = "ARRIVED_TO_IMPORTER_DATE";

		public static final String SHIPPED_FROM_IMPORTER_DATE_FIELD_NAME = "SHIPPED_FROM_IMPORTER_DATE";

		public static final String TRANSSHIP_POINT_CODE_FIELD_NAME = "TRANSSHIP_POINT_CODE";

		public static final String TRANSSHIP_POINT_ARRIVAL_DATE_FIELD_NAME = "TRANSSHIP_POINT_ARRIVAL_DATE";

		public static final String TRANSSHIP_POINT_DEPARTURE_DATE_FIELD_NAME = "TRANSSHIP_POINT_DEPARTURE_DATE";

		public static final String DEALER_STOCK_ARRIVAL_DATE_FIELD_NAME = "DEALER_STOCK_ARRIVAL_DATE";

		public static final String PLANNED_INVOICE_DATE_FIELD_NAME = "PLANNED_INVOICE_DATE";

		public static final String DESIRED_WEEK_DATE_FIELD_NAME = "DESIRED_WEEK_DATE";

		public static final String SCHEDULED_WEEK_DATE_FIELD_NAME = "SCHEDULED_WEEK_DATE";

		public static final String INVOICE_DEALER_NUMBER_FIELD_NAME = "INVOICE_DEALER_NUMBER";

		public static final String INVOICE_NUMBER_FIELD_NAME = "INVOICE_NUMBER";

		public static final String INVOICE_TYPE_FIELD_NAME = "INVOICE_TYPE";

		public static final String INVOICE_DATE_FIELD_NAME = "INVOICE_DATE";

		public static final String INVOICE_DUE_DATE_FIELD_NAME = "INVOICE_DUE_DATE";

		public static final String AE_DATE_FIELD_NAME = "AE_DATE";

		public static final String CAR_MODEL_PRICE_FIELD_NAME = "CAR_MODEL_PRICE";

		public static final String CAR_COLOR_PRICE_FIELD_NAME = "CAR_COLOR_PRICE";

		public static final String UPE_FIELD_NAME = "UPE";

		public static final String HEP_FIELD_NAME = "HEP";

		public static final String GHS_FIELD_NAME = "GHS";

		public static final String GHS_PERCENTAGE_FIELD_NAME = "GHS_PERCENTAGE";

		public static final String ZHS_FIELD_NAME = "ZHS";

		public static final String ZHS_PERCENTAGE_FIELD_NAME = "ZHS_PERCENTAGE";

		public static final String DEALER_PORTION_FIELD_NAME = "DEALER_PORTION";

		public static final String DEALER_PORTION_PERCENTAGE_FIELD_NAME = "DEALER_PORTION_PERCENTAGE";

		public static final String SERVICE_FLAT_RATE_FIELD_NAME = "SERVICE_FLAT_RATE";

		public static final String SCRAPPING_FLAT_RATE_FIELD_NAME = "SCRAPPING_FLAT_RATE";

		public static final String VAT_RATE_FIELD_NAME = "VAT_RATE";

		public static final String VAT_FIELD_NAME = "VAT";

		public static final String NADIN_EXPECTED_CUST_DELIV_DATE_FIELD_NAME = "NADIN_EXPECTED_CUST_DELIV_DATE";

		public static final String NADIN_REPORTED_CUST_DELIV_DATE_FIELD_NAME = "NADIN_REPORTED_CUST_DELIV_DATE";

		public static final String NADIN_CUSTOMER_DELIVERY_DATE_FIELD_NAME = "NADIN_CUSTOMER_DELIVERY_DATE";

		public static final String AK_DATE_FIELD_NAME = "AK_DATE";

		public static final String CUST_DELIVERY_DEALER_NUMBER_FIELD_NAME = "CUST_DELIVERY_DEALER_NUMBER";

		public static final String NADIN_FIRST_REGISTRATION_DATE_FIELD_NAME = "NADIN_FIRST_REGISTRATION_DATE";

		public static final String FR_DEALER_NUMBER_FIELD_NAME = "FR_DEALER_NUMBER";

		public static final String LICENSE_PLATE_FIELD_NAME = "LICENSE_PLATE";

		public static final String CURRENT_DEALER_NUMBER_FIELD_NAME = "CURRENT_DEALER_NUMBER";

		public static final String DEALER_NUMBER_FIELD_NAME = "DEALER_NUMBER";

		public static final String IS_DATA_CONSISTENT_FIELD_NAME = "IS_DATA_CONSISTENT";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_TOC_TEXT_BLOCK_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_TOC_TEXT_BLOCK_FOR_GRID";

		public static final String TOC_TEXT_BLOCK_ID_FIELD_NAME = "TOC_TEXT_BLOCK_ID";

		public static final String TOC_TEXT_BLOCK_CODE_FIELD_NAME = "TOC_TEXT_BLOCK_CODE";

		public static final String CATEGORY_NAME_FIELD_NAME = "CATEGORY_NAME";

		public static final String KEYWORD_FIELD_NAME = "KEYWORD";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_USED_FIELD_NAME = "IS_USED";

		public static final String IS_FOR_INTERNAL_FIELD_NAME = "IS_FOR_INTERNAL";

		public static final String IS_FOR_DEALER_FIELD_NAME = "IS_FOR_DEALER";

		public static final String IS_FOR_CUSTOMER_FIELD_NAME = "IS_FOR_CUSTOMER";

		public static final String FORMATTED_TEXT_FIELD_NAME = "FORMATTED_TEXT";

		public static final String PLAIN_TEXT_FIELD_NAME = "PLAIN_TEXT";

		public static final String IS_IMPORTANT_FIELD_NAME = "IS_IMPORTANT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_VKF_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "V_VKF_DOCUMENT";

		public static final String DOCUMENT_ID_FIELD_NAME = "DOCUMENT_ID";

		public static final String FILE_NAME_FIELD_NAME = "FILE_NAME";

		public static final String BINARY_DATA_FIELD_NAME = "BINARY_DATA";

		public static final String IS_COMPRESSED_FIELD_NAME = "IS_COMPRESSED";


	}


	public static final class V_VKF_TEXT_BLOCK_ENTITY {

		public static final String ENTITY_NAME = "V_VKF_TEXT_BLOCK";

		public static final String TEXT_BLOCK_ID_FIELD_NAME = "TEXT_BLOCK_ID";

		public static final String TEXT_BLOCK_CODE_FIELD_NAME = "TEXT_BLOCK_CODE";

		public static final String TEXT_BLOCK_CATEGORY_ID_FIELD_NAME = "TEXT_BLOCK_CATEGORY_ID";

		public static final String KEYWORD_FIELD_NAME = "KEYWORD";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_FOR_INTERNAL_FIELD_NAME = "IS_FOR_INTERNAL";

		public static final String IS_FOR_DEALER_FIELD_NAME = "IS_FOR_DEALER";

		public static final String IS_FOR_CUSTOMER_FIELD_NAME = "IS_FOR_CUSTOMER";

		public static final String PLAIN_TEXT_FIELD_NAME = "PLAIN_TEXT";

		public static final String FORMATTED_TEXT_FIELD_NAME = "FORMATTED_TEXT";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_VKF_PA_TEXT_BLOCK_ENTITY {

		public static final String ENTITY_NAME = "V_VKF_PA_TEXT_BLOCK";

		public static final String PROMOTE_ACTION_TEXT_BLOCK_ID_FIELD_NAME = "PROMOTE_ACTION_TEXT_BLOCK_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String TEXT_BLOCK_ID_FIELD_NAME = "TEXT_BLOCK_ID";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";


	}


	public static final class V_VKF_TEXT_BLOCK_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "V_VKF_TEXT_BLOCK_CATEGORY";

		public static final String TEXT_BLOCK_CATEGORY_ID_FIELD_NAME = "TEXT_BLOCK_CATEGORY_ID";

		public static final String CATEGORY_CODE_FIELD_NAME = "CATEGORY_CODE";

		public static final String CATEGORY_NAME_FIELD_NAME = "CATEGORY_NAME";

		public static final String OKAPI_CATEGORY_NAME_FIELD_NAME = "OKAPI_CATEGORY_NAME";


	}


	public static final class V_CAR_MODEL_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_CAR_MODEL_FOR_GRID";

		public static final String CAR_MODEL_ID_FIELD_NAME = "CAR_MODEL_ID";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "CAR_MODEL_CODE";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "CAR_MODEL_NAME";

		public static final String CAR_BRAND_FIELD_NAME = "CAR_BRAND";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_USED_FIELD_NAME = "IS_USED";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_CAR_MODEL_SET_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_CAR_MODEL_SET_FOR_GRID";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "CAR_MODEL_SET_ID";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PLANNING_INSTRUMENT_TYPE_FIELD_NAME = "PLANNING_INSTRUMENT_TYPE";

		public static final String DATA_SOURCE_TYPE_FIELD_NAME = "DATA_SOURCE_TYPE";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String IS_USED_FIELD_NAME = "IS_USED";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_CC_STRUCTURE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_CC_STRUCTURE_FOR_GRID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String CC_STRUCTURE_CODE_FIELD_NAME = "CC_STRUCTURE_CODE";

		public static final String CC_STRUCTURE_NAME_FIELD_NAME = "CC_STRUCTURE_NAME";

		public static final String CC_STRUCTURE_VERSION_FIELD_NAME = "CC_STRUCTURE_VERSION";

		public static final String STATE_FIELD_NAME = "STATE";

		public static final String ACTIVE_FIELD_NAME = "ACTIVE";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";


	}


	public static final class V_CC_STRUCTURE_TRN_ENTITY {

		public static final String ENTITY_NAME = "V_CC_STRUCTURE_TRN";

		public static final String CC_STRUCTURE_ITEM_TRN_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_TRN_ID";

		public static final String CC_STRUCTURE_ITEM_ID_FIELD_NAME = "CC_STRUCTURE_ITEM_ID";

		public static final String TRANSACTION_ID_FIELD_NAME = "TRANSACTION_ID";

		public static final String CC_STRUCTURE_ID_FIELD_NAME = "CC_STRUCTURE_ID";

		public static final String IS_CCS_ACTIVE_FIELD_NAME = "IS_CCS_ACTIVE";

		public static final String CREATE_DATE_FIELD_NAME = "CREATE_DATE";

		public static final String CUSTOMER_CATEGORY_ID_FIELD_NAME = "CUSTOMER_CATEGORY_ID";

		public static final String CUSTOMER_CATEGORY_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_NAME";

		public static final String CUSTOMER_CATEGORY_CODE_FIELD_NAME = "CUSTOMER_CATEGORY_CODE";

		public static final String PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_ID";

		public static final String PARENT_CUSTOMER_CATEGORY_NAME_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_NAME";

		public static final String PARENT_CUSTOMER_CATEGORY_CODE_FIELD_NAME = "PARENT_CUSTOMER_CATEGORY_CODE";

		public static final String DESCRIPTION_FIELD_NAME = "DESCRIPTION";

		public static final String IS_CHANNEL_FIELD_NAME = "IS_CHANNEL";

		public static final String IS_INTERNAL_FIELD_NAME = "IS_INTERNAL";

		public static final String IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME = "IS_DEMO_CAR_CUSTOMER_CATEGORY";

		public static final String INCENTIVE_TYPE_FIELD_NAME = "INCENTIVE_TYPE";

		public static final String IS_ACTIVE_FIELD_NAME = "IS_ACTIVE";

		public static final String VALID_SINCE_FIELD_NAME = "VALID_SINCE";

		public static final String VALID_UNTIL_FIELD_NAME = "VALID_UNTIL";

		public static final String CUSTOMER_CLUSTER_ID_FIELD_NAME = "CUSTOMER_CLUSTER_ID";

		public static final String CUSTOMER_CLUSTER_CODE_FIELD_NAME = "CUSTOMER_CLUSTER_CODE";

		public static final String CUSTOMER_CLUSTER_NAME_FIELD_NAME = "CUSTOMER_CLUSTER_NAME";

		public static final String CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME = "CUSTOMER_CLUSTER_SORT_ORDER";

		public static final String PROCESSING_TYPE_CODE_FIELD_NAME = "PROCESSING_TYPE_CODE";

		public static final String PROCESSING_TYPE_NAME_FIELD_NAME = "PROCESSING_TYPE_NAME";

		public static final String CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_ID";

		public static final String CUSTOMER_CATEGORY_KPI_NAME_FIELD_NAME = "CUSTOMER_CATEGORY_KPI_NAME";

		public static final String SORT_ORDER_FIELD_NAME = "SORT_ORDER";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "CREATED_BY_USER_NAME";

		public static final String CREATED_AT_FIELD_NAME = "CREATED_AT";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "CHANGED_BY_USER_NAME";

		public static final String CHANGED_AT_FIELD_NAME = "CHANGED_AT";

		public static final String IS_DELETED_FIELD_NAME = "IS_DELETED";


	}


	public static final class V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "V_TOC_TEXT_BLOCK_PA_FOR_GRID";

		public static final String PA_TOC_TEXT_BLOCK_ID_FIELD_NAME = "PA_TOC_TEXT_BLOCK_ID";

		public static final String TOC_TEXT_BLOCK_ID_FIELD_NAME = "TOC_TEXT_BLOCK_ID";

		public static final String PROMOTE_ACTION_VERSION_ID_FIELD_NAME = "PROMOTE_ACTION_VERSION_ID";

		public static final String PROMOTE_ACTION_ID_FIELD_NAME = "PROMOTE_ACTION_ID";

		public static final String PROMOTE_ACTION_CODE_FIELD_NAME = "PROMOTE_ACTION_CODE";

		public static final String PROMOTE_ACTION_NAME_FIELD_NAME = "PROMOTE_ACTION_NAME";

		public static final String YEAR_FIELD_NAME = "YEAR";

		public static final String PROMOTE_ACTION_VERSION_STATE_FIELD_NAME = "PROMOTE_ACTION_VERSION_STATE";

		public static final String VERSION_NUMBER_FIELD_NAME = "VERSION_NUMBER";


	}

	/* ** END OF GENERATED CODE ** */

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
