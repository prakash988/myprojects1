package com.bcpraha.prj.hdsm.common.to.metadata;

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
public final class  BCcgTOConstraintMetadata {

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

		public static final int PASSWORD_LENGTH = 50;
		public static final boolean PASSWORD_NULLABLE = false;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final boolean VISIBLE_NULLABLE = false;

		public static final boolean DEALER_ID_NULLABLE = true;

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


	public static final class DSY_USER_ROLE_ENTITY {

		public static final boolean USER_ROLE_ID_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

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

		public static final boolean DISTRICT_ID_NULLABLE = true;

		public static final boolean MAIN_DEALER_ID_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_DISTRICT_ENTITY {

		public static final boolean DISTRICT_ID_NULLABLE = false;

		public static final boolean REGION_ID_NULLABLE = false;

		public static final int DISTRICT_CODE_LENGTH = 30;
		public static final boolean DISTRICT_CODE_NULLABLE = false;

		public static final int DISTRICT_NAME_LENGTH = 50;
		public static final boolean DISTRICT_NAME_NULLABLE = false;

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


	public static final class ESY_SSO_USER_ENTITY {

		public static final boolean SSO_USER_ID_NULLABLE = false;

		public static final int SSO_USER_IDENT_LENGTH = 30;
		public static final boolean SSO_USER_IDENT_NULLABLE = false;

		public static final int SSO_USER_NAME_LENGTH = 30;
		public static final boolean SSO_USER_NAME_NULLABLE = false;

		public static final boolean USER_ID_NULLABLE = true;

		public static final int FIRST_NAME_LENGTH = 30;
		public static final boolean FIRST_NAME_NULLABLE = false;

		public static final int LAST_NAME_LENGTH = 50;
		public static final boolean LAST_NAME_NULLABLE = false;

		public static final int DEALER_NUMBER_LENGTH = 10;
		public static final boolean DEALER_NUMBER_NULLABLE = true;

		public static final int EMAIL_LENGTH = 100;
		public static final boolean EMAIL_NULLABLE = true;

		public static final int PHONE_LENGTH = 20;
		public static final boolean PHONE_NULLABLE = true;

		public static final int POSITION_CODE_LENGTH = 30;
		public static final boolean POSITION_CODE_NULLABLE = true;

		public static final int POSITION_NAME_LENGTH = 50;
		public static final boolean POSITION_NAME_NULLABLE = true;

		public static final boolean ACTIVE_NULLABLE = false;

		public static final boolean SSO_USER_CREATED_AT_NULLABLE = true;

		public static final boolean SSO_USER_CHANGED_AT_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_REGION_ENTITY {

		public static final boolean REGION_ID_NULLABLE = false;

		public static final int REGION_CODE_LENGTH = 30;
		public static final boolean REGION_CODE_NULLABLE = false;

		public static final int REGION_NAME_LENGTH = 50;
		public static final boolean REGION_NAME_NULLABLE = false;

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


	public static final class DSY_EXTERNAL_SYSTEM_LOG_ENTITY {

		public static final boolean EXTERNAL_SYSTEM_LOG_ID_NULLABLE = false;

		public static final boolean EXTERNAL_SYSTEM_ID_NULLABLE = false;

		public static final int OPERATION_TYPE_LENGTH = 1;
		public static final boolean OPERATION_TYPE_NULLABLE = false;

		public static final boolean PERFORMED_BY_NULLABLE = false;

		public static final boolean PERFORMED_AT_NULLABLE = false;

		public static final boolean PROCESSED_RECORD_COUNT_NULLABLE = true;

		public static final boolean DOCUMENT_ID_NULLABLE = true;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class LSY_SYSTEM_MESSAGE_ENTITY {

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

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


	public static final class LSY_SYSTEM_MESSAGE_USER_ROLE_ENTITY {

		public static final boolean SYSTEM_MESSAGE_USER_ROLE_ID_NULLABLE = false;

		public static final boolean SYSTEM_MESSAGE_ID_NULLABLE = false;

		public static final boolean USER_ROLE_DEF_ID_NULLABLE = false;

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


	public static final class ESY_SSO_USER_ROLE_DEF_ENTITY {

		public static final boolean SSO_USER_ROLE_DEF_ID_NULLABLE = false;

		public static final int USER_ROLE_CODE_LENGTH = 30;
		public static final boolean USER_ROLE_CODE_NULLABLE = false;

		public static final int USER_ROLE_NAME_LENGTH = 50;
		public static final boolean USER_ROLE_NAME_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}


	public static final class ESY_SSO_USER_ROLE_ENTITY {

		public static final boolean SSO_USER_ROLE_ID_NULLABLE = false;

		public static final boolean SSO_USER_ID_NULLABLE = false;

		public static final boolean SSO_USER_ROLE_DEF_ID_NULLABLE = false;

		public static final boolean CREATE_DATE_NULLABLE = true;

		public static final boolean CREATE_USER_ID_NULLABLE = true;

		public static final boolean CHANGE_DATE_NULLABLE = true;

		public static final boolean CHANGE_USER_ID_NULLABLE = true;


	}

	/* ** END OF GENERATED CODE ** */

}
