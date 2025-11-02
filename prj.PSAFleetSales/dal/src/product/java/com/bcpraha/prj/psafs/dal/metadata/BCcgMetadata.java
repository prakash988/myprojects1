package com.bcpraha.prj.psafs.dal.metadata;

/**
 * <p>
 * Title: {@link BCcgMetadata}
 * </p>
 * <p>
 * Description: Metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision$
 */

public final class BCcgMetadata {

	public static final String SCHEMA_VERSION = "1.3.8.3";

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
		public static final int PASSWORD_LENGTH = 100;
		public static final boolean PASSWORD_NULLABLE = false;

		public static final String PASSWORD_ENCRYPTION_TYPE_FIELD_NAME = "password_encryption_type";
		public static final int PASSWORD_ENCRYPTION_TYPE_LENGTH = 1;
		public static final boolean PASSWORD_ENCRYPTION_TYPE_NULLABLE = false;

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String VISIBLE_FIELD_NAME = "visible";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CONTACT_DOCUMENTATION_MAX_DAYS_FIELD_NAME = "contact_documentation_max_days";
		public static final boolean CONTACT_DOCUMENTATION_MAX_DAYS_NULLABLE = true;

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

	public static final class LSY_MANDANT_ENTITY {

		public static final String ENTITY_NAME = "lsy_mandant";

		public static final String SEQUENCE_NAME = "s_lsy_mandant";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String MANDANT_CODE_FIELD_NAME = "mandant_code";
		public static final int MANDANT_CODE_LENGTH = 30;
		public static final boolean MANDANT_CODE_NULLABLE = false;

		public static final String MANDANT_NAME_FIELD_NAME = "mandant_name";
		public static final int MANDANT_NAME_LENGTH = 50;
		public static final boolean MANDANT_NAME_NULLABLE = false;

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

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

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

		public static final String RRDI_NUMBER_FIELD_NAME = "rrdi_number";
		public static final int RRDI_NUMBER_LENGTH = 10;
		public static final boolean RRDI_NUMBER_NULLABLE = false;

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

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

		public static final String DEALER_STATUS_ID_FIELD_NAME = "dealer_status_id";
		public static final boolean DEALER_STATUS_ID_NULLABLE = false;
		public static final String DEALER_STATUS_ID_ROOT_PRIMARY_KEY = "lsy_dealer_status.dealer_status_id";

		public static final String SALES_AREA_ID_FIELD_NAME = "sales_area_id";
		public static final boolean SALES_AREA_ID_NULLABLE = true;
		public static final String SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String PREFERRED_SALES_AREA_ID_FIELD_NAME = "preferred_sales_area_id";
		public static final boolean PREFERRED_SALES_AREA_ID_NULLABLE = true;
		public static final String PREFERRED_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String KAM_SALES_AREA_ID_FIELD_NAME = "kam_sales_area_id";
		public static final boolean KAM_SALES_AREA_ID_NULLABLE = true;
		public static final String KAM_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String PREFERRED_KAM_SALES_AREA_ID_FIELD_NAME = "preferred_kam_sales_area_id";
		public static final boolean PREFERRED_KAM_SALES_AREA_ID_NULLABLE = true;
		public static final String PREFERRED_KAM_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String USED_CAR_DEALER_TYPE_ID_FIELD_NAME = "used_car_dealer_type_id";
		public static final boolean USED_CAR_DEALER_TYPE_ID_NULLABLE = true;
		public static final String USED_CAR_DEALER_TYPE_ID_ROOT_PRIMARY_KEY = "lsy_used_car_dealer_type.used_car_dealer_type_id";

		public static final String MAIN_DEALER_ID_FIELD_NAME = "main_dealer_id";
		public static final boolean MAIN_DEALER_ID_NULLABLE = true;
		public static final String MAIN_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String BROKER_FOR_DEALER_ID_FIELD_NAME = "broker_for_dealer_id";
		public static final boolean BROKER_FOR_DEALER_ID_NULLABLE = true;
		public static final String BROKER_FOR_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String IS_MANDANT_DEALER_FIELD_NAME = "is_mandant_dealer";
		public static final boolean IS_MANDANT_DEALER_NULLABLE = false;

		public static final String IS_OWNED_BY_MANDANT_FIELD_NAME = "is_owned_by_mandant";
		public static final boolean IS_OWNED_BY_MANDANT_NULLABLE = false;

		public static final String SALES_CONTRACT_FIELD_NAME = "sales_contract";
		public static final boolean SALES_CONTRACT_NULLABLE = false;

		public static final String SERVICE_CONTRACT_FIELD_NAME = "service_contract";
		public static final boolean SERVICE_CONTRACT_NULLABLE = false;

		public static final String SPARE_PARTS_SALES_CONTRACT_FIELD_NAME = "spare_parts_sales_contract";
		public static final boolean SPARE_PARTS_SALES_CONTRACT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALES_AREA_ENTITY {

		public static final String ENTITY_NAME = "lsy_sales_area";

		public static final String SEQUENCE_NAME = "s_lsy_sales_area";

		public static final String SALES_AREA_ID_FIELD_NAME = "sales_area_id";
		public static final boolean SALES_AREA_ID_NULLABLE = false;
		public static final String SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String REGION_ID_FIELD_NAME = "region_id";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "lsy_region.region_id";

		public static final String SALES_AREA_CODE_FIELD_NAME = "sales_area_code";
		public static final int SALES_AREA_CODE_LENGTH = 30;
		public static final boolean SALES_AREA_CODE_NULLABLE = false;

		public static final String SALES_AREA_NAME_FIELD_NAME = "sales_area_name";
		public static final int SALES_AREA_NAME_LENGTH = 50;
		public static final boolean SALES_AREA_NAME_NULLABLE = false;

		public static final String IS_KAM_SALES_AREA_FIELD_NAME = "is_kam_sales_area";
		public static final boolean IS_KAM_SALES_AREA_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_USER_SALES_AREA_ENTITY {

		public static final String ENTITY_NAME = "dsy_user_sales_area";

		public static final String SEQUENCE_NAME = "s_dsy_user_sales_area";

		public static final String USER_SALES_AREA_ID_FIELD_NAME = "user_sales_area_id";
		public static final boolean USER_SALES_AREA_ID_NULLABLE = false;
		public static final String USER_SALES_AREA_ID_ROOT_PRIMARY_KEY = "dsy_user_sales_area.user_sales_area_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String SALES_AREA_ID_FIELD_NAME = "sales_area_id";
		public static final boolean SALES_AREA_ID_NULLABLE = false;
		public static final String SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String RESPONSIBILITY_TYPE_FIELD_NAME = "responsibility_type";
		public static final int RESPONSIBILITY_TYPE_LENGTH = 1;
		public static final boolean RESPONSIBILITY_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_PERSON_ENTITY {

		public static final String ENTITY_NAME = "dsy_dealer_person";

		public static final String SEQUENCE_NAME = "s_dsy_dealer_person";

		public static final String DEALER_PERSON_ID_FIELD_NAME = "dealer_person_id";
		public static final boolean DEALER_PERSON_ID_NULLABLE = false;
		public static final String DEALER_PERSON_ID_ROOT_PRIMARY_KEY = "dsy_dealer_person.dealer_person_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String SSO_USER_ID_FIELD_NAME = "sso_user_id";
		public static final boolean SSO_USER_ID_NULLABLE = true;
		public static final String SSO_USER_ID_ROOT_PRIMARY_KEY = "esy_sso_user.sso_user_id";

		public static final String SALUTATION_ID_FIELD_NAME = "salutation_id";
		public static final boolean SALUTATION_ID_NULLABLE = true;
		public static final String SALUTATION_ID_ROOT_PRIMARY_KEY = "lsy_salutation.salutation_id";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String MOBILE_FIELD_NAME = "mobile";
		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final String JOB_ID_FIELD_NAME = "job_id";
		public static final boolean JOB_ID_NULLABLE = true;
		public static final String JOB_ID_ROOT_PRIMARY_KEY = "lsy_job.job_id";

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

	public static final class DTA_TASK_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "dta_task_history";

		public static final String SEQUENCE_NAME = "s_dta_task_history";

		public static final String TASK_HISTORY_ID_FIELD_NAME = "task_history_id";
		public static final boolean TASK_HISTORY_ID_NULLABLE = false;
		public static final String TASK_HISTORY_ID_ROOT_PRIMARY_KEY = "dta_task_history.task_history_id";

		public static final String TASK_ID_FIELD_NAME = "task_id";
		public static final boolean TASK_ID_NULLABLE = false;
		public static final String TASK_ID_ROOT_PRIMARY_KEY = "dta_task.task_id";

		public static final String DEADLINE_FIELD_NAME = "deadline";
		public static final boolean DEADLINE_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String STATE_CHANGED_BY_FIELD_NAME = "state_changed_by";
		public static final boolean STATE_CHANGED_BY_NULLABLE = false;
		public static final String STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String STATE_CHANGED_AT_FIELD_NAME = "state_changed_at";
		public static final boolean STATE_CHANGED_AT_NULLABLE = false;

		public static final String RESPONSIBLE_USER_ID_FIELD_NAME = "responsible_user_id";
		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = true;
		public static final String RESPONSIBLE_USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String COMMENT_FIELD_NAME = "comment";
		public static final boolean COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LTA_TASK_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "lta_task_category";

		public static final String SEQUENCE_NAME = "s_lta_task_category";

		public static final String TASK_CATEGORY_ID_FIELD_NAME = "task_category_id";
		public static final boolean TASK_CATEGORY_ID_NULLABLE = false;
		public static final String TASK_CATEGORY_ID_ROOT_PRIMARY_KEY = "lta_task_category.task_category_id";

		public static final String TASK_CATEGORY_NAME_FIELD_NAME = "task_category_name";
		public static final int TASK_CATEGORY_NAME_LENGTH = 50;
		public static final boolean TASK_CATEGORY_NAME_NULLABLE = false;

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DTA_TASK_ENTITY {

		public static final String ENTITY_NAME = "dta_task";

		public static final String SEQUENCE_NAME = "s_dta_task";

		public static final String TASK_ID_FIELD_NAME = "task_id";
		public static final boolean TASK_ID_NULLABLE = false;
		public static final String TASK_ID_ROOT_PRIMARY_KEY = "dta_task.task_id";

		public static final String LAST_TASK_HISTORY_ID_FIELD_NAME = "last_task_history_id";
		public static final boolean LAST_TASK_HISTORY_ID_NULLABLE = true;
		public static final String LAST_TASK_HISTORY_ID_ROOT_PRIMARY_KEY = "dta_task_history.task_history_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = true;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String TASK_CATEGORY_ID_FIELD_NAME = "task_category_id";
		public static final boolean TASK_CATEGORY_ID_NULLABLE = false;
		public static final String TASK_CATEGORY_ID_ROOT_PRIMARY_KEY = "lta_task_category.task_category_id";

		public static final String SERIAL_ACTION_ID_FIELD_NAME = "serial_action_id";
		public static final boolean SERIAL_ACTION_ID_NULLABLE = true;
		public static final String SERIAL_ACTION_ID_ROOT_PRIMARY_KEY = "dsc_serial_action.serial_action_id";

		public static final String TASK_CREATED_BY_FIELD_NAME = "task_created_by";
		public static final boolean TASK_CREATED_BY_NULLABLE = false;
		public static final String TASK_CREATED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String TASK_CREATED_AT_FIELD_NAME = "task_created_at";
		public static final boolean TASK_CREATED_AT_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = false;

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

	public static final class DTA_TASK_DOCUMENT_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "dta_task_document_history";

		public static final String SEQUENCE_NAME = "s_dta_task_document_history";

		public static final String TASK_DOCUMENT_HISTORY_ID_FIELD_NAME = "task_document_history_id";
		public static final boolean TASK_DOCUMENT_HISTORY_ID_NULLABLE = false;
		public static final String TASK_DOCUMENT_HISTORY_ID_ROOT_PRIMARY_KEY = "dta_task_document_history.task_document_history_id";

		public static final String TASK_HISTORY_ID_FIELD_NAME = "task_history_id";
		public static final boolean TASK_HISTORY_ID_NULLABLE = false;
		public static final String TASK_HISTORY_ID_ROOT_PRIMARY_KEY = "dta_task_history.task_history_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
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

	public static final class DCO_CONTACT_ENTITY {

		public static final String ENTITY_NAME = "dco_contact";

		public static final String SEQUENCE_NAME = "s_dco_contact";

		public static final String CONTACT_ID_FIELD_NAME = "contact_id";
		public static final boolean CONTACT_ID_NULLABLE = false;
		public static final String CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = true;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = true;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String CONTACT_STATE_FIELD_NAME = "contact_state";
		public static final int CONTACT_STATE_LENGTH = 1;
		public static final boolean CONTACT_STATE_NULLABLE = false;

		public static final String CONTACT_TYPE_FIELD_NAME = "contact_type";
		public static final int CONTACT_TYPE_LENGTH = 1;
		public static final boolean CONTACT_TYPE_NULLABLE = false;

		public static final String CONTACT_CATEGORY_ID_FIELD_NAME = "contact_category_id";
		public static final boolean CONTACT_CATEGORY_ID_NULLABLE = false;
		public static final String CONTACT_CATEGORY_ID_ROOT_PRIMARY_KEY = "dco_contact_category.contact_category_id";

		public static final String CONTACT_START_DATE_FIELD_NAME = "contact_start_date";
		public static final boolean CONTACT_START_DATE_NULLABLE = false;

		public static final String CONTACT_END_DATE_FIELD_NAME = "contact_end_date";
		public static final boolean CONTACT_END_DATE_NULLABLE = true;

		public static final String CONTACT_CREATED_BY_FIELD_NAME = "contact_created_by";
		public static final boolean CONTACT_CREATED_BY_NULLABLE = false;
		public static final String CONTACT_CREATED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CONTACT_CREATED_AT_FIELD_NAME = "contact_created_at";
		public static final boolean CONTACT_CREATED_AT_NULLABLE = false;

		public static final String RESPONSIBLE_USER_ID_FIELD_NAME = "responsible_user_id";
		public static final boolean RESPONSIBLE_USER_ID_NULLABLE = false;
		public static final String RESPONSIBLE_USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String IS_CONFIDENTIAL_FIELD_NAME = "is_confidential";
		public static final boolean IS_CONFIDENTIAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PARTICIPANT_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_participant";

		public static final String SEQUENCE_NAME = "s_dco_contact_participant";

		public static final String CONTACT_PARTICIPANT_ID_FIELD_NAME = "contact_participant_id";
		public static final boolean CONTACT_PARTICIPANT_ID_NULLABLE = false;
		public static final String CONTACT_PARTICIPANT_ID_ROOT_PRIMARY_KEY = "dco_contact_participant.contact_participant_id";

		public static final String CONTACT_ID_FIELD_NAME = "contact_id";
		public static final boolean CONTACT_ID_NULLABLE = false;
		public static final String CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String DEALER_PERSON_ID_FIELD_NAME = "dealer_person_id";
		public static final boolean DEALER_PERSON_ID_NULLABLE = true;
		public static final String DEALER_PERSON_ID_ROOT_PRIMARY_KEY = "dsy_dealer_person.dealer_person_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = true;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String CONTACT_PERSON_ID_FIELD_NAME = "contact_person_id";
		public static final boolean CONTACT_PERSON_ID_NULLABLE = true;
		public static final String CONTACT_PERSON_ID_ROOT_PRIMARY_KEY = "dco_contact_person.contact_person_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_NEWS_ENTITY {

		public static final String ENTITY_NAME = "dsy_news";

		public static final String SEQUENCE_NAME = "s_dsy_news";

		public static final String NEWS_ID_FIELD_NAME = "news_id";
		public static final boolean NEWS_ID_NULLABLE = false;
		public static final String NEWS_ID_ROOT_PRIMARY_KEY = "dsy_news.news_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String TITLE_FIELD_NAME = "title";
		public static final int TITLE_LENGTH = 100;
		public static final boolean TITLE_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_NEWS_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "dsy_news_document";

		public static final String SEQUENCE_NAME = "s_dsy_news_document";

		public static final String NEWS_DOCUMENT_ID_FIELD_NAME = "news_document_id";
		public static final boolean NEWS_DOCUMENT_ID_NULLABLE = false;
		public static final String NEWS_DOCUMENT_ID_ROOT_PRIMARY_KEY = "dsy_news_document.news_document_id";

		public static final String NEWS_ID_FIELD_NAME = "news_id";
		public static final boolean NEWS_ID_NULLABLE = false;
		public static final String NEWS_ID_ROOT_PRIMARY_KEY = "dsy_news.news_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = false;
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

	public static final class DSY_NEWS_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "dsy_news_user_role";

		public static final String SEQUENCE_NAME = "s_dsy_news_user_role";

		public static final String NEWS_USER_ROLE_ID_FIELD_NAME = "news_user_role_id";
		public static final boolean NEWS_USER_ROLE_ID_NULLABLE = false;
		public static final String NEWS_USER_ROLE_ID_ROOT_PRIMARY_KEY = "dsy_news_user_role.news_user_role_id";

		public static final String NEWS_ID_FIELD_NAME = "news_id";
		public static final boolean NEWS_ID_NULLABLE = false;
		public static final String NEWS_ID_ROOT_PRIMARY_KEY = "dsy_news.news_id";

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

	public static final class DSY_SYSTEM_CONFIGURATION_ENTITY {

		public static final String ENTITY_NAME = "dsy_system_configuration";

		public static final String SEQUENCE_NAME = "s_dsy_system_configuration";

		public static final String SYSTEM_CONFIGURATION_ID_FIELD_NAME = "system_configuration_id";
		public static final boolean SYSTEM_CONFIGURATION_ID_NULLABLE = false;
		public static final String SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY = "dsy_system_configuration.system_configuration_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_FIELD_NAME = "new_customer_contract_minimal_customer_total_vehicle_count";
		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE = false;

		public static final String NEW_CUSTOMER_CONTRACT_MINIMAL_CONTRACT_TOTAL_VEHICLE_COUNT_FIELD_NAME = "new_customer_contract_minimal_contract_total_vehicle_count";
		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CONTRACT_TOTAL_VEHICLE_COUNT_NULLABLE = false;

		public static final String USAGE_OF_EXPIRED_CUSTOMER_CONTRACT_IN_DAYS_FIELD_NAME = "usage_of_expired_customer_contract_in_days";
		public static final boolean USAGE_OF_EXPIRED_CUSTOMER_CONTRACT_IN_DAYS_NULLABLE = false;

		public static final String OPT_IN_EMAIL_RESPONSE_IN_DAYS_FIELD_NAME = "opt_in_email_response_in_days";
		public static final boolean OPT_IN_EMAIL_RESPONSE_IN_DAYS_NULLABLE = false;

		public static final String MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_IN_DAYS_FIELD_NAME = "max_diff_between_application_and_sales_contract_date_in_days";
		public static final boolean MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_IN_DAYS_NULLABLE = false;

		public static final String MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_WARNING_FIELD_NAME = "max_diff_between_application_and_sales_contract_date_warning";
		public static final boolean MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_WARNING_NULLABLE = false;

		public static final String MAX_DIFF_BETWEEN_NEW_APPLICATION_AND_MISSING_EXTERNAL_CAR_IN_DAYS_FIELD_NAME = "max_diff_between_new_application_and_missing_external_car_in_days";
		public static final boolean MAX_DIFF_BETWEEN_NEW_APPLICATION_AND_MISSING_EXTERNAL_CAR_IN_DAYS_NULLABLE = false;

		public static final String MIN_DIFF_BETWEEN_EXTERNAL_CAR_FIRST_REGISTRATION_DATE_AND_APPLICATION_EXPORT_IN_DAYS_FIELD_NAME = "min_diff_between_external_car_first_registration_date_and_application_export_in_days";
		public static final boolean MIN_DIFF_BETWEEN_EXTERNAL_CAR_FIRST_REGISTRATION_DATE_AND_APPLICATION_EXPORT_IN_DAYS_NULLABLE = false;

		public static final String MAX_APPLICATION_SALES_CONTRACT_DATE_FIELD_NAME = "max_application_sales_contract_date";
		public static final boolean MAX_APPLICATION_SALES_CONTRACT_DATE_NULLABLE = true;

		public static final String ADVERTISING_SUBSIDY_EXPORT_SINCE_FIELD_NAME = "advertising_subsidy_export_since";
		public static final boolean ADVERTISING_SUBSIDY_EXPORT_SINCE_NULLABLE = false;

		public static final String PROFLEETS_CONTRACT_EXPORT_SINCE_FIELD_NAME = "profleets_contract_export_since";
		public static final boolean PROFLEETS_CONTRACT_EXPORT_SINCE_NULLABLE = false;

		public static final String PROFLEETS_APPLICATION_EXPORT_SINCE_FIELD_NAME = "profleets_application_export_since";
		public static final boolean PROFLEETS_APPLICATION_EXPORT_SINCE_NULLABLE = false;

		public static final String PROFLEETS_CONTRACT_EXPORT_UNTIL_FIELD_NAME = "profleets_contract_export_until";
		public static final boolean PROFLEETS_CONTRACT_EXPORT_UNTIL_NULLABLE = true;

		public static final String PROFLEETS_APPLICATION_EXPORT_UNTIL_FIELD_NAME = "profleets_application_export_until";
		public static final boolean PROFLEETS_APPLICATION_EXPORT_UNTIL_NULLABLE = true;

		public static final String CUSTOMER_CONTRACT_PERIOD_SPLIT_REQUIRED_SINCE_FIELD_NAME = "customer_contract_period_split_required_since";
		public static final boolean CUSTOMER_CONTRACT_PERIOD_SPLIT_REQUIRED_SINCE_NULLABLE = false;

		public static final String LAST_DIALOG_IMPORT_AT_FIELD_NAME = "last_dialog_import_at";
		public static final boolean LAST_DIALOG_IMPORT_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_document";

		public static final String SEQUENCE_NAME = "s_dco_contact_document";

		public static final String CONTACT_DOCUMENT_ID_FIELD_NAME = "contact_document_id";
		public static final boolean CONTACT_DOCUMENT_ID_NULLABLE = false;
		public static final String CONTACT_DOCUMENT_ID_ROOT_PRIMARY_KEY = "dco_contact_document.contact_document_id";

		public static final String CONTACT_ID_FIELD_NAME = "contact_id";
		public static final boolean CONTACT_ID_NULLABLE = false;
		public static final String CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String KEYWORD_FIELD_NAME = "keyword";
		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PROTOCOL_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_protocol";

		public static final String SEQUENCE_NAME = "s_dco_contact_protocol";

		public static final String CONTACT_PROTOCOL_ID_FIELD_NAME = "contact_protocol_id";
		public static final boolean CONTACT_PROTOCOL_ID_NULLABLE = false;
		public static final String CONTACT_PROTOCOL_ID_ROOT_PRIMARY_KEY = "dco_contact_protocol.contact_protocol_id";

		public static final String CONTACT_ID_FIELD_NAME = "contact_id";
		public static final boolean CONTACT_ID_NULLABLE = false;
		public static final String CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String KEYWORD_FIELD_NAME = "keyword";
		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String DECISION_FIELD_NAME = "decision";
		public static final int DECISION_LENGTH = 500;
		public static final boolean DECISION_NULLABLE = true;

		public static final String RESPONSIBILITY_FIELD_NAME = "responsibility";
		public static final int RESPONSIBILITY_LENGTH = 500;
		public static final boolean RESPONSIBILITY_NULLABLE = true;

		public static final String DEADLINE_FIELD_NAME = "deadline";
		public static final int DEADLINE_LENGTH = 500;
		public static final boolean DEADLINE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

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

	public static final class LSY_DEALER_STATUS_ENTITY {

		public static final String ENTITY_NAME = "lsy_dealer_status";

		public static final String SEQUENCE_NAME = "s_lsy_dealer_status";

		public static final String DEALER_STATUS_ID_FIELD_NAME = "dealer_status_id";
		public static final boolean DEALER_STATUS_ID_NULLABLE = false;
		public static final String DEALER_STATUS_ID_ROOT_PRIMARY_KEY = "lsy_dealer_status.dealer_status_id";

		public static final String STATUS_CODE_FIELD_NAME = "status_code";
		public static final int STATUS_CODE_LENGTH = 30;
		public static final boolean STATUS_CODE_NULLABLE = false;

		public static final String STATUS_NAME_FIELD_NAME = "status_name";
		public static final int STATUS_NAME_LENGTH = 50;
		public static final boolean STATUS_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_SALUTATION_ENTITY {

		public static final String ENTITY_NAME = "lsy_salutation";

		public static final String SEQUENCE_NAME = "s_lsy_salutation";

		public static final String SALUTATION_ID_FIELD_NAME = "salutation_id";
		public static final boolean SALUTATION_ID_NULLABLE = false;
		public static final String SALUTATION_ID_ROOT_PRIMARY_KEY = "lsy_salutation.salutation_id";

		public static final String SALUTATION_CODE_FIELD_NAME = "salutation_code";
		public static final int SALUTATION_CODE_LENGTH = 30;
		public static final boolean SALUTATION_CODE_NULLABLE = false;

		public static final String SALUTATION_NAME_FIELD_NAME = "salutation_name";
		public static final int SALUTATION_NAME_LENGTH = 50;
		public static final boolean SALUTATION_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_USED_CAR_DEALER_TYPE_ENTITY {

		public static final String ENTITY_NAME = "lsy_used_car_dealer_type";

		public static final String SEQUENCE_NAME = "s_lsy_used_car_dealer_type";

		public static final String USED_CAR_DEALER_TYPE_ID_FIELD_NAME = "used_car_dealer_type_id";
		public static final boolean USED_CAR_DEALER_TYPE_ID_NULLABLE = false;
		public static final String USED_CAR_DEALER_TYPE_ID_ROOT_PRIMARY_KEY = "lsy_used_car_dealer_type.used_car_dealer_type_id";

		public static final String USED_CAR_DEALER_TYPE_CODE_FIELD_NAME = "used_car_dealer_type_code";
		public static final int USED_CAR_DEALER_TYPE_CODE_LENGTH = 30;
		public static final boolean USED_CAR_DEALER_TYPE_CODE_NULLABLE = false;

		public static final String USED_CAR_DEALER_TYPE_NAME_FIELD_NAME = "used_car_dealer_type_name";
		public static final int USED_CAR_DEALER_TYPE_NAME_LENGTH = 50;
		public static final boolean USED_CAR_DEALER_TYPE_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer";

		public static final String SEQUENCE_NAME = "s_dcu_customer";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String RESPONSIBLE_DEALER_PERSON_ID_FIELD_NAME = "responsible_dealer_person_id";
		public static final boolean RESPONSIBLE_DEALER_PERSON_ID_NULLABLE = true;
		public static final String RESPONSIBLE_DEALER_PERSON_ID_ROOT_PRIMARY_KEY = "dsy_dealer_person.dealer_person_id";

		public static final String KAM_SALES_AREA_ID_FIELD_NAME = "kam_sales_area_id";
		public static final boolean KAM_SALES_AREA_ID_NULLABLE = true;
		public static final String KAM_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String PREFERRED_KAM_SALES_AREA_ID_FIELD_NAME = "preferred_kam_sales_area_id";
		public static final boolean PREFERRED_KAM_SALES_AREA_ID_NULLABLE = true;
		public static final String PREFERRED_KAM_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";
		public static final int BUSINESS_CUSTOMER_NUMBER_LENGTH = 10;
		public static final boolean BUSINESS_CUSTOMER_NUMBER_NULLABLE = true;

		public static final String CUSTOMER_NATIONAL_IDENT_FIELD_NAME = "customer_national_ident";
		public static final int CUSTOMER_NATIONAL_IDENT_LENGTH = 30;
		public static final boolean CUSTOMER_NATIONAL_IDENT_NULLABLE = true;

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";
		public static final int CUSTOMER_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_NULLABLE = false;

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

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String NO_EMAIL_REASON_FIELD_NAME = "no_email_reason";
		public static final int NO_EMAIL_REASON_LENGTH = 1;
		public static final boolean NO_EMAIL_REASON_NULLABLE = true;

		public static final String EMAIL_SUPPORT_TYPE_FIELD_NAME = "email_support_type";
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = true;

		public static final String EMAIL_CHANGED_BY_FIELD_NAME = "email_changed_by";
		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;
		public static final String EMAIL_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String EMAIL_CHANGED_AT_FIELD_NAME = "email_changed_at";
		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final String WWW_FIELD_NAME = "www";
		public static final int WWW_LENGTH = 200;
		public static final boolean WWW_NULLABLE = true;

		public static final String IS_NEW_CUSTOMER_FIELD_NAME = "is_new_customer";
		public static final boolean IS_NEW_CUSTOMER_NULLABLE = false;

		public static final String CUSTOMER_BROKER_IDENT_FIELD_NAME = "customer_broker_ident";
		public static final int CUSTOMER_BROKER_IDENT_LENGTH = 30;
		public static final boolean CUSTOMER_BROKER_IDENT_NULLABLE = true;

		public static final String CUSTOMER_TYPE_FIELD_NAME = "customer_type";
		public static final int CUSTOMER_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_TYPE_NULLABLE = false;

		public static final String CUSTOMER_BUY_PHASE_STATE_FIELD_NAME = "customer_buy_phase_state";
		public static final int CUSTOMER_BUY_PHASE_STATE_LENGTH = 1;
		public static final boolean CUSTOMER_BUY_PHASE_STATE_NULLABLE = false;

		public static final String CUSTOMER_CARE_TYPE_FIELD_NAME = "customer_care_type";
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;

		public static final String CUSTOMER_CLASSIFICATION_ID_FIELD_NAME = "customer_classification_id";
		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = true;
		public static final String CUSTOMER_CLASSIFICATION_ID_ROOT_PRIMARY_KEY = "lcu_customer_classification.customer_classification_id";

		public static final String CUSTOMER_ORIGIN_ID_FIELD_NAME = "customer_origin_id";
		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = true;
		public static final String CUSTOMER_ORIGIN_ID_ROOT_PRIMARY_KEY = "lcu_customer_origin.customer_origin_id";

		public static final String CUSTOMER_BRANCH_ID_FIELD_NAME = "customer_branch_id";
		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = true;
		public static final String CUSTOMER_BRANCH_ID_ROOT_PRIMARY_KEY = "lcu_customer_branch.customer_branch_id";

		public static final String EMPLOYEE_COUNT_FIELD_NAME = "employee_count";
		public static final boolean EMPLOYEE_COUNT_NULLABLE = true;

		public static final String MASTER_CUSTOMER_ID_FIELD_NAME = "master_customer_id";
		public static final boolean MASTER_CUSTOMER_ID_NULLABLE = true;
		public static final String MASTER_CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_FIELD_NAME = "external_slave_customer_document_id";
		public static final boolean EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_NULLABLE = true;
		public static final String EXTERNAL_SLAVE_CUSTOMER_DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String CUSTOMER_DEALER_ACCESS_TYPE_FIELD_NAME = "customer_dealer_access_type";
		public static final int CUSTOMER_DEALER_ACCESS_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_DEALER_ACCESS_TYPE_NULLABLE = true;

		public static final String PRIVATE_VEHICLE_LIFETIME_FIELD_NAME = "private_vehicle_lifetime";
		public static final boolean PRIVATE_VEHICLE_LIFETIME_NULLABLE = true;

		public static final String ANNUAL_PRIVATE_VEHICLE_MILEAGE_FIELD_NAME = "annual_private_vehicle_mileage";
		public static final boolean ANNUAL_PRIVATE_VEHICLE_MILEAGE_NULLABLE = true;

		public static final String COMMERCIAL_VEHICLE_LIFETIME_FIELD_NAME = "commercial_vehicle_lifetime";
		public static final boolean COMMERCIAL_VEHICLE_LIFETIME_NULLABLE = true;

		public static final String ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_FIELD_NAME = "annual_commercial_vehicle_mileage";
		public static final boolean ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_NULLABLE = true;

		public static final String VEHICLE_ANNUAL_DEMAND_FIELD_NAME = "vehicle_annual_demand";
		public static final boolean VEHICLE_ANNUAL_DEMAND_NULLABLE = true;

		public static final String VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_FIELD_NAME = "vehicle_annual_demand_for_mandant";
		public static final boolean VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_NULLABLE = true;

		public static final String FINANCING_TYPE_ID_FIELD_NAME = "financing_type_id";
		public static final boolean FINANCING_TYPE_ID_NULLABLE = true;
		public static final String FINANCING_TYPE_ID_ROOT_PRIMARY_KEY = "lsy_financing_type.financing_type_id";

		public static final String FINANCING_PROVIDER_ID_FIELD_NAME = "financing_provider_id";
		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = true;
		public static final String FINANCING_PROVIDER_ID_ROOT_PRIMARY_KEY = "lsy_financing_provider.financing_provider_id";

		public static final String FINANCING_PROVIDER_NAME_FIELD_NAME = "financing_provider_name";
		public static final int FINANCING_PROVIDER_NAME_LENGTH = 100;
		public static final boolean FINANCING_PROVIDER_NAME_NULLABLE = true;

		public static final String CUSTOMER_ADDRESS_CHANGED_BY_FIELD_NAME = "customer_address_changed_by";
		public static final boolean CUSTOMER_ADDRESS_CHANGED_BY_NULLABLE = true;
		public static final String CUSTOMER_ADDRESS_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CUSTOMER_ADDRESS_CHANGED_AT_FIELD_NAME = "customer_address_changed_at";
		public static final boolean CUSTOMER_ADDRESS_CHANGED_AT_NULLABLE = true;

		public static final String CUSTOMER_PROFILE_CHANGED_BY_FIELD_NAME = "customer_profile_changed_by";
		public static final boolean CUSTOMER_PROFILE_CHANGED_BY_NULLABLE = true;
		public static final String CUSTOMER_PROFILE_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CUSTOMER_PROFILE_CHANGED_AT_FIELD_NAME = "customer_profile_changed_at";
		public static final boolean CUSTOMER_PROFILE_CHANGED_AT_NULLABLE = true;

		public static final String VEHICLE_PROFILE_CHANGED_BY_FIELD_NAME = "vehicle_profile_changed_by";
		public static final boolean VEHICLE_PROFILE_CHANGED_BY_NULLABLE = true;
		public static final String VEHICLE_PROFILE_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String VEHICLE_PROFILE_CHANGED_AT_FIELD_NAME = "vehicle_profile_changed_at";
		public static final boolean VEHICLE_PROFILE_CHANGED_AT_NULLABLE = true;

		public static final String LAST_CONTRACT_ID_FIELD_NAME = "last_contract_id";
		public static final boolean LAST_CONTRACT_ID_NULLABLE = true;
		public static final String LAST_CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String MAX_CUSTOMER_USERS_FIELD_NAME = "max_customer_users";
		public static final boolean MAX_CUSTOMER_USERS_NULLABLE = true;

		public static final String NEXT_EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME = "next_employee_certificate_number";
		public static final boolean NEXT_EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_JOB_ENTITY {

		public static final String ENTITY_NAME = "lsy_job";

		public static final String SEQUENCE_NAME = "s_lsy_job";

		public static final String JOB_ID_FIELD_NAME = "job_id";
		public static final boolean JOB_ID_NULLABLE = false;
		public static final String JOB_ID_ROOT_PRIMARY_KEY = "lsy_job.job_id";

		public static final String JOB_CODE_FIELD_NAME = "job_code";
		public static final int JOB_CODE_LENGTH = 30;
		public static final boolean JOB_CODE_NULLABLE = false;

		public static final String JOB_NAME_FIELD_NAME = "job_name";
		public static final int JOB_NAME_LENGTH = 50;
		public static final boolean JOB_NAME_NULLABLE = false;

		public static final String IS_DEALER_JOB_FIELD_NAME = "is_dealer_job";
		public static final boolean IS_DEALER_JOB_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_person";

		public static final String SEQUENCE_NAME = "s_dcu_customer_person";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String SALUTATION_ID_FIELD_NAME = "salutation_id";
		public static final boolean SALUTATION_ID_NULLABLE = true;
		public static final String SALUTATION_ID_ROOT_PRIMARY_KEY = "lsy_salutation.salutation_id";

		public static final String JOB_NAME_FIELD_NAME = "job_name";
		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final String TITLE_FIELD_NAME = "title";
		public static final int TITLE_LENGTH = 50;
		public static final boolean TITLE_NULLABLE = true;

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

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

		public static final String BIRTHDAY_FIELD_NAME = "birthday";
		public static final boolean BIRTHDAY_NULLABLE = true;

		public static final String BUSINESS_PHONE_FIELD_NAME = "business_phone";
		public static final int BUSINESS_PHONE_LENGTH = 20;
		public static final boolean BUSINESS_PHONE_NULLABLE = true;

		public static final String PRIVATE_PHONE_FIELD_NAME = "private_phone";
		public static final int PRIVATE_PHONE_LENGTH = 20;
		public static final boolean PRIVATE_PHONE_NULLABLE = true;

		public static final String MOBILE_FIELD_NAME = "mobile";
		public static final int MOBILE_LENGTH = 20;
		public static final boolean MOBILE_NULLABLE = true;

		public static final String FAX_FIELD_NAME = "fax";
		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String NO_EMAIL_REASON_FIELD_NAME = "no_email_reason";
		public static final int NO_EMAIL_REASON_LENGTH = 1;
		public static final boolean NO_EMAIL_REASON_NULLABLE = true;

		public static final String EMAIL_SUPPORT_TYPE_FIELD_NAME = "email_support_type";
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = true;

		public static final String EMAIL_CHANGED_BY_FIELD_NAME = "email_changed_by";
		public static final boolean EMAIL_CHANGED_BY_NULLABLE = true;
		public static final String EMAIL_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String EMAIL_CHANGED_AT_FIELD_NAME = "email_changed_at";
		public static final boolean EMAIL_CHANGED_AT_NULLABLE = true;

		public static final String LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_FIELD_NAME = "last_consent_to_personal_data_processing_id";
		public static final boolean LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE = true;
		public static final String LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_ROOT_PRIMARY_KEY = "dcu_consent_to_personal_data_processing.consent_to_personal_data_processing_id";

		public static final String IS_MAIN_FIELD_NAME = "is_main";
		public static final boolean IS_MAIN_NULLABLE = false;

		public static final String IS_DRIVER_FIELD_NAME = "is_driver";
		public static final boolean IS_DRIVER_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String COMMENT_FIELD_NAME = "comment";
		public static final boolean COMMENT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_MANDANT_GROUP_ENTITY {

		public static final String ENTITY_NAME = "dsy_dealer_mandant_group";

		public static final String SEQUENCE_NAME = "s_dsy_dealer_mandant_group";

		public static final String DEALER_MANDANT_GROUP_ID_FIELD_NAME = "dealer_mandant_group_id";
		public static final boolean DEALER_MANDANT_GROUP_ID_NULLABLE = false;
		public static final String DEALER_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY = "dsy_dealer_mandant_group.dealer_mandant_group_id";

		public static final String PEUGEOT_DEALER_ID_FIELD_NAME = "peugeot_dealer_id";
		public static final boolean PEUGEOT_DEALER_ID_NULLABLE = false;
		public static final String PEUGEOT_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String CITROEN_DEALER_ID_FIELD_NAME = "citroen_dealer_id";
		public static final boolean CITROEN_DEALER_ID_NULLABLE = false;
		public static final String CITROEN_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String DS_DEALER_ID_FIELD_NAME = "ds_dealer_id";
		public static final boolean DS_DEALER_ID_NULLABLE = true;
		public static final String DS_DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_ORIGIN_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_origin";

		public static final String SEQUENCE_NAME = "s_lcu_customer_origin";

		public static final String CUSTOMER_ORIGIN_ID_FIELD_NAME = "customer_origin_id";
		public static final boolean CUSTOMER_ORIGIN_ID_NULLABLE = false;
		public static final String CUSTOMER_ORIGIN_ID_ROOT_PRIMARY_KEY = "lcu_customer_origin.customer_origin_id";

		public static final String CUSTOMER_ORIGIN_GROUP_ID_FIELD_NAME = "customer_origin_group_id";
		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_ORIGIN_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_origin_group.customer_origin_group_id";

		public static final String CUSTOMER_ORIGIN_CODE_FIELD_NAME = "customer_origin_code";
		public static final int CUSTOMER_ORIGIN_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_ORIGIN_CODE_NULLABLE = false;

		public static final String CUSTOMER_ORIGIN_NAME_FIELD_NAME = "customer_origin_name";
		public static final int CUSTOMER_ORIGIN_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_ORIGIN_NAME_NULLABLE = false;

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

	public static final class LCU_CUSTOMER_ORIGIN_GROUP_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_origin_group";

		public static final String SEQUENCE_NAME = "s_lcu_customer_origin_group";

		public static final String CUSTOMER_ORIGIN_GROUP_ID_FIELD_NAME = "customer_origin_group_id";
		public static final boolean CUSTOMER_ORIGIN_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_ORIGIN_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_origin_group.customer_origin_group_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_ORIGIN_GROUP_CODE_FIELD_NAME = "customer_origin_group_code";
		public static final int CUSTOMER_ORIGIN_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_ORIGIN_GROUP_CODE_NULLABLE = false;

		public static final String CUSTOMER_ORIGIN_GROUP_NAME_FIELD_NAME = "customer_origin_group_name";
		public static final int CUSTOMER_ORIGIN_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_ORIGIN_GROUP_NAME_NULLABLE = false;

		public static final String IS_DEALER_GROUP_FIELD_NAME = "is_dealer_group";
		public static final boolean IS_DEALER_GROUP_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_document";

		public static final String SEQUENCE_NAME = "s_dcu_customer_document";

		public static final String CUSTOMER_DOCUMENT_ID_FIELD_NAME = "customer_document_id";
		public static final boolean CUSTOMER_DOCUMENT_ID_NULLABLE = false;
		public static final String CUSTOMER_DOCUMENT_ID_ROOT_PRIMARY_KEY = "dcu_customer_document.customer_document_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String KEYWORD_FIELD_NAME = "keyword";
		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String IS_INTERNAL_FIELD_NAME = "is_internal";
		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_INTEREST_GROUP_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_interest_group";

		public static final String SEQUENCE_NAME = "s_lcu_customer_interest_group";

		public static final String CUSTOMER_INTEREST_GROUP_ID_FIELD_NAME = "customer_interest_group_id";
		public static final boolean CUSTOMER_INTEREST_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_INTEREST_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_interest_group.customer_interest_group_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_INTEREST_GROUP_CODE_FIELD_NAME = "customer_interest_group_code";
		public static final int CUSTOMER_INTEREST_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_INTEREST_GROUP_CODE_NULLABLE = false;

		public static final String CUSTOMER_INTEREST_GROUP_NAME_FIELD_NAME = "customer_interest_group_name";
		public static final int CUSTOMER_INTEREST_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_INTEREST_GROUP_NAME_NULLABLE = false;

		public static final String CUSTOMER_INTEREST_TYPE_FIELD_NAME = "customer_interest_type";
		public static final int CUSTOMER_INTEREST_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_INTEREST_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_INTEREST_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_interest";

		public static final String SEQUENCE_NAME = "s_lcu_customer_interest";

		public static final String CUSTOMER_INTEREST_ID_FIELD_NAME = "customer_interest_id";
		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;
		public static final String CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY = "lcu_customer_interest.customer_interest_id";

		public static final String CUSTOMER_INTEREST_GROUP_ID_FIELD_NAME = "customer_interest_group_id";
		public static final boolean CUSTOMER_INTEREST_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_INTEREST_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_interest_group.customer_interest_group_id";

		public static final String CUSTOMER_INTEREST_CODE_FIELD_NAME = "customer_interest_code";
		public static final int CUSTOMER_INTEREST_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_INTEREST_CODE_NULLABLE = false;

		public static final String CUSTOMER_INTEREST_NAME_FIELD_NAME = "customer_interest_name";
		public static final int CUSTOMER_INTEREST_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_INTEREST_NAME_NULLABLE = false;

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

	public static final class DCU_CUSTOMER_PERSON_INTEREST_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_person_interest";

		public static final String SEQUENCE_NAME = "s_dcu_customer_person_interest";

		public static final String CUSTOMER_PERSON_INTEREST_ID_FIELD_NAME = "customer_person_interest_id";
		public static final boolean CUSTOMER_PERSON_INTEREST_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_INTEREST_ID_ROOT_PRIMARY_KEY = "dcu_customer_person_interest.customer_person_interest_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String CUSTOMER_INTEREST_ID_FIELD_NAME = "customer_interest_id";
		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;
		public static final String CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY = "lcu_customer_interest.customer_interest_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY {

		public static final String ENTITY_NAME = "dcu_consent_to_personal_data_processing";

		public static final String SEQUENCE_NAME = "s_dcu_consent_to_personal_data_processing";

		public static final String CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_FIELD_NAME = "consent_to_personal_data_processing_id";
		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE = false;
		public static final String CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_ROOT_PRIMARY_KEY = "dcu_consent_to_personal_data_processing.consent_to_personal_data_processing_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String CONSENT_GIVEN_FIELD_NAME = "consent_given";
		public static final boolean CONSENT_GIVEN_NULLABLE = true;

		public static final String CONSENT_CHANGED_BY_FIELD_NAME = "consent_changed_by";
		public static final boolean CONSENT_CHANGED_BY_NULLABLE = false;
		public static final String CONSENT_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CONSENT_CHANGED_AT_FIELD_NAME = "consent_changed_at";
		public static final boolean CONSENT_CHANGED_AT_NULLABLE = false;

		public static final String PHONE_NOT_ALLOWED_FIELD_NAME = "phone_not_allowed";
		public static final boolean PHONE_NOT_ALLOWED_NULLABLE = false;

		public static final String MOBILE_NOT_ALLOWED_FIELD_NAME = "mobile_not_allowed";
		public static final boolean MOBILE_NOT_ALLOWED_NULLABLE = false;

		public static final String POST_NOT_ALLOWED_FIELD_NAME = "post_not_allowed";
		public static final boolean POST_NOT_ALLOWED_NULLABLE = false;

		public static final String EMAIL_NOT_ALLOWED_FIELD_NAME = "email_not_allowed";
		public static final boolean EMAIL_NOT_ALLOWED_NULLABLE = false;

		public static final String UNDELIVERABLE_ADDRESS_FIELD_NAME = "undeliverable_address";
		public static final boolean UNDELIVERABLE_ADDRESS_NULLABLE = false;

		public static final String MARKET_RESEARCH_NOT_ALLOWED_FIELD_NAME = "market_research_not_allowed";
		public static final boolean MARKET_RESEARCH_NOT_ALLOWED_NULLABLE = false;

		public static final String INCORRECT_ADDRESS_FIELD_NAME = "incorrect_address";
		public static final boolean INCORRECT_ADDRESS_NULLABLE = false;

		public static final String CUSTOMER_PERSON_DECEASED_FIELD_NAME = "customer_person_deceased";
		public static final boolean CUSTOMER_PERSON_DECEASED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_CATEGORY_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_category";

		public static final String SEQUENCE_NAME = "s_dco_contact_category";

		public static final String CONTACT_CATEGORY_ID_FIELD_NAME = "contact_category_id";
		public static final boolean CONTACT_CATEGORY_ID_NULLABLE = false;
		public static final String CONTACT_CATEGORY_ID_ROOT_PRIMARY_KEY = "dco_contact_category.contact_category_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CONTACT_CATEGORY_CODE_FIELD_NAME = "contact_category_code";
		public static final int CONTACT_CATEGORY_CODE_LENGTH = 30;
		public static final boolean CONTACT_CATEGORY_CODE_NULLABLE = false;

		public static final String CONTACT_CATEGORY_NAME_FIELD_NAME = "contact_category_name";
		public static final int CONTACT_CATEGORY_NAME_LENGTH = 50;
		public static final boolean CONTACT_CATEGORY_NAME_NULLABLE = false;

		public static final String IS_DEALER_CATEGORY_FIELD_NAME = "is_dealer_category";
		public static final boolean IS_DEALER_CATEGORY_NULLABLE = false;

		public static final String IS_CUSTOMER_CATEGORY_FIELD_NAME = "is_customer_category";
		public static final boolean IS_CUSTOMER_CATEGORY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_DEALER_DOCUMENT_ENTITY {

		public static final String ENTITY_NAME = "dsy_dealer_document";

		public static final String SEQUENCE_NAME = "s_dsy_dealer_document";

		public static final String DEALER_DOCUMENT_ID_FIELD_NAME = "dealer_document_id";
		public static final boolean DEALER_DOCUMENT_ID_NULLABLE = false;
		public static final String DEALER_DOCUMENT_ID_ROOT_PRIMARY_KEY = "dsy_dealer_document.dealer_document_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String KEYWORD_FIELD_NAME = "keyword";
		public static final int KEYWORD_LENGTH = 100;
		public static final boolean KEYWORD_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_MANDANT_GROUP_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_mandant_group";

		public static final String SEQUENCE_NAME = "s_dcu_customer_mandant_group";

		public static final String CUSTOMER_MANDANT_GROUP_ID_FIELD_NAME = "customer_mandant_group_id";
		public static final boolean CUSTOMER_MANDANT_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY = "dcu_customer_mandant_group.customer_mandant_group_id";

		public static final String PEUGEOT_CUSTOMER_ID_FIELD_NAME = "peugeot_customer_id";
		public static final boolean PEUGEOT_CUSTOMER_ID_NULLABLE = false;
		public static final String PEUGEOT_CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String CITROEN_CUSTOMER_ID_FIELD_NAME = "citroen_customer_id";
		public static final boolean CITROEN_CUSTOMER_ID_NULLABLE = false;
		public static final String CITROEN_CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DS_CUSTOMER_ID_FIELD_NAME = "ds_customer_id";
		public static final boolean DS_CUSTOMER_ID_NULLABLE = true;
		public static final String DS_CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_CLASSIFICATION_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_classification";

		public static final String SEQUENCE_NAME = "s_lcu_customer_classification";

		public static final String CUSTOMER_CLASSIFICATION_ID_FIELD_NAME = "customer_classification_id";
		public static final boolean CUSTOMER_CLASSIFICATION_ID_NULLABLE = false;
		public static final String CUSTOMER_CLASSIFICATION_ID_ROOT_PRIMARY_KEY = "lcu_customer_classification.customer_classification_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_CLASSIFICATION_CODE_FIELD_NAME = "customer_classification_code";
		public static final int CUSTOMER_CLASSIFICATION_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_CLASSIFICATION_CODE_NULLABLE = false;

		public static final String CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME = "customer_classification_name";
		public static final int CUSTOMER_CLASSIFICATION_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_CLASSIFICATION_NAME_NULLABLE = false;

		public static final String CUSTOMER_CARE_TYPE_FIELD_NAME = "customer_care_type";
		public static final int CUSTOMER_CARE_TYPE_LENGTH = 1;
		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_MANDANT_GROUP_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_mandant_group";

		public static final String SEQUENCE_NAME = "s_dco_contact_mandant_group";

		public static final String CONTACT_MANDANT_GROUP_ID_FIELD_NAME = "contact_mandant_group_id";
		public static final boolean CONTACT_MANDANT_GROUP_ID_NULLABLE = false;
		public static final String CONTACT_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY = "dco_contact_mandant_group.contact_mandant_group_id";

		public static final String PEUGEOT_CONTACT_ID_FIELD_NAME = "peugeot_contact_id";
		public static final boolean PEUGEOT_CONTACT_ID_NULLABLE = false;
		public static final String PEUGEOT_CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String CITROEN_CONTACT_ID_FIELD_NAME = "citroen_contact_id";
		public static final boolean CITROEN_CONTACT_ID_NULLABLE = false;
		public static final String CITROEN_CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String DS_CONTACT_ID_FIELD_NAME = "ds_contact_id";
		public static final boolean DS_CONTACT_ID_NULLABLE = true;
		public static final String DS_CONTACT_ID_ROOT_PRIMARY_KEY = "dco_contact.contact_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract";

		public static final String SEQUENCE_NAME = "s_dcu_contract";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";
		public static final boolean CONTRACT_ID_NULLABLE = false;
		public static final String CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String LAST_CONTRACT_HISTORY_ID_FIELD_NAME = "last_contract_history_id";
		public static final boolean LAST_CONTRACT_HISTORY_ID_NULLABLE = true;
		public static final String LAST_CONTRACT_HISTORY_ID_ROOT_PRIMARY_KEY = "dcu_contract_history.contract_history_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String FOLLOW_UP_CONTRACT_ID_FIELD_NAME = "follow_up_contract_id";
		public static final boolean FOLLOW_UP_CONTRACT_ID_NULLABLE = true;
		public static final String FOLLOW_UP_CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String CERTIFICATE_SUBSIDIARIES_FIELD_NAME = "certificate_subsidiaries";
		public static final boolean CERTIFICATE_SUBSIDIARIES_NULLABLE = false;

		public static final String CERTIFICATE_EMPLOYEE_FIELD_NAME = "certificate_employee";
		public static final boolean CERTIFICATE_EMPLOYEE_NULLABLE = false;

		public static final String APPENDIX_A_FIELD_NAME = "appendix_a";
		public static final boolean APPENDIX_A_NULLABLE = false;

		public static final String COMMENT_FIELD_NAME = "comment";
		public static final boolean COMMENT_NULLABLE = true;

		public static final String INTERNAL_COMMENT_FIELD_NAME = "internal_comment";
		public static final boolean INTERNAL_COMMENT_NULLABLE = true;

		public static final String ADVERTISING_SUBSIDY_FIELD_NAME = "advertising_subsidy";
		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final String DEALER_NUMBER_FOR_CUSTOMER_FIELD_NAME = "dealer_number_for_customer";
		public static final int DEALER_NUMBER_FOR_CUSTOMER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_FOR_CUSTOMER_NULLABLE = true;

		public static final String ADVERTISING_SUBSIDY_TYPE_FIELD_NAME = "advertising_subsidy_type";
		public static final int ADVERTISING_SUBSIDY_TYPE_LENGTH = 1;
		public static final boolean ADVERTISING_SUBSIDY_TYPE_NULLABLE = true;

		public static final String GLOBAL_ADVERTISING_SUBSIDY_FIELD_NAME = "global_advertising_subsidy";
		public static final boolean GLOBAL_ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final String MAX_EMPLOYEE_CERTIFICATES_FIELD_NAME = "max_employee_certificates";
		public static final boolean MAX_EMPLOYEE_CERTIFICATES_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_type";

		public static final String SEQUENCE_NAME = "s_lcu_contract_type";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

		public static final String CONTRACT_TYPE_GROUP_ID_FIELD_NAME = "contract_type_group_id";
		public static final boolean CONTRACT_TYPE_GROUP_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_contract_type_group.contract_type_group_id";

		public static final String CONTRACT_TYPE_CODE_FIELD_NAME = "contract_type_code";
		public static final int CONTRACT_TYPE_CODE_LENGTH = 30;
		public static final boolean CONTRACT_TYPE_CODE_NULLABLE = false;

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";
		public static final int CONTRACT_TYPE_NAME_LENGTH = 50;
		public static final boolean CONTRACT_TYPE_NAME_NULLABLE = false;

		public static final String CONTRACT_USAGE_TYPE_FIELD_NAME = "contract_usage_type";
		public static final int CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CONTRACT_USAGE_TYPE_NULLABLE = false;

		public static final String CONTRACT_BONUS_TYPE_FIELD_NAME = "contract_bonus_type";
		public static final int CONTRACT_BONUS_TYPE_LENGTH = 1;
		public static final boolean CONTRACT_BONUS_TYPE_NULLABLE = false;

		public static final String FOR_MANDANT_CUSTOMER_FIELD_NAME = "for_mandant_customer";
		public static final boolean FOR_MANDANT_CUSTOMER_NULLABLE = false;

		public static final String FOR_NON_MANDANT_CUSTOMER_FIELD_NAME = "for_non_mandant_customer";
		public static final boolean FOR_NON_MANDANT_CUSTOMER_NULLABLE = false;

		public static final String ACTION_CODE_SUPPORTED_FIELD_NAME = "action_code_supported";
		public static final boolean ACTION_CODE_SUPPORTED_NULLABLE = false;

		public static final String ACTION_BONUS_SUPPORTED_FIELD_NAME = "action_bonus_supported";
		public static final boolean ACTION_BONUS_SUPPORTED_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_FIELD_NAME = "is_not_used_car_models_allowed_per_default";
		public static final boolean IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_NULLABLE = false;

		public static final String IS_CAR_COUNT_REQUIRED_PER_DEFAULT_FIELD_NAME = "is_car_count_required_per_default";
		public static final boolean IS_CAR_COUNT_REQUIRED_PER_DEFAULT_NULLABLE = false;

		public static final String IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_FIELD_NAME = "is_default_discount_recommended_per_default";
		public static final boolean IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_NULLABLE = false;

		public static final String IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_FIELD_NAME = "is_same_dealer_number_for_customer_supported";
		public static final boolean IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_NULLABLE = false;

		public static final String IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_FIELD_NAME = "is_same_contract_conditions_for_contract_supported";
		public static final boolean IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_NULLABLE = false;

		public static final String NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_FIELD_NAME = "new_customer_contract_minimal_customer_total_vehicle_count";
		public static final boolean NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_GROUP_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_type_group";

		public static final String SEQUENCE_NAME = "s_lcu_contract_type_group";

		public static final String CONTRACT_TYPE_GROUP_ID_FIELD_NAME = "contract_type_group_id";
		public static final boolean CONTRACT_TYPE_GROUP_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_contract_type_group.contract_type_group_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CONTRACT_TYPE_GROUP_CODE_FIELD_NAME = "contract_type_group_code";
		public static final int CONTRACT_TYPE_GROUP_CODE_LENGTH = 30;
		public static final boolean CONTRACT_TYPE_GROUP_CODE_NULLABLE = false;

		public static final String CONTRACT_TYPE_GROUP_NAME_FIELD_NAME = "contract_type_group_name";
		public static final int CONTRACT_TYPE_GROUP_NAME_LENGTH = 50;
		public static final boolean CONTRACT_TYPE_GROUP_NAME_NULLABLE = false;

		public static final String VISIBLE_FIELD_NAME = "visible";
		public static final boolean VISIBLE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_HISTORY_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_history";

		public static final String SEQUENCE_NAME = "s_dcu_contract_history";

		public static final String CONTRACT_HISTORY_ID_FIELD_NAME = "contract_history_id";
		public static final boolean CONTRACT_HISTORY_ID_NULLABLE = false;
		public static final String CONTRACT_HISTORY_ID_ROOT_PRIMARY_KEY = "dcu_contract_history.contract_history_id";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";
		public static final boolean CONTRACT_ID_NULLABLE = false;
		public static final String CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

		public static final String CONTRACT_USAGE_TYPE_FIELD_NAME = "contract_usage_type";
		public static final int CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CONTRACT_USAGE_TYPE_NULLABLE = false;

		public static final String CONTRACT_STATE_FIELD_NAME = "contract_state";
		public static final int CONTRACT_STATE_LENGTH = 1;
		public static final boolean CONTRACT_STATE_NULLABLE = false;

		public static final String CONTRACT_STATE_CHANGED_BY_FIELD_NAME = "contract_state_changed_by";
		public static final boolean CONTRACT_STATE_CHANGED_BY_NULLABLE = false;
		public static final String CONTRACT_STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CONTRACT_STATE_CHANGED_AT_FIELD_NAME = "contract_state_changed_at";
		public static final boolean CONTRACT_STATE_CHANGED_AT_NULLABLE = false;

		public static final String RESPONSIBLE_USER_ROLE_DEF_ID_FIELD_NAME = "responsible_user_role_def_id";
		public static final boolean RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE = true;
		public static final String RESPONSIBLE_USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String NEW_CONTRACT_NOT_REQUIRED_FIELD_NAME = "new_contract_not_required";
		public static final boolean NEW_CONTRACT_NOT_REQUIRED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CUSTOMER_BRANCH_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_branch";

		public static final String SEQUENCE_NAME = "s_lcu_customer_branch";

		public static final String CUSTOMER_BRANCH_ID_FIELD_NAME = "customer_branch_id";
		public static final boolean CUSTOMER_BRANCH_ID_NULLABLE = false;
		public static final String CUSTOMER_BRANCH_ID_ROOT_PRIMARY_KEY = "lcu_customer_branch.customer_branch_id";

		public static final String CUSTOMER_BRANCH_GROUP_ID_FIELD_NAME = "customer_branch_group_id";
		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_BRANCH_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_branch_group.customer_branch_group_id";

		public static final String CUSTOMER_BRANCH_CODE_FIELD_NAME = "customer_branch_code";
		public static final int CUSTOMER_BRANCH_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_BRANCH_CODE_NULLABLE = false;

		public static final String CUSTOMER_BRANCH_NAME_FIELD_NAME = "customer_branch_name";
		public static final int CUSTOMER_BRANCH_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_BRANCH_NAME_NULLABLE = false;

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

	public static final class LCU_CUSTOMER_BRANCH_GROUP_ENTITY {

		public static final String ENTITY_NAME = "lcu_customer_branch_group";

		public static final String SEQUENCE_NAME = "s_lcu_customer_branch_group";

		public static final String CUSTOMER_BRANCH_GROUP_ID_FIELD_NAME = "customer_branch_group_id";
		public static final boolean CUSTOMER_BRANCH_GROUP_ID_NULLABLE = false;
		public static final String CUSTOMER_BRANCH_GROUP_ID_ROOT_PRIMARY_KEY = "lcu_customer_branch_group.customer_branch_group_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_BRANCH_GROUP_CODE_FIELD_NAME = "customer_branch_group_code";
		public static final int CUSTOMER_BRANCH_GROUP_CODE_LENGTH = 30;
		public static final boolean CUSTOMER_BRANCH_GROUP_CODE_NULLABLE = false;

		public static final String CUSTOMER_BRANCH_GROUP_NAME_FIELD_NAME = "customer_branch_group_name";
		public static final int CUSTOMER_BRANCH_GROUP_NAME_LENGTH = 50;
		public static final boolean CUSTOMER_BRANCH_GROUP_NAME_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_FINANCING_TYPE_ENTITY {

		public static final String ENTITY_NAME = "lsy_financing_type";

		public static final String SEQUENCE_NAME = "s_lsy_financing_type";

		public static final String FINANCING_TYPE_ID_FIELD_NAME = "financing_type_id";
		public static final boolean FINANCING_TYPE_ID_NULLABLE = false;
		public static final String FINANCING_TYPE_ID_ROOT_PRIMARY_KEY = "lsy_financing_type.financing_type_id";

		public static final String FINANCING_TYPE_CODE_FIELD_NAME = "financing_type_code";
		public static final int FINANCING_TYPE_CODE_LENGTH = 30;
		public static final boolean FINANCING_TYPE_CODE_NULLABLE = false;

		public static final String FINANCING_TYPE_NAME_FIELD_NAME = "financing_type_name";
		public static final int FINANCING_TYPE_NAME_LENGTH = 50;
		public static final boolean FINANCING_TYPE_NAME_NULLABLE = false;

		public static final String IS_FINANCING_PROVIDER_NECESSARY_FIELD_NAME = "is_financing_provider_necessary";
		public static final boolean IS_FINANCING_PROVIDER_NECESSARY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_FINANCING_PROVIDER_ENTITY {

		public static final String ENTITY_NAME = "lsy_financing_provider";

		public static final String SEQUENCE_NAME = "s_lsy_financing_provider";

		public static final String FINANCING_PROVIDER_ID_FIELD_NAME = "financing_provider_id";
		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = false;
		public static final String FINANCING_PROVIDER_ID_ROOT_PRIMARY_KEY = "lsy_financing_provider.financing_provider_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String FINANCING_PROVIDER_NAME_FIELD_NAME = "financing_provider_name";
		public static final int FINANCING_PROVIDER_NAME_LENGTH = 100;
		public static final boolean FINANCING_PROVIDER_NAME_NULLABLE = false;

		public static final String FINANCING_PROVIDER_CONTEXT_FIELD_NAME = "financing_provider_context";
		public static final int FINANCING_PROVIDER_CONTEXT_LENGTH = 1;
		public static final boolean FINANCING_PROVIDER_CONTEXT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_VEHICLE_SEGMENT_ENTITY {

		public static final String ENTITY_NAME = "lca_vehicle_segment";

		public static final String SEQUENCE_NAME = "s_lca_vehicle_segment";

		public static final String VEHICLE_SEGMENT_ID_FIELD_NAME = "vehicle_segment_id";
		public static final boolean VEHICLE_SEGMENT_ID_NULLABLE = false;
		public static final String VEHICLE_SEGMENT_ID_ROOT_PRIMARY_KEY = "lca_vehicle_segment.vehicle_segment_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String VEHICLE_SEGMENT_CODE_FIELD_NAME = "vehicle_segment_code";
		public static final int VEHICLE_SEGMENT_CODE_LENGTH = 30;
		public static final boolean VEHICLE_SEGMENT_CODE_NULLABLE = false;

		public static final String VEHICLE_SEGMENT_NAME_FIELD_NAME = "vehicle_segment_name";
		public static final int VEHICLE_SEGMENT_NAME_LENGTH = 50;
		public static final boolean VEHICLE_SEGMENT_NAME_NULLABLE = false;

		public static final String VEHICLE_SEGMENT_DESCRIPTION_FIELD_NAME = "vehicle_segment_description";
		public static final int VEHICLE_SEGMENT_DESCRIPTION_LENGTH = 100;
		public static final boolean VEHICLE_SEGMENT_DESCRIPTION_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String IS_ESTIMATED_TOTAL_FIELD_NAME = "is_estimated_total";
		public static final boolean IS_ESTIMATED_TOTAL_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_vehicle_segment";

		public static final String SEQUENCE_NAME = "s_dcu_customer_vehicle_segment";

		public static final String CUSTOMER_VEHICLE_SEGMENT_ID_FIELD_NAME = "customer_vehicle_segment_id";
		public static final boolean CUSTOMER_VEHICLE_SEGMENT_ID_NULLABLE = false;
		public static final String CUSTOMER_VEHICLE_SEGMENT_ID_ROOT_PRIMARY_KEY = "dcu_customer_vehicle_segment.customer_vehicle_segment_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String VEHICLE_SEGMENT_ID_FIELD_NAME = "vehicle_segment_id";
		public static final boolean VEHICLE_SEGMENT_ID_NULLABLE = false;
		public static final String VEHICLE_SEGMENT_ID_ROOT_PRIMARY_KEY = "lca_vehicle_segment.vehicle_segment_id";

		public static final String TOTAL_VEHICLE_COUNT_FIELD_NAME = "total_vehicle_count";
		public static final boolean TOTAL_VEHICLE_COUNT_NULLABLE = true;

		public static final String MANDANT_VEHICLE_COUNT_FIELD_NAME = "mandant_vehicle_count";
		public static final boolean MANDANT_VEHICLE_COUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCO_CONTACT_PERSON_ENTITY {

		public static final String ENTITY_NAME = "dco_contact_person";

		public static final String SEQUENCE_NAME = "s_dco_contact_person";

		public static final String CONTACT_PERSON_ID_FIELD_NAME = "contact_person_id";
		public static final boolean CONTACT_PERSON_ID_NULLABLE = false;
		public static final String CONTACT_PERSON_ID_ROOT_PRIMARY_KEY = "dco_contact_person.contact_person_id";

		public static final String SALUTATION_ID_FIELD_NAME = "salutation_id";
		public static final boolean SALUTATION_ID_NULLABLE = true;
		public static final String SALUTATION_ID_ROOT_PRIMARY_KEY = "lsy_salutation.salutation_id";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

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

		public static final String USER_IDENT_FIELD_NAME = "user_ident";
		public static final int USER_IDENT_LENGTH = 30;
		public static final boolean USER_IDENT_NULLABLE = false;

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = true;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String RRDI_NUMBER_FIELD_NAME = "rrdi_number";
		public static final int RRDI_NUMBER_LENGTH = 10;
		public static final boolean RRDI_NUMBER_NULLABLE = false;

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

	public static final class LCA_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "lca_car_model";

		public static final String SEQUENCE_NAME = "s_lca_car_model";

		public static final String CAR_MODEL_ID_FIELD_NAME = "car_model_id";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lca_car_model.car_model_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String YEAR_FIELD_NAME = "year";
		public static final boolean YEAR_NULLABLE = false;

		public static final String CAR_MODEL_CODE_FIELD_NAME = "car_model_code";
		public static final int CAR_MODEL_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_CODE_NULLABLE = false;

		public static final String CAR_MODEL_NAME_FIELD_NAME = "car_model_name";
		public static final int CAR_MODEL_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_NAME_NULLABLE = false;

		public static final String CAR_MODEL_DESCRIPTION_FIELD_NAME = "car_model_description";
		public static final boolean CAR_MODEL_DESCRIPTION_NULLABLE = true;

		public static final String CAR_MODEL_TYPE_FIELD_NAME = "car_model_type";
		public static final int CAR_MODEL_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";
		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = true;

		public static final String FULL_LCDV_CODE_FIELD_NAME = "full_lcdv_code";
		public static final int FULL_LCDV_CODE_LENGTH = 16;
		public static final boolean FULL_LCDV_CODE_NULLABLE = true;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = true;

		public static final String IS_SIGNIFICANT_FIELD_NAME = "is_significant";
		public static final boolean IS_SIGNIFICANT_NULLABLE = true;

		public static final String IS_SPECIFIC_CAR_MODEL_FIELD_NAME = "is_specific_car_model";
		public static final boolean IS_SPECIFIC_CAR_MODEL_NULLABLE = false;

		public static final String IS_UPDATE_ENABLED_FIELD_NAME = "is_update_enabled";
		public static final boolean IS_UPDATE_ENABLED_NULLABLE = false;

		public static final String CREATED_BY_FIELD_NAME = "created_by";
		public static final boolean CREATED_BY_NULLABLE = true;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CREATED_AT_FIELD_NAME = "created_at";
		public static final boolean CREATED_AT_NULLABLE = true;

		public static final String CHANGED_BY_FIELD_NAME = "changed_by";
		public static final boolean CHANGED_BY_NULLABLE = true;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";
		public static final boolean CHANGED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_condition";

		public static final String SEQUENCE_NAME = "s_lcu_contract_condition";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";
		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition.contract_condition_id";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "car_model_set_id";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = true;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "lca_car_model_set.car_model_set_id";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";
		public static final boolean DOCUMENT_ID_NULLABLE = true;
		public static final String DOCUMENT_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String IS_NOT_USED_CAR_MODELS_ALLOWED_FIELD_NAME = "is_not_used_car_models_allowed";
		public static final boolean IS_NOT_USED_CAR_MODELS_ALLOWED_NULLABLE = false;

		public static final String IS_CAR_COUNT_REQUIRED_FIELD_NAME = "is_car_count_required";
		public static final boolean IS_CAR_COUNT_REQUIRED_NULLABLE = false;

		public static final String IS_DEFAULT_BONUS_SHOWN_FIELD_NAME = "is_default_bonus_shown";
		public static final boolean IS_DEFAULT_BONUS_SHOWN_NULLABLE = false;

		public static final String IS_DEFAULT_DISCOUNT_RECOMMENDED_FIELD_NAME = "is_default_discount_recommended";
		public static final boolean IS_DEFAULT_DISCOUNT_RECOMMENDED_NULLABLE = false;

		public static final String RECOMMENDED_MAXIMAL_CAR_COUNT_FIELD_NAME = "recommended_maximal_car_count";
		public static final boolean RECOMMENDED_MAXIMAL_CAR_COUNT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_condition_car_model";

		public static final String SEQUENCE_NAME = "s_lcu_contract_condition_car_model";

		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME = "contract_condition_car_model_id";
		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_car_model.contract_condition_car_model_id";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";
		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition.contract_condition_id";

		public static final String CAR_MODEL_ID_FIELD_NAME = "car_model_id";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lca_car_model.car_model_id";

		public static final String CONTRACT_PERIOD_ID_FIELD_NAME = "contract_period_id";
		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = true;
		public static final String CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY = "dcu_contract_period.contract_period_id";

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String ACTION_CODE_FIELD_NAME = "action_code";
		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_CAR_MODEL_BONUS_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_condition_car_model_bonus";

		public static final String SEQUENCE_NAME = "s_lcu_contract_condition_car_model_bonus";

		public static final String CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_FIELD_NAME = "contract_condition_car_model_bonus_id";
		public static final boolean CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_car_model_bonus.contract_condition_car_model_bonus_id";

		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME = "contract_condition_car_model_id";
		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_car_model.contract_condition_car_model_id";

		public static final String DEPENDENT_VALUE_FROM_FIELD_NAME = "dependent_value_from";
		public static final boolean DEPENDENT_VALUE_FROM_NULLABLE = false;

		public static final String DEPENDENT_VALUE_TO_FIELD_NAME = "dependent_value_to";
		public static final boolean DEPENDENT_VALUE_TO_NULLABLE = false;

		public static final String BONUS_FIELD_NAME = "bonus";
		public static final boolean BONUS_NULLABLE = false;

		public static final String ACTION_BONUS_FIELD_NAME = "action_bonus";
		public static final boolean ACTION_BONUS_NULLABLE = true;

		public static final String IS_DEFAULT_FIELD_NAME = "is_default";
		public static final boolean IS_DEFAULT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_PERIOD_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_period";

		public static final String SEQUENCE_NAME = "s_dcu_contract_period";

		public static final String CONTRACT_PERIOD_ID_FIELD_NAME = "contract_period_id";
		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;
		public static final String CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY = "dcu_contract_period.contract_period_id";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";
		public static final boolean CONTRACT_ID_NULLABLE = false;
		public static final String CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";
		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition.contract_condition_id";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";
		public static final boolean VALID_SINCE_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_car_model_bonus";

		public static final String SEQUENCE_NAME = "s_dcu_contract_car_model_bonus";

		public static final String CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME = "contract_car_model_bonus_id";
		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY = "dcu_contract_car_model_bonus.contract_car_model_bonus_id";

		public static final String CONTRACT_PERIOD_ID_FIELD_NAME = "contract_period_id";
		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;
		public static final String CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY = "dcu_contract_period.contract_period_id";

		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME = "contract_condition_car_model_id";
		public static final boolean CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_car_model.contract_condition_car_model_id";

		public static final String CAR_COUNT_FIELD_NAME = "car_count";
		public static final boolean CAR_COUNT_NULLABLE = true;

		public static final String DISCOUNT_FIELD_NAME = "discount";
		public static final boolean DISCOUNT_NULLABLE = true;

		public static final String BONUS_FIELD_NAME = "bonus";
		public static final boolean BONUS_NULLABLE = true;

		public static final String VOLUME_BONUS_FIELD_NAME = "volume_bonus";
		public static final boolean VOLUME_BONUS_NULLABLE = true;

		public static final String ACTION_BONUS_FIELD_NAME = "action_bonus";
		public static final boolean ACTION_BONUS_NULLABLE = true;

		public static final String ADVERTISING_SUBSIDY_FIELD_NAME = "advertising_subsidy";
		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final String CAR_MODEL_COMMENT_FIELD_NAME = "car_model_comment";
		public static final boolean CAR_MODEL_COMMENT_NULLABLE = true;

		public static final String BONUS_COMMENT_FIELD_NAME = "bonus_comment";
		public static final boolean BONUS_COMMENT_NULLABLE = true;

		public static final String ACTION_CODE_FIELD_NAME = "action_code";
		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_DEALER_ACCESS_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_dealer_access";

		public static final String SEQUENCE_NAME = "s_dcu_customer_dealer_access";

		public static final String CUSTOMER_DEALER_ACCESS_ID_FIELD_NAME = "customer_dealer_access_id";
		public static final boolean CUSTOMER_DEALER_ACCESS_ID_NULLABLE = false;
		public static final String CUSTOMER_DEALER_ACCESS_ID_ROOT_PRIMARY_KEY = "dcu_customer_dealer_access.customer_dealer_access_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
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

	public static final class LCU_CONTRACT_TYPE_USER_ROLE_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_type_user_role";

		public static final String SEQUENCE_NAME = "s_lcu_contract_type_user_role";

		public static final String CONTRACT_TYPE_USER_ROLE_ID_FIELD_NAME = "contract_type_user_role_id";
		public static final boolean CONTRACT_TYPE_USER_ROLE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_USER_ROLE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type_user_role.contract_type_user_role_id";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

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

	public static final class DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_business_number_sequence";

		public static final String SEQUENCE_NAME = "s_dcu_customer_business_number_sequence";

		public static final String CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_FIELD_NAME = "customer_business_number_sequence_id";
		public static final boolean CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_NULLABLE = false;
		public static final String CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY = "dcu_customer_business_number_sequence.customer_business_number_sequence_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String NEXT_CUSTOMER_BUSINESS_NUMBER_FIELD_NAME = "next_customer_business_number";
		public static final int NEXT_CUSTOMER_BUSINESS_NUMBER_LENGTH = 10;
		public static final boolean NEXT_CUSTOMER_BUSINESS_NUMBER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car";

		public static final String SEQUENCE_NAME = "s_eca_external_car";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "external_car_id";
		public static final boolean EXTERNAL_CAR_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY = "eca_external_car.external_car_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String ORDER_NUMBER_FIELD_NAME = "order_number";
		public static final int ORDER_NUMBER_LENGTH = 6;
		public static final boolean ORDER_NUMBER_NULLABLE = false;

		public static final String ORDER_DATE_FIELD_NAME = "order_date";
		public static final boolean ORDER_DATE_NULLABLE = true;

		public static final String PRODUCTION_ORDER_NUMBER_FIELD_NAME = "production_order_number";
		public static final int PRODUCTION_ORDER_NUMBER_LENGTH = 10;
		public static final boolean PRODUCTION_ORDER_NUMBER_NULLABLE = true;

		public static final String SALES_CONTRACT_NUMBER_FIELD_NAME = "sales_contract_number";
		public static final int SALES_CONTRACT_NUMBER_LENGTH = 30;
		public static final boolean SALES_CONTRACT_NUMBER_NULLABLE = true;

		public static final String SALES_CONTRACT_DATE_FIELD_NAME = "sales_contract_date";
		public static final boolean SALES_CONTRACT_DATE_NULLABLE = true;

		public static final String REGISTRATION_DATE_FIELD_NAME = "registration_date";
		public static final boolean REGISTRATION_DATE_NULLABLE = true;

		public static final String VIN_FIELD_NAME = "vin";
		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final String CAR_LINE_CODE_FIELD_NAME = "car_line_code";
		public static final int CAR_LINE_CODE_LENGTH = 30;
		public static final boolean CAR_LINE_CODE_NULLABLE = true;

		public static final String CAR_LINE_NAME_FIELD_NAME = "car_line_name";
		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = true;

		public static final String CAR_BODY_CODE_FIELD_NAME = "car_body_code";
		public static final int CAR_BODY_CODE_LENGTH = 30;
		public static final boolean CAR_BODY_CODE_NULLABLE = true;

		public static final String CAR_DESIGN_CODE_FIELD_NAME = "car_design_code";
		public static final int CAR_DESIGN_CODE_LENGTH = 30;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = true;

		public static final String CAR_ENGINE_TYPE_FIELD_NAME = "car_engine_type";
		public static final int CAR_ENGINE_TYPE_LENGTH = 30;
		public static final boolean CAR_ENGINE_TYPE_NULLABLE = true;

		public static final String CAR_GEAR_TYPE_FIELD_NAME = "car_gear_type";
		public static final int CAR_GEAR_TYPE_LENGTH = 30;
		public static final boolean CAR_GEAR_TYPE_NULLABLE = true;

		public static final String CAR_COUNTRY_CODE_FIELD_NAME = "car_country_code";
		public static final int CAR_COUNTRY_CODE_LENGTH = 30;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = true;

		public static final String CAR_CUSTOMER_SEGMENT_FIELD_NAME = "car_customer_segment";
		public static final int CAR_CUSTOMER_SEGMENT_LENGTH = 30;
		public static final boolean CAR_CUSTOMER_SEGMENT_NULLABLE = true;

		public static final String CAR_MODEL_YEAR_FIELD_NAME = "car_model_year";
		public static final int CAR_MODEL_YEAR_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_NULLABLE = true;

		public static final String CAR_MODEL_YEAR_VERSION_FIELD_NAME = "car_model_year_version";
		public static final int CAR_MODEL_YEAR_VERSION_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_VERSION_NULLABLE = true;

		public static final String CAR_MODEL_VERSION_FIELD_NAME = "car_model_version";
		public static final int CAR_MODEL_VERSION_LENGTH = 30;
		public static final boolean CAR_MODEL_VERSION_NULLABLE = true;

		public static final String CAR_EXTERNAL_EQUIPMENT_FIELD_NAME = "car_external_equipment";
		public static final int CAR_EXTERNAL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_EXTERNAL_EQUIPMENT_NULLABLE = true;

		public static final String CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME = "car_external_equipment_name";
		public static final int CAR_EXTERNAL_EQUIPMENT_NAME_LENGTH = 50;
		public static final boolean CAR_EXTERNAL_EQUIPMENT_NAME_NULLABLE = true;

		public static final String CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME = "car_external_colour_code";
		public static final int CAR_EXTERNAL_COLOUR_CODE_LENGTH = 30;
		public static final boolean CAR_EXTERNAL_COLOUR_CODE_NULLABLE = true;

		public static final String CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME = "car_external_colour_name";
		public static final int CAR_EXTERNAL_COLOUR_NAME_LENGTH = 50;
		public static final boolean CAR_EXTERNAL_COLOUR_NAME_NULLABLE = true;

		public static final String CAR_INTERNAL_EQUIPMENT_FIELD_NAME = "car_internal_equipment";
		public static final int CAR_INTERNAL_EQUIPMENT_LENGTH = 30;
		public static final boolean CAR_INTERNAL_EQUIPMENT_NULLABLE = true;

		public static final String CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME = "car_internal_equipment_name";
		public static final int CAR_INTERNAL_EQUIPMENT_NAME_LENGTH = 50;
		public static final boolean CAR_INTERNAL_EQUIPMENT_NAME_NULLABLE = true;

		public static final String CAR_INTERNAL_COLOUR_CODE_FIELD_NAME = "car_internal_colour_code";
		public static final int CAR_INTERNAL_COLOUR_CODE_LENGTH = 30;
		public static final boolean CAR_INTERNAL_COLOUR_CODE_NULLABLE = true;

		public static final String CAR_INTERNAL_COLOUR_NAME_FIELD_NAME = "car_internal_colour_name";
		public static final int CAR_INTERNAL_COLOUR_NAME_LENGTH = 50;
		public static final boolean CAR_INTERNAL_COLOUR_NAME_NULLABLE = true;

		public static final String CAR_LICENCE_PLATE_FIELD_NAME = "car_licence_plate";
		public static final int CAR_LICENCE_PLATE_LENGTH = 30;
		public static final boolean CAR_LICENCE_PLATE_NULLABLE = true;

		public static final String CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME = "customer_contract_usage_type";
		public static final int CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE = true;

		public static final String CUSTOMER_CARE_TYPE_FIELD_NAME = "customer_care_type";
		public static final boolean CUSTOMER_CARE_TYPE_NULLABLE = true;

		public static final String CUSTOMER_SALUTATION_TYPE_FIELD_NAME = "customer_salutation_type";
		public static final boolean CUSTOMER_SALUTATION_TYPE_NULLABLE = true;

		public static final String CUSTOMER_NAME_1_FIELD_NAME = "customer_name_1";
		public static final int CUSTOMER_NAME_1_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_1_NULLABLE = true;

		public static final String CUSTOMER_NAME_2_FIELD_NAME = "customer_name_2";
		public static final int CUSTOMER_NAME_2_LENGTH = 100;
		public static final boolean CUSTOMER_NAME_2_NULLABLE = true;

		public static final String STREET_AND_NUMBER_FIELD_NAME = "street_and_number";
		public static final int STREET_AND_NUMBER_LENGTH = 50;
		public static final boolean STREET_AND_NUMBER_NULLABLE = true;

		public static final String STREET_AND_NUMBER_2_FIELD_NAME = "street_and_number_2";
		public static final int STREET_AND_NUMBER_2_LENGTH = 50;
		public static final boolean STREET_AND_NUMBER_2_NULLABLE = true;

		public static final String CITY_FIELD_NAME = "city";
		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = true;

		public static final String ZIP_FIELD_NAME = "zip";
		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = true;

		public static final String REGION_FIELD_NAME = "region";
		public static final int REGION_LENGTH = 50;
		public static final boolean REGION_NULLABLE = true;

		public static final String COUNTRY_FIELD_NAME = "country";
		public static final int COUNTRY_LENGTH = 50;
		public static final boolean COUNTRY_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String BIRTHDAY_FIELD_NAME = "birthday";
		public static final boolean BIRTHDAY_NULLABLE = true;

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final String DEALER_SUBSIDIARY_NUMBER_FIELD_NAME = "dealer_subsidiary_number";
		public static final int DEALER_SUBSIDIARY_NUMBER_LENGTH = 10;
		public static final boolean DEALER_SUBSIDIARY_NUMBER_NULLABLE = true;

		public static final String IGNORE_DEALER_FIELD_NAME = "ignore_dealer";
		public static final boolean IGNORE_DEALER_NULLABLE = false;

		public static final String SALESMAN_NUMBER_FIELD_NAME = "salesman_number";
		public static final int SALESMAN_NUMBER_LENGTH = 30;
		public static final boolean SALESMAN_NUMBER_NULLABLE = true;

		public static final String EXPORT_DATE_FIELD_NAME = "export_date";
		public static final boolean EXPORT_DATE_NULLABLE = true;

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

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String REGION_CODE_FIELD_NAME = "region_code";
		public static final int REGION_CODE_LENGTH = 30;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final String REGION_NAME_FIELD_NAME = "region_name";
		public static final int REGION_NAME_LENGTH = 50;
		public static final boolean REGION_NAME_NULLABLE = false;

		public static final String IS_DEALER_REGION_FIELD_NAME = "is_dealer_region";
		public static final boolean IS_DEALER_REGION_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_REGION_SALES_TARGET_ENTITY {

		public static final String ENTITY_NAME = "dsy_region_sales_target";

		public static final String SEQUENCE_NAME = "s_dsy_region_sales_target";

		public static final String REGION_SALES_TARGET_ID_FIELD_NAME = "region_sales_target_id";
		public static final boolean REGION_SALES_TARGET_ID_NULLABLE = false;
		public static final String REGION_SALES_TARGET_ID_ROOT_PRIMARY_KEY = "dsy_region_sales_target.region_sales_target_id";

		public static final String REGION_ID_FIELD_NAME = "region_id";
		public static final boolean REGION_ID_NULLABLE = false;
		public static final String REGION_ID_ROOT_PRIMARY_KEY = "lsy_region.region_id";

		public static final String YEAR_FIELD_NAME = "year";
		public static final boolean YEAR_NULLABLE = false;

		public static final String MONTH_FIELD_NAME = "month";
		public static final boolean MONTH_NULLABLE = false;

		public static final String SALES_TARGET_FIELD_NAME = "sales_target";
		public static final boolean SALES_TARGET_NULLABLE = false;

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

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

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

	public static final class ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY {

		public static final String ENTITY_NAME = "ecu_external_customer_person";

		public static final String SEQUENCE_NAME = "s_ecu_external_customer_person";

		public static final String EXTERNAL_CUSTOMER_PERSON_ID_FIELD_NAME = "external_customer_person_id";
		public static final boolean EXTERNAL_CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String EXTERNAL_CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "ecu_external_customer_person.external_customer_person_id";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "lsy_external_system.external_system_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String EXTERNAL_CUSTOMER_PERSON_IDENT_FIELD_NAME = "external_customer_person_ident";
		public static final int EXTERNAL_CUSTOMER_PERSON_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_CUSTOMER_PERSON_IDENT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECU_EXTERNAL_CUSTOMER_ENTITY {

		public static final String ENTITY_NAME = "ecu_external_customer";

		public static final String SEQUENCE_NAME = "s_ecu_external_customer";

		public static final String EXTERNAL_CUSTOMER_ID_FIELD_NAME = "external_customer_id";
		public static final boolean EXTERNAL_CUSTOMER_ID_NULLABLE = false;
		public static final String EXTERNAL_CUSTOMER_ID_ROOT_PRIMARY_KEY = "ecu_external_customer.external_customer_id";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "lsy_external_system.external_system_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String EXTERNAL_CUSTOMER_IDENT_FIELD_NAME = "external_customer_ident";
		public static final int EXTERNAL_CUSTOMER_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_CUSTOMER_IDENT_NULLABLE = false;

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";
		public static final int BUSINESS_CUSTOMER_NUMBER_LENGTH = 10;
		public static final boolean BUSINESS_CUSTOMER_NUMBER_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_DEALER_PERSON_ENTITY {

		public static final String ENTITY_NAME = "esy_external_dealer_person";

		public static final String SEQUENCE_NAME = "s_esy_external_dealer_person";

		public static final String EXTERNAL_DEALER_PERSON_ID_FIELD_NAME = "external_dealer_person_id";
		public static final boolean EXTERNAL_DEALER_PERSON_ID_NULLABLE = false;
		public static final String EXTERNAL_DEALER_PERSON_ID_ROOT_PRIMARY_KEY = "esy_external_dealer_person.external_dealer_person_id";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";
		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY = "lsy_external_system.external_system_id";

		public static final String DEALER_PERSON_ID_FIELD_NAME = "dealer_person_id";
		public static final boolean DEALER_PERSON_ID_NULLABLE = false;
		public static final String DEALER_PERSON_ID_ROOT_PRIMARY_KEY = "dsy_dealer_person.dealer_person_id";

		public static final String EXTERNAL_DEALER_PERSON_IDENT_FIELD_NAME = "external_dealer_person_ident";
		public static final int EXTERNAL_DEALER_PERSON_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_DEALER_PERSON_IDENT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME = "car_bonus_application_number";
		public static final int CAR_BONUS_APPLICATION_NUMBER_LENGTH = 10;
		public static final boolean CAR_BONUS_APPLICATION_NUMBER_NULLABLE = false;

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";
		public static final boolean DEALER_ID_NULLABLE = false;
		public static final String DEALER_ID_ROOT_PRIMARY_KEY = "dsy_dealer.dealer_id";

		public static final String ORDER_NUMBER_FIELD_NAME = "order_number";
		public static final int ORDER_NUMBER_LENGTH = 6;
		public static final boolean ORDER_NUMBER_NULLABLE = false;

		public static final String ORDER_NUMBER_INDEX_FIELD_NAME = "order_number_index";
		public static final boolean ORDER_NUMBER_INDEX_NULLABLE = false;

		public static final String SALES_CONTRACT_DATE_FIELD_NAME = "sales_contract_date";
		public static final boolean SALES_CONTRACT_DATE_NULLABLE = false;

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";
		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = true;

		public static final String CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME = "customer_contract_usage_type";
		public static final int CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH = 10;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE = true;

		public static final String SHORT_VIN_FIELD_NAME = "short_vin";
		public static final int SHORT_VIN_LENGTH = 17;
		public static final boolean SHORT_VIN_NULLABLE = true;

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "external_car_id";
		public static final boolean EXTERNAL_CAR_ID_NULLABLE = true;
		public static final String EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY = "eca_external_car.external_car_id";

		public static final String CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME = "contract_car_model_bonus_id";
		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY = "dcu_contract_car_model_bonus.contract_car_model_bonus_id";

		public static final String DISCOUNT_FIELD_NAME = "discount";
		public static final boolean DISCOUNT_NULLABLE = false;

		public static final String BONUS_FIELD_NAME = "bonus";
		public static final boolean BONUS_NULLABLE = false;

		public static final String FINANCING_TYPE_FIELD_NAME = "financing_type";
		public static final int FINANCING_TYPE_LENGTH = 1;
		public static final boolean FINANCING_TYPE_NULLABLE = false;

		public static final String BANK_PRODUCT_NUMBER_FIELD_NAME = "bank_product_number";
		public static final int BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean BANK_PRODUCT_NUMBER_NULLABLE = true;

		public static final String ORIGINAL_BANK_PRODUCT_NUMBER_FIELD_NAME = "original_bank_product_number";
		public static final int ORIGINAL_BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean ORIGINAL_BANK_PRODUCT_NUMBER_NULLABLE = true;

		public static final String FINANCING_PROVIDER_ID_FIELD_NAME = "financing_provider_id";
		public static final boolean FINANCING_PROVIDER_ID_NULLABLE = true;
		public static final String FINANCING_PROVIDER_ID_ROOT_PRIMARY_KEY = "lsy_financing_provider.financing_provider_id";

		public static final String EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME = "employee_certificate_number";
		public static final int EMPLOYEE_CERTIFICATE_NUMBER_LENGTH = 30;
		public static final boolean EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE = true;

		public static final String FINANCING_TYPE_ID_FIELD_NAME = "financing_type_id";
		public static final boolean FINANCING_TYPE_ID_NULLABLE = true;
		public static final String FINANCING_TYPE_ID_ROOT_PRIMARY_KEY = "lsy_financing_type.financing_type_id";

		public static final String FINANCING_CONTRACT_END_DATE_FIELD_NAME = "financing_contract_end_date";
		public static final boolean FINANCING_CONTRACT_END_DATE_NULLABLE = true;

		public static final String BUY_BACK_TYPE_FIELD_NAME = "buy_back_type";
		public static final int BUY_BACK_TYPE_LENGTH = 1;
		public static final boolean BUY_BACK_TYPE_NULLABLE = true;

		public static final String OTHER_BUY_BACK_PARTY_FIELD_NAME = "other_buy_back_party";
		public static final int OTHER_BUY_BACK_PARTY_LENGTH = 100;
		public static final boolean OTHER_BUY_BACK_PARTY_NULLABLE = true;

		public static final String CAR_BONUS_APPLICATION_EXPORT_LOG_ID_FIELD_NAME = "car_bonus_application_export_log_id";
		public static final boolean CAR_BONUS_APPLICATION_EXPORT_LOG_ID_NULLABLE = true;
		public static final String CAR_BONUS_APPLICATION_EXPORT_LOG_ID_ROOT_PRIMARY_KEY = "dsy_external_system_log.external_system_log_id";

		public static final String SPECIAL_BONUS_EXPORT_LOG_ID_FIELD_NAME = "special_bonus_export_log_id";
		public static final boolean SPECIAL_BONUS_EXPORT_LOG_ID_NULLABLE = true;
		public static final String SPECIAL_BONUS_EXPORT_LOG_ID_ROOT_PRIMARY_KEY = "dsy_external_system_log.external_system_log_id";

		public static final String ADVERTISING_SUBSIDY_EXPORT_REQUIRED_FIELD_NAME = "advertising_subsidy_export_required";
		public static final boolean ADVERTISING_SUBSIDY_EXPORT_REQUIRED_NULLABLE = false;

		public static final String APPLICATION_STATE_FIELD_NAME = "application_state";
		public static final int APPLICATION_STATE_LENGTH = 1;
		public static final boolean APPLICATION_STATE_NULLABLE = false;

		public static final String APPLICATION_STATE_CHANGED_BY_FIELD_NAME = "application_state_changed_by";
		public static final boolean APPLICATION_STATE_CHANGED_BY_NULLABLE = true;
		public static final String APPLICATION_STATE_CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String APPLICATION_STATE_CHANGED_AT_FIELD_NAME = "application_state_changed_at";
		public static final boolean APPLICATION_STATE_CHANGED_AT_NULLABLE = true;

		public static final String IS_CHARGED_BACK_FIELD_NAME = "is_charged_back";
		public static final boolean IS_CHARGED_BACK_NULLABLE = false;

		public static final String DELETED_FIELD_NAME = "deleted";
		public static final boolean DELETED_NULLABLE = false;

		public static final String DELETED_BY_FIELD_NAME = "deleted_by";
		public static final boolean DELETED_BY_NULLABLE = true;
		public static final String DELETED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String DELETED_AT_FIELD_NAME = "deleted_at";
		public static final boolean DELETED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_payment";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_payment";

		public static final String CAR_BONUS_APPLICATION_PAYMENT_ID_FIELD_NAME = "car_bonus_application_payment_id";
		public static final boolean CAR_BONUS_APPLICATION_PAYMENT_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_PAYMENT_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_payment.car_bonus_application_payment_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String EXTERNAL_PAYMENT_IDENT_FIELD_NAME = "external_payment_ident";
		public static final int EXTERNAL_PAYMENT_IDENT_LENGTH = 30;
		public static final boolean EXTERNAL_PAYMENT_IDENT_NULLABLE = false;

		public static final String PAYMENT_NUMBER_FIELD_NAME = "payment_number";
		public static final int PAYMENT_NUMBER_LENGTH = 30;
		public static final boolean PAYMENT_NUMBER_NULLABLE = false;

		public static final String PAYMENT_TYPE_FIELD_NAME = "payment_type";
		public static final int PAYMENT_TYPE_LENGTH = 1;
		public static final boolean PAYMENT_TYPE_NULLABLE = false;

		public static final String PAYMENT_DATE_FIELD_NAME = "payment_date";
		public static final boolean PAYMENT_DATE_NULLABLE = false;

		public static final String AMOUNT_FIELD_NAME = "amount";
		public static final boolean AMOUNT_NULLABLE = false;

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final String INVOICE_NUMBER_FIELD_NAME = "invoice_number";
		public static final int INVOICE_NUMBER_LENGTH = 30;
		public static final boolean INVOICE_NUMBER_NULLABLE = true;

		public static final String INVOICE_DATE_FIELD_NAME = "invoice_date";
		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final String CAR_PRICE_FIELD_NAME = "car_price";
		public static final boolean CAR_PRICE_NULLABLE = true;

		public static final String ACTION_CODE_FIELD_NAME = "action_code";
		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = true;

		public static final String ACTION_DESCRIPTION_FIELD_NAME = "action_description";
		public static final int ACTION_DESCRIPTION_LENGTH = 100;
		public static final boolean ACTION_DESCRIPTION_NULLABLE = true;

		public static final String EXTERNAL_PAYMENT_CREATED_AT_FIELD_NAME = "external_payment_created_at";
		public static final boolean EXTERNAL_PAYMENT_CREATED_AT_NULLABLE = true;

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

		public static final String DATA_EXPORT_TYPE_FIELD_NAME = "data_export_type";
		public static final int DATA_EXPORT_TYPE_LENGTH = 10;
		public static final boolean DATA_EXPORT_TYPE_NULLABLE = true;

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

	public static final class DCA_CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_number_sequence";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_number_sequence";

		public static final String CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_FIELD_NAME = "car_bonus_application_number_sequence_id";
		public static final boolean CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_number_sequence.car_bonus_application_number_sequence_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String NEXT_CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME = "next_car_bonus_application_number";
		public static final int NEXT_CAR_BONUS_APPLICATION_NUMBER_LENGTH = 10;
		public static final boolean NEXT_CAR_BONUS_APPLICATION_NUMBER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_OPT_IN_EMAIL_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_opt_in_email";

		public static final String SEQUENCE_NAME = "s_dcu_customer_opt_in_email";

		public static final String CUSTOMER_OPT_IN_EMAIL_ID_FIELD_NAME = "customer_opt_in_email_id";
		public static final boolean CUSTOMER_OPT_IN_EMAIL_ID_NULLABLE = false;
		public static final String CUSTOMER_OPT_IN_EMAIL_ID_ROOT_PRIMARY_KEY = "dcu_customer_opt_in_email.customer_opt_in_email_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String EMAIL_ID_FIELD_NAME = "email_id";
		public static final boolean EMAIL_ID_NULLABLE = false;
		public static final String EMAIL_ID_ROOT_PRIMARY_KEY = "dsy_email.email_id";

		public static final String SENT_BY_FIELD_NAME = "sent_by";
		public static final boolean SENT_BY_NULLABLE = false;
		public static final String SENT_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String SENT_AT_FIELD_NAME = "sent_at";
		public static final boolean SENT_AT_NULLABLE = false;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final String EMAIL_SUPPORT_TYPE_FIELD_NAME = "email_support_type";
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = false;

		public static final String RESPONSE_RECEIVED_AT_FIELD_NAME = "response_received_at";
		public static final boolean RESPONSE_RECEIVED_AT_NULLABLE = true;

		public static final String CANCELED_AT_FIELD_NAME = "canceled_at";
		public static final boolean CANCELED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_OPT_IN_EMAIL_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_person_opt_in_email";

		public static final String SEQUENCE_NAME = "s_dcu_customer_person_opt_in_email";

		public static final String CUSTOMER_PERSON_OPT_IN_EMAIL_ID_FIELD_NAME = "customer_person_opt_in_email_id";
		public static final boolean CUSTOMER_PERSON_OPT_IN_EMAIL_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_OPT_IN_EMAIL_ID_ROOT_PRIMARY_KEY = "dcu_customer_person_opt_in_email.customer_person_opt_in_email_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String EMAIL_ID_FIELD_NAME = "email_id";
		public static final boolean EMAIL_ID_NULLABLE = false;
		public static final String EMAIL_ID_ROOT_PRIMARY_KEY = "dsy_email.email_id";

		public static final String SENT_BY_FIELD_NAME = "sent_by";
		public static final boolean SENT_BY_NULLABLE = false;
		public static final String SENT_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String SENT_AT_FIELD_NAME = "sent_at";
		public static final boolean SENT_AT_NULLABLE = false;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = false;

		public static final String EMAIL_SUPPORT_TYPE_FIELD_NAME = "email_support_type";
		public static final int EMAIL_SUPPORT_TYPE_LENGTH = 1;
		public static final boolean EMAIL_SUPPORT_TYPE_NULLABLE = false;

		public static final String RESPONSE_RECEIVED_AT_FIELD_NAME = "response_received_at";
		public static final boolean RESPONSE_RECEIVED_AT_NULLABLE = true;

		public static final String CANCELED_AT_FIELD_NAME = "canceled_at";
		public static final boolean CANCELED_AT_NULLABLE = true;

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

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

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

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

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

	public static final class DCU_CUSTOMER_CUSTOMER_INTEREST_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_customer_interest";

		public static final String SEQUENCE_NAME = "s_dcu_customer_customer_interest";

		public static final String CUSTOMER_CUSTOMER_INTEREST_ID_FIELD_NAME = "customer_customer_interest_id";
		public static final boolean CUSTOMER_CUSTOMER_INTEREST_ID_NULLABLE = false;
		public static final String CUSTOMER_CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY = "dcu_customer_customer_interest.customer_customer_interest_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String CUSTOMER_INTEREST_ID_FIELD_NAME = "customer_interest_id";
		public static final boolean CUSTOMER_INTEREST_ID_NULLABLE = false;
		public static final String CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY = "lcu_customer_interest.customer_interest_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SELECTION_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_selection";

		public static final String SEQUENCE_NAME = "s_dcu_customer_selection";

		public static final String CUSTOMER_SELECTION_ID_FIELD_NAME = "customer_selection_id";
		public static final boolean CUSTOMER_SELECTION_ID_NULLABLE = false;
		public static final String CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY = "dcu_customer_selection.customer_selection_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CUSTOMER_SELECTION_NAME_FIELD_NAME = "customer_selection_name";
		public static final int CUSTOMER_SELECTION_NAME_LENGTH = 100;
		public static final boolean CUSTOMER_SELECTION_NAME_NULLABLE = false;

		public static final String EXPORTED_BY_FIELD_NAME = "exported_by";
		public static final boolean EXPORTED_BY_NULLABLE = true;
		public static final String EXPORTED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String EXPORTED_AT_FIELD_NAME = "exported_at";
		public static final boolean EXPORTED_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SELECTION_MEMBER_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_selection_member";

		public static final String SEQUENCE_NAME = "s_dcu_customer_selection_member";

		public static final String CUSTOMER_SELECTION_MEMBER_ID_FIELD_NAME = "customer_selection_member_id";
		public static final boolean CUSTOMER_SELECTION_MEMBER_ID_NULLABLE = false;
		public static final String CUSTOMER_SELECTION_MEMBER_ID_ROOT_PRIMARY_KEY = "dcu_customer_selection_member.customer_selection_member_id";

		public static final String CUSTOMER_SELECTION_ID_FIELD_NAME = "customer_selection_id";
		public static final boolean CUSTOMER_SELECTION_ID_NULLABLE = false;
		public static final String CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY = "dcu_customer_selection.customer_selection_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = true;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String IS_PREFERRED_CUSTOMER_PERSON_ADDRESS_FIELD_NAME = "is_preferred_customer_person_address";
		public static final boolean IS_PREFERRED_CUSTOMER_PERSON_ADDRESS_NULLABLE = false;

		public static final String IS_PREFERRED_CUSTOMER_PERSON_INTEREST_FIELD_NAME = "is_preferred_customer_person_interest";
		public static final boolean IS_PREFERRED_CUSTOMER_PERSON_INTEREST_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_person_responsible_person";

		public static final String SEQUENCE_NAME = "s_dcu_customer_person_responsible_person";

		public static final String CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_FIELD_NAME = "customer_person_responsible_person_id";
		public static final boolean CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person_responsible_person.customer_person_responsible_person_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";
		public static final boolean CUSTOMER_PERSON_ID_NULLABLE = false;
		public static final String CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY = "dcu_customer_person.customer_person_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_advertising_subsidy";

		public static final String SEQUENCE_NAME = "s_dcu_contract_advertising_subsidy";

		public static final String CONTRACT_ADVERTISING_SUBSIDY_ID_FIELD_NAME = "contract_advertising_subsidy_id";
		public static final boolean CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE = false;
		public static final String CONTRACT_ADVERTISING_SUBSIDY_ID_ROOT_PRIMARY_KEY = "dcu_contract_advertising_subsidy.contract_advertising_subsidy_id";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";
		public static final boolean CONTRACT_ID_NULLABLE = false;
		public static final String CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String APPLICATION_FROM_FIELD_NAME = "application_from";
		public static final boolean APPLICATION_FROM_NULLABLE = false;

		public static final String APPLICATION_TO_FIELD_NAME = "application_to";
		public static final boolean APPLICATION_TO_NULLABLE = false;

		public static final String ADVERTISING_SUBSIDY_FIELD_NAME = "advertising_subsidy";
		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_car_model_bonus_advertising_subsidy";

		public static final String SEQUENCE_NAME = "s_dcu_contract_car_model_bonus_advertising_subsidy";

		public static final String CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_FIELD_NAME = "contract_car_model_bonus_advertising_subsidy_id";
		public static final boolean CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_NULLABLE = false;
		public static final String CONTRACT_CAR_MODEL_BONUS_ADVERTISING_SUBSIDY_ID_ROOT_PRIMARY_KEY = "dcu_contract_car_model_bonus_advertising_subsidy.contract_car_model_bonus_advertising_subsidy_id";

		public static final String CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME = "contract_car_model_bonus_id";
		public static final boolean CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CAR_MODEL_BONUS_ID_ROOT_PRIMARY_KEY = "dcu_contract_car_model_bonus.contract_car_model_bonus_id";

		public static final String CONTRACT_ADVERTISING_SUBSIDY_ID_FIELD_NAME = "contract_advertising_subsidy_id";
		public static final boolean CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE = false;
		public static final String CONTRACT_ADVERTISING_SUBSIDY_ID_ROOT_PRIMARY_KEY = "dcu_contract_advertising_subsidy.contract_advertising_subsidy_id";

		public static final String ADVERTISING_SUBSIDY_FIELD_NAME = "advertising_subsidy";
		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_advertising_subsidy_export";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_advertising_subsidy_export";

		public static final String CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_FIELD_NAME = "car_bonus_application_advertising_subsidy_export_id";
		public static final boolean CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_advertising_subsidy_export.car_bonus_application_advertising_subsidy_export_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME = "external_system_log_id";
		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;
		public static final String EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY = "dsy_external_system_log.external_system_log_id";

		public static final String ADVERTISING_SUBSIDY_TYPE_FIELD_NAME = "advertising_subsidy_type";
		public static final int ADVERTISING_SUBSIDY_TYPE_LENGTH = 1;
		public static final boolean ADVERTISING_SUBSIDY_TYPE_NULLABLE = false;

		public static final String ADVERTISING_SUBSIDY_FIELD_NAME = "advertising_subsidy";
		public static final boolean ADVERTISING_SUBSIDY_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_CONDITION_VOLUME_BONUS_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_condition_volume_bonus";

		public static final String SEQUENCE_NAME = "s_lcu_contract_condition_volume_bonus";

		public static final String CONTRACT_CONDITION_VOLUME_BONUS_ID_FIELD_NAME = "contract_condition_volume_bonus_id";
		public static final boolean CONTRACT_CONDITION_VOLUME_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_VOLUME_BONUS_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_volume_bonus.contract_condition_volume_bonus_id";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";
		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition.contract_condition_id";

		public static final String VOLUME_FROM_FIELD_NAME = "volume_from";
		public static final boolean VOLUME_FROM_NULLABLE = false;

		public static final String VOLUME_TO_FIELD_NAME = "volume_to";
		public static final boolean VOLUME_TO_NULLABLE = false;

		public static final String BONUS_FIELD_NAME = "bonus";
		public static final boolean BONUS_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_USER_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_user";

		public static final String SEQUENCE_NAME = "s_dcu_customer_user";

		public static final String CUSTOMER_USER_ID_FIELD_NAME = "customer_user_id";
		public static final boolean CUSTOMER_USER_ID_NULLABLE = false;
		public static final String CUSTOMER_USER_ID_ROOT_PRIMARY_KEY = "dcu_customer_user.customer_user_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String USER_ID_FIELD_NAME = "user_id";
		public static final boolean USER_ID_NULLABLE = false;
		public static final String USER_ID_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String SALUTATION_ID_FIELD_NAME = "salutation_id";
		public static final boolean SALUTATION_ID_NULLABLE = false;
		public static final String SALUTATION_ID_ROOT_PRIMARY_KEY = "lsy_salutation.salutation_id";

		public static final String JOB_NAME_FIELD_NAME = "job_name";
		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final String STREET_FIELD_NAME = "street";
		public static final int STREET_LENGTH = 50;
		public static final boolean STREET_NULLABLE = false;

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";
		public static final int STREET_NUMBER_LENGTH = 20;
		public static final boolean STREET_NUMBER_NULLABLE = false;

		public static final String CITY_FIELD_NAME = "city";
		public static final int CITY_LENGTH = 50;
		public static final boolean CITY_NULLABLE = false;

		public static final String ZIP_FIELD_NAME = "zip";
		public static final int ZIP_LENGTH = 10;
		public static final boolean ZIP_NULLABLE = false;

		public static final String BUSINESS_PHONE_FIELD_NAME = "business_phone";
		public static final int BUSINESS_PHONE_LENGTH = 20;
		public static final boolean BUSINESS_PHONE_NULLABLE = true;

		public static final String FAX_FIELD_NAME = "fax";
		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final String PASSWORD_SENT_BY_FIELD_NAME = "password_sent_by";
		public static final boolean PASSWORD_SENT_BY_NULLABLE = true;
		public static final String PASSWORD_SENT_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String PASSWORD_SENT_AT_FIELD_NAME = "password_sent_at";
		public static final boolean PASSWORD_SENT_AT_NULLABLE = true;

		public static final String FIRST_LOGIN_DATE_FIELD_NAME = "first_login_date";
		public static final boolean FIRST_LOGIN_DATE_NULLABLE = true;

		public static final String IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_FIELD_NAME = "is_consent_to_personal_data_processing_given";
		public static final boolean IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_NULLABLE = false;

		public static final String CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_FIELD_NAME = "consent_to_personal_data_processing_given_by";
		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_NULLABLE = true;
		public static final String CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_FIELD_NAME = "consent_to_personal_data_processing_given_at";
		public static final boolean CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_employee_certificate";

		public static final String SEQUENCE_NAME = "s_dcu_contract_employee_certificate";

		public static final String CONTRACT_EMPLOYEE_CERTIFICATE_ID_FIELD_NAME = "contract_employee_certificate_id";
		public static final boolean CONTRACT_EMPLOYEE_CERTIFICATE_ID_NULLABLE = false;
		public static final String CONTRACT_EMPLOYEE_CERTIFICATE_ID_ROOT_PRIMARY_KEY = "dcu_contract_employee_certificate.contract_employee_certificate_id";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";
		public static final boolean CONTRACT_ID_NULLABLE = false;
		public static final String CONTRACT_ID_ROOT_PRIMARY_KEY = "dcu_contract.contract_id";

		public static final String CERTIFICATE_NUMBER_FIELD_NAME = "certificate_number";
		public static final int CERTIFICATE_NUMBER_LENGTH = 30;
		public static final boolean CERTIFICATE_NUMBER_NULLABLE = false;

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";
		public static final boolean VALID_UNTIL_NULLABLE = false;

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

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

		public static final String GENERATED_BY_FIELD_NAME = "generated_by";
		public static final boolean GENERATED_BY_NULLABLE = false;
		public static final String GENERATED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String GENERATED_AT_FIELD_NAME = "generated_at";
		public static final boolean GENERATED_AT_NULLABLE = false;

		public static final String IS_USED_FIELD_NAME = "is_used";
		public static final boolean IS_USED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DSY_SYSTEM_CONTACT_PERSON_ENTITY {

		public static final String ENTITY_NAME = "dsy_system_contact_person";

		public static final String SEQUENCE_NAME = "s_dsy_system_contact_person";

		public static final String SYSTEM_CONTACT_PERSON_ID_FIELD_NAME = "system_contact_person_id";
		public static final boolean SYSTEM_CONTACT_PERSON_ID_NULLABLE = false;
		public static final String SYSTEM_CONTACT_PERSON_ID_ROOT_PRIMARY_KEY = "dsy_system_contact_person.system_contact_person_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";
		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final String LAST_NAME_FIELD_NAME = "last_name";
		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final String JOB_NAME_FIELD_NAME = "job_name";
		public static final int JOB_NAME_LENGTH = 100;
		public static final boolean JOB_NAME_NULLABLE = true;

		public static final String PHONE_FIELD_NAME = "phone";
		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final String FAX_FIELD_NAME = "fax";
		public static final int FAX_LENGTH = 20;
		public static final boolean FAX_NULLABLE = true;

		public static final String EMAIL_FIELD_NAME = "email";
		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final String PHOTO_ID_FIELD_NAME = "photo_id";
		public static final boolean PHOTO_ID_NULLABLE = true;
		public static final String PHOTO_ID_ROOT_PRIMARY_KEY = "dre_document.document_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_LOG_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_log";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_log";

		public static final String CAR_BONUS_APPLICATION_LOG_ID_FIELD_NAME = "car_bonus_application_log_id";
		public static final boolean CAR_BONUS_APPLICATION_LOG_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_LOG_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_log.car_bonus_application_log_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String REFERENCE_DATE_FIELD_NAME = "reference_date";
		public static final boolean REFERENCE_DATE_NULLABLE = false;

		public static final String DESCRIPTION_FIELD_NAME = "description";
		public static final boolean DESCRIPTION_NULLABLE = false;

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

	public static final class LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_condition_special_bonus";

		public static final String SEQUENCE_NAME = "s_lcu_contract_condition_special_bonus";

		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME = "contract_condition_special_bonus_id";
		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_special_bonus.contract_condition_special_bonus_id";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";
		public static final boolean CONTRACT_CONDITION_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition.contract_condition_id";

		public static final String ACTION_CODE_FIELD_NAME = "action_code";
		public static final int ACTION_CODE_LENGTH = 30;
		public static final boolean ACTION_CODE_NULLABLE = false;

		public static final String ACTION_NAME_FIELD_NAME = "action_name";
		public static final int ACTION_NAME_LENGTH = 100;
		public static final boolean ACTION_NAME_NULLABLE = false;

		public static final String IS_AVAILABLE_FIELD_NAME = "is_available";
		public static final boolean IS_AVAILABLE_NULLABLE = false;

		public static final String IS_APPLICABLE_FIELD_NAME = "is_applicable";
		public static final boolean IS_APPLICABLE_NULLABLE = false;

		public static final String SPECIAL_BONUS_APPLICATION_COMMENT_FIELD_NAME = "special_bonus_application_comment";
		public static final int SPECIAL_BONUS_APPLICATION_COMMENT_LENGTH = 100;
		public static final boolean SPECIAL_BONUS_APPLICATION_COMMENT_NULLABLE = true;

		public static final String IS_READONLY_FIELD_NAME = "is_readonly";
		public static final boolean IS_READONLY_NULLABLE = false;

		public static final String IS_BANK_PRODUCT_FIELD_NAME = "is_bank_product";
		public static final boolean IS_BANK_PRODUCT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_SPECIAL_BONUS_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_special_bonus";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_special_bonus";

		public static final String CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_FIELD_NAME = "car_bonus_application_special_bonus_id";
		public static final boolean CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_special_bonus.car_bonus_application_special_bonus_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME = "contract_condition_special_bonus_id";
		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_special_bonus.contract_condition_special_bonus_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CONTRACT_SPECIAL_BONUS_ENTITY {

		public static final String ENTITY_NAME = "dcu_contract_special_bonus";

		public static final String SEQUENCE_NAME = "s_dcu_contract_special_bonus";

		public static final String CONTRACT_SPECIAL_BONUS_ID_FIELD_NAME = "contract_special_bonus_id";
		public static final boolean CONTRACT_SPECIAL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY = "dcu_contract_special_bonus.contract_special_bonus_id";

		public static final String CONTRACT_PERIOD_ID_FIELD_NAME = "contract_period_id";
		public static final boolean CONTRACT_PERIOD_ID_NULLABLE = false;
		public static final String CONTRACT_PERIOD_ID_ROOT_PRIMARY_KEY = "dcu_contract_period.contract_period_id";

		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME = "contract_condition_special_bonus_id";
		public static final boolean CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE = false;
		public static final String CONTRACT_CONDITION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY = "lcu_contract_condition_special_bonus.contract_condition_special_bonus_id";

		public static final String IS_AVAILABLE_FIELD_NAME = "is_available";
		public static final boolean IS_AVAILABLE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LSY_ZIP_SALES_AREA_ENTITY {

		public static final String ENTITY_NAME = "lsy_zip_sales_area";

		public static final String SEQUENCE_NAME = "s_lsy_zip_sales_area";

		public static final String ZIP_SALES_AREA_ID_FIELD_NAME = "zip_sales_area_id";
		public static final boolean ZIP_SALES_AREA_ID_NULLABLE = false;
		public static final String ZIP_SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_zip_sales_area.zip_sales_area_id";

		public static final String SALES_AREA_ID_FIELD_NAME = "sales_area_id";
		public static final boolean SALES_AREA_ID_NULLABLE = false;
		public static final String SALES_AREA_ID_ROOT_PRIMARY_KEY = "lsy_sales_area.sales_area_id";

		public static final String ZIP_RULE_FIELD_NAME = "zip_rule";
		public static final int ZIP_RULE_LENGTH = 30;
		public static final boolean ZIP_RULE_NULLABLE = false;

		public static final String INCLUDED_FIELD_NAME = "included";
		public static final boolean INCLUDED_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCU_CUSTOMER_SALES_TARGET_ENTITY {

		public static final String ENTITY_NAME = "dcu_customer_sales_target";

		public static final String SEQUENCE_NAME = "s_dcu_customer_sales_target";

		public static final String CUSTOMER_SALES_TARGET_ID_FIELD_NAME = "customer_sales_target_id";
		public static final boolean CUSTOMER_SALES_TARGET_ID_NULLABLE = false;
		public static final String CUSTOMER_SALES_TARGET_ID_ROOT_PRIMARY_KEY = "dcu_customer_sales_target.customer_sales_target_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";
		public static final boolean CUSTOMER_ID_NULLABLE = false;
		public static final String CUSTOMER_ID_ROOT_PRIMARY_KEY = "dcu_customer.customer_id";

		public static final String YEAR_FIELD_NAME = "year";
		public static final boolean YEAR_NULLABLE = false;

		public static final String MONTH_FIELD_NAME = "month";
		public static final boolean MONTH_NULLABLE = false;

		public static final String SALES_TARGET_FIELD_NAME = "sales_target";
		public static final boolean SALES_TARGET_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_ATTRIBUTE_ENTITY {

		public static final String ENTITY_NAME = "lca_car_model_attribute";

		public static final String SEQUENCE_NAME = "s_lca_car_model_attribute";

		public static final String CAR_MODEL_ATTRIBUTE_ID_FIELD_NAME = "car_model_attribute_id";
		public static final boolean CAR_MODEL_ATTRIBUTE_ID_NULLABLE = false;
		public static final String CAR_MODEL_ATTRIBUTE_ID_ROOT_PRIMARY_KEY = "lca_car_model_attribute.car_model_attribute_id";

		public static final String CAR_MODEL_ID_FIELD_NAME = "car_model_id";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lca_car_model.car_model_id";

		public static final String ATTRIBUTE_TYPE_FIELD_NAME = "attribute_type";
		public static final int ATTRIBUTE_TYPE_LENGTH = 1;
		public static final boolean ATTRIBUTE_TYPE_NULLABLE = false;

		public static final String INCLUDED_FIELD_NAME = "included";
		public static final boolean INCLUDED_NULLABLE = false;

		public static final String VALUE_FIELD_NAME = "value";
		public static final int VALUE_LENGTH = 30;
		public static final boolean VALUE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ENTITY {

		public static final String ENTITY_NAME = "lca_car_model_set";

		public static final String SEQUENCE_NAME = "s_lca_car_model_set";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "car_model_set_id";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "lca_car_model_set.car_model_set_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String YEAR_FIELD_NAME = "year";
		public static final boolean YEAR_NULLABLE = false;

		public static final String CAR_MODEL_SET_CODE_FIELD_NAME = "car_model_set_code";
		public static final int CAR_MODEL_SET_CODE_LENGTH = 30;
		public static final boolean CAR_MODEL_SET_CODE_NULLABLE = false;

		public static final String CAR_MODEL_SET_NAME_FIELD_NAME = "car_model_set_name";
		public static final int CAR_MODEL_SET_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_SET_NAME_NULLABLE = false;

		public static final String CAR_MODEL_SET_DESCRIPTION_FIELD_NAME = "car_model_set_description";
		public static final boolean CAR_MODEL_SET_DESCRIPTION_NULLABLE = true;

		public static final String CAR_MODEL_SET_TYPE_FIELD_NAME = "car_model_set_type";
		public static final int CAR_MODEL_SET_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_SET_TYPE_NULLABLE = false;

		public static final String ACTIVE_FIELD_NAME = "active";
		public static final boolean ACTIVE_NULLABLE = false;

		public static final String CREATED_BY_FIELD_NAME = "created_by";
		public static final boolean CREATED_BY_NULLABLE = false;
		public static final String CREATED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CREATED_AT_FIELD_NAME = "created_at";
		public static final boolean CREATED_AT_NULLABLE = false;

		public static final String CHANGED_BY_FIELD_NAME = "changed_by";
		public static final boolean CHANGED_BY_NULLABLE = false;
		public static final String CHANGED_BY_ROOT_PRIMARY_KEY = "dsy_user.user_id";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";
		public static final boolean CHANGED_AT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCA_CAR_MODEL_SET_ITEM_ENTITY {

		public static final String ENTITY_NAME = "lca_car_model_set_item";

		public static final String SEQUENCE_NAME = "s_lca_car_model_set_item";

		public static final String CAR_MODEL_SET_ITEM_ID_FIELD_NAME = "car_model_set_item_id";
		public static final boolean CAR_MODEL_SET_ITEM_ID_NULLABLE = false;
		public static final String CAR_MODEL_SET_ITEM_ID_ROOT_PRIMARY_KEY = "lca_car_model_set_item.car_model_set_item_id";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "car_model_set_id";
		public static final boolean CAR_MODEL_SET_ID_NULLABLE = false;
		public static final String CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY = "lca_car_model_set.car_model_set_id";

		public static final String CAR_MODEL_ID_FIELD_NAME = "car_model_id";
		public static final boolean CAR_MODEL_ID_NULLABLE = false;
		public static final String CAR_MODEL_ID_ROOT_PRIMARY_KEY = "lca_car_model.car_model_id";

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_MODEL_NUMBER_SEQUENCE_ENTITY {

		public static final String ENTITY_NAME = "dca_car_model_number_sequence";

		public static final String SEQUENCE_NAME = "s_dca_car_model_number_sequence";

		public static final String CAR_MODEL_NUMBER_SEQUENCE_ID_FIELD_NAME = "car_model_number_sequence_id";
		public static final boolean CAR_MODEL_NUMBER_SEQUENCE_ID_NULLABLE = false;
		public static final String CAR_MODEL_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY = "dca_car_model_number_sequence.car_model_number_sequence_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_MODEL_TYPE_FIELD_NAME = "car_model_type";
		public static final int CAR_MODEL_TYPE_LENGTH = 1;
		public static final boolean CAR_MODEL_TYPE_NULLABLE = false;

		public static final String YEAR_FIELD_NAME = "year";
		public static final boolean YEAR_NULLABLE = false;

		public static final String NEXT_CAR_MODEL_NUMBER_FIELD_NAME = "next_car_model_number";
		public static final boolean NEXT_CAR_MODEL_NUMBER_NULLABLE = false;

		public static final String NEXT_CAR_MODEL_SET_NUMBER_FIELD_NAME = "next_car_model_set_number";
		public static final boolean NEXT_CAR_MODEL_SET_NUMBER_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_REPORT_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_type_report";

		public static final String SEQUENCE_NAME = "s_lcu_contract_type_report";

		public static final String CONTRACT_TYPE_REPORT_ID_FIELD_NAME = "contract_type_report_id";
		public static final boolean CONTRACT_TYPE_REPORT_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_REPORT_ID_ROOT_PRIMARY_KEY = "lcu_contract_type_report.contract_type_report_id";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

		public static final String REPORT_TYPE_FIELD_NAME = "report_type";
		public static final int REPORT_TYPE_LENGTH = 1;
		public static final boolean REPORT_TYPE_NULLABLE = false;

		public static final String CONTRACT_TYPE_ALIAS_FIELD_NAME = "contract_type_alias";
		public static final int CONTRACT_TYPE_ALIAS_LENGTH = 100;
		public static final boolean CONTRACT_TYPE_ALIAS_NULLABLE = true;

		public static final String DISCOUNT_VALUE_ALIAS_FIELD_NAME = "discount_value_alias";
		public static final int DISCOUNT_VALUE_ALIAS_LENGTH = 50;
		public static final boolean DISCOUNT_VALUE_ALIAS_NULLABLE = true;

		public static final String IS_INTERNAL_FIELD_NAME = "is_internal";
		public static final boolean IS_INTERNAL_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class LCU_CONTRACT_TYPE_WORKFLOW_ENTITY {

		public static final String ENTITY_NAME = "lcu_contract_type_workflow";

		public static final String SEQUENCE_NAME = "s_lcu_contract_type_workflow";

		public static final String CONTRACT_TYPE_WORKFLOW_ID_FIELD_NAME = "contract_type_workflow_id";
		public static final boolean CONTRACT_TYPE_WORKFLOW_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_WORKFLOW_ID_ROOT_PRIMARY_KEY = "lcu_contract_type_workflow.contract_type_workflow_id";

		public static final String CONTRACT_TYPE_ID_FIELD_NAME = "contract_type_id";
		public static final boolean CONTRACT_TYPE_ID_NULLABLE = false;
		public static final String CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY = "lcu_contract_type.contract_type_id";

		public static final String CONTRACT_STATE_FIELD_NAME = "contract_state";
		public static final int CONTRACT_STATE_LENGTH = 1;
		public static final boolean CONTRACT_STATE_NULLABLE = false;

		public static final String USER_ROLE_DEF_ID_FIELD_NAME = "user_role_def_id";
		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;
		public static final String USER_ROLE_DEF_ID_ROOT_PRIMARY_KEY = "lsy_user_role_def.user_role_def_id";

		public static final String IS_ONLY_ONE_YEAR_CONTRACT_FIELD_NAME = "is_only_one_year_contract";
		public static final boolean IS_ONLY_ONE_YEAR_CONTRACT_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_model_version";

		public static final String SEQUENCE_NAME = "s_eca_external_car_model_version";

		public static final String EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME = "external_car_model_version_id";
		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY = "eca_external_car_model_version.external_car_model_version_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";
		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = false;

		public static final String CAR_LINE_CODE_FIELD_NAME = "car_line_code";
		public static final int CAR_LINE_CODE_LENGTH = 4;
		public static final boolean CAR_LINE_CODE_NULLABLE = false;

		public static final String CAR_BODY_CODE_FIELD_NAME = "car_body_code";
		public static final int CAR_BODY_CODE_LENGTH = 2;
		public static final boolean CAR_BODY_CODE_NULLABLE = false;

		public static final String CAR_DESIGN_CODE_FIELD_NAME = "car_design_code";
		public static final int CAR_DESIGN_CODE_LENGTH = 1;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = false;

		public static final String CAR_ENGINE_CODE_FIELD_NAME = "car_engine_code";
		public static final int CAR_ENGINE_CODE_LENGTH = 2;
		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;

		public static final String CAR_GEAR_BOX_CODE_FIELD_NAME = "car_gear_box_code";
		public static final int CAR_GEAR_BOX_CODE_LENGTH = 1;
		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;

		public static final String CAR_COUNTRY_CODE_FIELD_NAME = "car_country_code";
		public static final int CAR_COUNTRY_CODE_LENGTH = 2;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = false;

		public static final String CAR_CUSTOMER_SEGMENT_CODE_FIELD_NAME = "car_customer_segment_code";
		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;
		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = false;

		public static final String CAR_MODEL_YEAR_CODE_FIELD_NAME = "car_model_year_code";
		public static final int CAR_MODEL_YEAR_CODE_LENGTH = 1;
		public static final boolean CAR_MODEL_YEAR_CODE_NULLABLE = false;

		public static final String CAR_MODEL_YEAR_VERSION_CODE_FIELD_NAME = "car_model_year_version_code";
		public static final int CAR_MODEL_YEAR_VERSION_CODE_LENGTH = 1;
		public static final boolean CAR_MODEL_YEAR_VERSION_CODE_NULLABLE = false;

		public static final String CAR_MODEL_YEAR_NAME_FIELD_NAME = "car_model_year_name";
		public static final int CAR_MODEL_YEAR_NAME_LENGTH = 30;
		public static final boolean CAR_MODEL_YEAR_NAME_NULLABLE = false;

		public static final String CAR_UTILIZATION_CODE_FIELD_NAME = "car_utilization_code";
		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;
		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;

		public static final String CAR_FUEL_CODE_FIELD_NAME = "car_fuel_code";
		public static final int CAR_FUEL_CODE_LENGTH = 3;
		public static final boolean CAR_FUEL_CODE_NULLABLE = false;

		public static final String CAR_TAX_CODE_FIELD_NAME = "car_tax_code";
		public static final int CAR_TAX_CODE_LENGTH = 2;
		public static final boolean CAR_TAX_CODE_NULLABLE = true;

		public static final String CAR_MODEL_VERSION_NAME_FIELD_NAME = "car_model_version_name";
		public static final int CAR_MODEL_VERSION_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_VERSION_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String IS_SIGNIFICANT_FIELD_NAME = "is_significant";
		public static final boolean IS_SIGNIFICANT_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LINE_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_line";

		public static final String SEQUENCE_NAME = "s_eca_external_car_line";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_LINE_CODE_FIELD_NAME = "car_line_code";
		public static final int CAR_LINE_CODE_LENGTH = 4;
		public static final boolean CAR_LINE_CODE_NULLABLE = false;

		public static final String CAR_LINE_NAME_FIELD_NAME = "car_line_name";
		public static final int CAR_LINE_NAME_LENGTH = 50;
		public static final boolean CAR_LINE_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_BODY_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_body";

		public static final String SEQUENCE_NAME = "s_eca_external_car_body";

		public static final String EXTERNAL_CAR_BODY_ID_FIELD_NAME = "external_car_body_id";
		public static final boolean EXTERNAL_CAR_BODY_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_BODY_ID_ROOT_PRIMARY_KEY = "eca_external_car_body.external_car_body_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_BODY_CODE_FIELD_NAME = "car_body_code";
		public static final int CAR_BODY_CODE_LENGTH = 2;
		public static final boolean CAR_BODY_CODE_NULLABLE = false;

		public static final String CAR_BODY_NAME_FIELD_NAME = "car_body_name";
		public static final int CAR_BODY_NAME_LENGTH = 50;
		public static final boolean CAR_BODY_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_DESIGN_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_design";

		public static final String SEQUENCE_NAME = "s_eca_external_car_design";

		public static final String EXTERNAL_CAR_DESIGN_ID_FIELD_NAME = "external_car_design_id";
		public static final boolean EXTERNAL_CAR_DESIGN_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_DESIGN_ID_ROOT_PRIMARY_KEY = "eca_external_car_design.external_car_design_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_DESIGN_CODE_FIELD_NAME = "car_design_code";
		public static final int CAR_DESIGN_CODE_LENGTH = 1;
		public static final boolean CAR_DESIGN_CODE_NULLABLE = false;

		public static final String CAR_DESIGN_NAME_FIELD_NAME = "car_design_name";
		public static final int CAR_DESIGN_NAME_LENGTH = 50;
		public static final boolean CAR_DESIGN_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_ENGINE_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_engine";

		public static final String SEQUENCE_NAME = "s_eca_external_car_engine";

		public static final String EXTERNAL_CAR_ENGINE_ID_FIELD_NAME = "external_car_engine_id";
		public static final boolean EXTERNAL_CAR_ENGINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_ENGINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_engine.external_car_engine_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_ENGINE_CODE_FIELD_NAME = "car_engine_code";
		public static final int CAR_ENGINE_CODE_LENGTH = 2;
		public static final boolean CAR_ENGINE_CODE_NULLABLE = false;

		public static final String CAR_ENGINE_NAME_FIELD_NAME = "car_engine_name";
		public static final int CAR_ENGINE_NAME_LENGTH = 50;
		public static final boolean CAR_ENGINE_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_gear_box";

		public static final String SEQUENCE_NAME = "s_eca_external_car_gear_box";

		public static final String EXTERNAL_CAR_GEAR_BOX_ID_FIELD_NAME = "external_car_gear_box_id";
		public static final boolean EXTERNAL_CAR_GEAR_BOX_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_GEAR_BOX_ID_ROOT_PRIMARY_KEY = "eca_external_car_gear_box.external_car_gear_box_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_GEAR_BOX_CODE_FIELD_NAME = "car_gear_box_code";
		public static final int CAR_GEAR_BOX_CODE_LENGTH = 1;
		public static final boolean CAR_GEAR_BOX_CODE_NULLABLE = false;

		public static final String CAR_GEAR_BOX_NAME_FIELD_NAME = "car_gear_box_name";
		public static final int CAR_GEAR_BOX_NAME_LENGTH = 50;
		public static final boolean CAR_GEAR_BOX_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_COUNTRY_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_country";

		public static final String SEQUENCE_NAME = "s_eca_external_car_country";

		public static final String EXTERNAL_CAR_COUNTRY_ID_FIELD_NAME = "external_car_country_id";
		public static final boolean EXTERNAL_CAR_COUNTRY_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_COUNTRY_ID_ROOT_PRIMARY_KEY = "eca_external_car_country.external_car_country_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_COUNTRY_CODE_FIELD_NAME = "car_country_code";
		public static final int CAR_COUNTRY_CODE_LENGTH = 2;
		public static final boolean CAR_COUNTRY_CODE_NULLABLE = false;

		public static final String CAR_COUNTRY_NAME_FIELD_NAME = "car_country_name";
		public static final int CAR_COUNTRY_NAME_LENGTH = 50;
		public static final boolean CAR_COUNTRY_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_CUSTOMER_SEGMENT_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_customer_segment";

		public static final String SEQUENCE_NAME = "s_eca_external_car_customer_segment";

		public static final String EXTERNAL_CAR_CUSTOMER_SEGMENT_ID_FIELD_NAME = "external_car_customer_segment_id";
		public static final boolean EXTERNAL_CAR_CUSTOMER_SEGMENT_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_CUSTOMER_SEGMENT_ID_ROOT_PRIMARY_KEY = "eca_external_car_customer_segment.external_car_customer_segment_id";

		public static final String EXTERNAL_CAR_LINE_ID_FIELD_NAME = "external_car_line_id";
		public static final boolean EXTERNAL_CAR_LINE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY = "eca_external_car_line.external_car_line_id";

		public static final String CAR_CUSTOMER_SEGMENT_CODE_FIELD_NAME = "car_customer_segment_code";
		public static final int CAR_CUSTOMER_SEGMENT_CODE_LENGTH = 2;
		public static final boolean CAR_CUSTOMER_SEGMENT_CODE_NULLABLE = false;

		public static final String CAR_CUSTOMER_SEGMENT_NAME_FIELD_NAME = "car_customer_segment_name";
		public static final int CAR_CUSTOMER_SEGMENT_NAME_LENGTH = 50;
		public static final boolean CAR_CUSTOMER_SEGMENT_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_FUEL_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_fuel";

		public static final String SEQUENCE_NAME = "s_eca_external_car_fuel";

		public static final String EXTERNAL_CAR_FUEL_ID_FIELD_NAME = "external_car_fuel_id";
		public static final boolean EXTERNAL_CAR_FUEL_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_FUEL_ID_ROOT_PRIMARY_KEY = "eca_external_car_fuel.external_car_fuel_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_FUEL_CODE_FIELD_NAME = "car_fuel_code";
		public static final int CAR_FUEL_CODE_LENGTH = 3;
		public static final boolean CAR_FUEL_CODE_NULLABLE = false;

		public static final String CAR_FUEL_NAME_FIELD_NAME = "car_fuel_name";
		public static final int CAR_FUEL_NAME_LENGTH = 50;
		public static final boolean CAR_FUEL_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_TAX_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_tax";

		public static final String SEQUENCE_NAME = "s_eca_external_car_tax";

		public static final String EXTERNAL_CAR_TAX_ID_FIELD_NAME = "external_car_tax_id";
		public static final boolean EXTERNAL_CAR_TAX_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_TAX_ID_ROOT_PRIMARY_KEY = "eca_external_car_tax.external_car_tax_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_TAX_CODE_FIELD_NAME = "car_tax_code";
		public static final int CAR_TAX_CODE_LENGTH = 2;
		public static final boolean CAR_TAX_CODE_NULLABLE = false;

		public static final String CAR_TAX_NAME_FIELD_NAME = "car_tax_name";
		public static final int CAR_TAX_NAME_LENGTH = 50;
		public static final boolean CAR_TAX_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_UTILIZATION_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_utilization";

		public static final String SEQUENCE_NAME = "s_eca_external_car_utilization";

		public static final String EXTERNAL_CAR_UTILIZATION_ID_FIELD_NAME = "external_car_utilization_id";
		public static final boolean EXTERNAL_CAR_UTILIZATION_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_UTILIZATION_ID_ROOT_PRIMARY_KEY = "eca_external_car_utilization.external_car_utilization_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_UTILIZATION_CODE_FIELD_NAME = "car_utilization_code";
		public static final int CAR_UTILIZATION_CODE_LENGTH = 2;
		public static final boolean CAR_UTILIZATION_CODE_NULLABLE = false;

		public static final String CAR_UTILIZATION_NAME_FIELD_NAME = "car_utilization_name";
		public static final int CAR_UTILIZATION_NAME_LENGTH = 50;
		public static final boolean CAR_UTILIZATION_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_PROPERTY_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_property";

		public static final String SEQUENCE_NAME = "s_eca_external_car_property";

		public static final String EXTERNAL_CAR_PROPERTY_ID_FIELD_NAME = "external_car_property_id";
		public static final boolean EXTERNAL_CAR_PROPERTY_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_PROPERTY_ID_ROOT_PRIMARY_KEY = "eca_external_car_property.external_car_property_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_PROPERTY_CODE_FIELD_NAME = "car_property_code";
		public static final int CAR_PROPERTY_CODE_LENGTH = 30;
		public static final boolean CAR_PROPERTY_CODE_NULLABLE = false;

		public static final String CAR_PROPERTY_NAME_FIELD_NAME = "car_property_name";
		public static final int CAR_PROPERTY_NAME_LENGTH = 500;
		public static final boolean CAR_PROPERTY_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_PROPERTY_TYPE_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_property_type";

		public static final String SEQUENCE_NAME = "s_eca_external_car_property_type";

		public static final String EXTERNAL_CAR_PROPERTY_TYPE_ID_FIELD_NAME = "external_car_property_type_id";
		public static final boolean EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_PROPERTY_TYPE_ID_ROOT_PRIMARY_KEY = "eca_external_car_property_type.external_car_property_type_id";

		public static final String EXTERNAL_CAR_PROPERTY_ID_FIELD_NAME = "external_car_property_id";
		public static final boolean EXTERNAL_CAR_PROPERTY_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_PROPERTY_ID_ROOT_PRIMARY_KEY = "eca_external_car_property.external_car_property_id";

		public static final String CAR_PROPERTY_TYPE_CODE_FIELD_NAME = "car_property_type_code";
		public static final int CAR_PROPERTY_TYPE_CODE_LENGTH = 30;
		public static final boolean CAR_PROPERTY_TYPE_CODE_NULLABLE = false;

		public static final String CAR_PROPERTY_TYPE_NAME_FIELD_NAME = "car_property_type_name";
		public static final int CAR_PROPERTY_TYPE_NAME_LENGTH = 500;
		public static final boolean CAR_PROPERTY_TYPE_NAME_NULLABLE = false;

		public static final String STATE_FIELD_NAME = "state";
		public static final int STATE_LENGTH = 1;
		public static final boolean STATE_NULLABLE = false;

		public static final String SORT_ORDER_FIELD_NAME = "sort_order";
		public static final boolean SORT_ORDER_NULLABLE = false;

		public static final String IMPORT_DATE_FIELD_NAME = "import_date";
		public static final boolean IMPORT_DATE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_model_property_value";

		public static final String SEQUENCE_NAME = "s_eca_external_car_model_property_value";

		public static final String EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_FIELD_NAME = "external_car_model_property_value_id";
		public static final boolean EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_MODEL_PROPERTY_VALUE_ID_ROOT_PRIMARY_KEY = "eca_external_car_model_property_value.external_car_model_property_value_id";

		public static final String EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME = "external_car_model_version_id";
		public static final boolean EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY = "eca_external_car_model_version.external_car_model_version_id";

		public static final String EXTERNAL_CAR_PROPERTY_TYPE_ID_FIELD_NAME = "external_car_property_type_id";
		public static final boolean EXTERNAL_CAR_PROPERTY_TYPE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_PROPERTY_TYPE_ID_ROOT_PRIMARY_KEY = "eca_external_car_property_type.external_car_property_type_id";

		public static final String PROPERTY_VALUE_FIELD_NAME = "property_value";
		public static final int PROPERTY_VALUE_LENGTH = 500;
		public static final boolean PROPERTY_VALUE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_FAULT_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_fault";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_fault";

		public static final String CAR_BONUS_APPLICATION_FAULT_ID_FIELD_NAME = "car_bonus_application_fault_id";
		public static final boolean CAR_BONUS_APPLICATION_FAULT_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_FAULT_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_fault.car_bonus_application_fault_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String APPLICATION_FAULT_TYPE_FIELD_NAME = "application_fault_type";
		public static final int APPLICATION_FAULT_TYPE_LENGTH = 1;
		public static final boolean APPLICATION_FAULT_TYPE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ESY_EXTERNAL_BANK_PRODUCT_ENTITY {

		public static final String ENTITY_NAME = "esy_external_bank_product";

		public static final String SEQUENCE_NAME = "s_esy_external_bank_product";

		public static final String EXTERNAL_BANK_PRODUCT_ID_FIELD_NAME = "external_bank_product_id";
		public static final boolean EXTERNAL_BANK_PRODUCT_ID_NULLABLE = false;
		public static final String EXTERNAL_BANK_PRODUCT_ID_ROOT_PRIMARY_KEY = "esy_external_bank_product.external_bank_product_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String BANK_PRODUCT_NUMBER_FIELD_NAME = "bank_product_number";
		public static final int BANK_PRODUCT_NUMBER_LENGTH = 30;
		public static final boolean BANK_PRODUCT_NUMBER_NULLABLE = false;

		public static final String BANK_PRODUCT_CODE_FIELD_NAME = "bank_product_code";
		public static final int BANK_PRODUCT_CODE_LENGTH = 30;
		public static final boolean BANK_PRODUCT_CODE_NULLABLE = false;

		public static final String BANK_PRODUCT_NAME_FIELD_NAME = "bank_product_name";
		public static final int BANK_PRODUCT_NAME_LENGTH = 100;
		public static final boolean BANK_PRODUCT_NAME_NULLABLE = false;

		public static final String CAMPAIGN_NAME_FIELD_NAME = "campaign_name";
		public static final int CAMPAIGN_NAME_LENGTH = 100;
		public static final boolean CAMPAIGN_NAME_NULLABLE = true;

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";
		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = false;

		public static final String CUSTOMER_CONTRACT_USAGE_TYPES_FIELD_NAME = "customer_contract_usage_types";
		public static final int CUSTOMER_CONTRACT_USAGE_TYPES_LENGTH = 30;
		public static final boolean CUSTOMER_CONTRACT_USAGE_TYPES_NULLABLE = true;

		public static final String VIN_FIELD_NAME = "vin";
		public static final int VIN_LENGTH = 17;
		public static final boolean VIN_NULLABLE = true;

		public static final String REQUEST_DATE_FIELD_NAME = "request_date";
		public static final boolean REQUEST_DATE_NULLABLE = false;

		public static final String AMOUNT_FIELD_NAME = "amount";
		public static final boolean AMOUNT_NULLABLE = true;

		public static final String INVOICE_DATE_FIELD_NAME = "invoice_date";
		public static final boolean INVOICE_DATE_NULLABLE = true;

		public static final String UPDATE_ENABLED_FIELD_NAME = "update_enabled";
		public static final boolean UPDATE_ENABLED_NULLABLE = false;

		public static final String DELETED_FIELD_NAME = "deleted";
		public static final boolean DELETED_NULLABLE = false;

		public static final String BANK_PRODUCT_DELETION_TYPE_FIELD_NAME = "bank_product_deletion_type";
		public static final int BANK_PRODUCT_DELETION_TYPE_LENGTH = 1;
		public static final boolean BANK_PRODUCT_DELETION_TYPE_NULLABLE = true;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class DCA_CAR_BONUS_APPLICATION_BANK_PRODUCT_ENTITY {

		public static final String ENTITY_NAME = "dca_car_bonus_application_bank_product";

		public static final String SEQUENCE_NAME = "s_dca_car_bonus_application_bank_product";

		public static final String CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_FIELD_NAME = "car_bonus_application_bank_product_id";
		public static final boolean CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_BANK_PRODUCT_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application_bank_product.car_bonus_application_bank_product_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";
		public static final boolean CAR_BONUS_APPLICATION_ID_NULLABLE = false;
		public static final String CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY = "dca_car_bonus_application.car_bonus_application_id";

		public static final String EXTERNAL_BANK_PRODUCT_ID_FIELD_NAME = "external_bank_product_id";
		public static final boolean EXTERNAL_BANK_PRODUCT_ID_NULLABLE = false;
		public static final String EXTERNAL_BANK_PRODUCT_ID_ROOT_PRIMARY_KEY = "esy_external_bank_product.external_bank_product_id";

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class ECA_EXTERNAL_CAR_LCDV_CODE_ENTITY {

		public static final String ENTITY_NAME = "eca_external_car_lcdv_code";

		public static final String SEQUENCE_NAME = "s_eca_external_car_lcdv_code";

		public static final String EXTERNAL_CAR_LCDV_CODE_ID_FIELD_NAME = "external_car_lcdv_code_id";
		public static final boolean EXTERNAL_CAR_LCDV_CODE_ID_NULLABLE = false;
		public static final String EXTERNAL_CAR_LCDV_CODE_ID_ROOT_PRIMARY_KEY = "eca_external_car_lcdv_code.external_car_lcdv_code_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";
		public static final boolean MANDANT_ID_NULLABLE = false;
		public static final String MANDANT_ID_ROOT_PRIMARY_KEY = "lsy_mandant.mandant_id";

		public static final String CAR_MODEL_VERSION_NAME_FIELD_NAME = "car_model_version_name";
		public static final int CAR_MODEL_VERSION_NAME_LENGTH = 100;
		public static final boolean CAR_MODEL_VERSION_NAME_NULLABLE = false;

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";
		public static final int LCDV_CODE_LENGTH = 16;
		public static final boolean LCDV_CODE_NULLABLE = false;

		public static final String CREATE_DATE_FIELD_NAME = "create_date";
		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final String CREATE_USER_ID_FIELD_NAME = "create_user_id";
		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final String CHANGE_DATE_FIELD_NAME = "change_date";
		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final String CHANGE_USER_ID_FIELD_NAME = "change_user_id";
		public static final boolean CHANGE_USER_ID_NULLABLE = true;

	}

	public static final class V_TASK_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_task_for_grid";

		public static final String TASK_ID_FIELD_NAME = "task_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String TRAFFIC_LIGHT_FIELD_NAME = "traffic_light";

		public static final String RESPONSIBLE_USER_ID_FIELD_NAME = "responsible_user_id";

		public static final String RESPONSIBLE_USER_NAME_FIELD_NAME = "responsible_user_name";

		public static final String TASK_CATEGORY_NAME_FIELD_NAME = "task_category_name";

		public static final String SERIAL_ACTION_ID_FIELD_NAME = "serial_action_id";

		public static final String SERIAL_ACTION_NAME_FIELD_NAME = "serial_action_name";

		public static final String DESCRIPTION_FIELD_NAME = "description";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String TASK_CREATED_AT_FIELD_NAME = "task_created_at";

		public static final String TASK_CREATED_BY_USER_NAME_FIELD_NAME = "task_created_by_user_name";

		public static final String DEADLINE_FIELD_NAME = "deadline";

		public static final String STATE_FIELD_NAME = "state";

		public static final String STATE_CHANGED_AT_FIELD_NAME = "state_changed_at";

		public static final String STATE_CHANGED_BY_USER_NAME_FIELD_NAME = "state_changed_by_user_name";

		public static final String COMMENT_FIELD_NAME = "comment";

	}

	public static final class V_DEALER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_dealer_for_grid";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String KAM_SALES_AREA_NAME_FIELD_NAME = "kam_sales_area_name";

		public static final String SALES_AREA_NAME_FIELD_NAME = "sales_area_name";

		public static final String RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME = "responsible_sales_area_kam_user_name";

		public static final String RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME = "responsible_sales_area_b2b_user_name";

		public static final String USED_CAR_DEALER_TYPE_NAME_FIELD_NAME = "used_car_dealer_type_name";

	}

	public static final class V_NEWS_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_news_for_grid";

		public static final String NEWS_ID_FIELD_NAME = "news_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String TITLE_FIELD_NAME = "title";

		public static final String DESCRIPTION_FIELD_NAME = "description";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";

		public static final String CREATED_BY_USER_ID_FIELD_NAME = "created_by_user_id";

		public static final String CHANGED_BY_USER_ID_FIELD_NAME = "changed_by_user_id";

		public static final String IS_DOCUMENT_ATTACHED_FIELD_NAME = "is_document_attached";

		public static final String DOCUMENT_NAME_FIELD_NAME = "document_name";

	}

	public static final class V_CONTACT_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_contact_for_grid";

		public static final String CONTACT_ID_FIELD_NAME = "contact_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String CONTACT_TARGET_TYPE_FIELD_NAME = "contact_target_type";

		public static final String CONTACT_TARGET_NUMBER_FIELD_NAME = "contact_target_number";

		public static final String CONTACT_TARGET_TITLE_FIELD_NAME = "contact_target_title";

		public static final String CONTACT_TARGET_NAME_FIELD_NAME = "contact_target_name";

		public static final String CONTACT_TARGET_ZIP_FIELD_NAME = "contact_target_zip";

		public static final String CONTACT_TARGET_CITY_FIELD_NAME = "contact_target_city";

		public static final String CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME = "customer_classification_name";

		public static final String TRAFFIC_LIGHT_FIELD_NAME = "traffic_light";

		public static final String CONTACT_TYPE_FIELD_NAME = "contact_type";

		public static final String CONTACT_STATE_FIELD_NAME = "contact_state";

		public static final String CONTACT_CATEGORY_NAME_FIELD_NAME = "contact_category_name";

		public static final String CONTACT_START_DATE_FIELD_NAME = "contact_start_date";

		public static final String CONTACT_END_DATE_FIELD_NAME = "contact_end_date";

		public static final String RESPONSIBLE_USER_ID_FIELD_NAME = "responsible_user_id";

		public static final String RESPONSIBLE_USER_NAME_FIELD_NAME = "responsible_user_name";

		public static final String CONTACT_CREATED_BY_USER_NAME_FIELD_NAME = "contact_created_by_user_name";

		public static final String CONTACT_CREATED_AT_FIELD_NAME = "contact_created_at";

		public static final String CONTACT_PARTICIPANTS_FIELD_NAME = "contact_participants";

		public static final String CUSTOMER_BUY_PHASE_STATE_FIELD_NAME = "customer_buy_phase_state";

		public static final String IS_CONFIDENTIAL_FIELD_NAME = "is_confidential";

	}

	public static final class V_DEALER_PERSON_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_dealer_person_for_grid";

		public static final String DEALER_PERSON_ID_FIELD_NAME = "dealer_person_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String SSO_USER_IDENT_FIELD_NAME = "sso_user_ident";

		public static final String JOB_NAME_FIELD_NAME = "job_name";

		public static final String SALUTATION_FIELD_NAME = "salutation";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";

		public static final String LAST_NAME_FIELD_NAME = "last_name";

		public static final String EMAIL_FIELD_NAME = "email";

		public static final String PHONE_FIELD_NAME = "phone";

		public static final String MOBILE_FIELD_NAME = "mobile";

		public static final String ACTIVE_FIELD_NAME = "active";

	}

	public static final class V_USER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_user_for_grid";

		public static final String USER_ID_FIELD_NAME = "user_id";

		public static final String LOGIN_NAME_FIELD_NAME = "login_name";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";

		public static final String LAST_NAME_FIELD_NAME = "last_name";

		public static final String EMAIL_FIELD_NAME = "email";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String VISIBLE_FIELD_NAME = "visible";

		public static final String PEUGEOT_USER_ROLE_CODE_FIELD_NAME = "peugeot_user_role_code";

		public static final String PEUGEOT_SALES_AREAS_FIELD_NAME = "peugeot_sales_areas";

		public static final String PEUGEOT_EXTERNAL_USER_IDENT_FIELD_NAME = "peugeot_external_user_ident";

		public static final String PEUGEOT_RRDI_NUMBER_FIELD_NAME = "peugeot_rrdi_number";

		public static final String PEUGEOT_DEALER_NUMBER_FIELD_NAME = "peugeot_dealer_number";

		public static final String PEUGEOT_DEALER_NAME_FIELD_NAME = "peugeot_dealer_name";

		public static final String CITROEN_USER_ROLE_CODE_FIELD_NAME = "citroen_user_role_code";

		public static final String CITROEN_SALES_AREAS_FIELD_NAME = "citroen_sales_areas";

		public static final String CITROEN_EXTERNAL_USER_IDENT_FIELD_NAME = "citroen_external_user_ident";

		public static final String CITROEN_RRDI_NUMBER_FIELD_NAME = "citroen_rrdi_number";

		public static final String CITROEN_DEALER_NUMBER_FIELD_NAME = "citroen_dealer_number";

		public static final String CITROEN_DEALER_NAME_FIELD_NAME = "citroen_dealer_name";

		public static final String DS_USER_ROLE_CODE_FIELD_NAME = "ds_user_role_code";

		public static final String DS_SALES_AREAS_FIELD_NAME = "ds_sales_areas";

		public static final String DS_EXTERNAL_USER_IDENT_FIELD_NAME = "ds_external_user_ident";

		public static final String DS_RRDI_NUMBER_FIELD_NAME = "ds_rrdi_number";

		public static final String DS_DEALER_NUMBER_FIELD_NAME = "ds_dealer_number";

		public static final String DS_DEALER_NAME_FIELD_NAME = "ds_dealer_name";

	}

	public static final class V_CUSTOMER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_for_grid";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NATIONAL_IDENT_FIELD_NAME = "customer_national_ident";

		public static final String CUSTOMER_BROKER_IDENT_FIELD_NAME = "customer_broker_ident";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String STREET_FIELD_NAME = "street";

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String BROKER_FOR_DEALER_ID_FIELD_NAME = "broker_for_dealer_id";

		public static final String IS_LOCAL_DEALER_FIELD_NAME = "is_local_dealer";

		public static final String RESPONSIBLE_DEALER_PERSON_NAME_FIELD_NAME = "responsible_dealer_person_name";

		public static final String RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME = "responsible_sales_area_kam_user_name";

		public static final String RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME = "responsible_sales_area_b2b_user_name";

		public static final String KAM_SALES_AREA_NAME_FIELD_NAME = "kam_sales_area_name";

		public static final String SALES_AREA_NAME_FIELD_NAME = "sales_area_name";

		public static final String CUSTOMER_TYPE_FIELD_NAME = "customer_type";

		public static final String CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME = "customer_classification_name";

		public static final String CUSTOMER_BUY_PHASE_STATE_FIELD_NAME = "customer_buy_phase_state";

		public static final String IS_DIRECT_CUSTOMER_CARE_FIELD_NAME = "is_direct_customer_care";

		public static final String CUSTOMER_RELATION_TYPE_FIELD_NAME = "customer_relation_type";

		public static final String VEHICLE_ANNUAL_DEMAND_FIELD_NAME = "vehicle_annual_demand";

		public static final String VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_FIELD_NAME = "vehicle_annual_demand_for_mandant";

		public static final String VEHICLE_COUNT_FIELD_NAME = "vehicle_count";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String CONTRACT_STATE_FIELD_NAME = "contract_state";

		public static final String CONTRACT_VALID_UNTIL_FIELD_NAME = "contract_valid_until";

	}

	public static final class V_CONTRACT_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_contract_for_grid";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME = "responsible_sales_area_kam_user_name";

		public static final String RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME = "responsible_sales_area_b2b_user_name";

		public static final String KAM_SALES_AREA_NAME_FIELD_NAME = "kam_sales_area_name";

		public static final String SALES_AREA_NAME_FIELD_NAME = "sales_area_name";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String CONTRACT_USAGE_TYPE_FIELD_NAME = "contract_usage_type";

		public static final String CONTRACT_STATE_FIELD_NAME = "contract_state";

		public static final String CONTRACT_EXTENSION_TYPE_FIELD_NAME = "contract_extension_type";

		public static final String CONTRACT_STATE_CHANGED_BY_USER_NAME_FIELD_NAME = "contract_state_changed_by_user_name";

		public static final String CONTRACT_STATE_CHANGED_AT_FIELD_NAME = "contract_state_changed_at";

		public static final String RESPONSIBLE_USER_ROLE_CODE_FIELD_NAME = "responsible_user_role_code";

		public static final String CAR_COUNT_FIELD_NAME = "car_count";

	}

	public static final class V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_car_bonus_application_for_grid";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME = "responsible_sales_area_kam_user_name";

		public static final String RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME = "responsible_sales_area_b2b_user_name";

		public static final String TOTAL_VEHICLE_COUNT_FIELD_NAME = "total_vehicle_count";

		public static final String ESTIMATED_TOTAL_VEHICLE_COUNT_FIELD_NAME = "estimated_total_vehicle_count";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String APPLICATION_NUMBER_FIELD_NAME = "application_number";

		public static final String APPLICATION_STATE_FIELD_NAME = "application_state";

		public static final String APPLICATION_STATE_CHANGED_BY_USER_NAME_FIELD_NAME = "application_state_changed_by_user_name";

		public static final String APPLICATION_STATE_CHANGED_AT_FIELD_NAME = "application_state_changed_at";

		public static final String APPLICATION_FAULTS_FIELD_NAME = "application_faults";

		public static final String IS_CHARGED_BACK_FIELD_NAME = "is_charged_back";

		public static final String APPLICATION_EXPORTED_AT_FIELD_NAME = "application_exported_at";

		public static final String APPLICATION_CREATED_AT_FIELD_NAME = "application_created_at";

		public static final String APPLICATION_CREATED_BY_USER_NAME_FIELD_NAME = "application_created_by_user_name";

		public static final String APPLICATION_CREATED_BY_USER_IDENT_FIELD_NAME = "application_created_by_user_ident";

		public static final String APPLICATION_CREATED_BY_DEALER_NUMBER_FIELD_NAME = "application_created_by_dealer_number";

		public static final String APPLICATION_CREATED_BY_SALES_AREA_NAME_FIELD_NAME = "application_created_by_sales_area_name";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String SALES_CONTRACT_DATE_FIELD_NAME = "sales_contract_date";

		public static final String CURRENT_SALES_CONTRACT_DATE_FIELD_NAME = "current_sales_contract_date";

		public static final String SHORT_VIN_FIELD_NAME = "short_vin";

		public static final String ORDER_NUMBER_FIELD_NAME = "order_number";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "car_model_name";

		public static final String DISCOUNT_FIELD_NAME = "discount";

		public static final String BONUS_FIELD_NAME = "bonus";

		public static final String EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME = "employee_certificate_number";

		public static final String BANK_PRODUCT_NUMBER_FIELD_NAME = "bank_product_number";

		public static final String FINANCING_PROVIDER_NAME_FIELD_NAME = "financing_provider_name";

		public static final String AMOUNT_FIELD_NAME = "amount";

		public static final String PAYMENT_NUMBER_FIELD_NAME = "payment_number";

		public static final String PAYMENT_DATE_FIELD_NAME = "payment_date";

		public static final String IS_MORE_PAYMENTS_FIELD_NAME = "is_more_payments";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "external_car_id";

		public static final String EXTERNAL_ORDER_NUMBER_FIELD_NAME = "external_order_number";

		public static final String EXTERNAL_PRODUCTION_ORDER_NUMBER_FIELD_NAME = "external_production_order_number";

		public static final String EXTERNAL_ORDER_DATE_FIELD_NAME = "external_order_date";

		public static final String EXTERNAL_SALES_CONTRACT_NUMBER_FIELD_NAME = "external_sales_contract_number";

		public static final String EXTERNAL_SALES_CONTRACT_DATE_FIELD_NAME = "external_sales_contract_date";

		public static final String EXTERNAL_REGISTRATION_DATE_FIELD_NAME = "external_registration_date";

		public static final String EXTERNAL_VIN_FIELD_NAME = "external_vin";

		public static final String EXTERNAL_CAR_LINE_CODE_FIELD_NAME = "external_car_line_code";

		public static final String EXTERNAL_CAR_LINE_NAME_FIELD_NAME = "external_car_line_name";

		public static final String EXTERNAL_CAR_BODY_CODE_FIELD_NAME = "external_car_body_code";

		public static final String EXTERNAL_CAR_DESIGN_CODE_FIELD_NAME = "external_car_design_code";

		public static final String EXTERNAL_CAR_ENGINE_TYPE_FIELD_NAME = "external_car_engine_type";

		public static final String EXTERNAL_CAR_GEAR_TYPE_FIELD_NAME = "external_car_gear_type";

		public static final String EXTERNAL_CAR_COUNTRY_CODE_FIELD_NAME = "external_car_country_code";

		public static final String EXTERNAL_CAR_CUSTOMER_SEGMENT_FIELD_NAME = "external_car_customer_segment";

		public static final String EXTERNAL_CAR_MODEL_YEAR_FIELD_NAME = "external_car_model_year";

		public static final String EXTERNAL_CAR_MODEL_YEAR_VERSION_FIELD_NAME = "external_car_model_year_version";

		public static final String EXTERNAL_CAR_MODEL_VERSION_FIELD_NAME = "external_car_model_version";

		public static final String EXTERNAL_CAR_EXTERNAL_EQUIPMENT_FIELD_NAME = "external_car_external_equipment";

		public static final String EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME = "external_car_external_equipment_name";

		public static final String EXTERNAL_CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME = "external_car_external_colour_code";

		public static final String EXTERNAL_CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME = "external_car_external_colour_name";

		public static final String EXTERNAL_CAR_INTERNAL_EQUIPMENT_FIELD_NAME = "external_car_internal_equipment";

		public static final String EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME = "external_car_internal_equipment_name";

		public static final String EXTERNAL_CAR_INTERNAL_COLOUR_CODE_FIELD_NAME = "external_car_internal_colour_code";

		public static final String EXTERNAL_CAR_INTERNAL_COLOUR_NAME_FIELD_NAME = "external_car_internal_colour_name";

		public static final String EXTERNAL_CAR_FUEL_CODE_FIELD_NAME = "external_car_fuel_code";

		public static final String EXTERNAL_CAR_VERSION_FIELD_NAME = "external_car_version";

		public static final String EXTERNAL_CAR_LICENCE_PLATE_FIELD_NAME = "external_car_licence_plate";

		public static final String EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME = "external_customer_contract_usage_type";

		public static final String EXTERNAL_CUSTOMER_CAR_TYPE_FIELD_NAME = "external_customer_car_type";

		public static final String EXTERNAL_CUSTOMER_SALUTATION_TYPE_FIELD_NAME = "external_customer_salutation_type";

		public static final String EXTERNAL_CUSTOMER_NAME_FIELD_NAME = "external_customer_name";

		public static final String EXTERNAL_CUSTOMER_NAME_1_FIELD_NAME = "external_customer_name_1";

		public static final String EXTERNAL_CUSTOMER_NAME_2_FIELD_NAME = "external_customer_name_2";

		public static final String EXTERNAL_CUSTOMER_STREET_AND_NUMBER_FIELD_NAME = "external_customer_street_and_number";

		public static final String EXTERNAL_CUSTOMER_STREET_AND_NUMBER_2_FIELD_NAME = "external_customer_street_and_number_2";

		public static final String EXTERNAL_CUSTOMER_CITY_FIELD_NAME = "external_customer_city";

		public static final String EXTERNAL_CUSTOMER_ZIP_FIELD_NAME = "external_customer_zip";

		public static final String EXTERNAL_CUSTOMER_REGION_FIELD_NAME = "external_customer_region";

		public static final String EXTERNAL_CUSTOMER_COUNTRY_FIELD_NAME = "external_customer_country";

		public static final String EXTERNAL_CUSTOMER_PHONE_FIELD_NAME = "external_customer_phone";

		public static final String EXTERNAL_CUSTOMER_BIRTHDAY_FIELD_NAME = "external_customer_birthday";

		public static final String EXTERNAL_DEALER_NUMBER_FIELD_NAME = "external_dealer_number";

		public static final String EXTERNAL_DEALER_SUBSIDIARY_NUMBER_FIELD_NAME = "external_dealer_subsidiary_number";

		public static final String EXTERNAL_SALESMAN_NUMBER_FIELD_NAME = "external_salesman_number";

	}

	public static final class V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_external_system_log_for_grid";

		public static final String EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME = "external_system_log_id";

		public static final String EXTERNAL_SYSTEM_ID_FIELD_NAME = "external_system_id";

		public static final String OPERATION_TYPE_FIELD_NAME = "operation_type";

		public static final String PERFORMED_BY_USER_NAME_FIELD_NAME = "performed_by_user_name";

		public static final String PERFORMED_AT_FIELD_NAME = "performed_at";

		public static final String DATA_EXPORT_TYPE_FIELD_NAME = "data_export_type";

		public static final String PROCESSED_RECORD_COUNT_FIELD_NAME = "processed_record_count";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";

	}

	public static final class V_CUSTOMER_INTEREST_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_interest_for_grid";

		public static final String CUSTOMER_INTEREST_ID_FIELD_NAME = "customer_interest_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String CUSTOMER_INTEREST_GROUP_NAME_FIELD_NAME = "customer_interest_group_name";

		public static final String CUSTOMER_INTEREST_NAME_FIELD_NAME = "customer_interest_name";

		public static final String CUSTOMER_INTEREST_TYPE_FIELD_NAME = "customer_interest_type";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

	}

	public static final class V_CUSTOMER_SELECTION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_selection_for_grid";

		public static final String CUSTOMER_SELECTION_ID_FIELD_NAME = "customer_selection_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String CUSTOMER_SELECTION_NAME_FIELD_NAME = "customer_selection_name";

		public static final String CUSTOMER_COUNT_FIELD_NAME = "customer_count";

		public static final String CUSTOMER_PERSON_COUNT_FIELD_NAME = "customer_person_count";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "changed_by_user_name";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";

		public static final String EXPORTED_BY_USER_NAME_FIELD_NAME = "exported_by_user_name";

		public static final String EXPORTED_AT_FIELD_NAME = "exported_at";

	}

	public static final class V_CUSTOMER_SELECTION_MEMBER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_selection_member_for_grid";

		public static final String CUSTOMER_SELECTION_MEMBER_ID_FIELD_NAME = "customer_selection_member_id";

		public static final String CUSTOMER_SELECTION_ID_FIELD_NAME = "customer_selection_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String CUSTOMER_PERSON_ID_FIELD_NAME = "customer_person_id";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String CUSTOMER_PERSON_NAME_FIELD_NAME = "customer_person_name";

		public static final String STREET_FIELD_NAME = "street";

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String PHONE_FIELD_NAME = "phone";

		public static final String EMAIL_FIELD_NAME = "email";

		public static final String CUSTOMER_BRANCH_NAME_FIELD_NAME = "customer_branch_name";

		public static final String CUSTOMER_INTERESTS_FIELD_NAME = "customer_interests";

	}

	public static final class V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_contract_employee_certificate_for_grid";

		public static final String CONTRACT_EMPLOYEE_CERTIFICATE_ID_FIELD_NAME = "contract_employee_certificate_id";

		public static final String CONTRACT_ID_FIELD_NAME = "contract_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String CERTIFICATE_NUMBER_FIELD_NAME = "certificate_number";

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";

		public static final String EMPLOYEE_NAME_FIELD_NAME = "employee_name";

		public static final String STREET_FIELD_NAME = "street";

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String GENERATED_BY_USER_NAME_FIELD_NAME = "generated_by_user_name";

		public static final String GENERATED_AT_FIELD_NAME = "generated_at";

		public static final String IS_USED_FIELD_NAME = "is_used";

	}

	public static final class V_CUSTOMER_USER_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_user_for_grid";

		public static final String CUSTOMER_USER_ID_FIELD_NAME = "customer_user_id";

		public static final String USER_ID_FIELD_NAME = "user_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String SALUTATION_FIELD_NAME = "salutation";

		public static final String FIRST_NAME_FIELD_NAME = "first_name";

		public static final String LAST_NAME_FIELD_NAME = "last_name";

		public static final String JOB_NAME_FIELD_NAME = "job_name";

		public static final String STREET_FIELD_NAME = "street";

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String BUSINESS_PHONE_FIELD_NAME = "business_phone";

		public static final String FAX_FIELD_NAME = "fax";

		public static final String EMAIL_FIELD_NAME = "email";

		public static final String USER_ROLE_CODE_FIELD_NAME = "user_role_code";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String ACTIVE_FIELD_NAME = "active";

	}

	public static final class V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_customer_performance_for_grid";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String STREET_FIELD_NAME = "street";

		public static final String STREET_NUMBER_FIELD_NAME = "street_number";

		public static final String CITY_FIELD_NAME = "city";

		public static final String ZIP_FIELD_NAME = "zip";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String BROKER_FOR_DEALER_ID_FIELD_NAME = "broker_for_dealer_id";

		public static final String IS_LOCAL_DEALER_FIELD_NAME = "is_local_dealer";

		public static final String RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME = "responsible_sales_area_kam_user_name";

		public static final String KAM_SALES_AREA_NAME_FIELD_NAME = "kam_sales_area_name";

		public static final String SALES_AREA_NAME_FIELD_NAME = "sales_area_name";

		public static final String IS_NEW_CUSTOMER_FIELD_NAME = "is_new_customer";

		public static final String CUSTOMER_TYPE_FIELD_NAME = "customer_type";

		public static final String CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME = "customer_classification_name";

		public static final String CUSTOMER_BUY_PHASE_STATE_FIELD_NAME = "customer_buy_phase_state";

		public static final String IS_DIRECT_CUSTOMER_CARE_FIELD_NAME = "is_direct_customer_care";

		public static final String CUSTOMER_RELATION_TYPE_FIELD_NAME = "customer_relation_type";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String CONTRACT_USAGE_TYPE_FIELD_NAME = "contract_usage_type";

		public static final String CONTRACT_STATE_FIELD_NAME = "contract_state";

		public static final String CONTRACT_VALID_UNTIL_FIELD_NAME = "contract_valid_until";

		public static final String PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME = "previous_year_first_registration_date_based_applications";

		public static final String PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME = "previous_year_sales_contract_date_based_applications";

		public static final String CURRENT_QUARTER_SALES_TARGET_FIELD_NAME = "current_quarter_sales_target";

		public static final String CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME = "current_quarter_first_registration_date_based_applications";

		public static final String CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME = "current_quarter_sales_contract_date_based_applications";

		public static final String CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE_FIELD_NAME = "current_quarter_first_registration_date_based_percentage";

		public static final String CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_PERCENTAGE_FIELD_NAME = "current_quarter_sales_contract_date_based_percentage";

		public static final String CURRENT_YEAR_SALES_TARGET_FIELD_NAME = "current_year_sales_target";

		public static final String CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME = "current_year_first_registration_date_based_applications";

		public static final String CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME = "current_year_sales_contract_date_based_applications";

		public static final String CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE_FIELD_NAME = "current_year_first_registration_date_based_percentage";

		public static final String CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_PERCENTAGE_FIELD_NAME = "current_year_sales_contract_date_based_percentage";

		public static final String NEXT_YEAR_SALES_TARGET_FIELD_NAME = "next_year_sales_target";

	}

	public static final class V_CAR_MODEL_SET_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_car_model_set_for_grid";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "car_model_set_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String YEAR_FIELD_NAME = "year";

		public static final String CAR_MODEL_SET_CODE_FIELD_NAME = "car_model_set_code";

		public static final String CAR_MODEL_SET_NAME_FIELD_NAME = "car_model_set_name";

		public static final String CAR_MODEL_SET_DESCRIPTION_FIELD_NAME = "car_model_set_description";

		public static final String CAR_MODEL_SET_TYPE_FIELD_NAME = "car_model_set_type";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String IS_USED_FIELD_NAME = "is_used";

		public static final String CAR_MODEL_COUNT_FIELD_NAME = "car_model_count";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "changed_by_user_name";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";

	}

	public static final class V_CAR_MODEL_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_car_model_for_grid";

		public static final String CAR_MODEL_ID_FIELD_NAME = "car_model_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String YEAR_FIELD_NAME = "year";

		public static final String CAR_MODEL_CODE_FIELD_NAME = "car_model_code";

		public static final String CAR_MODEL_NAME_FIELD_NAME = "car_model_name";

		public static final String CAR_MODEL_DESCRIPTION_FIELD_NAME = "car_model_description";

		public static final String CAR_MODEL_TYPE_FIELD_NAME = "car_model_type";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String IS_USED_FIELD_NAME = "is_used";

		public static final String CAR_LINE_CODE_FIELD_NAME = "car_line_code";

		public static final String CAR_LINE_NAME_FIELD_NAME = "car_line_name";

		public static final String BODY_CONDITION_FIELD_NAME = "body_condition";

		public static final String IS_BODY_CONDITION_INCLUDED_FIELD_NAME = "is_body_condition_included";

		public static final String DESIGN_CONDITION_FIELD_NAME = "design_condition";

		public static final String IS_DESIGN_CONDITION_INCLUDED_FIELD_NAME = "is_design_condition_included";

		public static final String ENGINE_CONDITION_FIELD_NAME = "engine_condition";

		public static final String IS_ENGINE_CONDITION_INCLUDED_FIELD_NAME = "is_engine_condition_included";

		public static final String GEAR_BOX_CONDITION_FIELD_NAME = "gear_box_condition";

		public static final String IS_GEAR_BOX_CONDITION_INCLUDED_FIELD_NAME = "is_gear_box_condition_included";

		public static final String COUNTRY_CONDITION_FIELD_NAME = "country_condition";

		public static final String IS_COUNTRY_CONDITION_INCLUDED_FIELD_NAME = "is_country_condition_included";

		public static final String CUSTOMER_SEGMENT_CONDITION_FIELD_NAME = "customer_segment_condition";

		public static final String IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_FIELD_NAME = "is_customer_segment_condition_included";

		public static final String MODEL_YEAR_CONDITION_FIELD_NAME = "model_year_condition";

		public static final String IS_MODEL_YEAR_CONDITION_INCLUDED_FIELD_NAME = "is_model_year_condition_included";

		public static final String FUEL_TYPE_CONDITION_FIELD_NAME = "fuel_type_condition";

		public static final String IS_FUEL_TYPE_CONDITION_INCLUDED_FIELD_NAME = "is_fuel_type_condition_included";

		public static final String UTILIZATION_TYPE_CONDITION_FIELD_NAME = "utilization_type_condition";

		public static final String IS_UTILIZATION_TYPE_CONDITION_INCLUDED_FIELD_NAME = "is_utilization_type_condition_included";

		public static final String IS_SPECIFIC_CAR_MODEL_FIELD_NAME = "is_specific_car_model";

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";

		public static final String STATE_FIELD_NAME = "state";

		public static final String IS_SIGNIFICANT_FIELD_NAME = "is_significant";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String CHANGED_BY_USER_NAME_FIELD_NAME = "changed_by_user_name";

		public static final String CHANGED_AT_FIELD_NAME = "changed_at";

	}

	public static final class V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_car_bonus_application_advertising_subsidy_for_grid";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String DEALER_ID_FIELD_NAME = "dealer_id";

		public static final String CUSTOMER_ID_FIELD_NAME = "customer_id";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_NAME_FIELD_NAME = "dealer_name";

		public static final String DEALER_NUMBER_FOR_CUSTOMER_FIELD_NAME = "dealer_number_for_customer";

		public static final String APPLICATION_NUMBER_FIELD_NAME = "application_number";

		public static final String APPLICATION_CREATED_AT_FIELD_NAME = "application_created_at";

		public static final String APPLICATION_CREATED_BY_USER_NAME_FIELD_NAME = "application_created_by_user_name";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String DISCOUNT_FIELD_NAME = "discount";

		public static final String BONUS_FIELD_NAME = "bonus";

		public static final String APPLICATION_ADVERTISING_SUBSIDY_STATE_FIELD_NAME = "application_advertising_subsidy_state";

		public static final String AMOUNT_FIELD_NAME = "amount";

		public static final String PAYMENT_NUMBER_FIELD_NAME = "payment_number";

		public static final String PAYMENT_DATE_FIELD_NAME = "payment_date";

		public static final String IS_MORE_PAYMENTS_FIELD_NAME = "is_more_payments";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "external_car_id";

		public static final String EXTERNAL_SALES_CONTRACT_NUMBER_FIELD_NAME = "external_sales_contract_number";

		public static final String EXTERNAL_SALES_CONTRACT_DATE_FIELD_NAME = "external_sales_contract_date";

		public static final String EXTERNAL_REGISTRATION_DATE_FIELD_NAME = "external_registration_date";

		public static final String EXTERNAL_VIN_FIELD_NAME = "external_vin";

		public static final String EXTERNAL_CAR_LINE_CODE_FIELD_NAME = "external_car_line_code";

		public static final String EXTERNAL_CAR_LINE_NAME_FIELD_NAME = "external_car_line_name";

		public static final String EXTERNAL_CAR_BODY_CODE_FIELD_NAME = "external_car_body_code";

		public static final String EXTERNAL_CAR_DESIGN_CODE_FIELD_NAME = "external_car_design_code";

		public static final String EXTERNAL_CAR_ENGINE_TYPE_FIELD_NAME = "external_car_engine_type";

		public static final String EXTERNAL_CAR_GEAR_TYPE_FIELD_NAME = "external_car_gear_type";

		public static final String EXTERNAL_CAR_COUNTRY_CODE_FIELD_NAME = "external_car_country_code";

		public static final String EXTERNAL_CAR_CUSTOMER_SEGMENT_FIELD_NAME = "external_car_customer_segment";

		public static final String EXTERNAL_CAR_MODEL_YEAR_FIELD_NAME = "external_car_model_year";

		public static final String EXTERNAL_CAR_MODEL_YEAR_VERSION_FIELD_NAME = "external_car_model_year_version";

		public static final String EXTERNAL_CAR_MODEL_VERSION_FIELD_NAME = "external_car_model_version";

		public static final String EXTERNAL_CAR_EXTERNAL_EQUIPMENT_FIELD_NAME = "external_car_external_equipment";

		public static final String EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME = "external_car_external_equipment_name";

		public static final String EXTERNAL_CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME = "external_car_external_colour_code";

		public static final String EXTERNAL_CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME = "external_car_external_colour_name";

		public static final String EXTERNAL_CAR_INTERNAL_EQUIPMENT_FIELD_NAME = "external_car_internal_equipment";

		public static final String EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME = "external_car_internal_equipment_name";

		public static final String EXTERNAL_CAR_INTERNAL_COLOUR_CODE_FIELD_NAME = "external_car_internal_colour_code";

		public static final String EXTERNAL_CAR_INTERNAL_COLOUR_NAME_FIELD_NAME = "external_car_internal_colour_name";

		public static final String EXTERNAL_CAR_VERSION_FIELD_NAME = "external_car_version";

		public static final String EXTERNAL_CAR_LICENCE_PLATE_FIELD_NAME = "external_car_licence_plate";

		public static final String EXTERNAL_CUSTOMER_NAME_FIELD_NAME = "external_customer_name";

	}

	public static final class V_EXTERNAL_CAR_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_external_car_for_grid";

		public static final String EXTERNAL_CAR_ID_FIELD_NAME = "external_car_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String CAR_BONUS_APPLICATION_ID_FIELD_NAME = "car_bonus_application_id";

		public static final String APPLICATION_NUMBER_FIELD_NAME = "application_number";

		public static final String APPLICATION_STATE_FIELD_NAME = "application_state";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String BUSINESS_CUSTOMER_NUMBER_FIELD_NAME = "business_customer_number";

		public static final String CUSTOMER_NAME_FIELD_NAME = "customer_name";

		public static final String ORDER_NUMBER_FIELD_NAME = "order_number";

		public static final String ORDER_DATE_FIELD_NAME = "order_date";

		public static final String PRODUCTION_ORDER_NUMBER_FIELD_NAME = "production_order_number";

		public static final String SALES_CONTRACT_NUMBER_FIELD_NAME = "sales_contract_number";

		public static final String SALES_CONTRACT_DATE_FIELD_NAME = "sales_contract_date";

		public static final String REGISTRATION_DATE_FIELD_NAME = "registration_date";

		public static final String VIN_FIELD_NAME = "vin";

		public static final String CAR_LINE_CODE_FIELD_NAME = "car_line_code";

		public static final String CAR_LINE_NAME_FIELD_NAME = "car_line_name";

		public static final String CAR_BODY_CODE_FIELD_NAME = "car_body_code";

		public static final String CAR_DESIGN_CODE_FIELD_NAME = "car_design_code";

		public static final String CAR_ENGINE_TYPE_FIELD_NAME = "car_engine_type";

		public static final String CAR_GEAR_TYPE_FIELD_NAME = "car_gear_type";

		public static final String CAR_COUNTRY_CODE_FIELD_NAME = "car_country_code";

		public static final String CAR_CUSTOMER_SEGMENT_FIELD_NAME = "car_customer_segment";

		public static final String CAR_MODEL_YEAR_FIELD_NAME = "car_model_year";

		public static final String CAR_MODEL_YEAR_VERSION_FIELD_NAME = "car_model_year_version";

		public static final String CAR_MODEL_VERSION_FIELD_NAME = "car_model_version";

		public static final String CAR_EXTERNAL_EQUIPMENT_FIELD_NAME = "car_external_equipment";

		public static final String CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME = "car_external_equipment_name";

		public static final String CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME = "car_external_colour_code";

		public static final String CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME = "car_external_colour_name";

		public static final String CAR_INTERNAL_EQUIPMENT_FIELD_NAME = "car_internal_equipment";

		public static final String CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME = "car_internal_equipment_name";

		public static final String CAR_INTERNAL_COLOUR_CODE_FIELD_NAME = "car_internal_colour_code";

		public static final String CAR_INTERNAL_COLOUR_NAME_FIELD_NAME = "car_internal_colour_name";

		public static final String CAR_FUEL_CODE_FIELD_NAME = "car_fuel_code";

		public static final String CAR_TAX_CODE_FIELD_NAME = "car_tax_code";

		public static final String CAR_UTILIZATION_CODE_FIELD_NAME = "car_utilization_code";

		public static final String LCDV_CODE_FIELD_NAME = "lcdv_code";

		public static final String CAR_LICENCE_PLATE_FIELD_NAME = "car_licence_plate";

		public static final String CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME = "customer_contract_usage_type";

		public static final String CUSTOMER_CAR_TYPE_FIELD_NAME = "customer_car_type";

		public static final String CUSTOMER_SALUTATION_TYPE_FIELD_NAME = "customer_salutation_type";

		public static final String CUSTOMER_NAME_1_FIELD_NAME = "customer_name_1";

		public static final String CUSTOMER_NAME_2_FIELD_NAME = "customer_name_2";

		public static final String CUSTOMER_STREET_AND_NUMBER_FIELD_NAME = "customer_street_and_number";

		public static final String CUSTOMER_STREET_AND_NUMBER_2_FIELD_NAME = "customer_street_and_number_2";

		public static final String CUSTOMER_CITY_FIELD_NAME = "customer_city";

		public static final String CUSTOMER_ZIP_FIELD_NAME = "customer_zip";

		public static final String CUSTOMER_REGION_FIELD_NAME = "customer_region";

		public static final String CUSTOMER_COUNTRY_FIELD_NAME = "customer_country";

		public static final String CUSTOMER_PHONE_FIELD_NAME = "customer_phone";

		public static final String CUSTOMER_BIRTHDAY_FIELD_NAME = "customer_birthday";

		public static final String DEALER_NUMBER_FIELD_NAME = "dealer_number";

		public static final String DEALER_SUBSIDIARY_NUMBER_FIELD_NAME = "dealer_subsidiary_number";

		public static final String SALESMAN_NUMBER_FIELD_NAME = "salesman_number";

		public static final String EXPORT_DATE_FIELD_NAME = "export_date";

	}

	public static final class V_CONTRACT_CONDITION_FOR_GRID_ENTITY {

		public static final String ENTITY_NAME = "v_contract_condition_for_grid";

		public static final String CONTRACT_CONDITION_ID_FIELD_NAME = "contract_condition_id";

		public static final String MANDANT_ID_FIELD_NAME = "mandant_id";

		public static final String CONTRACT_TYPE_NAME_FIELD_NAME = "contract_type_name";

		public static final String CAR_MODEL_SET_ID_FIELD_NAME = "car_model_set_id";

		public static final String CAR_MODEL_SET_CODE_FIELD_NAME = "car_model_set_code";

		public static final String CAR_MODEL_SET_NAME_FIELD_NAME = "car_model_set_name";

		public static final String ACTIVE_FIELD_NAME = "active";

		public static final String VALID_SINCE_FIELD_NAME = "valid_since";

		public static final String VALID_UNTIL_FIELD_NAME = "valid_until";

		public static final String CAR_MODEL_COUNT_FIELD_NAME = "car_model_count";

		public static final String CREATED_AT_FIELD_NAME = "created_at";

		public static final String CREATED_BY_USER_NAME_FIELD_NAME = "created_by_user_name";

		public static final String DOCUMENT_ID_FIELD_NAME = "document_id";

		public static final String DOCUMENT_NAME_FIELD_NAME = "document_name";

		public static final String CONTRACT_COUNT_FIELD_NAME = "contract_count";

		public static final String CAR_BONUS_APPLICATION_COUNT_FIELD_NAME = "car_bonus_application_count";

	}

	/* ** END OF GENERATED CODE ***/

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
